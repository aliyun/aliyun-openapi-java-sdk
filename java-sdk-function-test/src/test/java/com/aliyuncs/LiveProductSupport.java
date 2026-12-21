package com.aliyuncs;

import com.aliyuncs.auth.OIDCCredentialsProvider;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.profile.DefaultProfile;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.rules.TestRule;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/** Use the real OIDC provider and HTTPS transport, independently of BaseTest fixtures. */
public abstract class LiveProductSupport {
    protected static final String REGION = "cn-hangzhou";
    protected static final String SESSION = System.getenv("ALIBABA_CLOUD_ROLE_SESSION_NAME");
    protected static OIDCCredentialsProvider provider;
    protected static DefaultAcsClient client;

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
                        Object action = e.getAccessDeniedDetail() == null ? null
                                : e.getAccessDeniedDetail().get("AuthAction");
                        Assert.fail(description.getMethodName() + " code=" + e.getErrCode()
                                + " action=" + action + " requestId=" + e.getRequestId());
                    }
                }
            };
        }
    };
}
