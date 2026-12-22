package com.aliyuncs.auth;

/** Internal access to provenance on the credentials that actually signed a request. */
public final class CredentialPath {
    private CredentialPath() {
    }

    public static String from(AlibabaCloudCredentials credentials) {
        if (credentials instanceof AnonymousCredentials) {
            return "n";
        }
        if (credentials instanceof BasicSessionCredentials) {
            return ((BasicSessionCredentials) credentials).credentialPath;
        }
        if (credentials instanceof BasicCredentials) {
            return ((BasicCredentials) credentials).credentialPath;
        }
        if (credentials instanceof BearerTokenCredentials) {
            return "p,b";
        }
        if (credentials instanceof IDTokenCredentials) {
            return "p,d";
        }
        if (credentials instanceof KeyPairCredentials) {
            return "p,y";
        }
        if (credentials instanceof LegacyCredentials) {
            return ((LegacyCredentials) credentials).credentialPath();
        }
        return credentials == null ? "u" : "u,g,a";
    }

    static String assumeRole(String previous) {
        return previous == null || "n".equals(previous) || "u".equals(previous)
                ? "u,r,t" : previous + ",r,t";
    }
}
