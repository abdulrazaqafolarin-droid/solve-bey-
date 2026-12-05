package com.azure.core.http;

import com.azure.core.util.logging.ClientLogger;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class HttpAuthorization {
    public static final ClientLogger c = new ClientLogger((Class<?>) HttpAuthorization.class);
    public final String a;
    public final String b;

    public HttpAuthorization(String str, String str2) {
        Objects.requireNonNull(str, "'scheme' cannot be null.");
        Objects.requireNonNull(str2, "'parameter' cannot be null.");
        if (str.isEmpty()) {
            throw c.logExceptionAsError(new IllegalArgumentException("'scheme' cannot be empty."));
        }
        if (str2.isEmpty()) {
            throw c.logExceptionAsError(new IllegalArgumentException("'parameter' cannot be empty."));
        }
        this.a = str;
        this.b = str2;
    }

    public String getParameter() {
        return this.b;
    }

    public String getScheme() {
        return this.a;
    }

    public String toString() {
        return this.a + " " + this.b;
    }
}
