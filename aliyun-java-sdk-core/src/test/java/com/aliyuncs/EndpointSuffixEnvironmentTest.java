package com.aliyuncs;

import com.aliyuncs.auth.BasicCredentials;
import com.aliyuncs.profile.DefaultProfile;
import org.junit.Assert;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;

public class EndpointSuffixEnvironmentTest {

    @Test(timeout = 30000)
    public void explicitConfigurationOverridesEnvironmentAndBlankConfigurationFallsBack() throws Exception {
        verifyInChildProcess(" ENV.EXAMPLE.TEST ", "env.example.test");
        verifyInChildProcess(null, "aliyuncs.com");
    }

    private void verifyInChildProcess(String environment, String expected) throws Exception {
        String java = new File(System.getProperty("java.home"), "bin/java").getAbsolutePath();
        String classpath = System.getProperty("surefire.test.class.path", System.getProperty("java.class.path"));
        ProcessBuilder builder = new ProcessBuilder(java, "-cp", classpath,
                "-Djacoco-agent.destfile=" + System.getProperty("jacoco-agent.destfile", "target/coverage.exec"),
                EndpointSuffixEnvironmentTest.class.getName(), expected);
        // A separate JVM exercises real environment lookup without changing this JVM or local CLI configuration.
        if (environment == null) {
            builder.environment().remove("ALIBABA_CLOUD_ENDPOINT_SUFFIX");
        } else {
            builder.environment().put("ALIBABA_CLOUD_ENDPOINT_SUFFIX", environment);
        }
        Process process = builder.redirectErrorStream(true).start();
        try {
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            InputStream stream = process.getInputStream();
            byte[] buffer = new byte[1024];
            int count;
            while ((count = stream.read(buffer)) != -1) {
                output.write(buffer, 0, count);
            }
            Assert.assertEquals(output.toString("UTF-8"), 0, process.waitFor());
        } finally {
            process.destroy();
        }
    }

    public static void main(String[] args) throws Exception {
        DefaultAcsClient client = new DefaultAcsClient(DefaultProfile.getProfile("fixture-region"),
                new BasicCredentials("fixture-key", "fixture-secret"));
        try {
            Assert.assertEquals(args[0], client.getEndpointSuffix());
            client.setEndpointSuffix(" CONFIG.EXAMPLE.TEST ");
            Assert.assertEquals("config.example.test", client.getEndpointSuffix());
            client.setEndpointSuffix("");
            Assert.assertEquals(args[0], client.getEndpointSuffix());
            client.setEndpointSuffix("   ");
            Assert.assertEquals(args[0], client.getEndpointSuffix());
        } finally {
            client.shutdown();
        }
    }
}
