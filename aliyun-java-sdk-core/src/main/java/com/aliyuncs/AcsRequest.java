package com.aliyuncs;

import com.aliyuncs.auth.*;
import com.aliyuncs.auth.signers.SignatureAlgorithm;
import com.aliyuncs.auth.signers.HmacV4Signer;
import com.aliyuncs.http.FormatType;
import com.aliyuncs.http.HttpRequest;
import com.aliyuncs.http.ProtocolType;
import com.aliyuncs.http.UserAgentConfig;
import com.aliyuncs.regions.ProductDomain;
import com.aliyuncs.utils.ParameterHelper;
import com.aliyuncs.utils.StringUtils;

import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.*;
import java.util.Map.Entry;

public abstract class AcsRequest<T extends AcsResponse> extends HttpRequest implements Cloneable {

    private final Map<String, String> queryParameters = new HashMap<String, String>();
    private final Map<String, String> domainParameters = new HashMap<String, String>();
    private final Map<String, String> bodyParameters = new HashMap<String, String>();
    private UserAgentConfig userAgentConfig;
    private String lastGeneratedUserAgent;
    private String rawUserAgent;

    String rawUserAgent() {
        java.util.Iterator<Map.Entry<String, String>> headers = this.headers.entrySet().iterator();
        while (headers.hasNext()) {
            Map.Entry<String, String> header = headers.next();
            if ("User-Agent".equalsIgnoreCase(header.getKey())) {
                // Reusing the request should not wrap one SDK-generated segment inside another.
                if (header.getValue() != lastGeneratedUserAgent) {
                    rawUserAgent = header.getValue();
                }
                headers.remove();
            }
        }
        return rawUserAgent;
    }

    /** Product request classes can provide the version packaged with their generated SDK. */
    protected String sdkProductVersion() {
        return null;
    }

    void setGeneratedUserAgent(String value) {
        this.lastGeneratedUserAgent = value;
        putHeaderParameter("User-Agent", value);
    }
    protected ISignatureComposer composer = null;
    private String version = null;
    private String product;
    private String actionName = null;
    private String regionId = null;
    private String securityToken = null;
    private FormatType acceptFormat = null;
    private ProtocolType protocol = null;
    private String locationProduct;
    private String endpointType;
    private ProductDomain productDomain = null;
    protected String strToSign;
    public HashMap<String, String> productEndpointMap = null;
    public String productEndpointRegional = null;
    public String productNetwork = "public";
    public String productSuffix = "";
    private SignatureVersion signatureVersion;
    private SignatureAlgorithm signatureAlgorithm;
    private String endpointSuffix;
    private Map<String, String> v4CredentialHeaders = new HashMap<String, String>();

    public AcsRequest(String product) {
        super(null);
        this.headers.put("x-sdk-client", "Java/2.0.0");
        this.headers.put("x-sdk-invoke-type", "normal");
        this.product = product;
    }

    // Keep the original request for product-specific signRequest overrides.
    // Resolved defaults, headers and serialized content belong to a single send.
    final class SigningState {
        private final SignatureVersion version = signatureVersion;
        private final SignatureAlgorithm algorithm = signatureAlgorithm;
        private final String suffix = endpointSuffix;
        private final String region = regionId;
        private final ProtocolType originalProtocol = protocol;
        private final ISignatureComposer originalComposer = composer;
        // URLConnection moves the POST query into the form only for null content.
        private final byte[] originalContent = httpContent;
        private final FormatType originalContentType = httpContentType;
        private final String originalEncoding = encoding;
        private final Map<String, String> originalHeaders = headers;
        private final Map<String, String> credentialHeaders = v4CredentialHeaders;

        private SigningState() {
            if (headers != null) {
                headers = new LinkedHashMap<String, String>(headers);
            }
            if (v4CredentialHeaders != null) {
                v4CredentialHeaders = new HashMap<String, String>(v4CredentialHeaders);
            }
            strToSign = null;
        }

        void restore() {
            signatureVersion = version;
            signatureAlgorithm = algorithm;
            endpointSuffix = suffix;
            regionId = region;
            protocol = originalProtocol;
            composer = originalComposer;
            httpContent = originalContent;
            httpContentType = originalContentType;
            encoding = originalEncoding;
            headers = originalHeaders;
            v4CredentialHeaders = credentialHeaders;
        }
    }

