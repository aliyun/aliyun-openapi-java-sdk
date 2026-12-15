package com.aliyuncs.reader;

import com.aliyuncs.AcsError;
import com.aliyuncs.http.FormatType;
import com.aliyuncs.http.HttpResponse;
import com.aliyuncs.transform.UnmarshallerContext;
import org.junit.Assert;
import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * Acceptance: simulated KMS GetSecretValue and JSON error Message keep unicode-decoded values.
 */
public class JsonReaderKmsSecretDataTest {

    @Test
    public void getSecretDataPreservesUnicodeEscapedCredential() throws Exception {
        String body = "{"
                + "\"RequestId\":\"kms-req\","
                + "\"SecretName\":\"db-password\","
                + "\"SecretData\":\"a\\u0026b\\u4e2d\\u6587\\uD83D\\uDE00\""
                + "}";

        Reader reader = ReaderFactory.createInstance(FormatType.JSON);
        String endpoint = GetSecretValueResponseFixture.class.getName()
                .substring(GetSecretValueResponseFixture.class.getName().lastIndexOf('.') + 1);
        Map<String, String> map = reader.read(body, endpoint);

        UnmarshallerContext context = new UnmarshallerContext();
        context.setResponseMap(map);
        HttpResponse httpResponse = new HttpResponse();
        httpResponse.setHttpContent(body.getBytes(StandardCharsets.UTF_8), "UTF-8", FormatType.JSON);
        context.setHttpResponse(httpResponse);

        GetSecretValueResponseFixture response = new GetSecretValueResponseFixture();
        response.getInstance(context);

        Assert.assertEquals("a&b中文\uD83D\uDE00", response.getSecretData());
        Assert.assertEquals("db-password", response.getSecretName());
        Assert.assertEquals("kms-req", response.getRequestId());
    }

    @Test
    public void errorMessageFieldDecodesUnicodeEscapes() {
        String body = "{"
                + "\"RequestId\":\"err-1\","
                + "\"Code\":\"Forbidden\","
                + "\"Message\":\"denied: token a\\u0026b \\u4e2d\""
                + "}";

        Map<String, String> map = new JsonReader().read(body, "Error");
        UnmarshallerContext context = new UnmarshallerContext();
        context.setResponseMap(map);
        context.setHttpStatus(403);

        AcsError error = new AcsError();
        error.getInstance(context);

        Assert.assertEquals("denied: token a&b 中", error.getErrorMessage());
        Assert.assertEquals("Forbidden", error.getErrorCode());
        Assert.assertEquals("err-1", error.getRequestId());
    }
}
