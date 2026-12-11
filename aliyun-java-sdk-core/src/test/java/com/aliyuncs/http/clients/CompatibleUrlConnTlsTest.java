package com.aliyuncs.http.clients;

import com.aliyuncs.http.HttpClientConfig;
import com.aliyuncs.http.HttpRequest;
import com.aliyuncs.http.HttpResponse;
import com.aliyuncs.http.MethodType;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpsConfigurator;
import com.sun.net.httpserver.HttpsServer;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.security.KeyStore;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/** Real TLS checks with an ephemeral, untrusted localhost certificate; no external network dependency. */
public class CompatibleUrlConnTlsTest {
    private static HttpsServer server;

    @BeforeClass
    public static void startLocalTlsServer() throws Exception {
        File keyStoreFile = File.createTempFile("sdk-tls-fixture-", ".jks");
        keyStoreFile.deleteOnExit();
        Assert.assertTrue(keyStoreFile.delete());
        File commandLog = File.createTempFile("sdk-keytool-", ".log");
        commandLog.deleteOnExit();
        char[] password = "fixture-password".toCharArray();
        try {
            String toolName = System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("win") ? "keytool.exe" : "keytool";
            File keytool = new File(System.getProperty("java.home"), "bin/" + toolName);
            if (!keytool.isFile()) {
                keytool = new File(System.getProperty("java.home"), "../bin/" + toolName);
            }
            Process process = new ProcessBuilder(keytool.getAbsolutePath(), "-genkeypair", "-noprompt",
                    "-alias", "fixture", "-keyalg", "RSA", "-keysize", "2048", "-sigalg", "SHA256withRSA",
                    "-storetype", "JKS", "-keystore", keyStoreFile.getAbsolutePath(),
                    "-storepass", new String(password), "-keypass", new String(password),
                    "-dname", "CN=localhost", "-ext", "SAN=DNS:localhost,IP:127.0.0.1", "-validity", "2")
                    .redirectErrorStream(true).redirectOutput(commandLog).start();
            try {
                Assert.assertTrue("Timed out generating a local test certificate", process.waitFor(30, TimeUnit.SECONDS));
                Assert.assertEquals("keytool failed to generate a local test certificate", 0, process.exitValue());
            } finally {
                process.destroy();
            }
            KeyStore keyStore = KeyStore.getInstance("JKS");
            FileInputStream stream = new FileInputStream(keyStoreFile);
            try {
                keyStore.load(stream, password);
            } finally {
                stream.close();
            }
            KeyManagerFactory managers = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            managers.init(keyStore, password);
            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(managers.getKeyManagers(), null, null);
            server = HttpsServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
            server.setHttpsConfigurator(new HttpsConfigurator(sslContext));
            server.createContext("/", new HttpHandler() {
                @Override
                public void handle(HttpExchange exchange) throws IOException {
                    byte[] body = "{}".getBytes("UTF-8");
                    exchange.getResponseHeaders().set("Content-Type", "application/json");
                    exchange.getResponseHeaders().set("Connection", "close");
                    exchange.sendResponseHeaders(200, body.length);
                    exchange.getResponseBody().write(body);
                    exchange.close();
                }
            });
            server.start();
        } finally {
            keyStoreFile.delete();
            commandLog.delete();
        }
    }

    @AfterClass
    public static void stopLocalTlsServer() {
        if (server != null) {
            server.stop(0);
        }
    }

    private HttpRequest request() {
        HttpRequest request = new HttpRequest("https://127.0.0.1:" + server.getAddress().getPort() + "/");
        request.setSysMethod(MethodType.GET);
        request.setSysConnectTimeout(5000);
        request.setSysReadTimeout(5000);
        return request;
    }

    @Test
    public void untrustedCertificateIsRejectedByDefault() throws Exception {
        HttpClientConfig config = HttpClientConfig.getDefault();
        config.setIgnoreSSLCerts(false);
        CompatibleUrlConnClient client = new CompatibleUrlConnClient(config);
        try {
            client.syncInvoke(request());
            Assert.fail("A self-signed certificate must not be trusted by default");
        } catch (SSLHandshakeException expected) {
            Assert.assertNotNull(expected.getMessage());
        } finally {
            client.close();
        }
    }

    @Test
    public void explicitlyIgnoringCertificateValidationAllowsTheSameServer() throws Exception {
        HttpClientConfig config = HttpClientConfig.getDefault();
        config.setIgnoreSSLCerts(true);
        CompatibleUrlConnClient client = new CompatibleUrlConnClient(config);
        try {
            HttpResponse response = client.syncInvoke(request());
            Assert.assertEquals(200, response.getStatus());
            Assert.assertEquals("{}", response.getHttpContentString());
        } finally {
            client.close();
        }
    }
}
