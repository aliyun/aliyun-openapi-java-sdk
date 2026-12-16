package com.aliyuncs.reader;

import com.aliyuncs.AcsResponse;
import com.aliyuncs.transform.UnmarshallerContext;

/**
 * Minimal GetSecretValue-shaped response for verifying JsonReader → getSecretData()
 * through the legacy UnmarshallerContext path (no KMS product SDK dependency).
 */
public class GetSecretValueResponseFixture extends AcsResponse {

    private String secretData;
    private String secretName;
    private String requestId;

    public String getSecretData() {
        return secretData;
    }

    public void setSecretData(String secretData) {
        this.secretData = secretData;
    }

    public String getSecretName() {
        return secretName;
    }

    public void setSecretName(String secretName) {
        this.secretName = secretName;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    @Override
    public GetSecretValueResponseFixture getInstance(UnmarshallerContext context) {
        setRequestId(context.stringValue("GetSecretValueResponseFixture.RequestId"));
        setSecretName(context.stringValue("GetSecretValueResponseFixture.SecretName"));
        setSecretData(context.stringValue("GetSecretValueResponseFixture.SecretData"));
        return this;
    }
}
