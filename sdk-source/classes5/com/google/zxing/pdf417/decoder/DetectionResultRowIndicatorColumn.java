package com.google.zxing.pdf417.decoder;

import com.google.zxing.ResultPoint;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class DetectionResultRowIndicatorColumn extends DetectionResultColumn {
    public final boolean c;

    public DetectionResultRowIndicatorColumn(BoundingBox boundingBox, boolean z) {
        super(boundingBox);
        this.c = z;
    }

    public void g(BarcodeMetadata barcodeMetadata) {
        Codeword[] codewordArrD = d();
        m();
        l(codewordArrD, barcodeMetadata);
        BoundingBox boundingBoxA = a();
        ResultPoint resultPointH = this.c ? boundingBoxA.h() : boundingBoxA.i();
        ResultPoint resultPointB = this.c ? boundingBoxA.b() : boundingBoxA.c();
        int iE = e((int) resultPointH.getY());
        int iE2 = e((int) resultPointB.getY());
        int iC = -1;
        int i = 0;
        int iMax = 1;
        while (iE < iE2) {
            Codeword codeword = codewordArrD[iE];
            if (codeword != null) {
                int iC2 = codeword.c() - iC;
                if (iC2 == 0) {
                    i++;
                } else {
                    if (iC2 == 1) {
                        iMax = Math.max(iMax, i);
                        iC = codeword.c();
                    } else if (iC2 < 0 || codeword.c() >= barcodeMetadata.c() || iC2 > iE) {
                        codewordArrD[iE] = null;
                    } else {
                        if (iMax > 2) {
                            iC2 *= iMax - 2;
                        }
                        boolean z = iC2 >= iE;
                        for (int i2 = 1; i2 <= iC2 && !z; i2++) {
                            z = codewordArrD[iE - i2] != null;
                        }
                        if (z) {
                            codewordArrD[iE] = null;
                        } else {
                            iC = codeword.c();
                        }
                    }
                    i = 1;
                }
            }
            iE++;
        }
    }

    public final void h(BarcodeMetadata barcodeMetadata) {
        BoundingBox boundingBoxA = a();
        ResultPoint resultPointH = this.c ? boundingBoxA.h() : boundingBoxA.i();
        ResultPoint resultPointB = this.c ? boundingBoxA.b() : boundingBoxA.c();
        int iE = e((int) resultPointB.getY());
        Codeword[] codewordArrD = d();
        int iC = -1;
        int i = 0;
        int iMax = 1;
        for (int iE2 = e((int) resultPointH.getY()); iE2 < iE; iE2++) {
            Codeword codeword = codewordArrD[iE2];
            if (codeword != null) {
                codeword.j();
                int iC2 = codeword.c() - iC;
                if (iC2 == 0) {
                    i++;
                } else {
                    if (iC2 == 1) {
                        iMax = Math.max(iMax, i);
                        iC = codeword.c();
                    } else if (codeword.c() >= barcodeMetadata.c()) {
                        codewordArrD[iE2] = null;
                    } else {
                        iC = codeword.c();
                    }
                    i = 1;
                }
            }
        }
    }

    public BarcodeMetadata i() {
        Codeword[] codewordArrD = d();
        BarcodeValue barcodeValue = new BarcodeValue();
        BarcodeValue barcodeValue2 = new BarcodeValue();
        BarcodeValue barcodeValue3 = new BarcodeValue();
        BarcodeValue barcodeValue4 = new BarcodeValue();
        for (Codeword codeword : codewordArrD) {
            if (codeword != null) {
                codeword.j();
                int iE = codeword.e() % 30;
                int iC = codeword.c();
                if (!this.c) {
                    iC += 2;
                }
                int i = iC % 3;
                if (i == 0) {
                    barcodeValue2.c((iE * 3) + 1);
                } else if (i == 1) {
                    barcodeValue4.c(iE / 3);
                    barcodeValue3.c(iE % 3);
                } else if (i == 2) {
                    barcodeValue.c(iE + 1);
                }
            }
        }
        if (barcodeValue.b().length == 0 || barcodeValue2.b().length == 0 || barcodeValue3.b().length == 0 || barcodeValue4.b().length == 0 || barcodeValue.b()[0] < 1 || barcodeValue2.b()[0] + barcodeValue3.b()[0] < 3 || barcodeValue2.b()[0] + barcodeValue3.b()[0] > 90) {
            return null;
        }
        BarcodeMetadata barcodeMetadata = new BarcodeMetadata(barcodeValue.b()[0], barcodeValue2.b()[0], barcodeValue3.b()[0], barcodeValue4.b()[0]);
        l(codewordArrD, barcodeMetadata);
        return barcodeMetadata;
    }

    public int[] j() {
        int iC;
        BarcodeMetadata barcodeMetadataI = i();
        if (barcodeMetadataI == null) {
            return null;
        }
        h(barcodeMetadataI);
        int iC2 = barcodeMetadataI.c();
        int[] iArr = new int[iC2];
        for (Codeword codeword : d()) {
            if (codeword != null && (iC = codeword.c()) < iC2) {
                iArr[iC] = iArr[iC] + 1;
            }
        }
        return iArr;
    }

    public boolean k() {
        return this.c;
    }

    public final void l(Codeword[] codewordArr, BarcodeMetadata barcodeMetadata) {
        for (int i = 0; i < codewordArr.length; i++) {
            Codeword codeword = codewordArr[i];
            if (codeword != null) {
                int iE = codeword.e() % 30;
                int iC = codeword.c();
                if (iC > barcodeMetadata.c()) {
                    codewordArr[i] = null;
                } else {
                    if (!this.c) {
                        iC += 2;
                    }
                    int i2 = iC % 3;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2 && iE + 1 != barcodeMetadata.a()) {
                                codewordArr[i] = null;
                            }
                        } else if (iE / 3 != barcodeMetadata.b() || iE % 3 != barcodeMetadata.d()) {
                            codewordArr[i] = null;
                        }
                    } else if ((iE * 3) + 1 != barcodeMetadata.e()) {
                        codewordArr[i] = null;
                    }
                }
            }
        }
    }

    public final void m() {
        for (Codeword codeword : d()) {
            if (codeword != null) {
                codeword.j();
            }
        }
    }

    @Override // com.google.zxing.pdf417.decoder.DetectionResultColumn
    public String toString() {
        return "IsLeft: " + this.c + '\n' + super.toString();
    }
}
