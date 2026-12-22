package com.aliyuncs.auth;

import com.aliyuncs.AcsRequest;
import com.aliyuncs.IAcsClient;
import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.http.FormatType;
import com.aliyuncs.http.HttpRequest;
import com.aliyuncs.http.HttpResponse;
import com.aliyuncs.http.IHttpClient;
import com.aliyuncs.auth.sts.AssumeRoleRequest;
import com.aliyuncs.auth.sts.AssumeRoleResponse;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.profile.DefaultProfile;
import com.aliyuncs.profile.IClientProfile;
import com.aliyuncs.utils.AuthUtils;
import org.junit.Assert;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

import java.lang.reflect.Field;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import org.mockito.ArgumentCaptor;
import static org.mockito.Mockito.when;

public class STSAssumeRoleSessionCredentialsProviderTest {
    @Rule
    public ExpectedException thrown = ExpectedException.none();

    @Test
    public void constructorNormalTest1() {
        AlibabaCloudCredentials credentials = mock(AlibabaCloudCredentials.class);
        String roleArn = "roleArn";
        IClientProfile clientProfile = mock(IClientProfile.class);
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(credentials,
                roleArn, clientProfile);
        Assert.assertNotNull(provider);
    }

    @Test
    public void policyCredentialTest() throws NoSuchFieldException, IllegalAccessException, ClientException {
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(
                "test", "test", "test", "test", "test",
                "test");
        IAcsClient client = mock(IAcsClient.class);
        AssumeRoleResponse response = mock(AssumeRoleResponse.class);
        AssumeRoleResponse.Credentials credentials = mock(AssumeRoleResponse.Credentials.class);
        when(credentials.getAccessKeyId()).thenReturn("ak");
        when(credentials.getAccessKeySecret()).thenReturn("sk");
        when(credentials.getSecurityToken()).thenReturn("token");
        when(response.getCredentials()).thenReturn(credentials);
        when(client.getAcsResponse(any(AcsRequest.class))).thenReturn(response);
        Class providerClass = provider.getClass();
        Field policy = providerClass.getDeclaredField("policy");
        Field stsClient = providerClass.getDeclaredField("stsClient");
        policy.setAccessible(true);
        stsClient.setAccessible(true);
        stsClient.set(provider, client);
        String policyResult = (String) policy.get(provider);
        Assert.assertEquals("test", policyResult);
        Assert.assertTrue(provider.getCredentials() instanceof BasicSessionCredentials);
    }

    @Test
    public void constructorNormalTest2() {
        AlibabaCloudCredentialsProvider mockProvider = mock(AlibabaCloudCredentialsProvider.class);
        String roleArn = "roleArn";
        IClientProfile clientProfile = mock(IClientProfile.class);
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(mockProvider,
                roleArn, clientProfile);
        Assert.assertNotNull(provider);
    }

    @Test
    public void constructorNormalTest3() {
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(
                "", "", "", "", "");
        Assert.assertNotNull(provider);
    }

    @Test
    public void constructorWillNullRoleArn() {
        thrown.expect(NullPointerException.class);
        AlibabaCloudCredentialsProvider mockProvider = mock(AlibabaCloudCredentialsProvider.class);
        String roleArn = null;
        IClientProfile clientProfile = mock(IClientProfile.class);
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(mockProvider,
                roleArn, clientProfile);
        Assert.assertNull(provider);
    }

    @Test
    public void getNewRoleSessionNameTest() {
        String roleSessionName = STSAssumeRoleSessionCredentialsProvider.getNewRoleSessionName();
        boolean res = roleSessionName.startsWith("aliyun-java-sdk-");
        Assert.assertTrue(res);
    }

    @Test
    public void withSTSClientTest() {
        IAcsClient acsClient = mock(IAcsClient.class);
        AlibabaCloudCredentials credentials = mock(AlibabaCloudCredentials.class);
        String roleArn = "roleArn";
        IClientProfile clientProfile = mock(IClientProfile.class);
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(credentials,
                roleArn, clientProfile);
        provider.withSTSClient(acsClient);
        Assert.assertNotNull(provider);
    }

    @Test
    public void withRoleSessionNameTest() {
        AlibabaCloudCredentials credentials = mock(AlibabaCloudCredentials.class);
        String roleArn = "roleArn";
        IClientProfile clientProfile = mock(IClientProfile.class);
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(credentials,
                roleArn, clientProfile);
        String roleSessionName = "roleSessionName";
        provider.withRoleSessionName(roleSessionName);
        Assert.assertNotNull(provider);
    }

