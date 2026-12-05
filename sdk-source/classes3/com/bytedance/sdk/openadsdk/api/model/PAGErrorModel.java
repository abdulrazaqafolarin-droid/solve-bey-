package com.bytedance.sdk.openadsdk.api.model;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class PAGErrorModel {
    private final int kq;
    private final String oq;

    public PAGErrorModel(int i, String str) {
        this.kq = i;
        this.oq = str;
    }

    public int getErrorCode() {
        return this.kq;
    }

    public String getErrorMessage() {
        return this.oq;
    }
}
