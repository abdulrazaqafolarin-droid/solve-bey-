package com.bytedance.adsdk.oq.rjo;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    private float kq;
    private float oq;

    public bob(float f, float f2) {
        this.kq = f;
        this.oq = f2;
    }

    public float kq() {
        return this.kq;
    }

    public float oq() {
        return this.oq;
    }

    public String toString() {
        return kq() + "x" + oq();
    }

    public void kq(float f, float f2) {
        this.kq = f;
        this.oq = f2;
    }

    public boolean oq(float f, float f2) {
        return this.kq == f && this.oq == f2;
    }

    public bob() {
        this(1.0f, 1.0f);
    }
}
