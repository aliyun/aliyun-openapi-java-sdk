package com.aliyuncs;

import com.aliyuncs.auth.BasicCredentials;
import com.aliyuncs.auth.STSAssumeRoleSessionCredentialsProvider;
import com.aliyuncs.http.ProtocolType;
import com.aliyuncs.sts.model.v20150401.*;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.profile.DefaultProfile;
import org.junit.Assert;
import org.junit.Test;

public class CredentialsTest extends BaseTest {

    @Test
    public void ramRoleArnProviderTest() throws ClientException {
        DefaultProfile profile = DefaultProfile.getProfile(this.regionId);
        BasicCredentials basicCredentials = new BasicCredentials(this.tokenAccesskeyId, this.tokenAccesskeySecret);
        STSAssumeRoleSessionCredentialsProvider provider = new STSAssumeRoleSessionCredentialsProvider(
            basicCredentials,
            this.roleArn,
            profile
        );
        provider.withSTSClient(this.client);
        DefaultAcsClient client = offline(new DefaultAcsClient(profile, provider));
        GetCallerIdentityRequest request = new GetCallerIdentityRequest();
        request.setSysProtocol(ProtocolType.HTTPS);
        GetCallerIdentityResponse response = client.getAcsResponse(request);
        Assert.assertNotNull(response);
        Assert.assertEquals("AssumedRoleUser", response.getIdentityType());
        Assert.assertTrue(response.getArn().contains(":assumed-role/"));
        Assert.assertNotNull(response.getRequestId());
    }

    // Live explicit and default-chain OIDC tests run in the core module (GitHubOidcIT).
}