    final SigningState beginSigning() {
        return new SigningState();
    }

    // Transport implementations may retain the signed request after the call.
    final HttpRequest snapshotForTransport() {
        try {
            return (HttpRequest) super.clone();
        } catch (CloneNotSupportedException impossible) {
            throw new AssertionError(impossible);
        }
    }

    public void resolveSignatureComposer() {
        if (signatureVersion == SignatureVersion.V3) {
            this.composer = V3SignatureComposer.getComposer();
        }
    }

    protected HttpRequest signRequestV4(Signer signer, AlibabaCloudCredentials credentials, FormatType format,
                                         ProductDomain domain, String path, boolean rpc)
            throws UnsupportedEncodingException, NoSuchAlgorithmException {
        if (StringUtils.isEmpty(product)) {
            throw new IllegalArgumentException("Signature V4 requires the request product code");
        }
        HmacV4Signer v4Signer;
        if (signer == null) {
            v4Signer = (HmacV4Signer) Signer.getSigner(credentials, SignatureVersion.V4, signatureAlgorithm);
        } else if (signer instanceof HmacV4Signer) {
            v4Signer = (HmacV4Signer) signer;
        } else {
            throw new IllegalArgumentException("Signature V4 requires a V4 HMAC signer");
        }

        if (!bodyParameters.isEmpty()) {
            byte[] data;
            if (FormatType.JSON == getHttpContentType()) {
                data = ParameterHelper.getJsonData(bodyParameters);
            } else if (FormatType.XML == getHttpContentType()) {
                data = ParameterHelper.getXmlData(bodyParameters);
            } else {
                data = ParameterHelper.getFormData(bodyParameters);
            }
            setHttpContent(data, "UTF-8", null);
        } else if (getSysMethod().hasContent() && getHttpContent() == null) {
            // Keep URLConnection from moving the signed query into a POST body.
            setHttpContent(new byte[0], "UTF-8", null);
        }
        byte[] payload = getSysMethod().hasContent() ? getHttpContent() : null;
        String payloadHash = AcsURLEncoder.hexEncode(v4Signer.hash(payload == null ? new byte[0] : payload));
        Map<String, String> query = new HashMap<String, String>(queryParameters);
        if (rpc && !query.containsKey("RegionId") && !bodyParameters.containsKey("RegionId")
                && !StringUtils.isEmpty(regionId)) {
            query.put("RegionId", regionId);
        }
        Map<String, String> signedHeaders = new LinkedHashMap<String, String>(headers);
        for (Map.Entry<String, String> previous : v4CredentialHeaders.entrySet()) {
            if (previous.getValue().equals(signedHeaders.get(previous.getKey()))) {
                putV4Header(signedHeaders, previous.getKey(), null);
            }
        }
        v4CredentialHeaders.clear();
        putV4Header(signedHeaders, "host", domain.getDomainName());
        putV4Header(signedHeaders, "x-acs-date", ParameterHelper.getISO8601Time(new Date()));
        putV4Header(signedHeaders, "x-acs-signature-nonce", ParameterHelper.getUniqueNonce());
        putV4Header(signedHeaders, "x-acs-version", version);
        putV4Header(signedHeaders, "x-acs-action", actionName);
        putV4Header(signedHeaders, "Authorization", null);
        putV4Header(signedHeaders, "x-acs-content-sha256", null);
        putV4Header(signedHeaders, "x-acs-content-sm3", null);
        putV4Header(signedHeaders, v4Signer.getContent(), payloadHash);
        if (format != null) {
            putV4Header(signedHeaders, "Accept", FormatType.mapFormatToAccept(format));
        }
        if (signer != null && credentials != null && !(credentials instanceof AnonymousCredentials)) {
            if (credentials instanceof BearerTokenCredentials) {
                String token = ((BearerTokenCredentials) credentials).getBearerToken();
                putV4CredentialHeader(signedHeaders, "x-acs-bearer-token", token);
                putV4CredentialHeader(signedHeaders, "x-acs-signature-type", "BEARERTOKEN");
                putV4Header(signedHeaders, "Authorization", "Bearer " + token);
            } else if (credentials instanceof IDTokenCredentials) {
                putV4CredentialHeader(signedHeaders, "x-acs-zero-trust-idtoken", ((IDTokenCredentials) credentials).getIDToken());
            } else if (credentials instanceof BasicSessionCredentials) {
                putV4CredentialHeader(signedHeaders, "x-acs-accesskey-id", credentials.getAccessKeyId());
                putV4CredentialHeader(signedHeaders, "x-acs-security-token", ((BasicSessionCredentials) credentials).getSessionToken());
            }
        }
        // Send the same comma-joined values that are canonicalized, including with URLConnection.
        Map<String, String> canonicalHeaders = V4SignatureComposer.canonicalizeHeaders(signedHeaders);
        for (String key : canonicalHeaders.keySet()) {
            putV4Header(signedHeaders, "content-type".equals(key) ? CONTENT_TYPE : key, canonicalHeaders.get(key));
        }
        if (signer != null && credentials != null && !(credentials instanceof AnonymousCredentials)
                && !(credentials instanceof BearerTokenCredentials) && !(credentials instanceof IDTokenCredentials)) {
            String canonicalRequest = V4SignatureComposer.composeStringToSign(getSysMethod(), path, query, signedHeaders, payloadHash);
            this.strToSign = canonicalRequest;
            String date = signedHeaders.get("x-acs-date").substring(0, 10).replace("-", "");
            String region = V4SignatureComposer.getRegion(domain.getDomainName(), regionId, endpointSuffix);
            signedHeaders.put("Authorization", V4SignatureComposer.getAuthorization(v4Signer, credentials, date,
                    region, product, signedHeaders, canonicalRequest));
        }
        setSysUrl(composeUrl(domain.getDomainName(), query));
        this.headers = signedHeaders;
        return this;
    }

