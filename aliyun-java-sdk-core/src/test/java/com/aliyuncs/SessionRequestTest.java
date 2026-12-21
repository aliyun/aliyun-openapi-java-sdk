package com.aliyuncs;

import com.aliyuncs.auth.BasicSessionCredentials;
import com.aliyuncs.http.FormatType;
import com.aliyuncs.http.HttpRequest;
import com.aliyuncs.http.HttpResponse;
import com.aliyuncs.http.IHttpClient;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.http.ProtocolType;
import com.aliyuncs.profile.DefaultProfile;
import org.junit.Assert;
import org.junit.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

public class SessionRequestTest {
    @Test
    public void rpcCarriesSessionTokenInQuery() throws Exception {
        HttpRequest request = send(null);
        Assert.assertTrue(request.getUrl().contains("SecurityToken=fixture-token"));
        Assert.assertTrue(request.getUrl().contains("Action=DescribeRegions"));
    }

    @Test
    public void roaCarriesSessionTokenInHeader() throws Exception {
        HttpRequest request = send("/regions");
        Assert.assertEquals("fixture-token", request.getHeaders().get("x-acs-security-token"));
        Assert.assertFalse(request.getUrl().contains("fixture-token"));
    }

    private HttpRequest send(String path) throws Exception {
        DefaultAcsClient client = new DefaultAcsClient(DefaultProfile.getProfile("cn-hangzhou"),
                new BasicSessionCredentials("fixture-id", "fixture-secret", "fixture-token"));
        IHttpClient transport = Mockito.mock(IHttpClient.class);
        HttpResponse response = new HttpResponse();
        response.setStatus(200);
        response.setHttpContent("{\"Regions\":[]}".getBytes("UTF-8"), "UTF-8", FormatType.JSON);
        Mockito.when(transport.syncInvoke(Mockito.any(HttpRequest.class))).thenReturn(response);
        client.getHttpClient().close();
        client.setHttpClient(transport);
        try {
            CommonRequest request = new CommonRequest();
            request.setSysProduct("Ecs");
            request.setSysDomain("ecs.example.invalid");
            request.setSysAction("DescribeRegions");
            request.setSysVersion("2014-05-26");
            request.setSysMethod(MethodType.GET);
            request.setSysProtocol(ProtocolType.HTTPS);
            request.setSysUriPattern(path);
            Assert.assertEquals("{\"Regions\":[]}", client.getCommonResponse(request).getData());
            ArgumentCaptor<HttpRequest> sent = ArgumentCaptor.forClass(HttpRequest.class);
            Mockito.verify(transport).syncInvoke(sent.capture());
            return sent.getValue();
        } finally {
            client.shutdown();
        }
    }
}
