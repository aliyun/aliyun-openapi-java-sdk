package com.aliyuncs.auth;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import com.aliyuncs.utils.AuthUtils;
import org.junit.Assert;
import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.function.ThrowingRunnable;

import java.lang.reflect.Field;

import com.aliyuncs.exceptions.ClientException;

public class OIDCCredentialsProviderTest {
    @Rule
    public TemporaryFolder oidcFiles = new TemporaryFolder();

    @Test
    public void successfulExchangeReusesThePathOfTheCachedCredential() throws Exception {
        File token = oidcFiles.newFile("oidc-token");
        FileOutputStream out = new FileOutputStream(token);
        try {
            out.write("test-oidc-token".getBytes("UTF-8"));
        } finally {
            out.close();
        }
        final AtomicInteger exchanges = new AtomicInteger();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                exchanges.incrementAndGet();
                byte[] payload = ("{\"Credentials\":{\"AccessKeyId\":\"ak\",\"AccessKeySecret\":\"sk\","
                        + "\"SecurityToken\":\"exchanged-token\"}}").getBytes("UTF-8");
                exchange.sendResponseHeaders(200, payload.length);
                try {
                    exchange.getResponseBody().write(payload);
                } finally {
                    exchange.close();
                }
            }
        });
        server.start();
        try {
            OIDCCredentialsProvider provider = OIDCCredentialsProvider.builder()
                    .roleArn("role").oidcProviderArn("issuer").oidcTokenFilePath(token.getAbsolutePath())
                    .tokenFileSource("c").build();
            Field endpoint = OIDCCredentialsProvider.class.getDeclaredField("stsEndpoint");
            endpoint.setAccessible(true);
            endpoint.set(provider, "http://127.0.0.1:" + server.getAddress().getPort() + "/");

            AlibabaCloudCredentials first = provider.getCredentials();
            Assert.assertEquals("c,o,w,t", CredentialPath.from(first));
            Assert.assertEquals("exchanged-token", ((BasicSessionCredentials) first).getSessionToken());
            Assert.assertSame(first, provider.getCredentials());
            Assert.assertEquals(1, exchanges.get());
        } finally {
            server.stop(0);
        }
    }

    @Test
    public void constructorOIDCCredentialsProvider() throws ClientException {
        String filePath = OIDCCredentialsProviderTest.class.getClassLoader().getResource("oidctoken").getPath();
        OIDCCredentialsProvider provider = new OIDCCredentialsProvider("roleArn", "providerArn", filePath, "sessionname", null);
        Assert.assertNotNull(provider);
        Assert.assertEquals("roleArn", provider.getRoleArn());
        provider.setRoleArn("new-role-arn");
        Assert.assertEquals("new-role-arn", provider.getRoleArn());

        Assert.assertEquals("providerArn", provider.getOidcProviderArn());
        provider.setOidcProviderArn("new-providerArn");
        Assert.assertEquals("new-providerArn", provider.getOidcProviderArn());

        Assert.assertTrue(provider.getOidcTokenFilePath().endsWith("target/test-classes/oidctoken"));
        provider.setOidcTokenFilePath("/tmp/oidctoken");
        Assert.assertEquals("/tmp/oidctoken", provider.getOidcTokenFilePath());

        Assert.assertEquals("sessionname", provider.getRoleSessionName());
        provider.setRoleSessionName("new-sessionname");
        Assert.assertEquals("new-sessionname", provider.getRoleSessionName());

        Assert.assertEquals(null, provider.getPolicy());
        provider.setPolicy("{}");
        Assert.assertEquals("{}", provider.getPolicy());
    }

    @Test
    public void builderTest() throws IllegalAccessException, NoSuchFieldException {
        OIDCCredentialsProvider provider;
        try {
            OIDCCredentialsProvider.builder().build();
            Assert.fail();
        } catch (Exception e) {
            Assert.assertEquals("RoleArn or environment variable ALIBABA_CLOUD_ROLE_ARN cannot be empty.", e.getMessage());
        }

        try {
            OIDCCredentialsProvider.builder()
                    .roleArn("test")
                    .build();
            Assert.fail();
        } catch (Exception e) {
            Assert.assertEquals("OIDCProviderArn or environment variable ALIBABA_CLOUD_OIDC_PROVIDER_ARN cannot be empty.", e.getMessage());
        }

        try {
            OIDCCredentialsProvider.builder()
                    .roleArn("test")
                    .oidcProviderArn("test")
                    .build();
            Assert.fail();
        } catch (Exception e) {
            Assert.assertEquals("OIDCTokenFilePath or environment variable ALIBABA_CLOUD_OIDC_TOKEN_FILE cannot be empty.", e.getMessage());
        }

        try {
            OIDCCredentialsProvider.builder()
                    .durationSeconds(100)
                    .build();
            Assert.fail();
        } catch (Exception e) {
            Assert.assertEquals("Session duration should be in the range of 900s - max session duration.", e.getMessage());
        }

        provider = OIDCCredentialsProvider.builder()
                .roleArn("test")
                .oidcProviderArn("test")
                .oidcTokenFilePath("OIDCToken.txt")
                .build();
        Class<?> clazz = provider.getClass();
        Field field = clazz.getDeclaredField("stsEndpoint");
        field.setAccessible(true);
        Assert.assertEquals("https://sts.aliyuncs.com", field.get(provider));

        AuthUtils.setEnvironmentSTSRegion("cn-beijing");
        provider = OIDCCredentialsProvider.builder()
                .roleArn("test")
                .oidcProviderArn("test")
                .oidcTokenFilePath("OIDCToken.txt")
                .build();
        Assert.assertEquals("https://sts.cn-beijing.aliyuncs.com", field.get(provider));

        provider = OIDCCredentialsProvider.builder()
                .roleArn("test")
                .oidcProviderArn("test")
                .oidcTokenFilePath("OIDCToken.txt")
                .stsRegionId("cn-hangzhou")
                .build();
        Assert.assertEquals("https://sts.cn-hangzhou.aliyuncs.com", field.get(provider));

        AuthUtils.enableVpcEndpoint(true);
        provider = OIDCCredentialsProvider.builder()
                .roleArn("test")
                .oidcProviderArn("test")
                .oidcTokenFilePath("OIDCToken.txt")
                .stsRegionId("cn-hangzhou")
                .build();
        Assert.assertEquals("https://sts-vpc.cn-hangzhou.aliyuncs.com", field.get(provider));

        provider = OIDCCredentialsProvider.builder()
                .roleArn("test")
                .oidcProviderArn("test")
                .oidcTokenFilePath("OIDCToken.txt")
                .stsRegionId("cn-hangzhou")
                .enableVpc(true)
                .build();
        Assert.assertEquals("https://sts-vpc.cn-hangzhou.aliyuncs.com", field.get(provider));

        AuthUtils.setEnvironmentSTSRegion(null);
        AuthUtils.enableVpcEndpoint(false);

        String filePath = OIDCCredentialsProviderTest.class.getClassLoader().getResource("oidctoken").getPath();
        provider = OIDCCredentialsProvider.builder()
                .roleArn("test")
                .oidcProviderArn("test")
                .oidcTokenFilePath(filePath)
                .durationSeconds(1000)
                .roleSessionName("test")
                .policy("test")
                .connectionTimeout(2000)
                .readTimeout(2000)
                .build();
        Field connectTimeoutField = clazz.getDeclaredField("connectTimeout");
        connectTimeoutField.setAccessible(true);
        Field readTimeoutField = clazz.getDeclaredField("readTimeout");
        readTimeoutField.setAccessible(true);
        Field durationSecondsField = clazz.getDeclaredField("durationSeconds");
        durationSecondsField.setAccessible(true);
        Assert.assertEquals(2000, connectTimeoutField.get(provider));
        Assert.assertEquals(2000, readTimeoutField.get(provider));
        Assert.assertEquals(1000, Integer.parseInt(String.valueOf(durationSecondsField.get(provider))));
        Assert.assertEquals("test", provider.getRoleArn());
        Assert.assertEquals("test", provider.getRoleSessionName());
        Assert.assertEquals("test", provider.getPolicy());
        Assert.assertEquals("https://sts.aliyuncs.com", field.get(provider));
        try {
            provider.getCredentials();
            Assert.fail();
        } catch (Exception e) {
            Assert.assertTrue(e.getMessage().contains("AuthenticationFail.NoPermission"));
        }
    }

    @Test
    public void emptyRoleArnTest() throws ClientException {
        ClientException ex = Assert.assertThrows(ClientException.class, new ThrowingRunnable() {
            @Override
            public void run() throws Throwable {
                new OIDCCredentialsProvider(null, null, null, null, null);
            }
        });
        Assert.assertEquals("roleArn does not exist and env ALIBABA_CLOUD_ROLE_ARN is null.", ex.getMessage());

        ClientException ex2 = Assert.assertThrows(ClientException.class, new ThrowingRunnable() {
            @Override
            public void run() throws Throwable {
                new OIDCCredentialsProvider("roleArn", null, null, null, null);
            }
        });
        Assert.assertEquals("OIDCProviderArn does not exist and env ALIBABA_CLOUD_OIDC_PROVIDER_ARN is null.", ex2.getMessage());

        ClientException ex3 = Assert.assertThrows(ClientException.class, new ThrowingRunnable() {
            @Override
            public void run() throws Throwable {
                new OIDCCredentialsProvider("roleArn", "providerArn", null, null, null);
            }
        });
        Assert.assertEquals("OIDCTokenFilePath does not exist and env ALIBABA_CLOUD_OIDC_TOKEN_FILE is null.", ex3.getMessage());
    }

    @Test
    public void getCredentialsTest() throws ClientException {
        String filePath = OIDCCredentialsProviderTest.class.getClassLoader().getResource("oidctoken").getPath();
        final AlibabaCloudCredentialsProvider provider = new OIDCCredentialsProvider("roleArn", "providerArn", filePath, null, "us-west-1");
        Assert.assertNotNull(provider);
        ClientException ex = Assert.assertThrows(ClientException.class, new ThrowingRunnable() {
            @Override
            public void run() throws Throwable {
                provider.getCredentials();
            }
        });
        String message = ex.getMessage();
        Assert.assertTrue(message.contains("Parameter OIDCProviderArn is not valid"));
    }

    @Test
    public void parseCredentialsTest() throws NoSuchMethodException, SecurityException, IllegalAccessException, InvocationTargetException {
        final Method parseCredentials = OIDCCredentialsProvider.class.getDeclaredMethod("parseCredentials", String.class, long.class, String.class);
        parseCredentials.setAccessible(true);
        InvocationTargetException ex = Assert.assertThrows(InvocationTargetException.class, new ThrowingRunnable() {
            public void run() throws IllegalAccessException, InvocationTargetException {
                parseCredentials.invoke(null, "{}", 3600L, "c");
            }
        });

        ClientException cause = (ClientException) ex.getCause();
        Assert.assertEquals("AssumeRoleWithOIDC failed: {}", cause.getMessage());
    }

    @Test
    public void parseCredentialsWithEmptyBodyTest() throws NoSuchMethodException, SecurityException, IllegalAccessException, InvocationTargetException {
        final Method parseCredentials = OIDCCredentialsProvider.class.getDeclaredMethod("parseCredentials", String.class, long.class, String.class);
        parseCredentials.setAccessible(true);
        InvocationTargetException ex = Assert.assertThrows(InvocationTargetException.class, new ThrowingRunnable() {
            public void run() throws IllegalAccessException, InvocationTargetException {
                parseCredentials.invoke(null, "", 3600L, "c");
            }
        });

        ClientException cause = (ClientException) ex.getCause();
        Assert.assertEquals("Invalid JSON", cause.getMessage());
    }

    @Test
    public void parseCredentialsWithCredentialsTest() throws NoSuchMethodException, SecurityException, IllegalAccessException, InvocationTargetException {
        final Method parseCredentials = OIDCCredentialsProvider.class.getDeclaredMethod("parseCredentials", String.class, long.class, String.class);
        parseCredentials.setAccessible(true);
        BasicSessionCredentials c = (BasicSessionCredentials) parseCredentials.invoke(null, "{\"Credentials\": {\"AccessKeyId\": \"sts_ak_id\",\"AccessKeySecret\": \"sts_ak_secret\", \"SecurityToken\": \"securitytoken\",\"Expiration\": \"2021-10-20T04:27:09Z\"}}", 3600L, "c");
        Assert.assertEquals("sts_ak_id", c.getAccessKeyId());
        Assert.assertEquals("sts_ak_secret", c.getAccessKeySecret());
        Assert.assertEquals("securitytoken", c.getSessionToken());
        Assert.assertEquals("c,o,w,t", CredentialPath.from(c));
        Assert.assertFalse(c.willSoonExpire());
    }
}
