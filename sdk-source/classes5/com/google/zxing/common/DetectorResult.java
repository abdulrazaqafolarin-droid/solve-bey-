package com.google.zxing.common;

import com.google.zxing.ResultPoint;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public class DetectorResult {
    public final BitMatrix a;
    public final ResultPoint[] b;

    public DetectorResult(BitMatrix bitMatrix, ResultPoint[] resultPointArr) {
        this.a = bitMatrix;
        this.b = resultPointArr;
    }

    public final BitMatrix getBits() {
        return this.a;
    }

    public final ResultPoint[] getPoints() {
        return this.b;
    }
}
