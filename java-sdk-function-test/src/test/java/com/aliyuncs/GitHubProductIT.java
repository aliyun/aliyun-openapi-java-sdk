package com.aliyuncs;

import com.aliyuncs.auth.STSAssumeRoleSessionCredentialsProvider;
import com.aliyuncs.ecs.model.v20140526.DescribeRegionsRequest;
import com.aliyuncs.endpoint.LocationServiceEndpointResolver;
import com.aliyuncs.endpoint.ResolveEndpointRequest;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.http.ProtocolType;
import com.aliyuncs.profile.DefaultProfile;
import com.aliyuncs.vpc.model.v20160428.DescribeAccessPointsRequest;
import org.junit.Assert;
import org.junit.Test;

/** Read-only product calls available to the shared SDK role. */
public class GitHubProductIT extends LiveProductSupport {
    @Test
    public void ecsDescribeRegions() throws ClientException {
        DescribeRegionsRequest request = new DescribeRegionsRequest();
        request.setSysProtocol(ProtocolType.HTTPS);
        Assert.assertFalse(client.getAcsResponse(request).getRegions().isEmpty());
    }

    @Test
    public void rdsDescribeRegions() throws ClientException {
        com.aliyuncs.rds.model.v20140815.DescribeRegionsRequest request =
                new com.aliyuncs.rds.model.v20140815.DescribeRegionsRequest();
        request.setSysProtocol(ProtocolType.HTTPS);
        Assert.assertFalse(client.getAcsResponse(request).getRegions().isEmpty());
    }

    @Test
    public void vpcDescribeAccessPoints() throws ClientException {
        DescribeAccessPointsRequest request = new DescribeAccessPointsRequest();
        request.setSysProtocol(ProtocolType.HTTPS);
        Assert.assertNotNull(client.getAcsResponse(request).getTotalCount());
    }

    @Test
    public void ecsDescribeAccessPointsRpc() throws ClientException {
        CommonRequest request = new CommonRequest();
        request.setSysProtocol(ProtocolType.HTTPS);
        request.setSysDomain("ecs-cn-hangzhou.aliyuncs.com");
        request.setSysVersion("2014-05-26");
        request.setSysAction("DescribeAccessPoints");
        verifyResponse(client.getCommonResponse(request));
    }

    @Test
    public void locationDescribeEndpointsCachesApiGateway() throws ClientException {
        LocationServiceEndpointResolver resolver = new LocationServiceEndpointResolver(client);
        ResolveEndpointRequest request = new ResolveEndpointRequest(REGION, "CloudAPI", "apigateway", null);
        String endpoint = resolver.resolve(request);
        Assert.assertNotNull(endpoint);
        Assert.assertEquals(endpoint, resolver.resolve(request));
        Assert.assertEquals(1, resolver.locationServiceCallCounter);
    }

    @Test
    public void rosDescribeResourceTypesRoa() throws ClientException {
        verifyResponse(client.getCommonResponse(resourceTypes()));
    }

    @Test
    public void rosDescribeResourceTypesWithChainedSession() throws ClientException {
        STSAssumeRoleSessionCredentialsProvider chained = STSAssumeRoleSessionCredentialsProvider.builder()
                .credentialsProvider(provider)
                .roleArn(System.getenv("SDK_CI_TARGET_ROLE_ARN"))
                .roleSessionName(SESSION + "-roa")
                .durationSeconds(900).externalId("for-test").build();
        DefaultAcsClient roleClient = new DefaultAcsClient(DefaultProfile.getProfile(REGION), chained);
        try {
            CommonRequest request = resourceTypes();
            request.putQueryParameter("testParam", "O(∩_∩)O&&&&&哈&&&哈~");
            verifyResponse(roleClient.getCommonResponse(request));
        } finally {
            roleClient.shutdown();
        }
    }

    private static CommonRequest resourceTypes() {
        CommonRequest request = new CommonRequest();
        request.setSysProtocol(ProtocolType.HTTPS);
        request.setSysMethod(MethodType.GET);
        request.setSysDomain("ros.aliyuncs.com");
        request.setSysVersion("2015-09-01");
        request.setSysAction("DescribeResourceTypes");
        request.setSysUriPattern("/resource_types");
        return request;
    }

    private static void verifyResponse(CommonResponse response) {
        Assert.assertEquals(200, response.getHttpStatus());
        Assert.assertNotNull(response.getData());
    }
}
