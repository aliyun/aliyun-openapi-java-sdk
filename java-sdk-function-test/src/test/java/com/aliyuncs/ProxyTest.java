package com.aliyuncs;

import com.aliyuncs.ecs.model.v20140526.DescribeInstancesRequest;
import com.aliyuncs.ecs.model.v20140526.DescribeInstancesResponse;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.http.HttpClientConfig;
import com.aliyuncs.http.HttpResponse;
import com.aliyuncs.http.clients.ApacheHttpClient;
import com.aliyuncs.profile.DefaultProfile;
import com.aliyuncs.profile.IClientProfile;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

import java.io.IOException;
import java.net.InetAddress;

import com.aliyuncs.http.ProtocolType;
import okhttp3.mockwebserver.Dispatcher;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.junit.After;
import org.junit.Before;

public class ProxyTest extends BaseTest {
    private final MockWebServer server = new MockWebServer();
    private String address;

    @Before
    public void startLocalServer() throws IOException {
        server.setDispatcher(new Dispatcher() {
            public MockResponse dispatch(RecordedRequest request) {
                MockResponse response = new MockResponse().setHeader("Content-Type", "application/json")
                        .setBody("{\"TotalCount\":0}");
                // Only a request sent via the proxy uses an absolute URI.
                if (request.getRequestLine().contains(" http://ecs.example.invalid")) {
                    response.setHeader("Via", "HTTP/1.1 fixture");
                }
                return response;
            }
        });
        server.start(InetAddress.getByName("127.0.0.1"), 0);
        address = "127.0.0.1:" + server.getPort();
    }

    @After
    public void stopLocalServer() throws IOException {
        server.shutdown();
    }

    private DescribeInstancesRequest localRequest(boolean direct) {
        DescribeInstancesRequest request = new DescribeInstancesRequest();
        request.setSysProtocol(ProtocolType.HTTP);
        request.setSysEndpoint(direct ? address : "ecs.example.invalid");
        return request;
    }

    @Rule
    public ExpectedException thrown = ExpectedException.none();

    private DefaultAcsClient getRightApacheProxyClientWithRegionId(String regionId) throws ClientException, IOException {
        ApacheHttpClient.getInstance().close();
        IClientProfile profile = DefaultProfile.getProfile(regionId, accesskeyId, accesskeySecret);
        HttpClientConfig clientConfig = HttpClientConfig.getDefault();
        clientConfig.setHttpProxy("http://test:test@" + address);
        clientConfig.setHttpsProxy("http://test:test@" + address);
        profile.setHttpClientConfig(clientConfig);
        return new DefaultAcsClient(profile);
    }

    private DefaultAcsClient getWrongApacheProxyClientWithRegionId(String regionId) throws ClientException, IOException {
        ApacheHttpClient.getInstance().close();
        IClientProfile profile = DefaultProfile.getProfile(regionId, accesskeyId, accesskeySecret);
        HttpClientConfig clientConfig = HttpClientConfig.getDefault();
        clientConfig.setHttpProxy("http://localhost:9898");
        clientConfig.setHttpsProxy("http://localhost:9898");
        profile.setHttpClientConfig(clientConfig);
        return new DefaultAcsClient(profile);
    }

    private DefaultAcsClient getRightCompatibleProxyClientWithRegionId(String regionId) throws ClientException, IOException {
        IClientProfile profile = DefaultProfile.getProfile(regionId, accesskeyId, accesskeySecret);
        HttpClientConfig clientConfig = HttpClientConfig.getDefault();
        clientConfig.setCompatibleMode(true);
        clientConfig.setHttpProxy("http://" + address);
        clientConfig.setHttpsProxy("http://" + address);
        profile.setHttpClientConfig(clientConfig);
        return new DefaultAcsClient(profile);
    }

    private DefaultAcsClient getWrongCompatibleProxyClientWithRegionId(String regionId) throws ClientException, IOException {
        IClientProfile profile = DefaultProfile.getProfile(regionId, accesskeyId, accesskeySecret);
        HttpClientConfig clientConfig = HttpClientConfig.getDefault();
        clientConfig.setCompatibleMode(true);
        clientConfig.setHttpProxy("http://localhost:9898");
        clientConfig.setHttpsProxy("http://localhost:9898");
        profile.setHttpClientConfig(clientConfig);
        return new DefaultAcsClient(profile);
    }

