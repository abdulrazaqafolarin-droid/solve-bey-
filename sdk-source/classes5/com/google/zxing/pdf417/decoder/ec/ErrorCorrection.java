package com.google.zxing.pdf417.decoder.ec;

import com.google.zxing.ChecksumException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class ErrorCorrection {
    public final ModulusGF a = ModulusGF.PDF417_GF;

    public final int[] a(ModulusPoly modulusPoly) throws ChecksumException {
        int iD = modulusPoly.d();
        int[] iArr = new int[iD];
        int i = 0;
        for (int i2 = 1; i2 < this.a.e() && i < iD; i2++) {
            if (modulusPoly.b(i2) == 0) {
                iArr[i] = this.a.g(i2);
                i++;
            }
        }
        if (i == iD) {
            return iArr;
        }
        throw ChecksumException.getChecksumInstance();
    }

    public final int[] b(ModulusPoly modulusPoly, ModulusPoly modulusPoly2, int[] iArr) {
        int iD = modulusPoly2.d();
        if (iD < 1) {
            return new int[0];
        }
        int[] iArr2 = new int[iD];
        for (int i = 1; i <= iD; i++) {
            iArr2[iD - i] = this.a.i(i, modulusPoly2.c(i));
        }
        ModulusPoly modulusPoly3 = new ModulusPoly(this.a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int iG = this.a.g(iArr[i2]);
            iArr3[i2] = this.a.i(this.a.j(0, modulusPoly.b(iG)), this.a.g(modulusPoly3.b(iG)));
        }
        return iArr3;
    }

    public final ModulusPoly[] c(ModulusPoly modulusPoly, ModulusPoly modulusPoly2, int i) throws ChecksumException {
        if (modulusPoly.d() < modulusPoly2.d()) {
            modulusPoly2 = modulusPoly;
            modulusPoly = modulusPoly2;
        }
        ModulusPoly modulusPolyF = this.a.f();
        ModulusPoly modulusPolyD = this.a.d();
        while (true) {
            ModulusPoly modulusPoly3 = modulusPoly2;
            modulusPoly2 = modulusPoly;
            modulusPoly = modulusPoly3;
            ModulusPoly modulusPoly4 = modulusPolyD;
            ModulusPoly modulusPoly5 = modulusPolyF;
            modulusPolyF = modulusPoly4;
            if (modulusPoly.d() < i / 2) {
                int iC = modulusPolyF.c(0);
                if (iC == 0) {
                    throw ChecksumException.getChecksumInstance();
                }
                int iG = this.a.g(iC);
                return new ModulusPoly[]{modulusPolyF.f(iG), modulusPoly.f(iG)};
            }
            if (modulusPoly.e()) {
                throw ChecksumException.getChecksumInstance();
            }
            ModulusPoly modulusPolyF2 = this.a.f();
            int iG2 = this.a.g(modulusPoly.c(modulusPoly.d()));
            while (modulusPoly2.d() >= modulusPoly.d() && !modulusPoly2.e()) {
                int iD = modulusPoly2.d() - modulusPoly.d();
                int i2 = this.a.i(modulusPoly2.c(modulusPoly2.d()), iG2);
                modulusPolyF2 = modulusPolyF2.a(this.a.b(iD, i2));
                modulusPoly2 = modulusPoly2.j(modulusPoly.h(iD, i2));
            }
            modulusPolyD = modulusPolyF2.g(modulusPolyF).j(modulusPoly5).i();
        }
    }

    public int decode(int[] iArr, int i, int[] iArr2) throws ChecksumException {
        ModulusPoly modulusPoly = new ModulusPoly(this.a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int iB = modulusPoly.b(this.a.c(i2));
            iArr3[i - i2] = iB;
            if (iB != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        ModulusPoly modulusPolyD = this.a.d();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int iC = this.a.c((iArr.length - 1) - i3);
                ModulusGF modulusGF = this.a;
                modulusPolyD = modulusPolyD.g(new ModulusPoly(modulusGF, new int[]{modulusGF.j(0, iC), 1}));
            }
        }
        ModulusPoly[] modulusPolyArrC = c(this.a.b(i, 1), new ModulusPoly(this.a, iArr3), i);
        ModulusPoly modulusPoly2 = modulusPolyArrC[0];
        ModulusPoly modulusPoly3 = modulusPolyArrC[1];
        int[] iArrA = a(modulusPoly2);
        int[] iArrB = b(modulusPoly3, modulusPoly2, iArrA);
        for (int i4 = 0; i4 < iArrA.length; i4++) {
            int length = (iArr.length - 1) - this.a.h(iArrA[i4]);
            if (length < 0) {
                throw ChecksumException.getChecksumInstance();
            }
            iArr[length] = this.a.j(iArr[length], iArrB[i4]);
        }
        return iArrA.length;
    }
}
