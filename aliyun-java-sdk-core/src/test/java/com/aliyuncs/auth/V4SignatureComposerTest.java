package com.aliyuncs.auth;

import com.aliyuncs.auth.signers.HmacV4Signer;
import com.aliyuncs.auth.signers.SignatureAlgorithm;
import com.aliyuncs.http.MethodType;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.junit.Assert;
import org.junit.Test;

import java.io.InputStreamReader;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class V4SignatureComposerTest {

    @Test
    public void independentSha256Vector() throws Exception {
        InputStreamReader reader = new InputStreamReader(getClass().getResourceAsStream("/signature-v4-vectors.json"), "UTF-8");
        try {
            JsonObject fixture = new Gson().fromJson(reader, JsonObject.class);
            for (JsonElement element : fixture.getAsJsonArray("vectors")) {
                JsonObject vector = element.getAsJsonObject();
                HmacV4Signer signer = new HmacV4Signer();
                Map<String, String> headers = stringMap(vector.getAsJsonObject("headers"));
                String payloadHash = AcsURLEncoder.hexEncode(signer.hash(fixture.get("body").getAsString().getBytes("UTF-8")));
                Assert.assertEquals(vector.get("payloadHash").getAsString(), payloadHash);
                String canonical = V4SignatureComposer.composeStringToSign(MethodType.POST, fixture.get("path").getAsString(),
                        stringMap(fixture.getAsJsonObject("query")), headers, payloadHash);
                Assert.assertEquals(vector.get("canonicalRequest").getAsString(), canonical);
                Assert.assertEquals(vector.get("signedHeaders").getAsString(), V4SignatureComposer.getSignedHeaders(headers));
                Assert.assertEquals(vector.get("signingKey").getAsString(), AcsURLEncoder.hexEncode(signer.getSigningKey(
                        "test-secret", "20240102", "cn-hangzhou", "ecs")));
                Assert.assertEquals(vector.get("authorization").getAsString(), V4SignatureComposer.getAuthorization(signer,
                        new BasicCredentials("test-key-id", "test-secret"), "20240102", "cn-hangzhou", "ecs", headers, canonical));
            }
        } finally {
            reader.close();
        }
    }

    private static Map<String, String> stringMap(JsonObject object) {
        Map<String, String> result = new LinkedHashMap<String, String>();
        for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
            result.put(entry.getKey(), entry.getValue().isJsonNull() ? null : entry.getValue().getAsString());
        }
        return result;
    }

    @Test
    public void encodedQueryKeysAreSortedAndSignatureIsPreserved() throws Exception {
        Map<String, String> query = new LinkedHashMap<String, String>();
        query.put("a-b", "1");
        query.put("a/b", "2");
        query.put("Signature", "keep");
        query.put("empty", null);
        Map<String, String> headers = new LinkedHashMap<String, String>();
        headers.put("host", "example.com");
        headers.put("x-acs-date", "2024-01-02T03:04:05Z");
        String canonical = V4SignatureComposer.composeStringToSign(MethodType.GET, null, query, headers, "payload");
        Assert.assertTrue(canonical.startsWith("GET\n/\nSignature=keep&a%2Fb=2&a-b=1&empty=\n"));
    }

    @Test
    public void mixedCaseHeadersAreJoinedSortedAndLocaleIndependent() {
        Locale previous = Locale.getDefault();
        try {
            Locale.setDefault(new Locale("tr", "TR"));
            Map<String, String> headers = new LinkedHashMap<String, String>();
            headers.put("X-ACS-ID", " first ");
            headers.put("x-acs-id", "second");
            headers.put("Host", "example.com");
            headers.put("Content-Type", "application/json");
            headers.put("x-acs-null", null);
            headers.put("User-Agent", "ignored");
            Assert.assertEquals("first,second", V4SignatureComposer.canonicalizeHeaders(headers).get("x-acs-id"));
            Assert.assertEquals("content-type;host;x-acs-id", V4SignatureComposer.getSignedHeaders(headers));
        } finally {
            Locale.setDefault(previous);
        }
    }

    @Test
    public void derivesRegionWithExplicitOverrideSuffixAndPort() {
        Assert.assertEquals("test-region-1", V4SignatureComposer.getRegion(
                "ecs-vpc.test-region-1.example.test:443", null, " EXAMPLE.TEST "));
        Assert.assertEquals("cn-shanghai", V4SignatureComposer.getRegion("ecs.cn-hangzhou.aliyuncs.com", "cn-shanghai", null));
        Assert.assertEquals("cn-hangzhou", V4SignatureComposer.getRegion("ecs.cn-hangzhou.aliyuncs.com:443", "", null));
        Assert.assertEquals("cn-beijing", V4SignatureComposer.getRegion("ecs.cn-beijing.aliyuncs.alibaba", null, null));
        Assert.assertEquals("center", V4SignatureComposer.getRegion("ecs.aliyuncs.com", null, null));
        Assert.assertEquals("center", V4SignatureComposer.getRegion("a.b.c.example", null, null));
        Assert.assertEquals("center", V4SignatureComposer.getRegion(null, null, null));
    }

    @Test(expected = IllegalArgumentException.class)
    public void requiredSignedHeadersAreChecked() throws Exception {
        V4SignatureComposer.composeStringToSign(MethodType.GET, "/", Collections.<String, String>emptyMap(),
                Collections.<String, String>emptyMap(), "payload");
    }

    @Test
    public void nullQueryAndRepeatedHostFollowCanonicalizationRules() throws Exception {
        Map<String, String> headers = new LinkedHashMap<String, String>();
        headers.put("Host", "old.example.test");
        headers.put("host", "request.example.test");
        headers.put("x-acs-date", "2024-01-02T03:04:05Z");
        String canonical = V4SignatureComposer.composeStringToSign(MethodType.GET, "/", null, headers, "payload");
        Assert.assertEquals("GET\n/\n\nhost:request.example.test\nx-acs-date:2024-01-02T03:04:05Z\n\nhost;x-acs-date\npayload", canonical);
    }

    @Test(expected = IllegalArgumentException.class)
    public void hostWithoutSigningDateIsRejected() throws Exception {
        V4SignatureComposer.composeStringToSign(MethodType.GET, "/", null,
                Collections.singletonMap("host", "request.example.test"), "payload");
    }

    @Test
    public void factoryUsesV4DefaultAndRejectsUnsupportedAlgorithms() {
        BasicCredentials credentials = new BasicCredentials("test-key-id", "test-secret");
        Assert.assertEquals("ACS4-HMAC-SHA256", Signer.getSigner(credentials, SignatureVersion.V4, null).getSignerName());
        try {
            Signer.getSigner(credentials, SignatureVersion.V4, SignatureAlgorithm.ACS3_RSA_SHA256);
            Assert.fail("V4 must not silently use an incompatible signer");
        } catch (IllegalArgumentException expected) {
            Assert.assertTrue(expected.getMessage().contains("V4"));
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void v4AlgorithmCannotSilentlyDowngradeToLegacySignature() {
        Signer.getSigner(new BasicCredentials("test-key-id", "test-secret"), SignatureVersion.V3, SignatureAlgorithm.ACS4_HMAC_SHA256);
    }

    @Test(expected = IllegalArgumentException.class)
    public void rsaKeyPairsAreNotTreatedAsAccessKeysForV4() {
        Signer.getSigner(org.mockito.Mockito.mock(KeyPairCredentials.class), SignatureVersion.V4, null);
    }
}