    private DefaultAcsClient getIgnoreWrongApacheProxyClientWithRegionId(String regionId) throws ClientException, IOException {
        ApacheHttpClient.getInstance().close();
        IClientProfile profile = DefaultProfile.getProfile(regionId, accesskeyId, accesskeySecret);
        HttpClientConfig clientConfig = HttpClientConfig.getDefault();
        clientConfig.setHttpProxy("http://localhost:9898");
        clientConfig.setHttpsProxy("http://localhost:9898");
        clientConfig.setNoProxy("127.0.0.1");
        profile.setHttpClientConfig(clientConfig);
        return new DefaultAcsClient(profile);
    }

    private DefaultAcsClient getRightAuthProxyApacheClientWithRegionId(String regionId) throws ClientException, IOException {
        ApacheHttpClient.getInstance().close();
        IClientProfile profile = DefaultProfile.getProfile(regionId, accesskeyId, accesskeySecret);
        HttpClientConfig clientConfig = HttpClientConfig.getDefault();
        clientConfig.setHttpProxy("http://username:right@localhost:3000");
        clientConfig.setHttpsProxy("http://username:right@localhost:3000");
        profile.setHttpClientConfig(clientConfig);
        return new DefaultAcsClient(profile);
    }

    private DefaultAcsClient getWrongAuthProxyApacheClientWithRegionId(String regionId) throws ClientException, IOException {
        ApacheHttpClient.getInstance().close();
        IClientProfile profile = DefaultProfile.getProfile(regionId, accesskeyId, accesskeySecret);
        HttpClientConfig clientConfig = HttpClientConfig.getDefault();
        clientConfig.setHttpProxy("http://username:wrong@localhost:3000");
        clientConfig.setHttpsProxy("http://username:wrong@localhost:3000");
        profile.setHttpClientConfig(clientConfig);
        return new DefaultAcsClient(profile);
    }

    private DefaultAcsClient getRightAuthCompatibleProxyClientWithRegionId(String regionId) throws ClientException, IOException {
        IClientProfile profile = DefaultProfile.getProfile(regionId, accesskeyId, accesskeySecret);
        HttpClientConfig clientConfig = HttpClientConfig.getDefault();
        clientConfig.setCompatibleMode(true);
        clientConfig.setHttpProxy("http://username:right@localhost:3000");
        clientConfig.setHttpsProxy("http://username:right@localhost:3000");
        profile.setHttpClientConfig(clientConfig);
        return new DefaultAcsClient(profile);
    }

    private DefaultAcsClient getWrongAuthCompatibleProxyClientWithRegionId(String regionId) throws ClientException, IOException {
        IClientProfile profile = DefaultProfile.getProfile(regionId, accesskeyId, accesskeySecret);
        HttpClientConfig clientConfig = HttpClientConfig.getDefault();
        clientConfig.setCompatibleMode(true);
        clientConfig.setHttpProxy("http://username:wrong@localhost:3000");
        clientConfig.setHttpsProxy("http://username:wrong@localhost:3000");
        profile.setHttpClientConfig(clientConfig);
        return new DefaultAcsClient(profile);
    }

    @Test
    public void apacheRightProxyTest() throws ClientException, IOException {
        DescribeInstancesRequest request = localRequest(false);
        DescribeInstancesResponse response = getRightApacheProxyClientWithRegionId(regionId).getAcsResponse(request);
        Assert.assertNotNull(response);
        Assert.assertTrue(0 <= response.getTotalCount());
    }

    @Test
    public void apacheRightProxyAssertHeaderTest() throws ClientException, IOException {
        DescribeInstancesRequest request = localRequest(false);
        HttpResponse response = getRightApacheProxyClientWithRegionId(regionId).doAction(request);
        Assert.assertNotNull(response);
        Assert.assertEquals("HTTP/1.1 fixture", response.getHeaderValue("Via"));

    }

