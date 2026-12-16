package com.aliyuncs.reader;

import com.aliyuncs.AcsRequest;
import com.aliyuncs.AcsResponse;
import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.RpcAcsRequest;
import com.aliyuncs.auth.BasicCredentials;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.exceptions.ServerException;
import com.aliyuncs.http.FormatType;
import com.aliyuncs.http.HttpResponse;
import com.aliyuncs.profile.DefaultProfile;
import org.junit.Assert;
import org.junit.Test;

import java.nio.charset.StandardCharsets;

public class JsonReaderKmsSecretDataTest {

    @Test
    public void getSecretDataDecodesUnicodeEscapes() throws ClientException {
        String body = "{"
                + "\"RequestId\":\"kms-req\","
                + "\"SecretName\":\"db-password\","
                + "\"SecretData\":\"a\\u0026b\\u4e2d\\u6587\\uD83D\\uDE00\""
                + "}";

        GetSecretValueResponseFixture response = getAcsResponse(200, body);

        Assert.assertEquals("a&b中文\uD83D\uDE00", response.getSecretData());
        Assert.assertEquals("db-password", response.getSecretName());
        Assert.assertEquals("kms-req", response.getRequestId());
    }

    @Test
    public void getSecretDataPreservesLegacyTextForInvalidUnicodeEscape() throws ClientException {
        String body = "{\"SecretData\":\"a\\u00zz\\u0026b\",\"RequestId\":\"kms-req\"}";

        GetSecretValueResponseFixture response = getAcsResponse(200, body);

        Assert.assertEquals("au00zz&b", response.getSecretData());
        Assert.assertEquals("kms-req", response.getRequestId());
    }

    @Test
    public void errorCodeAndMessageDecodeUnicodeEscapes() {
        String body = "{\"Code\":\"\\u0046orbidden\",\"Message\":\"denied: token a\\u0026b \\u4e2d\","
                + "\"RequestId\":\"err-1\"}";

        assertErrorResponse(400, body, ClientException.class, "Forbidden", "denied: token a&b 中");
    }

    @Test
    public void clientErrorRetainsCodeWhenMessageHasInvalidUnicodeEscape() {
        String body = "{\"Code\":\"Forbidden\",\"Message\":\"denied: a\\u00zzb\",\"RequestId\":\"err-1\"}";

        assertErrorResponse(400, body, ClientException.class, "Forbidden", "denied: au00zzb");
    }

    @Test
    public void serverErrorPreservesLegacyTextForInvalidUnicodeEscapes() {
        String body = "{\"Code\":\"Service\\u12\",\"Message\":\"failed: a\\u00zzb\",\"RequestId\":\"err-1\"}";

        assertErrorResponse(500, body, ServerException.class, "Serviceu12", "failed: au00zzb");
    }

    private static void assertErrorResponse(int status, String body, Class<? extends ClientException> exceptionType,
                                            String code, String message) {
        try {
            getAcsResponse(status, body);
            Assert.fail("Expected " + exceptionType.getSimpleName());
        } catch (ClientException exception) {
            Assert.assertEquals(exceptionType, exception.getClass());
            Assert.assertEquals(code, exception.getErrCode());
            Assert.assertEquals(message, exception.getErrMsg());
            Assert.assertEquals("err-1", exception.getRequestId());
        }
    }

    private static GetSecretValueResponseFixture getAcsResponse(final int status, final String body) throws ClientException {
        DefaultAcsClient client = new DefaultAcsClient(DefaultProfile.getProfile("cn-hangzhou"),
                new BasicCredentials("example-ak", "example-sk")) {
            @Override
            public <T extends AcsResponse> HttpResponse doAction(AcsRequest<T> request) {
                HttpResponse response = new HttpResponse();
                response.setStatus(status);
                response.setHttpContent(body.getBytes(StandardCharsets.UTF_8), "UTF-8", FormatType.JSON);
                return response;
            }
        };
        try {
            return client.getAcsResponse(new RpcAcsRequest<GetSecretValueResponseFixture>(
                    "Kms", "2016-01-20", "GetSecretValue") {
                @Override
                public Class<GetSecretValueResponseFixture> getResponseClass() {
                    return GetSecretValueResponseFixture.class;
                }
            });
        } finally {
            client.shutdown();
        }
    }
}
