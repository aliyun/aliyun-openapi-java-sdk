package com.aliyuncs;

import com.aliyuncs.auth.*;
import com.aliyuncs.http.*;
import com.aliyuncs.profile.DefaultProfile;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import org.junit.Assert;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class V4TransportTest {

    private static class Received {
        byte[] body;
        String query;
        String digest;
        String contentMd5;
        String customHeader;
    }

    private HttpServer startServer(final BlockingQueue<Received> requests) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                ByteArrayOutputStream body = new ByteArrayOutputStream();
                byte[] buffer = new byte[1024];
                int size;
                while ((size = exchange.getRequestBody().read(buffer)) != -1) {
                    body.write(buffer, 0, size);
                }
                Received request = new Received();
                request.body = body.toByteArray();
                request.query = exchange.getRequestURI().getRawQuery();
                request.digest = exchange.getRequestHeaders().getFirst("x-acs-content-sha256");
                request.contentMd5 = exchange.getRequestHeaders().getFirst("Content-MD5");
                request.customHeader = exchange.getRequestHeaders().getFirst("x-acs-custom");
                requests.add(request);
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, 2);
                exchange.getResponseBody().write("{}".getBytes("UTF-8"));
                exchange.close();
            }
        });
        server.start();
        return server;
    }

    @Test
    public void reusedPostReturnsToLegacyFormAfterV4() throws Exception {
        BlockingQueue<Received> requests = new LinkedBlockingQueue<Received>();
        HttpServer server = startServer(requests);
        DefaultProfile profile = DefaultProfile.getProfile("test-region", "test-key", "test-secret");
        profile.getHttpClientConfig().setCompatibleMode(true);
        DefaultAcsClient client = new DefaultAcsClient(profile);
        try {
            CommonRpcRequest request = new CommonRpcRequest("Ecs", "2014-05-26", "DescribeInstances");
            request.setSysProtocol(ProtocolType.HTTP);
            request.setSysEndpoint("127.0.0.1:" + server.getAddress().getPort());
            request.setSysMethod(MethodType.POST);
            request.putQueryParameter("Status", "fixture");
            request.setSysEncoding("ISO-8859-1");
            for (SignatureVersion version : new SignatureVersion[]{SignatureVersion.V1, SignatureVersion.V4, SignatureVersion.V1}) {
                client.setSignatureVersion(version);
                Assert.assertEquals(200, client.doAction(request).getStatus());
                Received sent = requests.poll(5, TimeUnit.SECONDS);
                Assert.assertNotNull(sent);
                if (version == SignatureVersion.V4) {
                    Assert.assertTrue(sent.query.contains("Status=fixture"));
                    Assert.assertEquals(0, sent.body.length);
                    Assert.assertNotNull(sent.digest);
                } else {
                    String form = new String(sent.body, "UTF-8");
                    Assert.assertTrue(form.contains("Status=fixture"));
                    Assert.assertTrue(form.contains("Signature="));
                    Assert.assertTrue(sent.query == null);
                    Assert.assertNull(sent.digest);
                }
            }
            Assert.assertNull(request.getHttpContent());
            Assert.assertEquals("ISO-8859-1", request.getSysEncoding());
            Assert.assertEquals(FormatType.FORM, request.getHttpContentType());
        } finally {
            client.shutdown();
            server.stop(0);
        }
    }

    @Test
    public void actualTransportsPreserveQueryBodyDigestAndCombinedHeaders() throws Exception {
        BlockingQueue<Received> requests = new LinkedBlockingQueue<Received>();
        HttpServer server = startServer(requests);
        try {
            for (boolean compatible : new boolean[]{false, true}) {
                DefaultProfile profile = DefaultProfile.getProfile("cn-hangzhou", "test-key-id", "test-secret");
                profile.getHttpClientConfig().setCompatibleMode(compatible);
                IHttpClient transport = HttpClientFactory.buildClient(profile);
                try {
                    for (int mode = 0; mode < 3; mode++) {
                        CommonRequest common = new CommonRequest();
                        common.setSysProduct("Ecs");
                        common.setSysVersion("2014-05-26");
                        common.setSysAction("DescribeRegions");
                        common.setSysSignatureVersion(SignatureVersion.V4);
                        common.setSysRegionId("cn-hangzhou");
                        common.setSysDomain("127.0.0.1:" + server.getAddress().getPort());
                        common.setSysProtocol(ProtocolType.HTTP);
                        common.setSysMethod(mode == 0 ? MethodType.GET : MethodType.POST);
                        common.putQueryParameter("Status", "signature-test-invalid-status");
                        common.putHeadParameter("X-ACS-CUSTOM", " first ");
                        common.putHeadParameter("x-acs-custom", "second");
                        byte[] expectedBody = new byte[0];
                        if (mode == 2) {
                            common.setSysUriPattern("/ram/check-service-role");
                            expectedBody = "{\"roles\":[{\"name\":\"missing-role\"}]}".getBytes("UTF-8");
                            common.setHttpContent(expectedBody, "UTF-8", FormatType.JSON);
                        }
                        AcsRequest<?> request = common.buildRequest();
                        AlibabaCloudCredentials credentials = new BasicCredentials("test-key-id", "test-secret");
                        HttpRequest signed = request.signRequest(Signer.getSigner(credentials, SignatureVersion.V4, null),
                                credentials, FormatType.JSON, request.getSysProductDomain());
                        Assert.assertEquals(200, transport.syncInvoke(signed).getStatus());
                        Received received = requests.poll(5, TimeUnit.SECONDS);
                        Assert.assertNotNull(received);
                        Assert.assertArrayEquals(expectedBody, received.body);
                        Assert.assertTrue(received.query.contains("Status=signature-test-invalid-status"));
                        Assert.assertEquals("first,second", received.customHeader);
                        Assert.assertEquals(AcsURLEncoder.hexEncode(MessageDigest.getInstance("SHA-256").digest(received.body)), received.digest);
                        if (mode == 2) {
                            Assert.assertEquals(com.aliyuncs.utils.ParameterHelper.md5Sum(received.body), received.contentMd5);
                            Assert.assertFalse(received.query.contains("roles"));
                        }
                    }
                } finally {
                    if (!transport.isSingleton()) {
                        transport.close();
                    }
                }
            }
        } finally {
            server.stop(0);
        }
    }
}