    private void putV4CredentialHeader(Map<String, String> headers, String key, String value) {
        putV4Header(headers, key, value);
        if (value != null) {
            v4CredentialHeaders.put(key, value);
        }
    }

    private static void putV4Header(Map<String, String> headers, String key, String value) {
        Iterator<String> names = headers.keySet().iterator();
        while (names.hasNext()) {
            if (key.equalsIgnoreCase(names.next())) {
                names.remove();
            }
        }
        if (value != null) {
            headers.put(key, value);
        }
    }

    protected String getSysSignedHeaders(Map<String, String> headers) {
        String[] keys = headers.keySet().toArray(new String[headers.size()]);
        Arrays.sort(keys);
        List<String> canonicalizedKeys = new ArrayList<String>();
        for (String key : keys) {
            String lowerKey = key.toLowerCase();
            if (lowerKey.startsWith("x-acs-") || lowerKey.equals("host")
                    || lowerKey.equals("content-type")) {
                if (!canonicalizedKeys.contains(lowerKey)) {
                    canonicalizedKeys.add(lowerKey);
                }
            }
        }
        String[] canonicalizedKeysArray = canonicalizedKeys.toArray(new String[canonicalizedKeys.size()]);
        return StringUtils.join(";", Arrays.asList(canonicalizedKeysArray));
    }

    public static String concatQueryString(Map<String, String> parameters) throws UnsupportedEncodingException {
        if (null == parameters) {
            return null;
        }

        StringBuilder urlBuilder = new StringBuilder();
        for (Entry<String, String> entry : parameters.entrySet()) {
            String key = entry.getKey();
            String val = entry.getValue();
            urlBuilder.append(AcsURLEncoder.encode(key));
            if (val != null) {
                urlBuilder.append("=").append(AcsURLEncoder.encode(val));
            }
            urlBuilder.append("&");
        }

        int strIndex = urlBuilder.length();
        if (parameters.size() > 0) {
            urlBuilder.deleteCharAt(strIndex - 1);
        }

        return urlBuilder.toString();
    }

    /**
     * @deprecated : Use setSysEndpoint instead of this
     */
    @Deprecated
    public void setEndpoint(String endpoint) {
        ProductDomain productDomain = new ProductDomain(product, endpoint);
        setProductDomain(productDomain);
    }

    /**
     * @deprecated : Use getSysVersion instead of this
     */
    @Deprecated
    public String getVersion() {
        return version;
    }

