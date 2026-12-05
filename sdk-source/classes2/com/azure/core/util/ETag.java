package com.azure.core.util;

import androidx.webkit.ProxyConfig;
import com.azure.core.util.logging.ClientLogger;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ETag {
    public final String a;
    public static final ClientLogger b = new ClientLogger((Class<?>) ETag.class);
    public static final ETag ALL = new ETag(ProxyConfig.MATCH_ALL_SCHEMES);

    public ETag(String str) {
        a(str);
        this.a = str;
    }

    public final void a(String str) {
        if (str == null || ProxyConfig.MATCH_ALL_SCHEMES.equals(str)) {
            return;
        }
        if ((!str.startsWith("\"") && !str.startsWith("W/\"")) || !str.endsWith("\"")) {
            throw b.logExceptionAsError(new IllegalArgumentException(String.format("The value=%s should be equal to * , be wrapped in quotes, or be wrapped in quotes prefixed by W/", str)));
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ETag) {
            return Objects.equals(this.a, ((ETag) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.a);
    }

    public String toString() {
        return this.a;
    }
}
