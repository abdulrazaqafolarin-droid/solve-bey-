package com.azure.json;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
public final class JsonOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1206a = true;

    public boolean isNonNumericNumbersSupported() {
        return this.f1206a;
    }

    public JsonOptions setNonNumericNumbersSupported(boolean z) {
        this.f1206a = z;
        return this;
    }
}
