package com.aliyuncs;

import com.aliyuncs.coverage.model.v1.ProductRequest;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class UserAgentInsightsTest {
    @Test
    public void distinguishesCommonProductAndCustomRequests() {
        assertEquals("n", UserAgentInsights.productVersion(new CommonRpcRequest("Ecs")));
        assertEquals("n", UserAgentInsights.productVersion(new CommonRoaRequest("Ecs")));
        assertNull(UserAgentInsights.productVersion(new CommonRpcRequest("Ecs") { }));
        assertEquals("u", UserAgentInsights.productVersion(new ProductRequest()));
    }

    @Test
    public void usesTheVersionSuppliedByTheProductRequest() {
        for (final String version : new String[] {"7.11.8", "u", "", "n"}) {
            AcsRequest<?> request = new CommonRpcRequest("Fixture") {
                @Override
                protected String sdkProductVersion() {
                    return version;
                }
            };
            assertEquals(version.isEmpty() || "n".equals(version) ? "u" : version,
                    UserAgentInsights.productVersion(request));
        }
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
}
