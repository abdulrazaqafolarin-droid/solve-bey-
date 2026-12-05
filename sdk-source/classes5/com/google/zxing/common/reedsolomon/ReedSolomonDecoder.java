package com.google.zxing.common.reedsolomon;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class ReedSolomonDecoder {
    public final GenericGF a;

    public ReedSolomonDecoder(GenericGF genericGF) {
        this.a = genericGF;
    }

    public final int[] a(GenericGFPoly genericGFPoly) throws ReedSolomonException {
        int iF = genericGFPoly.f();
        if (iF == 1) {
            return new int[]{genericGFPoly.d(1)};
        }
        int[] iArr = new int[iF];
        int i = 0;
        for (int i2 = 1; i2 < this.a.getSize() && i < iF; i2++) {
            if (genericGFPoly.c(i2) == 0) {
                iArr[i] = this.a.f(i2);
                i++;
            }
        }
        if (i == iF) {
            return iArr;
        }
        throw new ReedSolomonException("Error locator degree does not match number of roots");
    }

    public final int[] b(GenericGFPoly genericGFPoly, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int iF = this.a.f(iArr[i]);
            int iH = 1;
            for (int i2 = 0; i2 < length; i2++) {
                if (i != i2) {
                    int iH2 = this.a.h(iArr[i2], iF);
                    iH = this.a.h(iH, (iH2 & 1) == 0 ? iH2 | 1 : iH2 & (-2));
                }
            }
            iArr2[i] = this.a.h(genericGFPoly.c(iF), this.a.f(iH));
            if (this.a.getGeneratorBase() != 0) {
                iArr2[i] = this.a.h(iArr2[i], iF);
            }
        }
        return iArr2;
    }

    public final GenericGFPoly[] c(GenericGFPoly genericGFPoly, GenericGFPoly genericGFPoly2, int i) throws ReedSolomonException {
        if (genericGFPoly.f() < genericGFPoly2.f()) {
            genericGFPoly2 = genericGFPoly;
            genericGFPoly = genericGFPoly2;
        }
        GenericGFPoly genericGFPolyE = this.a.e();
        GenericGFPoly genericGFPolyD = this.a.d();
        do {
            GenericGFPoly genericGFPoly3 = genericGFPoly2;
            genericGFPoly2 = genericGFPoly;
            genericGFPoly = genericGFPoly3;
            GenericGFPoly genericGFPoly4 = genericGFPolyD;
            GenericGFPoly genericGFPoly5 = genericGFPolyE;
            genericGFPolyE = genericGFPoly4;
            if (genericGFPoly.f() * 2 < i) {
                int iD = genericGFPolyE.d(0);
                if (iD == 0) {
                    throw new ReedSolomonException("sigmaTilde(0) was zero");
                }
                int iF = this.a.f(iD);
                return new GenericGFPoly[]{genericGFPolyE.h(iF), genericGFPoly.h(iF)};
            }
            if (genericGFPoly.g()) {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
            GenericGFPoly genericGFPolyE2 = this.a.e();
            int iF2 = this.a.f(genericGFPoly.d(genericGFPoly.f()));
            while (genericGFPoly2.f() >= genericGFPoly.f() && !genericGFPoly2.g()) {
                int iF3 = genericGFPoly2.f() - genericGFPoly.f();
                int iH = this.a.h(genericGFPoly2.d(genericGFPoly2.f()), iF2);
                genericGFPolyE2 = genericGFPolyE2.a(this.a.b(iF3, iH));
                genericGFPoly2 = genericGFPoly2.a(genericGFPoly.j(iF3, iH));
            }
            genericGFPolyD = genericGFPolyE2.i(genericGFPolyE).a(genericGFPoly5);
        } while (genericGFPoly2.f() < genericGFPoly.f());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + genericGFPoly2 + ", rLast: " + genericGFPoly);
    }

    public void decode(int[] iArr, int i) throws ReedSolomonException {
        decodeWithECCount(iArr, i);
    }

    public int decodeWithECCount(int[] iArr, int i) throws ReedSolomonException {
        GenericGFPoly genericGFPoly = new GenericGFPoly(this.a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            GenericGF genericGF = this.a;
            int iC = genericGFPoly.c(genericGF.c(genericGF.getGeneratorBase() + i2));
            iArr2[(i - 1) - i2] = iC;
            if (iC != 0) {
                z = false;
            }
        }
        if (z) {
            return 0;
        }
        GenericGFPoly[] genericGFPolyArrC = c(this.a.b(i, 1), new GenericGFPoly(this.a, iArr2), i);
        GenericGFPoly genericGFPoly2 = genericGFPolyArrC[0];
        GenericGFPoly genericGFPoly3 = genericGFPolyArrC[1];
        int[] iArrA = a(genericGFPoly2);
        int[] iArrB = b(genericGFPoly3, iArrA);
        for (int i3 = 0; i3 < iArrA.length; i3++) {
            int length = (iArr.length - 1) - this.a.g(iArrA[i3]);
            if (length < 0) {
                throw new ReedSolomonException("Bad error location");
            }
            iArr[length] = GenericGF.a(iArr[length], iArrB[i3]);
        }
        return iArrA.length;
    }
}
