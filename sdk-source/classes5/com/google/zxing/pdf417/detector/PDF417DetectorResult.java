package com.google.zxing.pdf417.detector;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class PDF417DetectorResult {
    public final BitMatrix a;
    public final List<ResultPoint[]> b;
    public final int c;

    public PDF417DetectorResult(BitMatrix bitMatrix, List<ResultPoint[]> list, int i) {
        this.a = bitMatrix;
        this.b = list;
        this.c = i;
    }

    public BitMatrix getBits() {
        return this.a;
    }

    public List<ResultPoint[]> getPoints() {
        return this.b;
    }

    public int getRotation() {
        return this.c;
    }

    public PDF417DetectorResult(BitMatrix bitMatrix, List<ResultPoint[]> list) {
        this(bitMatrix, list, 0);
    }
}
