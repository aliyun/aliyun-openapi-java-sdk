package com.aliyuncs.auth;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CredentialPathTest {
    @Test
    public void usesTheSnapshotTypeAndItsOwnAcquisitionPath() {
        assertEquals("n", CredentialPath.from(new AnonymousCredentials()));
        assertEquals("p,a", CredentialPath.from(new BasicCredentials("key", "secret")));
        assertEquals("p,a", CredentialPath.from(new BasicSessionCredentials("key", "secret", "")));
        assertEquals("p,a", CredentialPath.from(new BasicSessionCredentials("key", "secret", null)));
        assertEquals("p,t", CredentialPath.from(new BasicSessionCredentials("key", "secret", "token")));
        assertEquals("e,t", CredentialPath.from(new BasicSessionCredentials("key", "secret", "token", 0, "e,t")));
        assertEquals("p,b", CredentialPath.from(new BearerTokenCredentials("token")));
        assertEquals("p,d", CredentialPath.from(new IDTokenCredentials("token")));
        assertEquals("p,y", CredentialPath.from(new KeyPairCredentials("key", "private-key")));
        assertEquals("p,a", CredentialPath.from(new LegacyCredentials(new Credential("key", "secret"))));
    }

    @Test
    public void distinguishesMissingAndOpaqueCredentials() {
        assertEquals("u", CredentialPath.from(null));
        AlibabaCloudCredentials external = new AlibabaCloudCredentials() {
            @Override
            public String getAccessKeyId() {
                return "key";
            }

            @Override
            public String getAccessKeySecret() {
                return "secret";
            }
        };
        assertEquals("u,g,a", CredentialPath.from(external));
    }

    @Test
    public void appendsRoleExchangeWithoutInventingAnUpstreamCredential() {
        assertEquals("c,t,r,t", CredentialPath.assumeRole("c,t"));
        assertEquals("c,i,f,t,r,t,r,t", CredentialPath.assumeRole("c,i,f,t,r,t"));
        assertEquals("u,r,t", CredentialPath.assumeRole(null));
        assertEquals("u,r,t", CredentialPath.assumeRole("n"));
        assertEquals("u,r,t", CredentialPath.assumeRole("u"));
    }
}
