package com.azure.core.credential;

import com.azure.core.util.logging.ClientLogger;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class AzureNamedKeyCredential {
    public static final ClientLogger b = new ClientLogger((Class<?>) AzureNamedKeyCredential.class);
    public volatile AzureNamedKey a;

    public AzureNamedKeyCredential(String str, String str2) {
        a(str, str2);
        this.a = new AzureNamedKey(str, str2);
    }

    public final void a(String str, String str2) {
        Objects.requireNonNull(str, "'name' cannot be null.");
        Objects.requireNonNull(str2, "'key' cannot be null.");
        if (str.isEmpty()) {
            throw b.logExceptionAsError(new IllegalArgumentException("'name' cannot be empty."));
        }
        if (str2.isEmpty()) {
            throw b.logExceptionAsError(new IllegalArgumentException("'key' cannot be empty."));
        }
    }

    public AzureNamedKey getAzureNamedKey() {
        return this.a;
    }

    public AzureNamedKeyCredential update(String str, String str2) {
        a(str, str2);
        this.a = new AzureNamedKey(str, str2);
        return this;
    }
}
