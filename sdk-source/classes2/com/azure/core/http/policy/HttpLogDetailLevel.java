package com.azure.core.http.policy;

import com.azure.core.util.Configuration;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public enum HttpLogDetailLevel {
    NONE,
    BASIC,
    HEADERS,
    BODY,
    BODY_AND_HEADERS;

    public static final HttpLogDetailLevel a = e(Configuration.getGlobalConfiguration());

    public static HttpLogDetailLevel e(Configuration configuration) {
        String str = (String) configuration.get(Configuration.PROPERTY_AZURE_HTTP_LOG_DETAIL_LEVEL, "none");
        if ("basic".equalsIgnoreCase(str)) {
            return BASIC;
        }
        if ("headers".equalsIgnoreCase(str)) {
            return HEADERS;
        }
        if ("body".equalsIgnoreCase(str)) {
            return BODY;
        }
        return ("body_and_headers".equalsIgnoreCase(str) || "bodyandheaders".equalsIgnoreCase(str)) ? BODY_AND_HEADERS : NONE;
    }

    public boolean shouldLogBody() {
        return this == BODY || this == BODY_AND_HEADERS;
    }

    public boolean shouldLogHeaders() {
        return this == HEADERS || this == BODY_AND_HEADERS;
    }

    public boolean shouldLogUrl() {
        return this != NONE;
    }
}
