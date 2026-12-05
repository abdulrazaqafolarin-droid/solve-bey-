package com.azure.core.util;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class UserAgentUtil {
    public static final String DEFAULT_USER_AGENT_HEADER = "azsdk-java";

    public static String a() {
        return String.format("%s; %s; %s", Configuration.getGlobalConfiguration().get("java.version"), Configuration.getGlobalConfiguration().get("os.name"), Configuration.getGlobalConfiguration().get("os.version"));
    }

    public static boolean b(Configuration configuration) {
        return configuration == null ? ((Boolean) Configuration.getGlobalConfiguration().get(Configuration.PROPERTY_AZURE_TELEMETRY_DISABLED, Boolean.FALSE)).booleanValue() : ((Boolean) configuration.get(Configuration.PROPERTY_AZURE_TELEMETRY_DISABLED, Boolean.FALSE)).booleanValue();
    }

    public static String toUserAgentString(String str, String str2, String str3, Configuration configuration) {
        StringBuilder sb = new StringBuilder();
        if (!CoreUtils.isNullOrEmpty(str)) {
            if (str.length() > 24) {
                throw new IllegalArgumentException("'applicationId' length cannot be greater than 24");
            }
            if (str.contains(" ")) {
                throw new IllegalArgumentException("'applicationId' cannot contain spaces.");
            }
            sb.append(str);
            sb.append(" ");
        }
        sb.append(DEFAULT_USER_AGENT_HEADER);
        sb.append("-");
        sb.append(str2);
        sb.append("/");
        sb.append(str3);
        if (!b(configuration)) {
            sb.append(" (");
            sb.append(a());
            sb.append(")");
        }
        return sb.toString();
    }
}
