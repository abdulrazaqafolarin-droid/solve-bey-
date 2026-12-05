package com.azure.core.implementation.http.rest;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class Substitution {
    public final String a;
    public final int b;
    public final boolean c;

    public Substitution(String str, int i2, boolean z) {
        this.a = str;
        this.b = i2;
        this.c = z;
    }

    public int getMethodParameterIndex() {
        return this.b;
    }

    public String getUrlParameterName() {
        return this.a;
    }

    public boolean shouldEncode() {
        return this.c;
    }
}