    @Test
    public void apacheWrongProxyTest() throws ClientException, IOException {
        thrown.expect(ClientException.class);
        thrown.expectMessage("SDK.ServerUnreachable");
        DescribeInstancesRequest request = new DescribeInstancesRequest();
        DescribeInstancesResponse response = getWrongApacheProxyClientWithRegionId(regionId).getAcsResponse(request);
        Assert.assertNotNull(response);
        Assert.assertTrue(0 <= response.getTotalCount());
    }

    @Test
    public void compatibleRightProxyAssertHeaderTest() throws ClientException, IOException {
        DescribeInstancesRequest request = localRequest(false);
        HttpResponse response = getRightCompatibleProxyClientWithRegionId(regionId).doAction(request);
        Assert.assertNotNull(response);
        Assert.assertEquals("HTTP/1.1 fixture", response.getHeaderValue("Via"));
    }

    @Test
    public void compatibleRightProxyTest() throws ClientException, IOException {
        DescribeInstancesRequest request = localRequest(false);
        DescribeInstancesResponse response = getRightCompatibleProxyClientWithRegionId(regionId).getAcsResponse(request);
        Assert.assertNotNull(response);
        Assert.assertTrue(0 <= response.getTotalCount());
    }

    @Test
    public void compatibleWrongProxyTest() throws ClientException, IOException {
        thrown.expect(ClientException.class);
        thrown.expectMessage("SDK.ServerUnreachable");
        DescribeInstancesRequest request = new DescribeInstancesRequest();
        DescribeInstancesResponse response = getWrongCompatibleProxyClientWithRegionId(regionId).getAcsResponse(request);
        Assert.assertNotNull(response);
        Assert.assertTrue(0 <= response.getTotalCount());
    }

    @Test
    public void ignoreWrongApacheProxyTest() throws IOException, ClientException {
        DescribeInstancesRequest request = localRequest(true);
        DescribeInstancesResponse response = getIgnoreWrongApacheProxyClientWithRegionId(regionId).getAcsResponse(request);
        Assert.assertNotNull(response);
        Assert.assertTrue(0 <= response.getTotalCount());
    }

    @Test
    public void ignoreWrongApacheProxyAssertHeaderTest() throws IOException, ClientException {
        DescribeInstancesRequest request = localRequest(true);
        HttpResponse response = getIgnoreWrongApacheProxyClientWithRegionId(regionId).doAction(request);
        Assert.assertNotNull(response);
        Assert.assertNull(response.getHeaderValue("Via"));
    }

    // only test auth proxy server in local environment
    @Ignore
    @Test
    public void apacheRightAuthLocalProxyTest() throws ClientException, IOException {
        DescribeInstancesRequest request = localRequest(false);
        HttpResponse response = getRightAuthProxyApacheClientWithRegionId(regionId).doAction(request);
        Assert.assertEquals(200, response.getStatus());

    }

    // only test auth proxy server in local environment
    @Ignore
    @Test
    public void apacheWrongAuthLocalProxyTest() throws ClientException, IOException {
        DescribeInstancesRequest request = localRequest(false);
        HttpResponse response = getWrongAuthProxyApacheClientWithRegionId(regionId).doAction(request);
        Assert.assertEquals(401, response.getStatus());

    }

    // only test auth proxy server in local environment
    @Ignore
    @Test
    public void compatibleRightAuthLocalProxyTest() throws ClientException, IOException {
        DescribeInstancesRequest request = localRequest(false);
        HttpResponse response = getRightAuthCompatibleProxyClientWithRegionId(regionId).doAction(request);
        Assert.assertEquals(200, response.getStatus());
    }

    // only test auth proxy server in local environment
    @Ignore
    @Test
    public void compatibleWrongAuthLocalProxyTest() throws ClientException, IOException {
        DescribeInstancesRequest request = localRequest(false);
        HttpResponse response = getWrongAuthCompatibleProxyClientWithRegionId(regionId).doAction(request);
        Assert.assertEquals(401, response.getStatus());
    }

}
