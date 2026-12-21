package com.aliyuncs;

import com.aliyuncs.auth.OIDCCredentialsProvider;
import com.aliyuncs.auth.STSAssumeRoleSessionCredentialsProvider;
import com.aliyuncs.cdn.model.v20180510.DescribeCdnCertificateDetailRequest;
import com.aliyuncs.cloudapi.model.v20160714.DescribeApisRequest;
import com.aliyuncs.ecs.model.v20140526.DescribeInstancesRequest;
import com.aliyuncs.ecs.model.v20140526.DescribeInstancesResponse;
import com.aliyuncs.ecs.model.v20140526.DescribeRegionsRequest;
import com.aliyuncs.endpoint.LocationServiceEndpointResolver;
import com.aliyuncs.endpoint.ResolveEndpointRequest;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.http.ProtocolType;
import com.aliyuncs.profile.DefaultProfile;
import com.aliyuncs.vpc.model.v20160428.DescribeAccessPointsRequest;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TestRule;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/** Explicitly selected by the upstream OIDC job. Never use BaseTest's fixture transport here. */
public class GitHubProductIT {
    private static final String REGION = "cn-hangzhou";
    private static final String SESSION = System.getenv("ALIBABA_CLOUD_ROLE_SESSION_NAME");
    private static OIDCCredentialsProvider provider;
    private static DefaultAcsClient client;

    @BeforeClass
    public static void connect() throws ClientException {
        Assert.assertTrue("Missing OIDC test session", SESSION != null && SESSION.matches("sdk-[0-9]+-[0-9]+"));
        provider = new OIDCCredentialsProvider(System.getenv("ALIBABA_CLOUD_ROLE_ARN"),
                System.getenv("ALIBABA_CLOUD_OIDC_PROVIDER_ARN"), System.getenv("ALIBABA_CLOUD_OIDC_TOKEN_FILE"),
                SESSION, null);
        client = new DefaultAcsClient(DefaultProfile.getProfile(REGION), provider);
    }

    @AfterClass
    public static void close() {
        if (client != null) {
            client.shutdown();
        }
    }

    // Service error messages may contain signed URLs. Only report the code, action and request ID.
    @Rule
    public final TestRule serviceErrors = new TestRule() {
        public Statement apply(final Statement test, final Description description) {
            return new Statement() {
                public void evaluate() throws Throwable {
                    try {
                        test.evaluate();
                    } catch (ClientException e) {
                        Object action = e.getAccessDeniedDetail() == null ? null : e.getAccessDeniedDetail().get("AuthAction");
                        Assert.fail(description.getMethodName() + " code=" + e.getErrCode()
                                + " action=" + action + " requestId=" + e.getRequestId());
                    }
                }
            };
        }
    };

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
    public void ecsDescribeInstances() throws ClientException {
        DescribeInstancesRequest request = new DescribeInstancesRequest();
        request.setSysProtocol(ProtocolType.HTTPS);
        request.setSysEndpoint("ecs-cn-hangzhou.aliyuncs.com");
        request.setInstanceName(SESSION);
        DescribeInstancesResponse response = client.getAcsResponse(request);
        Assert.assertTrue(response.getTotalCount() >= 0);
        Assert.assertNotNull(response.getInstances());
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
    public void apiGatewayDescribeApis() throws ClientException {
        DescribeApisRequest request = new DescribeApisRequest();
        request.setSysProtocol(ProtocolType.HTTPS);
        request.setApiName(SESSION);
        Assert.assertNotNull(client.getAcsResponse(request).getRequestId());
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
    public void cdnDescribeMissingCertificate() throws ClientException {
        DescribeCdnCertificateDetailRequest request = new DescribeCdnCertificateDetailRequest();
        request.setSysProtocol(ProtocolType.HTTPS);
        request.setCertName(SESSION);
        try {
            client.getAcsResponse(request);
            Assert.fail("Expected a missing test certificate");
        } catch (ClientException e) {
            // The service spells this code "InvaildParameter". A denial is not the expected error.
            if (!"InvaildParameter".equals(e.getErrCode())) {
                throw e;
            }
            Assert.assertTrue("Unexpected CDN message", "The parameter you provided is invalid.".equals(e.getErrMsg()));
        }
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
