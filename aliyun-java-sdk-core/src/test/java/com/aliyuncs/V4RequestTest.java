package com.aliyuncs;

import com.aliyuncs.auth.*;
import com.aliyuncs.auth.signers.SignatureAlgorithm;
import com.aliyuncs.endpoint.EndpointResolver;
import com.aliyuncs.endpoint.ResolveEndpointRequest;
import com.aliyuncs.http.*;
import com.aliyuncs.profile.DefaultProfile;
import com.aliyuncs.regions.ProductDomain;
import com.aliyuncs.utils.ParameterHelper;
import org.junit.Assert;
import org.junit.Test;
import org.mockito.ArgumentCaptor;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class V4RequestTest {

    private static final AlibabaCloudCredentials CREDENTIALS = new BasicCredentials("test-key-id", "test-secret");

    private CommonRequest request(boolean roa, MethodType method) {
        CommonRequest request = new CommonRequest();
        request.setSysProduct(roa ? "CS" : "Ecs");
        request.setSysVersion(roa ? "2015-12-15" : "2014-05-26");
        request.setSysAction(roa ? "CheckServiceRole" : "DescribeInstances");
        request.setSysDomain(roa ? "cs.aliyuncs.com" : "ecs.cn-hangzhou.aliyuncs.com");
        request.setSysProtocol(ProtocolType.HTTPS);
        request.setSysMethod(method);
        request.setSysRegionId("cn-hangzhou");
        request.setSysSignatureVersion(SignatureVersion.V4);
        if (roa) {
            request.setSysUriPattern("/ram/check-service-role");
        }
        return request;
    }

    private HttpRequest sign(AcsRequest<?> request, AlibabaCloudCredentials credentials) throws Exception {
        return request.signRequest(Signer.getSigner(credentials, SignatureVersion.V4, request.getSysSignatureAlgorithm()),
                credentials, FormatType.JSON, request.getSysProductDomain());
    }

    @Test
    public void rpcAndRoaGetAndPostHashActualPayload() throws Exception {
        for (boolean roa : new boolean[]{false, true}) {
            for (MethodType method : new MethodType[]{MethodType.GET, MethodType.POST}) {
                CommonRequest common = request(roa, method);
                common.putQueryParameter("a/b", "special + /~*");
                if (method == MethodType.POST) {
                    if (roa) {
                        common.setHttpContent("{\"roles\":[{\"name\":\"missing-role\"}]}".getBytes("UTF-8"), "UTF-8", FormatType.JSON);
                    } else {
                        common.putBodyParameter("Status", "signature-test-invalid-status");
                    }
                }
                AcsRequest<?> request = common.buildRequest();
                HttpRequest signed = sign(request, CREDENTIALS);
                byte[] payload = signed.getHttpContent() == null ? new byte[0] : signed.getHttpContent();
                Signer signer = Signer.getSigner(CREDENTIALS, SignatureVersion.V4, null);
                Assert.assertEquals(AcsURLEncoder.hexEncode(signer.hash(payload)), signed.getHeaderValue("x-acs-content-sha256"));
                Assert.assertTrue(signed.getHeaderValue("Authorization").startsWith("ACS4-HMAC-SHA256 Credential=test-key-id/"));
                Assert.assertTrue(signed.getHeaderValue("Authorization").contains("/cn-hangzhou/" + (roa ? "CS" : "Ecs") + "/aliyun_v4_request,"));
                Assert.assertTrue(signed.getSysUrl().contains("a%2Fb=special%20%2B%20%2F"));
                Assert.assertFalse(signed.getSysUrl().contains("SignatureMethod="));
                Assert.assertFalse(signed.getSysUrl().contains("SignatureNonce="));
                if (method == MethodType.POST) {
                    Assert.assertTrue(payload.length > 0);
                    Assert.assertEquals(ParameterHelper.md5Sum(payload), signed.getHeaderValue("Content-MD5"));
                }
                if (!roa) {
                    Assert.assertTrue(signed.getSysUrl().contains("RegionId=cn-hangzhou"));
                }
            }
        }
    }

    @Test
    public void allPostBodyFormatsAndRawBytesAreHashedAfterSerialization() throws Exception {
        for (FormatType format : new FormatType[]{FormatType.FORM, FormatType.JSON, FormatType.XML}) {
            CommonRequest common = request(true, MethodType.POST);
            common.setHttpContentType(format);
            common.putBodyParameter("Name", "test + / 中文");
            HttpRequest signed = sign(common.buildRequest(), CREDENTIALS);
            Signer signer = Signer.getSigner(CREDENTIALS, SignatureVersion.V4, null);
            Assert.assertEquals(AcsURLEncoder.hexEncode(signer.hash(signed.getHttpContent())), signed.getHeaderValue(signer.getContent()));
            Assert.assertEquals(ParameterHelper.md5Sum(signed.getHttpContent()), signed.getHeaderValue("Content-MD5"));
        }
        CommonRequest raw = request(true, MethodType.POST);
        byte[] bytes = new byte[]{0, 1, -1, 42, 0, 10};
        raw.setHttpContent(bytes, "UTF-8", FormatType.RAW);
        HttpRequest signed = sign(raw.buildRequest(), CREDENTIALS);
        Assert.assertArrayEquals(bytes, signed.getHttpContent());
        Assert.assertEquals(AcsURLEncoder.hexEncode(Signer.getSigner(CREDENTIALS, SignatureVersion.V4, null).hash(bytes)),
                signed.getHeaderValue("x-acs-content-sha256"));
    }

    @Test
    public void emptyPostBodyPreventsTransportMovingQueryParameters() throws Exception {
        CommonRequest common = request(false, MethodType.POST);
        common.putQueryParameter("Status", "signature-test-invalid-status");
        HttpRequest signed = sign(common.buildRequest(), CREDENTIALS);
        Assert.assertNotNull(signed.getHttpContent());
        Assert.assertEquals(0, signed.getHttpContent().length);
        Assert.assertTrue(signed.getSysUrl().contains("Status=signature-test-invalid-status"));
    }

    @Test
    public void invalidProductOrSignerIsRejectedBeforeSigning() throws Exception {
        CommonRequest missingProduct = request(false, MethodType.GET);
        missingProduct.setSysProduct(null);
        try {
            sign(missingProduct.buildRequest(), CREDENTIALS);
            Assert.fail("V4 requires a product code");
        } catch (IllegalArgumentException expected) {
            Assert.assertTrue(expected.getMessage().contains("requires the request product code"));
        }
        AcsRequest<?> request = request(false, MethodType.GET).buildRequest();
        try {
            request.signRequest(Signer.getSigner(CREDENTIALS, SignatureVersion.V3, SignatureAlgorithm.ACS3_HMAC_SHA256),
                    CREDENTIALS, FormatType.JSON, request.getSysProductDomain());
            Assert.fail("V3 signer must not be accepted for V4");
        } catch (IllegalArgumentException expected) {
            Assert.assertTrue(expected.getMessage().contains("requires a V4 HMAC signer"));
        }
    }

    @Test
    public void absentSignerOrCredentialsDoesNotEmitAuthorization() throws Exception {
        for (boolean noSigner : new boolean[]{false, true}) {
            AcsRequest<?> request = request(false, MethodType.GET).buildRequest();
            HttpRequest signed = request.signRequest(noSigner ? null : Signer.getSigner(CREDENTIALS, SignatureVersion.V4, null),
                    noSigner ? CREDENTIALS : null, null, request.getSysProductDomain());
            Assert.assertNull(signed.getHeaderValue("Authorization"));
            Assert.assertNull(signed.getSysStrToSign());
            Assert.assertEquals("e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855",
                    signed.getHeaderValue("x-acs-content-sha256"));
        }
    }

    @Test
    public void businessRegionParametersKeepTheirLocationAndSigningRegionIsIndependent() throws Exception {
        CommonRequest queryRegion = request(false, MethodType.GET);
        queryRegion.setSysRegionId("signing-region");
        queryRegion.putQueryParameter("RegionId", "business-region");
        HttpRequest querySigned = sign(queryRegion.buildRequest(), CREDENTIALS);
        Assert.assertTrue(querySigned.getSysUrl().contains("RegionId=business-region"));
        Assert.assertTrue(querySigned.getHeaderValue("Authorization").contains("/signing-region/Ecs/"));

        CommonRequest bodyRegion = request(false, MethodType.POST);
        bodyRegion.setSysRegionId("signing-region");
        bodyRegion.putBodyParameter("RegionId", "business-region");
        HttpRequest bodySigned = sign(bodyRegion.buildRequest(), CREDENTIALS);
        Assert.assertFalse(bodySigned.getSysUrl().contains("RegionId="));
        Assert.assertEquals("RegionId=business-region", bodySigned.getHttpContentString());
        Assert.assertTrue(bodySigned.getHeaderValue("Authorization").contains("/signing-region/Ecs/"));
    }

    @Test
    public void callerHeaderOverridesSurviveCredentialRotationAndNullTokenIsOmitted() throws Exception {
        AcsRequest<?> request = request(false, MethodType.GET).buildRequest();
        sign(request, new BasicSessionCredentials("session-key", "session-secret", "old-token"));
        request.putHeaderParameter("x-acs-security-token", "caller-token");
        HttpRequest basic = sign(request, CREDENTIALS);
        Assert.assertEquals("caller-token", basic.getHeaderValue("x-acs-security-token"));
        Assert.assertNull(basic.getHeaderValue("x-acs-accesskey-id"));
        HttpRequest noToken = sign(request, new BasicSessionCredentials("new-session-key", "session-secret", null));
        Assert.assertNull(noToken.getHeaderValue("x-acs-security-token"));
        Assert.assertEquals("new-session-key", noToken.getHeaderValue("x-acs-accesskey-id"));
    }

    @Test
    public void sessionTokenRotationUsesCurrentCredentialAndPayload() throws Exception {
        CommonRequest common = request(false, MethodType.POST);
        common.setSysSignatureAlgorithm(SignatureAlgorithm.ACS4_HMAC_SHA256);
        common.putBodyParameter("Status", "invalid");
        AcsRequest<?> request = common.buildRequest();
        HttpRequest first = sign(request, new BasicSessionCredentials("first-key", "first-secret", "first-token"));
        String firstNonce = first.getHeaderValue("x-acs-signature-nonce");
        Assert.assertEquals("first-token", first.getHeaderValue("x-acs-security-token"));
        HttpRequest second = sign(request, new BasicSessionCredentials("second-key", "second-secret", "second-token"));
        Assert.assertEquals("second-token", second.getHeaderValue("x-acs-security-token"));
        Assert.assertEquals("second-key", second.getHeaderValue("x-acs-accesskey-id"));
        Assert.assertNotEquals(firstNonce, second.getHeaderValue("x-acs-signature-nonce"));
        Assert.assertTrue(second.getHeaderValue("Authorization").startsWith("ACS4-HMAC-SHA256 Credential=second-key/"));
        Assert.assertNotNull(second.getHeaderValue("x-acs-content-sha256"));
        Assert.assertNull(second.getHeaderValue("x-acs-content-sm3"));
        HttpRequest basic = sign(request, CREDENTIALS);
        Assert.assertNull(basic.getHeaderValue("x-acs-security-token"));
        Assert.assertNull(basic.getHeaderValue("x-acs-accesskey-id"));
    }

    @Test
    public void bearerIdTokenAndAnonymousKeepTheirAuthenticationMode() throws Exception {
        HttpRequest bearer = sign(request(true, MethodType.POST).buildRequest(), new BearerTokenCredentials("test-bearer"));
        Assert.assertEquals("Bearer test-bearer", bearer.getHeaderValue("Authorization"));
        Assert.assertEquals("test-bearer", bearer.getHeaderValue("x-acs-bearer-token"));
        HttpRequest idToken = sign(request(false, MethodType.GET).buildRequest(), new IDTokenCredentials("test-id-token"));
        Assert.assertEquals("test-id-token", idToken.getHeaderValue("x-acs-zero-trust-idtoken"));
        Assert.assertNull(idToken.getHeaderValue("Authorization"));
        HttpRequest anonymous = sign(request(false, MethodType.GET).buildRequest(), new AnonymousCredentials());
        Assert.assertNull(anonymous.getHeaderValue("Authorization"));
        AcsRequest<?> reused = request(false, MethodType.GET).buildRequest();
        sign(reused, new BearerTokenCredentials("old-bearer"));
        HttpRequest basic = sign(reused, CREDENTIALS);
        Assert.assertNull(basic.getHeaderValue("x-acs-bearer-token"));
        Assert.assertNull(basic.getHeaderValue("x-acs-signature-type"));
    }

    @Test
    public void commonAndGeneratedRequestsHonorCustomSuffixRegionAndPath() throws Exception {
        CommonRequest common = request(false, MethodType.GET);
        common.setSysRegionId(null);
        common.setSysEndpointSuffix("example.test");
        Assert.assertEquals("example.test", common.getSysEndpointSuffix());
        common.setSysDomain("ecs-vpc.test-region-1.example.test:443");
        Assert.assertEquals("example.test", common.buildRequest().getSysEndpointSuffix());
        HttpRequest signed = sign(common.buildRequest(), CREDENTIALS);
        Assert.assertTrue(signed.getHeaderValue("Authorization").contains("/test-region-1/Ecs/aliyun_v4_request,"));

        CommonRoaRequest generated = new CommonRoaRequest("CS", "2015-12-15", "DescribeClustersV1");
        generated.setSysSignatureVersion(SignatureVersion.V4);
        generated.setSysProtocol(ProtocolType.HTTPS);
        generated.setSysMethod(MethodType.GET);
        generated.setSysUriPattern("/clusters/[ClusterId]");
        generated.putPathParameter("ClusterId", "test%2Fmissing");
        generated.setSysEndpoint("cs.aliyuncs.com");
        HttpRequest roa = sign(generated, CREDENTIALS);
        Assert.assertEquals("/clusters/test%2Fmissing", new URL(roa.getSysUrl()).getPath());
        Assert.assertTrue(generated.getSysStrToSign().startsWith("GET\n/clusters/test%2Fmissing\n"));
        Assert.assertTrue(roa.getHeaderValue("Authorization").contains("/center/CS/aliyun_v4_request,"));
    }

    @Test
    public void reusedRequestInheritsEachClientsProtocolUnlessExplicit() throws Exception {
        DefaultProfile first = DefaultProfile.getProfile("first-region", "test-key", "test-secret");
        DefaultProfile second = DefaultProfile.getProfile("second-region", "test-key", "test-secret");
        first.getHttpClientConfig().setProtocolType(ProtocolType.HTTP);
        second.getHttpClientConfig().setProtocolType(ProtocolType.HTTPS);
        DefaultAcsClient http = new DefaultAcsClient(first);
        DefaultAcsClient https = new DefaultAcsClient(second);
        try {
            IHttpClient transport = mock(IHttpClient.class);
            HttpResponse ok = new HttpResponse("https://ecs.example.test");
            ok.setStatus(200);
            when(transport.syncInvoke(any(HttpRequest.class))).thenReturn(ok);
            http.setHttpClient(transport);
            https.setHttpClient(transport);
            CommonRpcRequest request = new CommonRpcRequest("Ecs", "2014-05-26", "DescribeInstances");
            request.setSysEndpoint("ecs.example.test");
            http.doAction(request);
            https.doAction(request);
            http.setSignatureVersion(SignatureVersion.V4);
            http.doAction(request);
            https.doAction(request);
            Assert.assertNull(request.getSysProtocol());
            request.setSysProtocol(ProtocolType.HTTPS);
            http.doAction(request);
            Assert.assertEquals(ProtocolType.HTTPS, request.getSysProtocol());

            ArgumentCaptor<HttpRequest> capture = ArgumentCaptor.forClass(HttpRequest.class);
            verify(transport, times(5)).syncInvoke(capture.capture());
            String[] protocols = {"http", "https", "http", "https", "https"};
            for (int i = 0; i < protocols.length; i++) {
                HttpRequest sent = capture.getAllValues().get(i);
                URL url = new URL(sent.getSysUrl());
                Assert.assertEquals(protocols[i], url.getProtocol());
                if (i == 2 || i == 4) {
                    Assert.assertTrue(sent.getHeaderValue("Authorization").startsWith("ACS4-HMAC-SHA256 "));
                } else {
                    Assert.assertTrue(url.getQuery().contains("SignatureMethod=HMAC-SHA1"));
                    Assert.assertNull(sent.getHeaderValue("Authorization"));
                }
            }
        } finally {
            http.shutdown();
            https.shutdown();
        }
    }

    @Test
    public void getAcsResponseRegionAppliesOnlyToTheCurrentCall() throws Exception {
        DefaultAcsClient client = new DefaultAcsClient(DefaultProfile.getProfile("profile-region", "test-key", "test-secret"));
        client.setEndpointResolver(new EndpointResolver() {
            @Override
            public String resolve(ResolveEndpointRequest request) {
                return "ecs." + request.regionId + ".example.test";
            }
        });
        IHttpClient transport = mock(IHttpClient.class);
        HttpResponse ok = new HttpResponse("https://ecs.example.test");
        ok.setStatus(200);
        ok.setHttpContent("{}".getBytes("UTF-8"), "UTF-8", FormatType.JSON);
        when(transport.syncInvoke(any(HttpRequest.class))).thenReturn(ok);
        client.setHttpClient(transport);
        CommonRpcRequest request = new CommonRpcRequest("Ecs", "2014-05-26", "DescribeInstances");
        try {
            client.getAcsResponse(request, "first-region");
            client.getAcsResponse(request, "second-region");
            client.getAcsResponse(request);
            Assert.assertNull(request.getSysRegionId());
            request.setSysRegionId("explicit-region");
            client.getAcsResponse(request, "ignored-region");
            Assert.assertEquals("explicit-region", request.getSysRegionId());

            ArgumentCaptor<HttpRequest> capture = ArgumentCaptor.forClass(HttpRequest.class);
            verify(transport, times(4)).syncInvoke(capture.capture());
            String[] expected = {"first-region", "second-region", "profile-region", "explicit-region"};
            for (int i = 0; i < expected.length; i++) {
                URL url = new URL(capture.getAllValues().get(i).getSysUrl());
                Assert.assertEquals("ecs." + expected[i] + ".example.test", url.getHost());
                Assert.assertTrue(url.getQuery().contains("RegionId=" + expected[i]));
                Assert.assertTrue(url.getQuery().contains("SignatureMethod=HMAC-SHA1"));
            }

            request.setSysRegionId(null);
            ok.setStatus(400);
            try {
                client.getAcsResponse(request, "failed-region");
                Assert.fail("Expected a failed response");
            } catch (com.aliyuncs.exceptions.ClientException expectedError) {
                Assert.assertNull(request.getSysRegionId());
                Assert.assertNull(request.getSysProtocol());
            }
        } finally {
            client.shutdown();
        }
    }

    @Test
    public void legacyRegionOverloadsKeepTheirEndpointPrecedence() throws Exception {
        DefaultAcsClient client = new DefaultAcsClient(DefaultProfile.getProfile("profile-region", "test-key", "test-secret"));
        client.setEndpointResolver(new EndpointResolver() {
            @Override
            public String resolve(ResolveEndpointRequest request) {
                return "ecs." + request.regionId + ".example.test";
            }
        });
        IHttpClient transport = mock(IHttpClient.class);
        HttpResponse ok = new HttpResponse("https://ecs.example.test");
        ok.setStatus(200);
        when(transport.syncInvoke(any(HttpRequest.class))).thenReturn(ok);
        client.setHttpClient(transport);
        CommonRpcRequest request = new CommonRpcRequest("Ecs", "2014-05-26", "DescribeInstances");
        request.setSysProtocol(ProtocolType.HTTPS);
        request.setSysRegionId("request-region");
        try {
            client.doAction(request, "argument-region", new Credential("test-key", "test-secret"));
            client.doAction(request);
            request.setSysRegionId(null);
            client.doAction(request);
            ArgumentCaptor<HttpRequest> capture = ArgumentCaptor.forClass(HttpRequest.class);
            verify(transport, times(3)).syncInvoke(capture.capture());
            String[] routes = {"argument-region", "request-region", "profile-region"};
            String[] regions = {"request-region", "request-region", "profile-region"};
            for (int i = 0; i < routes.length; i++) {
                HttpRequest sent = capture.getAllValues().get(i);
                URL url = new URL(sent.getSysUrl());
                Assert.assertEquals("ecs." + routes[i] + ".example.test", url.getHost());
                Assert.assertTrue(url.getQuery().contains("RegionId=" + regions[i]));
                Assert.assertTrue(url.getQuery().contains("Signature="));
                Assert.assertNull(sent.getHeaderValue("Authorization"));
            }
            Assert.assertNull(request.getSysRegionId());
        } finally {
            client.shutdown();
        }
    }

    @Test
    public void typedRequestResolvesDefaultsOnEverySend() throws Exception {
        DefaultAcsClient client = new DefaultAcsClient(DefaultProfile.getProfile("test-region", "test-key", "test-secret"));
        IHttpClient transport = mock(IHttpClient.class);
        HttpResponse ok = new HttpResponse("https://ecs.example.test");
        ok.setStatus(200);
        when(transport.syncInvoke(any(HttpRequest.class))).thenReturn(ok);
        client.setHttpClient(transport);
        RpcAcsRequest<AcsResponse> request = new RpcAcsRequest<AcsResponse>("Ecs", "2014-05-26", "DescribeInstances") {
            @Override
            public Class<AcsResponse> getResponseClass() {
                return AcsResponse.class;
            }
        };
        request.setSysEndpoint("ecs.example.test");
        request.setSysMethod(MethodType.GET);
        request.setSysProtocol(ProtocolType.HTTPS);
        try {
            client.doAction(request);
            client.setSignatureVersion(SignatureVersion.V4);
            client.setEndpointSuffix("one.test");
            client.doAction(request);
            client.setEndpointSuffix("two.test");
            client.doAction(request, "other-region", new Credential("other-key", "test-secret"));
            client.setSignatureVersion(SignatureVersion.V3);
            client.doAction(request);
            client.setSignatureVersion(SignatureVersion.V1);
            client.doAction(request);

            ArgumentCaptor<HttpRequest> capture = ArgumentCaptor.forClass(HttpRequest.class);
            verify(transport, times(5)).syncInvoke(capture.capture());
            List<HttpRequest> sends = capture.getAllValues();
            Assert.assertTrue(sends.get(0).getSysUrl().contains("Signature="));
            Assert.assertTrue(sends.get(1).getHeaderValue("Authorization").startsWith("ACS4-HMAC-SHA256 "));
            Assert.assertEquals("one.test", ((AcsRequest<?>) sends.get(1)).getSysEndpointSuffix());
            Assert.assertEquals("two.test", ((AcsRequest<?>) sends.get(2)).getSysEndpointSuffix());
            Assert.assertTrue(sends.get(2).getHeaderValue("Authorization").contains("/other-region/Ecs/"));
            Assert.assertTrue(sends.get(3).getHeaderValue("Authorization").startsWith("ACS3-HMAC-SHA256 "));
            Assert.assertTrue(sends.get(4).getSysUrl().contains("Signature="));
            Assert.assertNull(sends.get(4).getHeaderValue("Authorization"));
            Assert.assertNull(sends.get(4).getHeaderValue("x-acs-content-sha256"));
            Assert.assertEquals(sends.get(4).getSysUrl(), request.getSysUrl());
            Assert.assertEquals(((AcsRequest<?>) sends.get(4)).getSysStrToSign(), request.getSysStrToSign());
            Assert.assertNull(request.getSysSignatureVersion());
            Assert.assertNull(request.getSysSignatureAlgorithm());
            Assert.assertNull(request.getSysEndpointSuffix());
            Assert.assertNull(request.getSysRegionId());

            request.setSysSignatureVersion(SignatureVersion.V4);
            request.setSysEndpointSuffix("override.test");
            client.setSignatureAlgorithm(SignatureAlgorithm.ACS3_HMAC_SHA256);
            try {
                client.doAction(request);
                Assert.fail("incompatible algorithm should fail before sending");
            } catch (IllegalArgumentException expected) {
                Assert.assertTrue(expected.getMessage().contains("Unsupported signature V4 algorithm"));
            }
            Assert.assertNull(request.getSysSignatureAlgorithm());
            Assert.assertEquals(SignatureVersion.V4, request.getSysSignatureVersion());
            Assert.assertEquals("override.test", request.getSysEndpointSuffix());
            request.setSysSignatureAlgorithm(SignatureAlgorithm.ACS4_HMAC_SHA256);
            client.doAction(request);
            Assert.assertTrue(request.getSysStrToSign().startsWith("GET\n/\n"));
            Assert.assertEquals(SignatureAlgorithm.ACS4_HMAC_SHA256, request.getSysSignatureAlgorithm());
        } finally {
            client.shutdown();
        }
    }

    @Test
    public void clientDefaultsAndRequestOverridesRemainIndependent() throws Exception {
        DefaultAcsClient client = new DefaultAcsClient(DefaultProfile.getProfile("cn-hangzhou", "test-key-id", "test-secret"));
        IHttpClient transport = mock(IHttpClient.class);
        HttpResponse response = new HttpResponse("https://example.com");
        response.setStatus(200);
        response.setHttpContent("{}".getBytes("UTF-8"), "UTF-8", FormatType.JSON);
        when(transport.syncInvoke(any(HttpRequest.class))).thenReturn(response);
        client.setHttpClient(transport);
        try {
            Assert.assertEquals(SignatureVersion.V1, client.getSignatureVersion());
            Assert.assertEquals(SignatureAlgorithm.ACS3_HMAC_SHA256, client.getSignatureAlgorithm());
            client.setSignatureVersion(SignatureVersion.V4);
            Assert.assertEquals(SignatureAlgorithm.ACS4_HMAC_SHA256, client.getSignatureAlgorithm());
            client.setEndpointSuffix(" EXAMPLE.TEST ");
            CommonRequest common = request(false, MethodType.GET);
            common.setSysSignatureVersion(null);
            client.getCommonResponse(common);
            ArgumentCaptor<HttpRequest> captor = ArgumentCaptor.forClass(HttpRequest.class);
            verify(transport).syncInvoke(captor.capture());
            AcsRequest<?> sent = (AcsRequest<?>) captor.getValue();
            Assert.assertEquals(SignatureVersion.V4, sent.getSysSignatureVersion());
            Assert.assertEquals(SignatureAlgorithm.ACS4_HMAC_SHA256, sent.getSysSignatureAlgorithm());
            Assert.assertEquals("example.test", sent.getSysEndpointSuffix());
            Assert.assertTrue(sent.getHeaderValue("Authorization").startsWith("ACS4-HMAC-SHA256 "));

            reset(transport);
            when(transport.syncInvoke(any(HttpRequest.class))).thenReturn(response);
            common = request(false, MethodType.GET);
            common.setSysSignatureVersion(SignatureVersion.V3);
            client.getCommonResponse(common);
            verify(transport).syncInvoke(captor.capture());
            Assert.assertTrue(captor.getValue().getHeaderValue("Authorization").startsWith("ACS3-HMAC-SHA256 "));

            reset(transport);
            when(transport.syncInvoke(any(HttpRequest.class))).thenReturn(response);
            client.setSignatureVersion(SignatureVersion.V1);
            common = request(false, MethodType.GET);
            common.setSysSignatureAlgorithm(SignatureAlgorithm.ACS4_HMAC_SHA256);
            client.getCommonResponse(common);
            verify(transport).syncInvoke(captor.capture());
            Assert.assertTrue(captor.getValue().getHeaderValue("Authorization").startsWith("ACS4-HMAC-SHA256 "));

            reset(transport);
            when(transport.syncInvoke(any(HttpRequest.class))).thenReturn(response);
            client.setSignatureVersion(SignatureVersion.V4);
            client.setSignatureAlgorithm(SignatureAlgorithm.ACS4_HMAC_SHA256);
            Assert.assertEquals(SignatureAlgorithm.ACS4_HMAC_SHA256, client.getSignatureAlgorithm());
            common = request(false, MethodType.GET);
            common.setSysEndpointSuffix("request.example.test");
            client.getCommonResponse(common);
            verify(transport).syncInvoke(captor.capture());
            Assert.assertEquals("request.example.test", ((AcsRequest<?>) captor.getValue()).getSysEndpointSuffix());
            Assert.assertTrue(captor.getValue().getHeaderValue("Authorization").startsWith("ACS4-HMAC-SHA256 "));
        } finally {
            client.shutdown();
        }
    }

    @Test
    public void sameSignerDoesNotCacheSigningRegionAcrossConcurrentRequests() throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(4);
        try {
            List<Future<String>> futures = new ArrayList<Future<String>>();
            for (int i = 0; i < 24; i++) {
                final String region = i % 2 == 0 ? "cn-hangzhou" : "test-region-1";
                futures.add(pool.submit(new Callable<String>() {
                    @Override
                    public String call() throws Exception {
                        CommonRequest common = request(false, MethodType.GET);
                        common.setSysRegionId(region);
                        String authorization = sign(common.buildRequest(), CREDENTIALS).getHeaderValue("Authorization");
                        Assert.assertTrue(authorization.contains("/" + region + "/Ecs/aliyun_v4_request,"));
                        return region;
                    }
                }));
            }
            for (Future<String> future : futures) {
                Assert.assertNotNull(future.get());
            }
        } finally {
            pool.shutdownNow();
        }
    }
}
