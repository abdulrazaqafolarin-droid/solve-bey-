package com.google.zxing.pdf417.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.detector.MathUtils;
import com.google.zxing.pdf417.PDF417Common;
import com.google.zxing.pdf417.decoder.ec.ErrorCorrection;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Formatter;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class PDF417ScanningDecoder {
    public static final ErrorCorrection a = new ErrorCorrection();

    public static BoundingBox a(DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn) throws NotFoundException {
        int[] iArrJ;
        if (detectionResultRowIndicatorColumn == null || (iArrJ = detectionResultRowIndicatorColumn.j()) == null) {
            return null;
        }
        int iO = o(iArrJ);
        int i = 0;
        int i2 = 0;
        for (int i3 : iArrJ) {
            i2 += iO - i3;
            if (i3 > 0) {
                break;
            }
        }
        Codeword[] codewordArrD = detectionResultRowIndicatorColumn.d();
        for (int i4 = 0; i2 > 0 && codewordArrD[i4] == null; i4++) {
            i2--;
        }
        for (int length = iArrJ.length - 1; length >= 0; length--) {
            int i5 = iArrJ[length];
            i += iO - i5;
            if (i5 > 0) {
                break;
            }
        }
        for (int length2 = codewordArrD.length - 1; i > 0 && codewordArrD[length2] == null; length2--) {
            i--;
        }
        return detectionResultRowIndicatorColumn.a().a(i2, i, detectionResultRowIndicatorColumn.k());
    }

    public static void b(DetectionResult detectionResult, BarcodeValue[][] barcodeValueArr) throws NotFoundException {
        BarcodeValue barcodeValue = barcodeValueArr[0][1];
        int[] iArrB = barcodeValue.b();
        int iJ = (detectionResult.j() * detectionResult.l()) - q(detectionResult.k());
        if (iArrB.length == 0) {
            if (iJ < 1 || iJ > 928) {
                throw NotFoundException.getNotFoundInstance();
            }
            barcodeValue.c(iJ);
            return;
        }
        if (iArrB[0] == iJ || iJ < 1 || iJ > 928) {
            return;
        }
        barcodeValue.c(iJ);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0011  */
    /* JADX WARN: Code duplicated, block: B:14:0x0017  */
    /* JADX WARN: Code duplicated, block: B:17:0x0020 A[LOOP:1: B:8:0x000a->B:17:0x0020, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x001f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0022 A[EDGE_INSN: B:24:0x0022->B:18:0x0022 BREAK  A[LOOP:1: B:8:0x000a->B:17:0x0020], SYNTHETIC] */
    public static int c(BitMatrix bitMatrix, int i, int i2, boolean z, int i3, int i4) {
        int i5 = z ? -1 : 1;
        int i6 = i3;
        for (int i7 = 0; i7 < 2; i7++) {
            while (true) {
                if (!z) {
                    if (i6 >= i2) {
                        break;
                    }
                    if (z == bitMatrix.get(i6, i4)) {
                        break;
                        break;
                    }
                    if (Math.abs(i3 - i6) > 2) {
                        return i3;
                    }
                    i6 += i5;
                } else {
                    if (i6 < i) {
                        break;
                    }
                    if (z == bitMatrix.get(i6, i4)) {
                        break;
                    }
                    if (Math.abs(i3 - i6) > 2) {
                        return i3;
                    }
                    i6 += i5;
                }
            }
            i5 = -i5;
            z = !z;
        }
        return i6;
    }

    public static boolean d(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    public static DecoderResult decode(BitMatrix bitMatrix, ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3, ResultPoint resultPoint4, int i, int i2) throws NotFoundException, ChecksumException, FormatException {
        DetectionResultColumn detectionResultRowIndicatorColumn;
        int i3;
        int i4;
        int i5;
        DetectionResultColumn detectionResultColumn;
        BoundingBox boundingBox = new BoundingBox(bitMatrix, resultPoint, resultPoint2, resultPoint3, resultPoint4);
        DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumnR = null;
        boolean z = true;
        DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumnR2 = null;
        boolean z2 = true;
        while (true) {
            BoundingBox boundingBox2 = boundingBox;
            if (resultPoint != null) {
                detectionResultRowIndicatorColumnR = r(bitMatrix, boundingBox2, resultPoint, true, i, i2);
            }
            if (resultPoint3 != null) {
                detectionResultRowIndicatorColumnR2 = r(bitMatrix, boundingBox2, resultPoint3, false, i, i2);
            }
            DetectionResult detectionResultU = u(detectionResultRowIndicatorColumnR, detectionResultRowIndicatorColumnR2);
            if (detectionResultU == null) {
                throw NotFoundException.getNotFoundInstance();
            }
            boundingBox = detectionResultU.m();
            if (!z2 || boundingBox == null || (boundingBox.g() >= boundingBox2.g() && boundingBox.e() <= boundingBox2.e())) {
                detectionResultU.p(boundingBox2);
                int iJ = detectionResultU.j() + 1;
                detectionResultU.q(0, detectionResultRowIndicatorColumnR);
                detectionResultU.q(iJ, detectionResultRowIndicatorColumnR2);
                boolean z3 = detectionResultRowIndicatorColumnR != null;
                int iMin = i;
                int iMax = i2;
                int i6 = 1;
                while (i6 <= iJ) {
                    int i7 = z3 ? i6 : iJ - i6;
                    if (detectionResultU.n(i7) == null) {
                        if (i7 == 0 || i7 == iJ) {
                            detectionResultRowIndicatorColumn = new DetectionResultRowIndicatorColumn(boundingBox2, i7 == 0 ? z : false);
                        } else {
                            detectionResultRowIndicatorColumn = new DetectionResultColumn(boundingBox2);
                        }
                        DetectionResultColumn detectionResultColumn2 = detectionResultRowIndicatorColumn;
                        detectionResultU.q(i7, detectionResultColumn2);
                        int i8 = -1;
                        int iG = boundingBox2.g();
                        int i9 = -1;
                        while (iG <= boundingBox2.e()) {
                            int iS = s(detectionResultU, i7, iG, z3);
                            if (iS < 0 || iS > boundingBox2.d()) {
                                if (i9 == i8) {
                                    i4 = iG;
                                    i5 = i8;
                                    detectionResultColumn = detectionResultColumn2;
                                } else {
                                    i3 = i9;
                                }
                                i9 = i9;
                                iG = i4 + 1;
                                detectionResultColumn2 = detectionResultColumn;
                                i8 = i5;
                            } else {
                                i3 = iS;
                            }
                            int i10 = iG;
                            i5 = i8;
                            detectionResultColumn = detectionResultColumn2;
                            Codeword codewordJ = j(bitMatrix, boundingBox2.f(), boundingBox2.d(), z3, i3, i10, iMin, iMax);
                            i4 = i10;
                            if (codewordJ != null) {
                                detectionResultColumn.f(i4, codewordJ);
                                iMin = Math.min(iMin, codewordJ.f());
                                iMax = Math.max(iMax, codewordJ.f());
                                i9 = i3;
                            } else {
                                i9 = i9;
                            }
                            iG = i4 + 1;
                            detectionResultColumn2 = detectionResultColumn;
                            i8 = i5;
                        }
                    }
                    i6++;
                    z = true;
                }
                return g(detectionResultU);
            }
            z2 = false;
        }
    }

    public static int e(int[] iArr, int[] iArr2, int i) throws ChecksumException {
        if ((iArr2 == null || iArr2.length <= (i / 2) + 3) && i >= 0 && i <= 512) {
            return a.decode(iArr, i, iArr2);
        }
        throw ChecksumException.getChecksumInstance();
    }

    public static BarcodeValue[][] f(DetectionResult detectionResult) {
        int iC;
        BarcodeValue[][] barcodeValueArr = (BarcodeValue[][]) Array.newInstance((Class<?>) BarcodeValue.class, detectionResult.l(), detectionResult.j() + 2);
        for (BarcodeValue[] barcodeValueArr2 : barcodeValueArr) {
            int i = 0;
            while (true) {
                if (i < barcodeValueArr2.length) {
                    barcodeValueArr2[i] = new BarcodeValue();
                    i++;
                }
            }
        }
        int i2 = 0;
        for (DetectionResultColumn detectionResultColumn : detectionResult.o()) {
            if (detectionResultColumn != null) {
                for (Codeword codeword : detectionResultColumn.d()) {
                    if (codeword != null && (iC = codeword.c()) >= 0 && iC < barcodeValueArr.length) {
                        barcodeValueArr[iC][i2].c(codeword.e());
                    }
                }
            }
            i2++;
        }
        return barcodeValueArr;
    }

    public static DecoderResult g(DetectionResult detectionResult) throws NotFoundException, ChecksumException, FormatException {
        BarcodeValue[][] barcodeValueArrF = f(detectionResult);
        b(detectionResult, barcodeValueArrF);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[detectionResult.l() * detectionResult.j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < detectionResult.l(); i++) {
            int i2 = 0;
            while (i2 < detectionResult.j()) {
                int i3 = i2 + 1;
                int[] iArrB = barcodeValueArrF[i][i3].b();
                int iJ = (detectionResult.j() * i) + i2;
                if (iArrB.length == 0) {
                    arrayList.add(Integer.valueOf(iJ));
                } else if (iArrB.length == 1) {
                    iArr[iJ] = iArrB[0];
                } else {
                    arrayList3.add(Integer.valueOf(iJ));
                    arrayList2.add(iArrB);
                }
                i2 = i3;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = (int[]) arrayList2.get(i4);
        }
        return h(detectionResult.k(), iArr, PDF417Common.toIntArray(arrayList), PDF417Common.toIntArray(arrayList3), iArr2);
    }

    public static DecoderResult h(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws ChecksumException, FormatException {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i2 = 100;
        while (true) {
            int i3 = i2 - 1;
            if (i2 <= 0) {
                throw ChecksumException.getChecksumInstance();
            }
            for (int i4 = 0; i4 < length; i4++) {
                iArr[iArr3[i4]] = iArr4[i4][iArr5[i4]];
            }
            try {
                return i(iArr, i, iArr2);
            } catch (ChecksumException unused) {
                if (length == 0) {
                    throw ChecksumException.getChecksumInstance();
                }
                for (int i5 = 0; i5 < length; i5++) {
                    int i6 = iArr5[i5];
                    if (i6 < iArr4[i5].length - 1) {
                        iArr5[i5] = i6 + 1;
                        break;
                    }
                    iArr5[i5] = 0;
                    if (i5 == length - 1) {
                        throw ChecksumException.getChecksumInstance();
                    }
                }
                i2 = i3;
            }
        }
    }

    public static DecoderResult i(int[] iArr, int i, int[] iArr2) throws ChecksumException, FormatException {
        if (iArr.length == 0) {
            throw FormatException.getFormatInstance();
        }
        int i2 = 1 << (i + 1);
        int iE = e(iArr, iArr2, i2);
        v(iArr, i2);
        DecoderResult decoderResultB = DecodedBitStreamParser.b(iArr, String.valueOf(i));
        decoderResultB.setErrorsCorrected(Integer.valueOf(iE));
        decoderResultB.setErasures(Integer.valueOf(iArr2.length));
        return decoderResultB;
    }

    public static Codeword j(BitMatrix bitMatrix, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int iD;
        int codeword;
        int iC = c(bitMatrix, i, i2, z, i3, i4);
        int[] iArrP = p(bitMatrix, i, i2, z, iC, i4);
        if (iArrP == null) {
            return null;
        }
        int iSum = MathUtils.sum(iArrP);
        if (z) {
            i7 = iC + iSum;
        } else {
            for (int i8 = 0; i8 < iArrP.length / 2; i8++) {
                int i9 = iArrP[i8];
                iArrP[i8] = iArrP[(iArrP.length - 1) - i8];
                iArrP[(iArrP.length - 1) - i8] = i9;
            }
            iC -= iSum;
            i7 = iC;
        }
        if (d(iSum, i5, i6) && (codeword = PDF417Common.getCodeword((iD = PDF417CodewordDecoder.d(iArrP)))) != -1) {
            return new Codeword(iC, i7, m(iD), codeword);
        }
        return null;
    }

    public static BarcodeMetadata k(DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn, DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn2) {
        BarcodeMetadata barcodeMetadataI;
        BarcodeMetadata barcodeMetadataI2;
        if (detectionResultRowIndicatorColumn == null || (barcodeMetadataI = detectionResultRowIndicatorColumn.i()) == null) {
            if (detectionResultRowIndicatorColumn2 == null) {
                return null;
            }
            return detectionResultRowIndicatorColumn2.i();
        }
        if (detectionResultRowIndicatorColumn2 == null || (barcodeMetadataI2 = detectionResultRowIndicatorColumn2.i()) == null || barcodeMetadataI.a() == barcodeMetadataI2.a() || barcodeMetadataI.b() == barcodeMetadataI2.b() || barcodeMetadataI.c() == barcodeMetadataI2.c()) {
            return barcodeMetadataI;
        }
        return null;
    }

    public static int[] l(int i) {
        int[] iArr = new int[8];
        int i2 = 0;
        int i3 = 7;
        while (true) {
            int i4 = i & 1;
            if (i4 != i2) {
                i3--;
                if (i3 < 0) {
                    return iArr;
                }
                i2 = i4;
            }
            iArr[i3] = iArr[i3] + 1;
            i >>= 1;
        }
    }

    public static int m(int i) {
        return n(l(i));
    }

    public static int n(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    public static int o(int[] iArr) {
        int iMax = -1;
        for (int i : iArr) {
            iMax = Math.max(iMax, i);
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    /* JADX WARN: Code duplicated, block: B:28:0x0027 A[EDGE_INSN: B:28:0x0027->B:16:0x0027 BREAK  A[LOOP:0: B:7:0x000c->B:31:0x000c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x001b A[SYNTHETIC] */
    public static int[] p(BitMatrix bitMatrix, int i, int i2, boolean z, int i3, int i4) {
        int[] iArr = new int[8];
        int i5 = z ? 1 : -1;
        int i6 = 0;
        boolean z2 = z;
        while (true) {
            if (!z) {
                if (i3 < i) {
                    break;
                }
                if (i6 < 8) {
                    break;
                    break;
                }
                if (bitMatrix.get(i3, i4) == z2) {
                    iArr[i6] = iArr[i6] + 1;
                    i3 += i5;
                } else {
                    i6++;
                    z2 = !z2;
                }
            } else {
                if (i3 >= i2) {
                    break;
                }
                if (i6 < 8) {
                    break;
                }
                if (bitMatrix.get(i3, i4) == z2) {
                    iArr[i6] = iArr[i6] + 1;
                    i3 += i5;
                } else {
                    i6++;
                    z2 = !z2;
                }
            }
        }
        if (i6 != 8) {
            if (z) {
                i = i2;
            }
            if (i3 != i || i6 != 7) {
                return null;
            }
        }
        return iArr;
    }

    public static int q(int i) {
        return 2 << i;
    }

    public static DetectionResultRowIndicatorColumn r(BitMatrix bitMatrix, BoundingBox boundingBox, ResultPoint resultPoint, boolean z, int i, int i2) {
        DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn = new DetectionResultRowIndicatorColumn(boundingBox, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int x = (int) resultPoint.getX();
            for (int y = (int) resultPoint.getY(); y <= boundingBox.e() && y >= boundingBox.g(); y += i4) {
                Codeword codewordJ = j(bitMatrix, 0, bitMatrix.getWidth(), z, x, y, i, i2);
                if (codewordJ != null) {
                    detectionResultRowIndicatorColumn.f(y, codewordJ);
                    x = z ? codewordJ.d() : codewordJ.b();
                }
            }
            i3++;
        }
        return detectionResultRowIndicatorColumn;
    }

    public static int s(DetectionResult detectionResult, int i, int i2, boolean z) {
        int i3 = z ? 1 : -1;
        int i4 = i - i3;
        Codeword codewordB = t(detectionResult, i4) ? detectionResult.n(i4).b(i2) : null;
        if (codewordB != null) {
            return z ? codewordB.b() : codewordB.d();
        }
        Codeword codewordC = detectionResult.n(i).c(i2);
        if (codewordC != null) {
            return z ? codewordC.d() : codewordC.b();
        }
        if (t(detectionResult, i4)) {
            codewordC = detectionResult.n(i4).c(i2);
        }
        if (codewordC != null) {
            return z ? codewordC.b() : codewordC.d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (!t(detectionResult, i)) {
                BoundingBox boundingBoxM = detectionResult.m();
                return z ? boundingBoxM.f() : boundingBoxM.d();
            }
            for (Codeword codeword : detectionResult.n(i).d()) {
                if (codeword != null) {
                    return (z ? codeword.b() : codeword.d()) + (i3 * i5 * (codeword.b() - codeword.d()));
                }
            }
            i5++;
        }
    }

    public static boolean t(DetectionResult detectionResult, int i) {
        return i >= 0 && i <= detectionResult.j() + 1;
    }

    public static String toString(BarcodeValue[][] barcodeValueArr) {
        Formatter formatter = new Formatter();
        for (int i = 0; i < barcodeValueArr.length; i++) {
            try {
                formatter.format("Row %2d: ", Integer.valueOf(i));
                int i2 = 0;
                while (true) {
                    BarcodeValue[] barcodeValueArr2 = barcodeValueArr[i];
                    if (i2 < barcodeValueArr2.length) {
                        BarcodeValue barcodeValue = barcodeValueArr2[i2];
                        if (barcodeValue.b().length == 0) {
                            formatter.format("        ", null);
                        } else {
                            formatter.format("%4d(%2d)", Integer.valueOf(barcodeValue.b()[0]), barcodeValue.a(barcodeValue.b()[0]));
                        }
                        i2++;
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

    public static DetectionResult u(DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn, DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn2) throws NotFoundException {
        BarcodeMetadata barcodeMetadataK;
        if ((detectionResultRowIndicatorColumn == null && detectionResultRowIndicatorColumn2 == null) || (barcodeMetadataK = k(detectionResultRowIndicatorColumn, detectionResultRowIndicatorColumn2)) == null) {
            return null;
        }
        return new DetectionResult(barcodeMetadataK, BoundingBox.j(a(detectionResultRowIndicatorColumn), a(detectionResultRowIndicatorColumn2)));
    }

    public static void v(int[] iArr, int i) throws FormatException {
        if (iArr.length < 4) {
            throw FormatException.getFormatInstance();
        }
        int i2 = iArr[0];
        if (i2 > iArr.length) {
            throw FormatException.getFormatInstance();
        }
        if (i2 == 0) {
            if (i >= iArr.length) {
                throw FormatException.getFormatInstance();
            }
            iArr[0] = iArr.length - i;
        }
    }
}