    @Test
    public void withRoleSessionDurationSecondsSmallerThan900Seconds() {
        thrown.expect(IllegalArgumentException.class);
        long duration = 800;
        AlibabaCloudCredentials credentials = mock(AlibabaCloudCredentials.class);
        String roleArn = "roleArn";
        IClientProfile clientProfile = mock(IClientProfile.class);
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(credentials,
                roleArn, clientProfile);
        provider.withRoleSessionDurationSeconds(duration);
    }

    @Test
    public void withRoleSessionDurationSecondsLargerThan3600Seconds() {
        thrown.expect(IllegalArgumentException.class);
        long duration = 899;
        AlibabaCloudCredentials credentials = mock(AlibabaCloudCredentials.class);
        String roleArn = "roleArn";
        IClientProfile clientProfile = mock(IClientProfile.class);
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(credentials,
                roleArn, clientProfile);
        provider.withRoleSessionDurationSeconds(duration);
    }

    @Test
    public void withRoleSessionDurationSecondsNormal() {
        long duration = 1800;
        AlibabaCloudCredentials credentials = mock(AlibabaCloudCredentials.class);
        String roleArn = "roleArn";
        IClientProfile clientProfile = mock(IClientProfile.class);
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(credentials,
                roleArn, clientProfile);
        provider.withRoleSessionDurationSeconds(duration);
        Assert.assertNotNull(provider);
    }

    @Test
    public void getCredentialsWithNullCredentials() throws ClientException {
        IAcsClient acsClient = mock(IAcsClient.class);
        AssumeRoleResponse roleResponse = mock(AssumeRoleResponse.class);
        AssumeRoleResponse.Credentials credentials = mock(AssumeRoleResponse.Credentials.class);
        when(credentials.getAccessKeyId()).thenReturn("ak");
        when(credentials.getAccessKeySecret()).thenReturn("sk");
        when(credentials.getSecurityToken()).thenReturn("token");
        when(roleResponse.getCredentials()).thenReturn(credentials);
        when(acsClient.getAcsResponse(any(AssumeRoleRequest.class))).thenReturn(roleResponse);
        AlibabaCloudCredentials credentials1 = mock(AlibabaCloudCredentials.class);
        String roleArn = "roleArn";
        IClientProfile clientProfile = mock(IClientProfile.class);
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(credentials1,
                roleArn, clientProfile);
        provider.withSTSClient(acsClient);
        AlibabaCloudCredentials credentials2 = provider.getCredentials();
        Assert.assertEquals("ak", credentials2.getAccessKeyId());
    }

    @Test
    public void getCredentialsReturnPreviousCredentials() throws ClientException {
        IAcsClient acsClient = mock(IAcsClient.class);
        AssumeRoleResponse roleResponse = mock(AssumeRoleResponse.class);
        AssumeRoleResponse.Credentials credentials = mock(AssumeRoleResponse.Credentials.class);
        when(credentials.getAccessKeyId()).thenReturn("ak");
        when(credentials.getAccessKeySecret()).thenReturn("sk");
        when(credentials.getSecurityToken()).thenReturn("token");
        when(roleResponse.getCredentials()).thenReturn(credentials);
        when(acsClient.getAcsResponse(any(AssumeRoleRequest.class))).thenReturn(roleResponse);
        AlibabaCloudCredentials credentials1 = mock(AlibabaCloudCredentials.class);
        String roleArn = "roleArn";
        IClientProfile clientProfile = mock(IClientProfile.class);
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(credentials1,
                roleArn, clientProfile);
        provider.withSTSClient(acsClient);
        AlibabaCloudCredentials credentials2 = provider.getCredentials();
        Assert.assertEquals("ak", credentials2.getAccessKeyId());

        AlibabaCloudCredentials credentials3 = provider.getCredentials();
        Assert.assertEquals(credentials2, credentials3);
    }

