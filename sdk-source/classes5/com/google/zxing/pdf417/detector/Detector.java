package com.google.zxing.pdf417.detector;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class Detector {
    public static final int[] a = {0, 4, 1, 5};
    public static final int[] b = {6, 2, 7, 3};
    public static final int[] c = {8, 1, 1, 1, 1, 1, 1, 3};
    public static final int[] d = {7, 1, 1, 3, 1, 1, 1, 2, 1};
    public static final int[] e = {0, 180, 270, 90};

    public static BitMatrix a(BitMatrix bitMatrix, int i) {
        if (i % 360 == 0) {
            return bitMatrix;
        }
        BitMatrix bitMatrixM100clone = bitMatrix.m100clone();
        bitMatrixM100clone.rotate(i);
        return bitMatrixM100clone;
    }

    public static void b(ResultPoint[] resultPointArr, ResultPoint[] resultPointArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            resultPointArr[iArr[i]] = resultPointArr2[i];
        }
    }

    public static List<ResultPoint[]> c(boolean z, BitMatrix bitMatrix) {
        int x;
        float y;
        ArrayList<ResultPoint[]> arrayList = new ArrayList();
        int iMax = 0;
        int i = 0;
        loop0: while (true) {
            int i2 = i;
            while (iMax < bitMatrix.getHeight()) {
                ResultPoint[] resultPointArrF = f(bitMatrix, iMax, i);
                if (resultPointArrF[0] == null && resultPointArrF[3] == null) {
                    if (i2 == 0) {
                        break;
                    }
                    for (ResultPoint[] resultPointArr : arrayList) {
                        ResultPoint resultPoint = resultPointArr[1];
                        if (resultPoint != null) {
                            iMax = (int) Math.max(iMax, resultPoint.getY());
                        }
                        ResultPoint resultPoint2 = resultPointArr[3];
                        if (resultPoint2 != null) {
                            iMax = Math.max(iMax, (int) resultPoint2.getY());
                        }
                    }
                    iMax += 5;
                    i = 0;
                } else {
                    arrayList.add(resultPointArrF);
                    if (!z) {
                        break loop0;
                    }
                    ResultPoint resultPoint3 = resultPointArrF[2];
                    if (resultPoint3 != null) {
                        x = (int) resultPoint3.getX();
                        y = resultPointArrF[2].getY();
                    } else {
                        x = (int) resultPointArrF[4].getX();
                        y = resultPointArrF[4].getY();
                    }
                    iMax = (int) y;
                    i = x;
                    i2 = 1;
                }
            }
            break loop0;
        }
        return arrayList;
    }

    public static int[] d(BitMatrix bitMatrix, int i, int i2, int i3, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (bitMatrix.get(i, i2) && i > 0) {
            int i5 = i4 + 1;
            if (i4 >= 3) {
                break;
            }
            i--;
            i4 = i5;
        }
        int length = iArr.length;
        int i6 = i;
        int i7 = 0;
        boolean z = false;
        while (i < i3) {
            if (bitMatrix.get(i, i2) != z) {
                iArr2[i7] = iArr2[i7] + 1;
            } else {
                if (i7 != length - 1) {
                    i7++;
                } else {
                    if (g(iArr2, iArr) < 0.42f) {
                        return new int[]{i6, i};
                    }
                    i6 += iArr2[0] + iArr2[1];
                    int i8 = i7 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i8);
                    iArr2[i8] = 0;
                    iArr2[i7] = 0;
                    i7--;
                }
                iArr2[i7] = 1;
                z = !z;
            }
            i++;
        }
        if (i7 != length - 1 || g(iArr2, iArr) >= 0.42f) {
            return null;
        }
        return new int[]{i6, i - 1};
    }

    public static PDF417DetectorResult detect(BinaryBitmap binaryBitmap, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException {
        BitMatrix blackMatrix = binaryBitmap.getBlackMatrix();
        for (int i : e) {
            BitMatrix bitMatrixA = a(blackMatrix, i);
            List<ResultPoint[]> listC = c(z, bitMatrixA);
            if (!listC.isEmpty()) {
                return new PDF417DetectorResult(bitMatrixA, listC, i);
            }
        }
        return new PDF417DetectorResult(blackMatrix, new ArrayList(), 0);
    }

    public static ResultPoint[] e(BitMatrix bitMatrix, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        boolean z;
        int i6;
        ResultPoint[] resultPointArr = new ResultPoint[4];
        int[] iArr2 = new int[iArr.length];
        int i7 = i3;
        while (true) {
            if (i7 >= i) {
                z = false;
                break;
            }
            int[] iArrD = d(bitMatrix, i4, i7, i2, iArr, iArr2);
            if (iArrD != null) {
                int i8 = i7;
                int[] iArr3 = iArrD;
                while (i8 > 0) {
                    int i9 = i8 - 1;
                    int[] iArrD2 = d(bitMatrix, i4, i9, i2, iArr, iArr2);
                    if (iArrD2 == null) {
                        break;
                    }
                    iArr3 = iArrD2;
                    i8 = i9;
                }
                float f = i8;
                resultPointArr[0] = new ResultPoint(iArr3[0], f);
                resultPointArr[1] = new ResultPoint(iArr3[1], f);
                z = true;
                i7 = i8;
                break;
            }
            i7 += 5;
        }
        int i10 = i7 + 1;
        if (z) {
            int[] iArr4 = {(int) resultPointArr[0].getX(), (int) resultPointArr[1].getX()};
            int i11 = i10;
            int i12 = 0;
            while (true) {
                if (i11 >= i) {
                    i6 = i12;
                    break;
                }
                i6 = i12;
                int[] iArrD3 = d(bitMatrix, iArr4[0], i11, i2, iArr, iArr2);
                if (iArrD3 != null && Math.abs(iArr4[0] - iArrD3[0]) < 5 && Math.abs(iArr4[1] - iArrD3[1]) < 5) {
                    iArr4 = iArrD3;
                    i12 = 0;
                } else {
                    if (i6 > 25) {
                        break;
                    }
                    i12 = i6 + 1;
                }
                i11++;
            }
            i10 = i11 - (i6 + 1);
            float f2 = i10;
            resultPointArr[2] = new ResultPoint(iArr4[0], f2);
            resultPointArr[3] = new ResultPoint(iArr4[1], f2);
        }
        if (i10 - i7 < i5) {
            Arrays.fill(resultPointArr, (Object) null);
        }
        return resultPointArr;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x004a A[PHI: r12 r13
  0x004a: PHI (r12v1 int) = (r12v0 int), (r12v6 int) binds: [B:3:0x0022, B:5:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x004a: PHI (r13v1 int) = (r13v0 int), (r13v2 int) binds: [B:3:0x0022, B:5:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    public static ResultPoint[] f(BitMatrix bitMatrix, int i, int i2) {
        int i3;
        int i4;
        int iMax;
        int height = bitMatrix.getHeight();
        int width = bitMatrix.getWidth();
        ResultPoint[] resultPointArr = new ResultPoint[8];
        b(resultPointArr, e(bitMatrix, height, width, i, i2, 10, c), a);
        ResultPoint resultPoint = resultPointArr[4];
        if (resultPoint != null) {
            i2 = (int) resultPoint.getX();
            i = (int) resultPointArr[4].getY();
            ResultPoint resultPoint2 = resultPointArr[5];
            if (resultPoint2 != null) {
                i3 = i;
                i4 = i2;
                iMax = (int) Math.max((((int) resultPoint2.getY()) - i) * 0.5f, 10.0f);
            } else {
                i3 = i;
                i4 = i2;
                iMax = 10;
            }
        } else {
            i3 = i;
            i4 = i2;
            iMax = 10;
        }
        b(resultPointArr, e(bitMatrix, height, width, i3, i4, iMax, d), b);
        return resultPointArr;
    }

    public static float g(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f = i;
        float f2 = f / i2;
        float f3 = 0.8f * f2;
        float f4 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            float f5 = iArr2[i4] * f2;
            float f6 = i5;
            float f7 = f6 > f5 ? f6 - f5 : f5 - f6;
            if (f7 > f3) {
                return Float.POSITIVE_INFINITY;
            }
            f4 += f7;
        }
        return f4 / f;
    }
}
