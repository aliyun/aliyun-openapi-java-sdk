package com.aliyuncs.auth;

public class BasicSessionCredentials implements AlibabaCloudCredentials {

    protected final long roleSessionDurationSeconds;
    private final String accessKeyId;
    private final String accessKeySecret;
    private final String sessionToken;
    final String credentialPath;
    private long sessionStartedTimeInMilliSeconds;

    public BasicSessionCredentials(String accessKeyId, String accessKeySecret, String sessionToken) {
        this(accessKeyId, accessKeySecret, sessionToken, 0);
    }

    public BasicSessionCredentials(String accessKeyId, String accessKeySecret, String sessionToken,
            long roleSessionDurationSeconds) {
        this(accessKeyId, accessKeySecret, sessionToken, roleSessionDurationSeconds, null);
    }

    BasicSessionCredentials(String accessKeyId, String accessKeySecret, String sessionToken,
                            long roleSessionDurationSeconds, String credentialPath) {
        if (accessKeyId == null) {
            throw new IllegalArgumentException("Access key ID cannot be null.");
        }
        if (accessKeySecret == null) {
            throw new IllegalArgumentException("Access key secret cannot be null.");
        }

        this.accessKeyId = accessKeyId;
        this.accessKeySecret = accessKeySecret;
        this.sessionToken = sessionToken;
        this.credentialPath = credentialPath != null ? credentialPath
                : sessionToken == null || sessionToken.isEmpty() ? "p,a" : "p,t";
        this.roleSessionDurationSeconds = roleSessionDurationSeconds;
        this.sessionStartedTimeInMilliSeconds = System.currentTimeMillis();
    }

    @Override
    public String getAccessKeyId() {
        return accessKeyId;
    }

    @Override
    public String getAccessKeySecret() {
        return accessKeySecret;
    }

    public String getSessionToken() {
        return sessionToken;
    }

    public boolean willSoonExpire() {
        if (roleSessionDurationSeconds == 0) {
            return false;
        }
        long now = System.currentTimeMillis();
        double expireFact = 0.95;
        return roleSessionDurationSeconds * expireFact < (now - sessionStartedTimeInMilliSeconds) / 1000.0;
    }
}
