package com.bytedance.sdk.component.rhi.kq.fou.oq;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private int kq;
    private int oq;

    public kq(int i, int i2, long j) {
        if (i2 < i) {
            throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
        }
        this.kq = i;
        this.oq = i2;
    }

    public static kq bob() {
        return new kq(1, 100, 172800000L);
    }

    public static kq csi() {
        return new kq(3, 100, 172800000L);
    }

    public static kq fou() {
        return new kq(1, 100, -1L);
    }

    public int kq() {
        return this.kq;
    }

    public int oq() {
        return this.oq;
    }
}
