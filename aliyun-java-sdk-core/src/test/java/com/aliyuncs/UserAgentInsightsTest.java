package com.aliyuncs;

import com.aliyuncs.coverage.model.v1.ProductRequest;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.CodeSource;
import java.security.SecureClassLoader;
import java.security.cert.Certificate;
import java.util.HashMap;
import java.util.Map;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class UserAgentInsightsTest {
    private static final String PRODUCT_CLASS = ProductRequest.class.getName();
    private static final String CLASS_ENTRY = PRODUCT_CLASS.replace('.', '/') + ".class";

    @Rule
    public TemporaryFolder temp = new TemporaryFolder();

    @Test
    public void distinguishesCommonProductAndCustomRequests() {
        assertEquals("n", UserAgentInsights.productVersion(new CommonRpcRequest("Ecs")));
        assertEquals("n", UserAgentInsights.productVersion(new CommonRoaRequest("Ecs")));
        assertNull(UserAgentInsights.productVersion(new CommonRpcRequest("Ecs") { }));
        assertEquals("u", UserAgentInsights.productVersion(new ProductRequest()));
    }

    @Test
    public void readsVersionFromInstalledJarAndKeepsItInCache() throws Exception {
        File jar = productJar(null, "7.11.8");
        AcsRequest<?> request = loadProduct(jar);
        assertEquals("7.11.8", UserAgentInsights.productVersion(request));
        assertTrue("Replace the JAR after its metadata has been read", jar.delete());
        assertEquals("7.11.8", UserAgentInsights.productVersion(request));
    }

    @Test
    public void prefersManifestVersionAndFallsBackFromReservedValue() throws Exception {
        assertEquals("7.11.8", UserAgentInsights.productVersion(loadProduct(productJar("7.11.8", "5.0.0"))));
        assertEquals("5.0.0", UserAgentInsights.productVersion(loadProduct(productJar("n", "5.0.0"))));
        assertEquals("5.0.0", UserAgentInsights.productVersion(loadProduct(productJar("u", "5.0.0"))));
        assertEquals("5.0.0", UserAgentInsights.productVersion(loadProduct(productJar("", "5.0.0"))));
    }

    @Test
    public void reportsUnknownForUnusableProductMetadata() throws Exception {
        assertEquals("u", UserAgentInsights.productVersion(loadProduct(productJar(null))));
        assertEquals("u", UserAgentInsights.productVersion(loadProduct(productJar(null, ""))));
        assertEquals("u", UserAgentInsights.productVersion(loadProduct(productJar(null, "n"))));
        assertEquals("u", UserAgentInsights.productVersion(loadProduct(productJar(null, "u"))));
        assertEquals("u", UserAgentInsights.productVersion(loadProduct(productJar(null, "3.0.0", "5.0.0"))));

        File missingJar = productJar(null, "5.0.0");
        AcsRequest<?> request = loadProduct(missingJar);
        assertTrue(missingJar.delete());
        assertEquals("u", UserAgentInsights.productVersion(request));
    }

    @Test
    public void canClassifyAProductWithoutAReadableLocalArchive() throws Exception {
        assertEquals("u", UserAgentInsights.productVersion(loadProductAt(null)));
        assertEquals("u", UserAgentInsights.productVersion(loadProductAt(new CodeSource(null, (Certificate[]) null))));
        assertEquals("u", UserAgentInsights.productVersion(loadProductAt(
                new CodeSource(new URL("https://example.invalid/product.jar"), (Certificate[]) null))));
        assertEquals("u", UserAgentInsights.productVersion(loadProductAt(
                new CodeSource(new URL("file:/path with spaces/product.jar"), (Certificate[]) null))));
        assertEquals("u", UserAgentInsights.productVersion(loadProductAt(
                new CodeSource(new URL("file://example.invalid/product.jar"), (Certificate[]) null))));
    }

    @Test
    public void escapesOfficialAndCustomerFieldsSeparately() {
        String ua = UserAgentInsights.format("Core", "1.0.0+RC", "c,t,r,t", "s", "3.0.0 foo=é",
                "team/100% (blue) \\ 😀");
        assertTrue(ua, ua.contains(";d=openapi-core@1.0.0+RC;"));
        assertTrue(ua, ua.endsWith(";cp=c,t,r,t;ep=s;pv=3.0.0%20foo%3D%C3%A9)"
                + " acuc/0.1 (team/100%25 %28blue%29 %5C %F0%9F%98%80)"));
    }

    @Test
    public void dropsMalformedCallerTextAndAvoidsInventingAProductVersion() {
        String ua = UserAgentInsights.format("Core", "1.0.0", "n", "u", null, "first\r\nsecond");
        assertTrue(ua, ua.endsWith(";cp=n;ep=u)"));
        assertEquals(ua, UserAgentInsights.format("Core", "1.0.0", "n", "u", null, null));
        assertFalse(UserAgentInsights.validCallerText("bad \uD800"));
        assertFalse(UserAgentInsights.validCallerText("bad \uDC00"));
        assertTrue(UserAgentInsights.validCallerText("valid \uD83D\uDE00"));
        assertTrue(UserAgentInsights.format("Core", "1.0.0", "u", "u", "\uD800", "").endsWith(";pv=u)"));
    }

    @Test
    public void whitespaceOnlyAgentFlagsAreUnknown() {
        Map<String, String> env = new HashMap<String, String>();
        env.put("AGENT", "\t \u0085\u00A0");
        env.put("CODEX_SHELL", "\t\r");
        assertEquals("u", UserAgentInsights.agents(env));
    }

    private File productJar(String implementationVersion, String... mavenVersions) throws IOException {
        File jar = File.createTempFile("product-", ".jar", temp.getRoot());
        Manifest manifest = new Manifest();
        manifest.getMainAttributes().put(Attributes.Name.MANIFEST_VERSION, "1.0");
        if (implementationVersion != null) {
            manifest.getMainAttributes().put(Attributes.Name.IMPLEMENTATION_VERSION, implementationVersion);
        }
        JarOutputStream out = new JarOutputStream(new FileOutputStream(jar), manifest);
        try {
            out.putNextEntry(new JarEntry(CLASS_ENTRY));
            copyClass(out);
            out.closeEntry();
            out.putNextEntry(new JarEntry("META-INF/maven/com.aliyun/aliyun-java-sdk-fixture/pom.xml"));
            out.write("<project/>".getBytes("UTF-8"));
            out.closeEntry();
            for (int i = 0; i < mavenVersions.length; i++) {
                out.putNextEntry(new JarEntry("META-INF/maven/com.aliyun/aliyun-java-sdk-fixture-" + i + "/pom.properties"));
                out.write(("version=" + mavenVersions[i]).getBytes("UTF-8"));
                out.closeEntry();
            }
        } finally {
            out.close();
        }
        return jar;
    }

    private void copyClass(OutputStream out) throws IOException {
        InputStream classBytes = ProductRequest.class.getResourceAsStream("/" + CLASS_ENTRY);
        try {
            byte[] buffer = new byte[4096];
            int count;
            while ((count = classBytes.read(buffer)) != -1) {
                out.write(buffer, 0, count);
            }
        } finally {
            classBytes.close();
        }
    }

    private AcsRequest<?> loadProduct(File jar) throws Exception {
        // Load only this class from the fixture JAR. Its SDK superclasses still come from the test classpath.
        ProductLoader loader = new ProductLoader(jar);
        try {
            return (AcsRequest<?>) loader.loadProductClass().newInstance();
        } finally {
            loader.close();
        }
    }

    private AcsRequest<?> loadProductAt(CodeSource origin) throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        copyClass(bytes);
        return (AcsRequest<?>) new InMemoryProductLoader().defineProduct(bytes.toByteArray(), origin).newInstance();
    }

    private static ClassLoader fixtureParent() {
        // Share SDK classes without inheriting the test package's metadata on Java 8.
        return new ClassLoader(null) {
            @Override
            protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
                return ProductRequest.class.getClassLoader().loadClass(name);
            }
        };
    }

    private static final class InMemoryProductLoader extends SecureClassLoader {
        InMemoryProductLoader() {
            super(fixtureParent());
            definePackage(ProductRequest.class.getPackage().getName(), null, null, null, null, null, null, null);
        }

        Class<?> defineProduct(byte[] bytes, CodeSource origin) {
            return defineClass(PRODUCT_CLASS, bytes, 0, bytes.length, origin);
        }
    }

    private static final class ProductLoader extends URLClassLoader {
        ProductLoader(File file) throws IOException {
            super(new URL[] {file.toURI().toURL()}, fixtureParent());
        }

        Class<?> loadProductClass() throws ClassNotFoundException {
            return findClass(PRODUCT_CLASS);
        }
    }
}
