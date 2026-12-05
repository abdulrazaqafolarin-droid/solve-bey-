package com.azure.core.credential;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class AzureNamedKey {
    public final String a;
    public final String b;

    public AzureNamedKey(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public String getKey() {
        return this.b;
    }

    public String getName() {
        return this.a;
    }
}
