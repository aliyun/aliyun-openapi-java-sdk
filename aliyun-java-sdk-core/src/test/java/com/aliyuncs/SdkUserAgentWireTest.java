package com.aliyuncs;

import com.aliyuncs.auth.AlibabaCloudCredentials;
import com.aliyuncs.auth.AlibabaCloudCredentialsProvider;
import com.aliyuncs.auth.BasicSessionCredentials;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.http.ProtocolType;
import com.aliyuncs.profile.DefaultProfile;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import org.junit.Test;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class SdkUserAgentWireTest {
    @Test
    public void commonRequestUsesActualCredentialsAndEndpoint() throws Exception {
        final AtomicInteger acquisitions = new AtomicInteger();
        final AtomicReference<String> header = new AtomicReference<String>();
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                header.set(exchange.getRequestHeaders().getFirst("User-Agent"));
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
            request.setSysDomain("127.0.0.1:" + server.getAddress().getPort());
            request.setSysProtocol(ProtocolType.HTTP);
            request.setSysMethod(MethodType.GET);
            request.setSysVersion("2014-05-26");
            request.setSysAction("DescribeRegions");
            client.appendUserAgent("team", "custom) acua/1.0.0 (a=d");
            assertEquals(200, client.getCommonResponse(request).getHttpStatus());
            String ua = header.get();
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
            server.stop(0);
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
