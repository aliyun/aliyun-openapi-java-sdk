package com.aliyuncs.auth;

import com.aliyuncs.auth.signers.HmacV4Signer;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.utils.StringUtils;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import static com.aliyuncs.auth.AcsURLEncoder.hexEncode;
import static com.aliyuncs.auth.AcsURLEncoder.percentEncode;

/** Canonicalization and credential scope shared by RPC and ROA V4 requests. */
public final class V4SignatureComposer {

    private V4SignatureComposer() {
    }

    public static boolean isSignedHeader(String name) {
        String lower = name.toLowerCase(Locale.ROOT);
        return lower.startsWith("x-acs-") || "host".equals(lower) || "content-type".equals(lower);
    }

    public static Map<String, String> canonicalizeHeaders(Map<String, String> headers) {
        Map<String, String> result = new TreeMap<String, String>();
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            String key = entry.getKey().toLowerCase(Locale.ROOT);
            String value = entry.getValue();
            if (value == null || !isSignedHeader(key)) {
                continue;
            }
            value = value.trim();
            if (!result.containsKey(key) || "host".equals(key)) {
                result.put(key, value);
            } else {
                result.put(key, result.get(key) + "," + value);
            }
        }
        return result;
    }

    public static String getSignedHeaders(Map<String, String> headers) {
        return StringUtils.join(";", canonicalizeHeaders(headers).keySet());
    }

    public static String composeStringToSign(MethodType method, String path, Map<String, String> queries,
                                             Map<String, String> headers, String payload) throws UnsupportedEncodingException {
        Map<String, String> encoded = new TreeMap<String, String>();
        if (queries != null) {
            for (Map.Entry<String, String> entry : queries.entrySet()) {
                encoded.put(percentEncode(entry.getKey()), entry.getValue() == null ? "" : percentEncode(entry.getValue()));
            }
        }
        StringBuilder query = new StringBuilder();
        for (Map.Entry<String, String> entry : encoded.entrySet()) {
            if (query.length() > 0) {
                query.append('&');
            }
            query.append(entry.getKey()).append('=').append(entry.getValue());
        }
        Map<String, String> canonicalHeaders = canonicalizeHeaders(headers);
        if (!canonicalHeaders.containsKey("host") || !canonicalHeaders.containsKey("x-acs-date")) {
            throw new IllegalArgumentException("Signature V4 requires host and x-acs-date headers");
        }
        StringBuilder result = new StringBuilder();
        result.append(method).append('\n').append(StringUtils.isEmpty(path) ? "/" : path).append('\n')
                .append(query).append('\n');
        for (Map.Entry<String, String> entry : canonicalHeaders.entrySet()) {
            result.append(entry.getKey()).append(':').append(entry.getValue()).append('\n');
        }
        return result.append('\n').append(StringUtils.join(";", canonicalHeaders.keySet()))
                .append('\n').append(payload).toString();
    }

    public static String getAuthorization(HmacV4Signer signer, AlibabaCloudCredentials credentials, String date,
                                           String region, String product, Map<String, String> headers,
                                           String canonicalRequest) throws UnsupportedEncodingException, NoSuchAlgorithmException {
        String stringToSign = signer.getSignerName() + "\n" + hexEncode(signer.hash(canonicalRequest.getBytes("UTF-8")));
        byte[] key = signer.getSigningKey(credentials.getAccessKeySecret(), date, region, product);
        String signature = signer.signString(stringToSign, key);
        return signer.getSignerName() + " Credential=" + credentials.getAccessKeyId() + "/" + date + "/"
                + region + "/" + product + "/" + HmacV4Signer.REQUEST_SCOPE
                + ",SignedHeaders=" + getSignedHeaders(headers) + ",Signature=" + signature;
    }

    public static String getRegion(String endpoint, String regionId, String endpointSuffix) {
        if (!StringUtils.isEmpty(regionId)) {
            return regionId;
        }
        if (StringUtils.isEmpty(endpoint)) {
            return "center";
        }
        String host = endpoint.split(":", 2)[0];
        String suffix = StringUtils.isEmpty(endpointSuffix) ? "aliyuncs.com" : endpointSuffix.trim().toLowerCase(Locale.ROOT);
        for (String domain : new String[]{suffix, "aliyuncs.com", "aliyuncs.alibaba"}) {
            if (host.endsWith("." + domain)) {
                host = host.substring(0, host.length() - domain.length() - 1);
                break;
            }
        }
        String[] nodes = host.split("\\.");
        return nodes.length == 2 ? nodes[1] : "center";
    }
}
