package com.google.zxing.datamatrix.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.common.GridSampler;
import com.google.zxing.common.detector.WhiteRectangleDetector;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class Detector {
    public final BitMatrix a;
    public final WhiteRectangleDetector b;

    public Detector(BitMatrix bitMatrix) throws NotFoundException {
        this.a = bitMatrix;
        this.b = new WhiteRectangleDetector(bitMatrix);
    }

    public static ResultPoint e(ResultPoint resultPoint, float f, float f2) {
        float x = resultPoint.getX();
        float y = resultPoint.getY();
        return new ResultPoint(x < f ? x - 1.0f : x + 1.0f, y < f2 ? y - 1.0f : y + 1.0f);
    }

    public static BitMatrix f(BitMatrix bitMatrix, ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3, ResultPoint resultPoint4, int i, int i2) throws NotFoundException {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return GridSampler.getInstance().sampleGrid(bitMatrix, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, resultPoint.getX(), resultPoint.getY(), resultPoint4.getX(), resultPoint4.getY(), resultPoint3.getX(), resultPoint3.getY(), resultPoint2.getX(), resultPoint2.getY());
    }

    public static ResultPoint g(ResultPoint resultPoint, ResultPoint resultPoint2, int i) {
        float f = i + 1;
        return new ResultPoint(resultPoint.getX() + ((resultPoint2.getX() - resultPoint.getX()) / f), resultPoint.getY() + ((resultPoint2.getY() - resultPoint.getY()) / f));
    }

    public final ResultPoint a(ResultPoint[] resultPointArr) {
        ResultPoint resultPoint = resultPointArr[0];
        ResultPoint resultPoint2 = resultPointArr[1];
        ResultPoint resultPoint3 = resultPointArr[2];
        ResultPoint resultPoint4 = resultPointArr[3];
        int i = i(resultPoint, resultPoint4);
        ResultPoint resultPointG = g(resultPoint, resultPoint2, (i(resultPoint2, resultPoint4) + 1) * 4);
        ResultPoint resultPointG2 = g(resultPoint3, resultPoint2, (i + 1) * 4);
        int i2 = i(resultPointG, resultPoint4);
        int i3 = i(resultPointG2, resultPoint4);
        float f = i2 + 1;
        ResultPoint resultPoint5 = new ResultPoint(resultPoint4.getX() + ((resultPoint3.getX() - resultPoint2.getX()) / f), resultPoint4.getY() + ((resultPoint3.getY() - resultPoint2.getY()) / f));
        float f2 = i3 + 1;
        ResultPoint resultPoint6 = new ResultPoint(resultPoint4.getX() + ((resultPoint.getX() - resultPoint2.getX()) / f2), resultPoint4.getY() + ((resultPoint.getY() - resultPoint2.getY()) / f2));
        if (d(resultPoint5)) {
            return (d(resultPoint6) && i(resultPointG, resultPoint5) + i(resultPointG2, resultPoint5) <= i(resultPointG, resultPoint6) + i(resultPointG2, resultPoint6)) ? resultPoint6 : resultPoint5;
        }
        if (d(resultPoint6)) {
            return resultPoint6;
        }
        return null;
    }

    public final ResultPoint[] b(ResultPoint[] resultPointArr) {
        ResultPoint resultPoint = resultPointArr[0];
        ResultPoint resultPoint2 = resultPointArr[1];
        ResultPoint resultPoint3 = resultPointArr[3];
        ResultPoint resultPoint4 = resultPointArr[2];
        int i = i(resultPoint, resultPoint2);
        int i2 = i(resultPoint2, resultPoint3);
        int i3 = i(resultPoint3, resultPoint4);
        int i4 = i(resultPoint4, resultPoint);
        ResultPoint[] resultPointArr2 = {resultPoint4, resultPoint, resultPoint2, resultPoint3};
        if (i > i2) {
            resultPointArr2[0] = resultPoint;
            resultPointArr2[1] = resultPoint2;
            resultPointArr2[2] = resultPoint3;
            resultPointArr2[3] = resultPoint4;
            i = i2;
        }
        if (i > i3) {
            resultPointArr2[0] = resultPoint2;
            resultPointArr2[1] = resultPoint3;
            resultPointArr2[2] = resultPoint4;
            resultPointArr2[3] = resultPoint;
        } else {
            i3 = i;
        }
        if (i3 > i4) {
            resultPointArr2[0] = resultPoint3;
            resultPointArr2[1] = resultPoint4;
            resultPointArr2[2] = resultPoint;
            resultPointArr2[3] = resultPoint2;
        }
        return resultPointArr2;
    }

    public final ResultPoint[] c(ResultPoint[] resultPointArr) {
        ResultPoint resultPoint = resultPointArr[0];
        ResultPoint resultPoint2 = resultPointArr[1];
        ResultPoint resultPoint3 = resultPointArr[2];
        ResultPoint resultPoint4 = resultPointArr[3];
        int i = (i(resultPoint, resultPoint4) + 1) * 4;
        if (i(g(resultPoint2, resultPoint3, i), resultPoint) < i(g(resultPoint3, resultPoint2, i), resultPoint4)) {
            resultPointArr[0] = resultPoint;
            resultPointArr[1] = resultPoint2;
            resultPointArr[2] = resultPoint3;
            resultPointArr[3] = resultPoint4;
        } else {
            resultPointArr[0] = resultPoint2;
            resultPointArr[1] = resultPoint3;
            resultPointArr[2] = resultPoint4;
            resultPointArr[3] = resultPoint;
        }
        return resultPointArr;
    }

    public final boolean d(ResultPoint resultPoint) {
        return resultPoint.getX() >= 0.0f && resultPoint.getX() <= ((float) (this.a.getWidth() - 1)) && resultPoint.getY() > 0.0f && resultPoint.getY() <= ((float) (this.a.getHeight() - 1));
    }

    public DetectorResult detect() throws NotFoundException {
        int iMax;
        int i;
        ResultPoint[] resultPointArrC = c(b(this.b.detect()));
        ResultPoint resultPointA = a(resultPointArrC);
        resultPointArrC[3] = resultPointA;
        if (resultPointA == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        ResultPoint[] resultPointArrH = h(resultPointArrC);
        ResultPoint resultPoint = resultPointArrH[0];
        ResultPoint resultPoint2 = resultPointArrH[1];
        ResultPoint resultPoint3 = resultPointArrH[2];
        ResultPoint resultPoint4 = resultPointArrH[3];
        int i2 = i(resultPoint, resultPoint4);
        int i3 = i2 + 1;
        int i4 = i(resultPoint3, resultPoint4);
        int i5 = i4 + 1;
        if ((i3 & 1) == 1) {
            i3 = i2 + 2;
        }
        if ((i5 & 1) == 1) {
            i5 = i4 + 2;
        }
        if (i3 * 4 >= i5 * 6 || i5 * 4 >= i3 * 6) {
            iMax = i3;
            i = i5;
        } else {
            iMax = Math.max(i3, i5);
            i = iMax;
        }
        return new DetectorResult(f(this.a, resultPoint, resultPoint2, resultPoint3, resultPoint4, iMax, i), new ResultPoint[]{resultPoint, resultPoint2, resultPoint3, resultPoint4});
    }

    public final ResultPoint[] h(ResultPoint[] resultPointArr) {
        ResultPoint resultPoint = resultPointArr[0];
        ResultPoint resultPoint2 = resultPointArr[1];
        ResultPoint resultPoint3 = resultPointArr[2];
        ResultPoint resultPoint4 = resultPointArr[3];
        int i = i(resultPoint, resultPoint4) + 1;
        ResultPoint resultPointG = g(resultPoint, resultPoint2, (i(resultPoint3, resultPoint4) + 1) * 4);
        ResultPoint resultPointG2 = g(resultPoint3, resultPoint2, i * 4);
        int i2 = i(resultPointG, resultPoint4);
        int i3 = i2 + 1;
        int i4 = i(resultPointG2, resultPoint4);
        int i5 = i4 + 1;
        if ((i3 & 1) == 1) {
            i3 = i2 + 2;
        }
        if ((i5 & 1) == 1) {
            i5 = i4 + 2;
        }
        float x = (((resultPoint.getX() + resultPoint2.getX()) + resultPoint3.getX()) + resultPoint4.getX()) / 4.0f;
        float y = (((resultPoint.getY() + resultPoint2.getY()) + resultPoint3.getY()) + resultPoint4.getY()) / 4.0f;
        ResultPoint resultPointE = e(resultPoint, x, y);
        ResultPoint resultPointE2 = e(resultPoint2, x, y);
        ResultPoint resultPointE3 = e(resultPoint3, x, y);
        ResultPoint resultPointE4 = e(resultPoint4, x, y);
        int i6 = i5 * 4;
        int i7 = i3 * 4;
        return new ResultPoint[]{g(g(resultPointE, resultPointE2, i6), resultPointE4, i7), g(g(resultPointE2, resultPointE, i6), resultPointE3, i7), g(g(resultPointE3, resultPointE4, i6), resultPointE2, i7), g(g(resultPointE4, resultPointE3, i6), resultPointE, i7)};
    }

    public final int i(ResultPoint resultPoint, ResultPoint resultPoint2) {
        int x = (int) resultPoint.getX();
        int y = (int) resultPoint.getY();
        int x2 = (int) resultPoint2.getX();
        int iMin = Math.min(this.a.getHeight() - 1, (int) resultPoint2.getY());
        int i = 0;
        boolean z = Math.abs(iMin - y) > Math.abs(x2 - x);
        if (z) {
            y = x;
            x = y;
            iMin = x2;
            x2 = iMin;
        }
        int iAbs = Math.abs(x2 - x);
        int iAbs2 = Math.abs(iMin - y);
        int i2 = (-iAbs) / 2;
        int i3 = y < iMin ? 1 : -1;
        int i4 = x >= x2 ? -1 : 1;
        boolean z2 = this.a.get(z ? y : x, z ? x : y);
        while (x != x2) {
            boolean z3 = this.a.get(z ? y : x, z ? x : y);
            if (z3 != z2) {
                i++;
                z2 = z3;
            }
            i2 += iAbs2;
            if (i2 > 0) {
                if (y == iMin) {
                    break;
                }
                y += i3;
                i2 -= iAbs;
            }
            x += i4;
        }
        return i;
    }
}
