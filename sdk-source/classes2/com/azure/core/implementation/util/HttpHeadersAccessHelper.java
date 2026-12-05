package com.azure.core.implementation.util;

import com.azure.core.http.HttpHeader;
import com.azure.core.http.HttpHeaders;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class HttpHeadersAccessHelper {
    public static HttpHeadersAccessor a;

    public interface HttpHeadersAccessor {
        void addInternal(HttpHeaders httpHeaders, String str, String str2, String str3);

        Map<String, HttpHeader> getRawHeaderMap(HttpHeaders httpHeaders);

        void setInternal(HttpHeaders httpHeaders, String str, String str2, List<String> list);
    }

    public static void addInternal(HttpHeaders httpHeaders, String str, String str2, String str3) {
        a.addInternal(httpHeaders, str, str2, str3);
    }

    public static Map<String, HttpHeader> getRawHeaderMap(HttpHeaders httpHeaders) {
        return a.getRawHeaderMap(httpHeaders);
    }

    public static void setAccessor(HttpHeadersAccessor httpHeadersAccessor) {
        a = httpHeadersAccessor;
    }

    public static void setInternal(HttpHeaders httpHeaders, String str, String str2, List<String> list) {
        a.setInternal(httpHeaders, str, str2, list);
    }
}
