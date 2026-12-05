package com.bytedance.adsdk.oq.bob.oq;

import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou {
    private final float[] kq;
    private final int[] oq;

    public fou(float[] fArr, int[] iArr) {
        this.kq = fArr;
        this.oq = iArr;
    }

    public int bob() {
        return this.oq.length;
    }

    public float[] kq() {
        return this.kq;
    }

    public int[] oq() {
        return this.oq;
    }

    public void kq(fou fouVar, fou fouVar2, float f) {
        if (fouVar.oq.length == fouVar2.oq.length) {
            for (int i = 0; i < fouVar.oq.length; i++) {
                this.kq[i] = com.bytedance.adsdk.oq.rhi.csi.kq(fouVar.kq[i], fouVar2.kq[i], f);
                this.oq[i] = com.bytedance.adsdk.oq.rhi.oq.kq(f, fouVar.oq[i], fouVar2.oq[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + fouVar.oq.length + " vs " + fouVar2.oq.length + ")");
    }

    public fou kq(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            iArr[i] = kq(fArr[i]);
        }
        return new fou(fArr, iArr);
    }

    private int kq(float f) {
        int iBinarySearch = Arrays.binarySearch(this.kq, f);
        if (iBinarySearch >= 0) {
            return this.oq[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        if (i == 0) {
            return this.oq[0];
        }
        int[] iArr = this.oq;
        if (i == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.kq;
        int i2 = i - 1;
        float f2 = fArr[i2];
        return com.bytedance.adsdk.oq.rhi.oq.kq((f - f2) / (fArr[i] - f2), iArr[i2], iArr[i]);
    }
}