    @Test
    public void roleExchangeAndCacheKeepTheActualSourceChain() throws Exception {
        AlibabaCloudCredentialsProvider source = mock(AlibabaCloudCredentialsProvider.class);
        when(source.getCredentials()).thenReturn(
                new BasicSessionCredentials("source-key", "source-secret", "source-token", 0, "c,t"));
        STSAssumeRoleSessionCredentialsProvider provider = STSAssumeRoleSessionCredentialsProvider.builder()
                .credentialsProvider(source).roleArn("role").build();
        DefaultAcsClient stsClient = builtInClient(provider);
        IHttpClient transport = stubStsTransport(stsClient);
        try {
            AlibabaCloudCredentials first = provider.getCredentials();
            Assert.assertEquals("c,t,r,t", CredentialPath.from(first));
            Assert.assertSame(first, provider.getCredentials());
            verify(source, times(1)).getCredentials();
            ArgumentCaptor<HttpRequest> request = ArgumentCaptor.forClass(HttpRequest.class);
            verify(transport, times(1)).syncInvoke(request.capture());
            Assert.assertTrue(request.getValue().getHeaderValue("User-Agent").contains(";cp=c,t;"));
        } finally {
            stsClient.shutdown();
        }
    }

    @Test
    public void legacyProfileMutationSignsWithTheCurrentKeyAndRetainsItsSource() throws Exception {
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(
                "initial-key", "initial-secret", "test-session", "test-role", "cn-hangzhou", "s", null);
        DefaultProfile.getProfile().getCredential().setAccessKeyId("rotated-key");
        DefaultProfile.getProfile().getCredential().setAccessSecret("rotated-secret");

        DefaultAcsClient stsClient = builtInClient(provider);
        IHttpClient transport = stubStsTransport(stsClient);
        try {
            AlibabaCloudCredentials session = provider.getCredentials();
            Assert.assertEquals("s,a,r,t", CredentialPath.from(session));
            ArgumentCaptor<HttpRequest> request = ArgumentCaptor.forClass(HttpRequest.class);
            verify(transport, times(1)).syncInvoke(request.capture());
            Assert.assertTrue(request.getValue().getSysUrl().contains("AccessKeyId=rotated-key"));
            Assert.assertTrue(request.getValue().getHeaderValue("User-Agent").contains(";cp=s,a;"));
        } finally {
            stsClient.shutdown();
        }
    }

    @Test
    public void legacyConstructorAllowsMissingKeyWithAnInjectedClient() throws Exception {
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(
                null, "unused-secret", "test-session", "test-role", "cn-hangzhou");
        DefaultAcsClient builtIn = builtInClient(provider);
        try {
            IAcsClient client = mock(IAcsClient.class);
            AssumeRoleResponse response = new AssumeRoleResponse();
            AssumeRoleResponse.Credentials session = new AssumeRoleResponse.Credentials();
            session.setAccessKeyId("role-key");
            session.setAccessKeySecret("role-secret");
            session.setSecurityToken("role-token");
            response.setCredentials(session);
            when(client.getAcsResponse(any(AssumeRoleRequest.class))).thenReturn(response);
            provider.withSTSClient(client);

            AlibabaCloudCredentials credentials = provider.getCredentials();
            Assert.assertEquals("role-key", credentials.getAccessKeyId());
            Assert.assertEquals("u,r,t", CredentialPath.from(credentials));
            verify(client, times(1)).getAcsResponse(any(AssumeRoleRequest.class));
        } finally {
            builtIn.shutdown();
        }
    }

    private static DefaultAcsClient builtInClient(STSAssumeRoleSessionCredentialsProvider provider) throws Exception {
        Field field = STSAssumeRoleSessionCredentialsProvider.class.getDeclaredField("stsClient");
        field.setAccessible(true);
        return (DefaultAcsClient) field.get(provider);
    }

    private static IHttpClient stubStsTransport(DefaultAcsClient stsClient) throws Exception {
        IHttpClient transport = mock(IHttpClient.class);
        HttpResponse response = new HttpResponse("https://sts.aliyuncs.com");
        response.setStatus(200);
        response.setHttpContent(("{\"Credentials\":{\"AccessKeyId\":\"role-key\","
                + "\"AccessKeySecret\":\"role-secret\",\"SecurityToken\":\"role-token\"}}").getBytes("UTF-8"),
                "UTF-8", FormatType.JSON);
        when(transport.syncInvoke(any(HttpRequest.class))).thenReturn(response);
        stsClient.setHttpClient(transport);
        return transport;
    }

