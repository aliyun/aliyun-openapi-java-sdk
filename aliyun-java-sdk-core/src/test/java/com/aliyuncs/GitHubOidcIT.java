package com.aliyuncs;

import com.aliyuncs.auth.OIDCCredentialsProvider;
import com.aliyuncs.auth.STSAssumeRoleSessionCredentialsProvider;
import com.aliyuncs.http.FormatType;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.http.ProtocolType;
import com.aliyuncs.profile.DefaultProfile;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.Assert;
import org.junit.Test;

public class GitHubOidcIT {
    @Test
    public void verifySessionIdentity() throws Exception {
        String role = System.getenv("ALIBABA_CLOUD_ROLE_ARN");
        String session = System.getenv("ALIBABA_CLOUD_ROLE_SESSION_NAME");
        OIDCCredentialsProvider provider = new OIDCCredentialsProvider(role,
                System.getenv("ALIBABA_CLOUD_OIDC_PROVIDER_ARN"),
                System.getenv("ALIBABA_CLOUD_OIDC_TOKEN_FILE"), session, null);
        DefaultAcsClient client = new DefaultAcsClient(DefaultProfile.getProfile("cn-hangzhou"), provider);
        verifyIdentity(client, role, session);

        String target = System.getenv("SDK_CI_TARGET_ROLE_ARN");
        String chainedSession = session + "-chain";
        STSAssumeRoleSessionCredentialsProvider chained = STSAssumeRoleSessionCredentialsProvider.builder()
                .credentialsProvider(provider)
                .roleArn(target)
                .roleSessionName(chainedSession)
                .durationSeconds(900)
                .externalId("for-test")
                .build();
        verifyIdentity(new DefaultAcsClient(DefaultProfile.getProfile("cn-hangzhou"), chained),
                target, chainedSession);
    }

    @Test
    public void resolveOidcThroughDefaultChain() throws Exception {
        verifyIdentity(new DefaultAcsClient("cn-hangzhou"), System.getenv("ALIBABA_CLOUD_ROLE_ARN"),
                System.getenv("ALIBABA_CLOUD_ROLE_SESSION_NAME"));
    }

    private void verifyIdentity(DefaultAcsClient client, String role, String session) throws Exception {
        try {
            CommonRequest request = new CommonRequest();
            request.setSysProduct("Sts");
            request.setSysDomain("sts.aliyuncs.com");
            request.setSysProtocol(ProtocolType.HTTPS);
            request.setSysMethod(MethodType.POST);
            request.setSysAccept(FormatType.JSON);
            request.setSysVersion("2015-04-01");
            request.setSysAction("GetCallerIdentity");
            String data = client.getCommonResponse(request).getData();
            JsonObject identity = new JsonParser().parse(data).getAsJsonObject();
            Assert.assertEquals("AssumedRoleUser", identity.get("IdentityType").getAsString());
            String expected = role.replace(":role/", ":assumed-role/") + "/" + session;
            String actual = identity.get("Arn").getAsString().replace("acs:sts::", "acs:ram::");
            Assert.assertTrue("Unexpected role session", expected.equalsIgnoreCase(actual));
        } finally {
            client.shutdown();
        }
    }
}
