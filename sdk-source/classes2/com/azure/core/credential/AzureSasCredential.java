package com.azure.core.credential;

import com.azure.core.util.logging.ClientLogger;
import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class AzureSasCredential {
    public static final ClientLogger c = new ClientLogger((Class<?>) AzureSasCredential.class);
    public final Function<String, String> a;
    public volatile String b;

    public AzureSasCredential(String str) {
        this(str, null);
    }

    public String getSignature() {
        return this.b;
    }

    public AzureSasCredential update(String str) {
        Objects.requireNonNull(str, "'signature' cannot be null.");
        if (str.isEmpty()) {
            throw c.logExceptionAsError(new IllegalArgumentException("'signature' cannot be empty."));
        }
        Function<String, String> function = this.a;
        if (function != null) {
            str = function.apply(str);
        }
        this.b = str;
        return this;
    }

    public AzureSasCredential(String str, Function<String, String> function) {
        Objects.requireNonNull(str, "'signature' cannot be null.");
        if (str.isEmpty()) {
            throw c.logExceptionAsError(new IllegalArgumentException("'signature' cannot be empty."));
        }
        this.a = function;
        this.b = function != null ? function.apply(str) : str;
    }
}