    @Test
    public void builderTest() throws IllegalAccessException, NoSuchFieldException {
        STSAssumeRoleSessionCredentialsProvider originalProvider;
        try {
            STSAssumeRoleSessionCredentialsProvider.builder().build();
            Assert.fail();
        } catch (Exception e) {
            Assert.assertEquals("RoleArn or environment variable ALIBABA_CLOUD_ROLE_ARN cannot be empty.", e.getMessage());
        }

        try {
            STSAssumeRoleSessionCredentialsProvider.builder()
                    .durationSeconds(100)
                    .build();
            Assert.fail();
        } catch (Exception e) {
            Assert.assertEquals("Session duration should be in the range of 900s - max session duration.", e.getMessage());
        }

        originalProvider = STSAssumeRoleSessionCredentialsProvider.builder()
                .accessKeyId("test")
                .accessKeySecret("test")
                .securityToken("test")
                .roleArn("test")
                .build();
        Class<?> clazz = originalProvider.getClass();
        Field field = clazz.getDeclaredField("stsEndpoint");
        field.setAccessible(true);
        Assert.assertEquals("sts.aliyuncs.com", field.get(originalProvider));

        AuthUtils.setEnvironmentSTSRegion("cn-beijing");
        originalProvider = STSAssumeRoleSessionCredentialsProvider.builder()
                .accessKeyId("test")
                .accessKeySecret("test")
                .securityToken("test")
                .roleArn("test")
                .build();
        Assert.assertEquals("sts.cn-beijing.aliyuncs.com", field.get(originalProvider));

        originalProvider = STSAssumeRoleSessionCredentialsProvider.builder()
                .accessKeyId("test")
                .accessKeySecret("test")
                .securityToken("test")
                .stsRegionId("cn-hangzhou")
                .roleArn("test")
                .build();
        Assert.assertEquals("sts.cn-hangzhou.aliyuncs.com", field.get(originalProvider));

        AuthUtils.enableVpcEndpoint(true);
        originalProvider = STSAssumeRoleSessionCredentialsProvider.builder()
                .accessKeyId("test")
                .accessKeySecret("test")
                .securityToken("test")
                .stsRegionId("cn-hangzhou")
                .roleArn("test")
                .build();
        Assert.assertEquals("sts-vpc.cn-hangzhou.aliyuncs.com", field.get(originalProvider));

        originalProvider = STSAssumeRoleSessionCredentialsProvider.builder()
                .accessKeyId("test")
                .accessKeySecret("test")
                .securityToken("test")
                .stsRegionId("cn-hangzhou")
                .enableVpc(true)
                .roleArn("test")
                .build();
        Assert.assertEquals("sts-vpc.cn-hangzhou.aliyuncs.com", field.get(originalProvider));

        AuthUtils.setEnvironmentSTSRegion(null);
        AuthUtils.enableVpcEndpoint(false);

        originalProvider = STSAssumeRoleSessionCredentialsProvider.builder()
                .accessKeyId("test")
                .accessKeySecret("test")
                .durationSeconds(1000)
                .roleArn("test")
                .roleSessionName("test")
                .policy("test")
                .externalId("test")
                .connectionTimeout(2000)
                .readTimeout(2000)
                .build();
        Field connectTimeoutField = clazz.getDeclaredField("connectTimeout");
        connectTimeoutField.setAccessible(true);
        Field readTimeoutField = clazz.getDeclaredField("readTimeout");
        readTimeoutField.setAccessible(true);
        Field durationSecondsField = clazz.getDeclaredField("roleSessionDurationSeconds");
        durationSecondsField.setAccessible(true);
        Assert.assertEquals(2000, connectTimeoutField.get(originalProvider));
        Assert.assertEquals(2000, readTimeoutField.get(originalProvider));
        Assert.assertEquals(1000, Integer.parseInt(String.valueOf(durationSecondsField.get(originalProvider))));
        Assert.assertEquals("sts.aliyuncs.com", field.get(originalProvider));
        try {
            originalProvider.getCredentials();
            Assert.fail();
        } catch (Exception e) {
            Assert.assertTrue(e.getMessage().contains("InvalidAccessKeyId.NotFound"));
        }

        STSAssumeRoleSessionCredentialsProvider provider = STSAssumeRoleSessionCredentialsProvider.builder()
                .credentialsProvider(originalProvider)
                .durationSeconds(1000)
                .roleArn("test")
                .build();
        try {
            provider.getCredentials();
            Assert.fail();
        } catch (Exception e) {
            Assert.assertTrue(e.getMessage().contains("InvalidAccessKeyId.NotFound"));
        }
    }
}
