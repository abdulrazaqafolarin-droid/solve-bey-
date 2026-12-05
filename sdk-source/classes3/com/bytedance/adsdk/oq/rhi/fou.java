package com.bytedance.adsdk.oq.rhi;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou {
    private float kq;
    private int oq;

    public void kq(float f) {
        float f2 = this.kq + f;
        this.kq = f2;
        int i = this.oq + 1;
        this.oq = i;
        if (i == Integer.MAX_VALUE) {
            this.kq = f2 / 2.0f;
            this.oq = i / 2;
        }
    }
}
