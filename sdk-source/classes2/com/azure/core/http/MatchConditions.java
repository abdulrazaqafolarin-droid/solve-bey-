package com.azure.core.http;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class MatchConditions {
    public String a;
    public String b;

    public String getIfMatch() {
        return this.a;
    }

    public String getIfNoneMatch() {
        return this.b;
    }

    public MatchConditions setIfMatch(String str) {
        this.a = str;
        return this;
    }

    public MatchConditions setIfNoneMatch(String str) {
        this.b = str;
        return this;
    }
}
