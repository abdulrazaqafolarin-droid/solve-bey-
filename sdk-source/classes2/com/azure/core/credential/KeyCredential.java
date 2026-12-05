package com.azure.core.credential;

import com.azure.core.util.logging.ClientLogger;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class KeyCredential {
    public static final ClientLogger b = new ClientLogger((Class<?>) KeyCredential.class);
    public volatile String a;

    public KeyCredential(String str) {
        Objects.requireNonNull(str, "'key' cannot be null.");
        if (str.isEmpty()) {
            throw b.logExceptionAsError(new IllegalArgumentException("'key' cannot be empty."));
        }
        this.a = str;
    }

    public String getKey() {
        return this.a;
    }

    public KeyCredential update(String str) {
        Objects.requireNonNull(str, "'key' cannot be null.");
        if (str.isEmpty()) {
            throw b.logExceptionAsError(new IllegalArgumentException("'key' cannot be empty."));
        }
        this.a = str;
        return this;
    }
}
