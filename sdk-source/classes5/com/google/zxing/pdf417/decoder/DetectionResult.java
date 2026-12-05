package com.google.zxing.pdf417.decoder;

import com.google.zxing.pdf417.PDF417Common;
import java.util.Formatter;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class DetectionResult {
    public final BarcodeMetadata a;
    public final DetectionResultColumn[] b;
    public BoundingBox c;
    public final int d;

    public DetectionResult(BarcodeMetadata barcodeMetadata, BoundingBox boundingBox) {
        this.a = barcodeMetadata;
        int iA = barcodeMetadata.a();
        this.d = iA;
        this.c = boundingBox;
        this.b = new DetectionResultColumn[iA + 2];
    }

    public static boolean b(Codeword codeword, Codeword codeword2) {
        if (codeword2 == null || !codeword2.g() || codeword2.a() != codeword.a()) {
            return false;
        }
        codeword.i(codeword2.c());
        return true;
    }

    public static int c(int i, int i2, Codeword codeword) {
        if (codeword == null || codeword.g()) {
            return i2;
        }
        if (!codeword.h(i)) {
            return i2 + 1;
        }
        codeword.i(i);
        return 0;
    }

    public final void a(DetectionResultColumn detectionResultColumn) {
        if (detectionResultColumn != null) {
            ((DetectionResultRowIndicatorColumn) detectionResultColumn).g(this.a);
        }
    }

    public final int d() {
        int iF = f();
        if (iF == 0) {
            return 0;
        }
        for (int i = 1; i < this.d + 1; i++) {
            Codeword[] codewordArrD = this.b[i].d();
            for (int i2 = 0; i2 < codewordArrD.length; i2++) {
                Codeword codeword = codewordArrD[i2];
                if (codeword != null && !codeword.g()) {
                    e(i, i2, codewordArrD);
                }
            }
        }
        return iF;
    }

    public final void e(int i, int i2, Codeword[] codewordArr) {
        Codeword codeword = codewordArr[i2];
        Codeword[] codewordArrD = this.b[i - 1].d();
        DetectionResultColumn detectionResultColumn = this.b[i + 1];
        Codeword[] codewordArrD2 = detectionResultColumn != null ? detectionResultColumn.d() : codewordArrD;
        Codeword[] codewordArr2 = new Codeword[14];
        codewordArr2[2] = codewordArrD[i2];
        codewordArr2[3] = codewordArrD2[i2];
        if (i2 > 0) {
            int i3 = i2 - 1;
            codewordArr2[0] = codewordArr[i3];
            codewordArr2[4] = codewordArrD[i3];
            codewordArr2[5] = codewordArrD2[i3];
        }
        if (i2 > 1) {
            int i4 = i2 - 2;
            codewordArr2[8] = codewordArr[i4];
            codewordArr2[10] = codewordArrD[i4];
            codewordArr2[11] = codewordArrD2[i4];
        }
        if (i2 < codewordArr.length - 1) {
            int i5 = i2 + 1;
            codewordArr2[1] = codewordArr[i5];
            codewordArr2[6] = codewordArrD[i5];
            codewordArr2[7] = codewordArrD2[i5];
        }
        if (i2 < codewordArr.length - 2) {
            int i6 = i2 + 2;
            codewordArr2[9] = codewordArr[i6];
            codewordArr2[12] = codewordArrD[i6];
            codewordArr2[13] = codewordArrD2[i6];
        }
        for (int i7 = 0; i7 < 14 && !b(codeword, codewordArr2[i7]); i7++) {
        }
    }

    public final int f() {
        g();
        return h() + i();
    }

    public final void g() {
        DetectionResultColumn[] detectionResultColumnArr = this.b;
        DetectionResultColumn detectionResultColumn = detectionResultColumnArr[0];
        if (detectionResultColumn == null || detectionResultColumnArr[this.d + 1] == null) {
            return;
        }
        Codeword[] codewordArrD = detectionResultColumn.d();
        Codeword[] codewordArrD2 = this.b[this.d + 1].d();
        for (int i = 0; i < codewordArrD.length; i++) {
            Codeword codeword = codewordArrD[i];
            if (codeword != null && codewordArrD2[i] != null && codeword.c() == codewordArrD2[i].c()) {
                for (int i2 = 1; i2 <= this.d; i2++) {
                    Codeword codeword2 = this.b[i2].d()[i];
                    if (codeword2 != null) {
                        codeword2.i(codewordArrD[i].c());
                        if (!codeword2.g()) {
                            this.b[i2].d()[i] = null;
                        }
                    }
                }
            }
        }
    }

    public final int h() {
        DetectionResultColumn detectionResultColumn = this.b[0];
        if (detectionResultColumn == null) {
            return 0;
        }
        Codeword[] codewordArrD = detectionResultColumn.d();
        int i = 0;
        for (int i2 = 0; i2 < codewordArrD.length; i2++) {
            Codeword codeword = codewordArrD[i2];
            if (codeword != null) {
                int iC = codeword.c();
                int iC2 = 0;
                for (int i3 = 1; i3 < this.d + 1 && iC2 < 2; i3++) {
                    Codeword codeword2 = this.b[i3].d()[i2];
                    if (codeword2 != null) {
                        iC2 = c(iC, iC2, codeword2);
                        if (!codeword2.g()) {
                            i++;
                        }
                    }
                }
            }
        }
        return i;
    }

    public final int i() {
        DetectionResultColumn[] detectionResultColumnArr = this.b;
        int i = this.d;
        if (detectionResultColumnArr[i + 1] == null) {
            return 0;
        }
        Codeword[] codewordArrD = detectionResultColumnArr[i + 1].d();
        int i2 = 0;
        for (int i3 = 0; i3 < codewordArrD.length; i3++) {
            Codeword codeword = codewordArrD[i3];
            if (codeword != null) {
                int iC = codeword.c();
                int iC2 = 0;
                for (int i4 = this.d + 1; i4 > 0 && iC2 < 2; i4--) {
                    Codeword codeword2 = this.b[i4].d()[i3];
                    if (codeword2 != null) {
                        iC2 = c(iC, iC2, codeword2);
                        if (!codeword2.g()) {
                            i2++;
                        }
                    }
                }
            }
        }
        return i2;
    }

    public int j() {
        return this.d;
    }

    public int k() {
        return this.a.b();
    }

    public int l() {
        return this.a.c();
    }

    public BoundingBox m() {
        return this.c;
    }

    public DetectionResultColumn n(int i) {
        return this.b[i];
    }

    public DetectionResultColumn[] o() {
        a(this.b[0]);
        a(this.b[this.d + 1]);
        int i = PDF417Common.MAX_CODEWORDS_IN_BARCODE;
        while (true) {
            int iD = d();
            if (iD <= 0 || iD >= i) {
                break;
            }
            i = iD;
        }
        return this.b;
    }

    public void p(BoundingBox boundingBox) {
        this.c = boundingBox;
    }

    public void q(int i, DetectionResultColumn detectionResultColumn) {
        this.b[i] = detectionResultColumn;
    }

    public String toString() {
        DetectionResultColumn[] detectionResultColumnArr = this.b;
        DetectionResultColumn detectionResultColumn = detectionResultColumnArr[0];
        if (detectionResultColumn == null) {
            detectionResultColumn = detectionResultColumnArr[this.d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i = 0; i < detectionResultColumn.d().length; i++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i));
                for (int i2 = 0; i2 < this.d + 2; i2++) {
                    DetectionResultColumn detectionResultColumn2 = this.b[i2];
                    if (detectionResultColumn2 == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        Codeword codeword = detectionResultColumn2.d()[i];
                        if (codeword == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(codeword.c()), Integer.valueOf(codeword.e()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        formatter.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }
}
