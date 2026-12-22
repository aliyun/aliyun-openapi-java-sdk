package com.aliyuncs;

import java.nio.charset.Charset;
import com.aliyuncs.http.UserAgentConfig;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeSet;

/** Internal encoding shared by the request paths of this SDK. */
final class UserAgentInsights {
    private static final String[][] AGENT_RULES = {
            {"CURSOR_AGENT", "c"},
            {"CLAUDECODE", "b"},
            {"CLAUDE_CODE", "b"},
            {"GEMINI_CLI", "j"},
            {"AUGMENT_AGENT", "a"},
            {"OPENCODE", "o"},
            {"OPENCODE_CLIENT", "o"},
            {"CLINE_ACTIVE", "l"},
            {"CODEX_SHELL", "d"},
            {"CODEX_SANDBOX", "d"},
            {"PI_CODING_AGENT", "p"},
            {"KIRO_SESSION_ID", "v"},
            {"ANTIGRAVITY_AGENT", "e"},
            {"AMP_CURRENT_THREAD_ID", "f"},
            {"COPILOT_CLI", "x"},
            {"QWENWORK_BASE_URL", "y"},
            {"QODERWORK_EXECUTION_ENV", "y"},
            {"QODERCN_CLI", "r"},
            {"QODER_AGENT", "q"},
            {"QODER_CLI", "r"},
            {"QWENPAW_LOG_LEVEL", "s"},
            {"WORKBUDDY_APP_NAME", "w"},
            {"TRAE_BRAND_NAME", "t"},
            {"HERMES_AGENT", "k"},
            {"DSH_SHELL", "h"},
            {"MAVIS_SESSION_TRANSFER_CLIENT", "i"},
            {"KIMI_AGENT_CLIENT_ID", "m"},
            {"ZCODE_APP_VERSION", "z"},
            {"ALIBABA_CLOUD_OPEN_AGENT", "n"},
    };
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private static final char[] HEX = "0123456789ABCDEF".toCharArray();
    private static final String AGENTS = detectAgents();
    private static final String LANGUAGE = "Java/" + encode(System.getProperty("java.version", "unknown"), false);

    static String productVersion(AcsRequest<?> request) {
        Class<?> type = request.getClass();
        if (type == CommonRpcRequest.class || type == CommonRoaRequest.class) {
            return "n";
        }
        String version = request.sdkProductVersion();
        if (version != null) {
            return version.isEmpty() || "n".equals(version) ? "u" : version;
        }
        Package requestPackage = type.getPackage();
        String name = requestPackage == null ? "" : requestPackage.getName();
        return name.startsWith("com.aliyuncs.") && name.contains(".model.") ? "u" : null;
    }

    private UserAgentInsights() {
    }

    static String format(String prefix, String coreVersion, String credentialPath,
            String endpointSource, String productVersion, String custom) {
        StringBuilder ua = new StringBuilder(prefix.length() + 108).append(prefix)
                .append(" acua/1.0.0 (l=").append(LANGUAGE)
                .append(";d=openapi-core@").append(encode(coreVersion, false))
                .append(";sg=1;a=").append(AGENTS)
                .append(";ac=n;cp=").append(credentialPath)
                .append(";ep=").append(endpointSource);
        if (productVersion != null) {
            String encoded = encode(productVersion, false);
            ua.append(";pv=").append(encoded == null ? "u" : encoded);
        }
        ua.append(')');
        if (custom != null && !custom.isEmpty()) {
            String encoded = encode(custom, true);
            if (encoded != null) {
                ua.append(" acuc/0.1 (").append(encoded).append(')');
            }
        }
        return ua.toString();
    }

    private static String detectAgents() {
        try {
            return agents(System.getenv());
        } catch (SecurityException ignored) {
            return "u";
        }
    }

    static String callerAgents(UserAgentConfig clientConfig, UserAgentConfig requestConfig) {
        Map<String, String> entries = new LinkedHashMap<String, String>();
        addValidCallerAgents(entries, clientConfig);
        addValidCallerAgents(entries, requestConfig);
        StringBuilder caller = new StringBuilder();
        for (Map.Entry<String, String> entry : entries.entrySet()) {
            if (caller.length() > 0) {
                caller.append(' ');
            }
            caller.append(entry.getKey()).append('/').append(entry.getValue());
        }
        return caller.toString().trim();
    }

    private static void addValidCallerAgents(Map<String, String> entries, UserAgentConfig config) {
        if (config != null) {
            for (Map.Entry<String, String> entry : config.getSysUserAgentsMap().entrySet()) {
                if (validCallerText(entry.getKey()) && validCallerText(entry.getValue())) {
                    entries.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }

    static boolean validCallerText(String text) {
        for (int i = 0; i < text.length();) {
            int codePoint = text.codePointAt(i);
            if (Character.isISOControl(codePoint)
                    || (codePoint >= Character.MIN_SURROGATE && codePoint <= Character.MAX_SURROGATE)) {
                return false;
            }
            i += Character.charCount(codePoint);
        }
        return true;
    }

    static String agents(Map<String, String> env) {
        TreeSet<String> matched = new TreeSet<String>();
        for (String[] rule : AGENT_RULES) {
            if (hasText(env.get(rule[0]))) {
                matched.add(rule[1]);
            }
        }
        if (matched.isEmpty()) {
            return hasText(env.get("AGENT")) ? "g" : "u";
        }
        Iterator<String> it = matched.iterator();
        StringBuilder codes = new StringBuilder(it.next());
        while (it.hasNext()) {
            codes.append(',').append(it.next());
        }
        return codes.toString();
    }

    private static boolean hasText(String text) {
        if (text == null) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (!(c >= '\t' && c <= '\r') && c != '\u0085' && !Character.isSpaceChar(c)) {
                return true;
            }
        }
        return false;
    }

    private static String encode(String text, boolean custom) {
        if (!validCallerText(text)) {
            return null;
        }
        StringBuilder encoded = new StringBuilder(text.length());
        for (byte b : text.getBytes(UTF_8)) {
            int ch = b & 0xFF;
            boolean safe = custom
                    ? ch >= 0x20 && ch <= 0x7E && ch != '%' && ch != '(' && ch != ')' && ch != '\\'
                    : (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9')
                        || "._~:/+@-".indexOf(ch) >= 0;
            if (safe) {
                encoded.append((char) ch);
            } else {
                encoded.append('%').append(HEX[ch >>> 4]).append(HEX[ch & 0xF]);
            }
        }
        return encoded.toString();
    }
}