    /**
     * @deprecated : Use setSysVersion instead of this
     */
    @Deprecated
    public void setVersion(String version) {
        this.version = version;
    }

    /**
     * @deprecated : Use getSysProduct instead of this
     */
    @Deprecated
    public String getProduct() {
        return product;
    }

    /**
     * @deprecated : Use getSysActionName instead of this
     */
    @Deprecated
    public String getActionName() {
        return actionName;
    }

    /**
     * @deprecated : Use setSysActionName instead of this
     */
    @Deprecated
    public void setActionName(String actionName) {
        this.actionName = actionName;
    }

    /**
     * @deprecated : Use getSysRegionId instead of this
     */
    @Deprecated
    public String getRegionId() {
        return regionId;
    }

    /**
     * @deprecated : Use setSysRegionId instead of this
     */
    @Deprecated
    public void setRegionId(String regionId) {
        ParameterHelper.validateParameter(regionId, "regionId");
        this.regionId = regionId;
    }

    /**
     * @deprecated : Use getSysSecurityToken instead of this
     */
    @Deprecated
    public String getSecurityToken() {
        return securityToken;
    }

    /**
     * @deprecated : Use setSysSecurityToken instead of this
     */
    @Deprecated
    public void setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        putQueryParameter("SecurityToken", securityToken);
    }

    /**
     * @deprecated : Use getSysAcceptFormat instead of this
     */
    @Deprecated
    public FormatType getAcceptFormat() {
        return acceptFormat;
    }

    /**
     * @deprecated : Use setSysAcceptFormat instead of this
     */
    @Deprecated
    public void setAcceptFormat(FormatType acceptFormat) {
        this.acceptFormat = acceptFormat;
        this.putHeaderParameter("Accept", FormatType.mapFormatToAccept(acceptFormat));
    }

    /**
     * @deprecated : Use getSysProtocol instead of this
     */
    @Deprecated
    public ProtocolType getProtocol() {
        return protocol;
    }

    /**
     * @deprecated : Use setSysProtocol instead of this
     */
    @Deprecated
    public void setProtocol(ProtocolType protocol) {
        this.protocol = protocol;
    }

    /**
     * @deprecated : Use getSysQueryParameters instead of this
     */
    @Deprecated
    public Map<String, String> getQueryParameters() {
        return Collections.unmodifiableMap(queryParameters);
    }

    public Map<String, String> getSysQueryParameters() {
        return Collections.unmodifiableMap(queryParameters);
    }

    public <K> void putQueryParameter(String name, K value) {
        setParameter(this.queryParameters, name, value);
    }

    protected void putQueryParameter(String name, String value) {
        setParameter(this.queryParameters, name, value);
    }

    /**
     * @deprecated : Use getSysDomainParameters instead of this
     */
    @Deprecated
    public Map<String, String> getDomainParameters() {
        return Collections.unmodifiableMap(domainParameters);
    }

    public Map<String, String> getSysDomainParameters() {
        return Collections.unmodifiableMap(domainParameters);
    }

    protected void putDomainParameter(String name, Object value) {
        setParameter(this.domainParameters, name, value);
    }

    /**
     * @deprecated : Use getSysBodyParameters instead of this
     */
    @Deprecated
    public Map<String, String> getBodyParameters() {
        return Collections.unmodifiableMap(bodyParameters);
    }

    public Map<String, String> getSysBodyParameters() {
        return Collections.unmodifiableMap(bodyParameters);
    }

    protected void putDomainParameter(String name, String value) {
        setParameter(this.domainParameters, name, value);
    }

    protected void putBodyParameter(String name, Object value) {
        setParameter(this.bodyParameters, name, value);
    }

    protected void setParameter(Map<String, String> map, String name, Object value) {
        if (null == map || name == null || value == null) {
            return;
        }
        map.put(name, String.valueOf(value));
    }

    /**
     * @deprecated : Use getSysLocationProduct instead of this
     */
    @Deprecated
    public String getLocationProduct() {
        return locationProduct;
    }

    /**
     * @deprecated : Use setSysLocationProduct instead of this
     */
    @Deprecated
    public void setLocationProduct(String locationProduct) {
        this.locationProduct = locationProduct;
        putQueryParameter("ServiceCode", locationProduct);
    }

    /**
     * @deprecated : Use getSysEndpointType instead of this
     */
    @Deprecated
    public String getEndpointType() {
        return endpointType;
    }

    /**
     * @deprecated : Use setSysEndpointType instead of this
     */
    @Deprecated
    public void setEndpointType(String endpointType) {
        this.endpointType = endpointType;
        putQueryParameter("Type", endpointType);
    }

    /**
     * @deprecated : Use getSysProductDomain instead of this
     */
    @Deprecated
    public ProductDomain getProductDomain() {
        return productDomain;
    }

    /**
     * @deprecated : Use setSysProductDomain instead of this
     */
    @Deprecated
    public void setProductDomain(ProductDomain productDomain) {
        this.productDomain = productDomain;
    }

    public abstract HttpRequest signRequest(Signer signer, AlibabaCloudCredentials credentials, FormatType format,
                                            ProductDomain domain)
            throws InvalidKeyException, IllegalStateException, UnsupportedEncodingException, NoSuchAlgorithmException;

    public abstract String composeUrl(String endpoint, Map<String, String> queries) throws UnsupportedEncodingException;

    public abstract Class<T> getResponseClass();

    public String getSysVersion() {
        return version;
    }

    public void setSysVersion(String version) {
        this.version = version;
    }

    public String getSysProduct() {
        return product;
    }

    public String getSysActionName() {
        return actionName;
    }

    public void setSysActionName(String actionName) {
        this.actionName = actionName;
    }

    public String getSysRegionId() {
        return regionId;
    }

    public void setSysRegionId(String regionId) {
        ParameterHelper.validateParameter(regionId, "regionId");
        this.regionId = regionId;
    }

    public String getSysSecurityToken() {
        return securityToken;
    }

    public void setSysSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        putQueryParameter("SecurityToken", securityToken);
    }

    public FormatType getSysAcceptFormat() {
        return acceptFormat;
    }

    public void setSysAcceptFormat(FormatType acceptFormat) {
        this.acceptFormat = acceptFormat;
        this.putHeaderParameter("Accept", FormatType.mapFormatToAccept(acceptFormat));
    }

    public ProtocolType getSysProtocol() {
        return protocol;
    }

    public void setSysProtocol(ProtocolType protocol) {
        this.protocol = protocol;
    }

    public void setSysEndpoint(String endpoint) {
        ProductDomain productDomain = new ProductDomain(product, endpoint);
        setSysProductDomain(productDomain);
    }

    public String getSysLocationProduct() {
        return locationProduct;
    }

    public void setSysLocationProduct(String locationProduct) {
        this.locationProduct = locationProduct;
    }

    public String getSysEndpointType() {
        return endpointType;
    }

    public void setSysEndpointType(String endpointType) {
        this.endpointType = endpointType;
    }

    public ProductDomain getSysProductDomain() {
        return productDomain;
    }

    public void setSysProductDomain(ProductDomain productDomain) {
        this.productDomain = productDomain;
    }

    public UserAgentConfig getSysUserAgentConfig() {
        return userAgentConfig;
    }

    public void appendUserAgent(String key, String value) {
        if (this.userAgentConfig == null) {
            this.userAgentConfig = new UserAgentConfig();
        }
        this.userAgentConfig.append(key, value);
    }

    public SignatureVersion getSysSignatureVersion() {
        return signatureVersion;
    }

    public void setSysSignatureVersion(SignatureVersion signatureVersion) {
        this.signatureVersion = signatureVersion;
    }

    public SignatureAlgorithm getSysSignatureAlgorithm() {
        return signatureAlgorithm;
    }

    public void setSysSignatureAlgorithm(SignatureAlgorithm signatureAlgorithm) {
        this.signatureAlgorithm = signatureAlgorithm;
    }

    public String getSysEndpointSuffix() {
        return endpointSuffix;
    }

    /** Domain suffix used to infer the V4 signing region when RegionId is unset. */
    public void setSysEndpointSuffix(String endpointSuffix) {
        this.endpointSuffix = endpointSuffix;
    }

    @Override
    public String getSysStrToSign() {
        return this.strToSign;
    }
}
