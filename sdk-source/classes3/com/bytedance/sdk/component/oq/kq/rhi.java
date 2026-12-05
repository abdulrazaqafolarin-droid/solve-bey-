package com.bytedance.sdk.component.oq.kq;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class rhi {
    private final String[] kq;

    public rhi(String[] strArr) {
        this.kq = strArr;
    }

    public int kq() {
        return this.kq.length / 2;
    }

    public String oq(int i) {
        return this.kq[(i * 2) + 1];
    }

    public String kq(int i) {
        return this.kq[i * 2];
    }
}
