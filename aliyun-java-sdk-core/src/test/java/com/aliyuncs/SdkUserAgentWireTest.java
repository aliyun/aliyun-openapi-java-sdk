package com.aliyuncs;

import com.aliyuncs.auth.AlibabaCloudCredentials;
import com.aliyuncs.auth.AlibabaCloudCredentialsProvider;
import com.aliyuncs.auth.BasicSessionCredentials;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.http.ProtocolType;
import com.aliyuncs.profile.DefaultProfile;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.regions.ProductDomain;
import org.junit.After;
import org.junit.Before;
import java.util.List;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class SdkUserAgentWireTest {
    private final AtomicReference<List<String>> headers = new AtomicReference<List<String>>();
    private HttpServer server;

    @Before
    public void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                headers.set(exchange.getRequestHeaders().get("User-Agent"));
                byte[] body = "{\"RequestId\":\"loopback\"}".getBytes("UTF-8");
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, body.length);
                OutputStream output = exchange.getResponseBody();
                try {
                    output.write(body);
                } finally {
                    exchange.close();
                }
            }
        });
        server.start();
    }

    @After
    public void stopServer() {
        server.stop(0);
    }

    private String endpoint() {
        return "127.0.0.1:" + server.getAddress().getPort();
    }

    private String userAgent() {
        assertEquals("one User-Agent header", 1, headers.get().size());
        return headers.get().get(0);
    }

    @Test
    public void commonRequestUsesActualCredentialsAndEndpoint() throws Exception {
        final AtomicInteger acquisitions = new AtomicInteger();
        DefaultAcsClient client = new DefaultAcsClient(DefaultProfile.getProfile("cn-hangzhou"),
                new AlibabaCloudCredentialsProvider() {
                    @Override
                    public AlibabaCloudCredentials getCredentials() {
                        acquisitions.incrementAndGet();
                        return new BasicSessionCredentials("key", "secret", "token");
                    }
                });
        try {
            CommonRequest request = new CommonRequest();
            request.setSysProduct("Ecs");
            request.setSysDomain(endpoint());
            request.setSysProtocol(ProtocolType.HTTP);
            request.setSysMethod(MethodType.GET);
            request.setSysVersion("2014-05-26");
            request.setSysAction("DescribeRegions");
            client.appendUserAgent("team", "custom) acua/1.0.0 (a=d");
            assertEquals(200, client.getCommonResponse(request).getHttpStatus());
            String ua = userAgent();
            assertTrue(ua, ua.startsWith("AlibabaCloud "));
            assertTrue(ua, ua.contains(";d=openapi-core@"));
            assertTrue(ua, ua.contains(" acua/1.0.0 (l=Java/"));
            assertTrue(ua, ua.contains(";sg=1;"));
            assertTrue(ua, ua.contains(";ac=n;cp=p,t;ep=p;pv=n)"));
            assertTrue(ua, ua.endsWith("acuc/0.1 (team/custom%29 acua/1.0.0 %28a=d)"));
            assertFalse(ua, ua.contains(";invid="));
            assertFalse(ua, ua.contains(";mcid="));
            assertEquals(1, acquisitions.get());
        } finally {
            client.shutdown();
        }
    }

    @Test
    public void sendsTheVersionFromTheProductRequest() throws Exception {
        DefaultAcsClient client = new DefaultAcsClient(DefaultProfile.getProfile("cn-hangzhou"));
        try {
            RpcAcsRequest<CommonResponse> request = new RpcAcsRequest<CommonResponse>(
                    "Ecs", "2014-05-26", "DescribeRegions") {
                @Override
                protected String sdkProductVersion() {
                    return "7.11.8";
                }

                @Override
                public Class<CommonResponse> getResponseClass() {
                    return CommonResponse.class;
                }
            };
            request.setSysEndpoint(endpoint());
            request.setSysProtocol(ProtocolType.HTTP);
            request.setSysMethod(MethodType.GET);
            assertEquals(200, client.doAction(request).getStatus());
            assertTrue(userAgent(), userAgent().endsWith(";pv=7.11.8)"));
        } finally {
            client.shutdown();
        }
    }

    @Test
    public void reusedRoaRequestKeepsCallerAgentAndNeverNestsTheGeneratedAgent() throws Exception {
        DefaultAcsClient client = new DefaultAcsClient(DefaultProfile.getProfile("cn-hangzhou"));
        try {
            CommonRoaRequest request = new CommonRoaRequest("Ecs", "2014-05-26", "DescribeRegions");
            request.setSysEndpoint(endpoint());
            request.setSysUriPattern("/");
            request.setSysProtocol(ProtocolType.HTTP);
            request.setSysMethod(MethodType.GET);
            request.putHeaderParameter("uSeR-aGeNt", "raw\\caller");
            assertEquals(200, client.doAction(request).getStatus());
            String first = userAgent();
            assertTrue(first, first.endsWith(";cp=n;ep=p;pv=n) acuc/0.1 (raw%5Ccaller)"));
            assertEquals(200, client.doAction(request).getStatus());
            assertEquals(first, userAgent());

            request.putHeaderParameter("user-agent", "unsafe\r\nheader");
            assertEquals(200, client.doAction(request).getStatus());
            assertFalse(userAgent(), userAgent().contains(" acuc/"));
            assertFalse(userAgent(), userAgent().contains("unsafe"));
        } finally {
            client.shutdown();
        }
    }

    @Test
    public void preservesClientAgentWhenRequestAgentIsAlsoSupplied() throws Exception {
        DefaultAcsClient client = new DefaultAcsClient(DefaultProfile.getProfile("cn-hangzhou")) {
            @Override
            public ProductDomain getDomain(AcsRequest request, String region) throws ClientException {
                return new ProductDomain(request.getSysProduct(), endpoint());
            }
        };
        try {
            CommonRpcRequest request = new CommonRpcRequest("Ecs", "2014-05-26", "DescribeRegions");
            request.setSysProtocol(ProtocolType.HTTP);
            request.setSysMethod(MethodType.GET);
            client.appendUserAgent("team", "client");
            request.putHeaderParameter("User-Agent", "from-request");
            client.doAction(request);
            assertTrue(userAgent(), userAgent().endsWith(";ep=u;pv=n) acuc/0.1 (team/client from-request)"));
        } finally {
            client.shutdown();
        }
    }

    @Test
    public void ignoresApplicationVersionPropertiesAndKeepsValidCallerEntries() throws Exception {
        assertEquals("99.0.0", versionProperty("/project.properties"));
        String version = versionProperty("/com/aliyuncs/core/sdk-ua/project.properties");
        assertTrue(version, version.matches("[0-9]+\\.[0-9]+\\.[0-9]+.*"));

        DefaultAcsClient client = new DefaultAcsClient(DefaultProfile.getProfile("cn-hangzhou"));
        try {
            CommonRpcRequest request = new CommonRpcRequest("Ecs", "2014-05-26", "DescribeRegions");
            request.setSysEndpoint(endpoint());
            request.setSysProtocol(ProtocolType.HTTP);
            request.setSysMethod(MethodType.GET);
            client.appendUserAgent("bad", "with\ttab");
            client.appendUserAgent("bad\tkey", "client");
            client.appendUserAgent("good", "kept-value");
            client.appendUserAgent("team", "client");
            client.appendUserAgent("fallback", "kept");
            request.appendUserAgent("fallback", "with\ttab");
            request.appendUserAgent("badRequest", "with\nnewline");
            request.appendUserAgent("team", "request");

            assertEquals(200, client.doAction(request).getStatus());
            String ua = userAgent();
            assertTrue(ua, ua.contains(" Core/" + version + " "));
            assertTrue(ua, ua.contains(";d=openapi-core@" + version + ";"));
            assertTrue(ua, ua.endsWith(" acuc/0.1 (good/kept-value team/request fallback/kept)"));
        } finally {
            client.shutdown();
        }
    }

    private String versionProperty(String resource) throws IOException {
        Properties properties = new Properties();
        InputStream input = getClass().getResourceAsStream(resource);
        try {
            properties.load(input);
            return properties.getProperty("sdk.project.version");
        } finally {
            input.close();
        }
    }

    @Test
    public void agentCodesFollowCliMatchingRules() {
        Map<String, String> env = new HashMap<String, String>();
        env.put("AGENT", "1");
        env.put("QODER_CLI", " ");
        assertEquals("g", UserAgentInsights.agents(env));
        env.put("CODEX_SHELL", "1");
        env.put("CODEX_SANDBOX", "1");
        env.put("CLAUDECODE", "1");
        assertEquals("b,d", UserAgentInsights.agents(env));
    }
}
