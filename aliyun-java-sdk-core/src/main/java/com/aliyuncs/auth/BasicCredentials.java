package com.aliyuncs.auth;

public class BasicCredentials implements AlibabaCloudCredentials {

    private final String accessKeyId;
    private final String accessKeySecret;
    final String credentialPath;

    public BasicCredentials(String accessKeyId, String accessKeySecret) {
        this(accessKeyId, accessKeySecret, "p,a");
    }

    BasicCredentials(String accessKeyId, String accessKeySecret, String credentialPath) {
        if (accessKeyId == null) {
            throw new IllegalArgumentException("Access key ID cannot be null.");
        }
        if (accessKeySecret == null) {
            throw new IllegalArgumentException("Access key secret cannot be null.");
        }

        this.accessKeyId = accessKeyId;
        this.accessKeySecret = accessKeySecret;
        this.credentialPath = credentialPath;
    }

    @Override
    public String getAccessKeyId() {
        return accessKeyId;
    }

    @Override
    public String getAccessKeySecret() {
        return accessKeySecret;
    }

}
