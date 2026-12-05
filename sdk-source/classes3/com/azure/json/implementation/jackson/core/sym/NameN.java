package com.azure.json.implementation.jackson.core.sym;

import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class NameN extends Name {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int[] f;

    public NameN(String str, int i, int i2, int i3, int i4, int i5, int[] iArr, int i6) {
        super(str, i);
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.f = iArr;
        this.e = i6;
    }

    public static NameN construct(String str, int i, int[] iArr, int i2) {
        if (i2 >= 4) {
            return new NameN(str, i, iArr[0], iArr[1], iArr[2], iArr[3], i2 + (-4) > 0 ? Arrays.copyOfRange(iArr, 4, i2) : null, i2);
        }
        throw new IllegalArgumentException();
    }

    public final boolean a(int[] iArr) {
        int i = this.e - 4;
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2 + 4] != this.f[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.azure.json.implementation.jackson.core.sym.Name
    public boolean equals(int i) {
        return false;
    }

    @Override // com.azure.json.implementation.jackson.core.sym.Name
    public boolean equals(int i, int i2) {
        return false;
    }

    @Override // com.azure.json.implementation.jackson.core.sym.Name
    public boolean equals(int i, int i2, int i3) {
        return false;
    }

    @Override // com.azure.json.implementation.jackson.core.sym.Name
    public boolean equals(int[] iArr, int i) {
        if (i != this.e || iArr[0] != this.a || iArr[1] != this.b || iArr[2] != this.c || iArr[3] != this.d) {
            return false;
        }
        switch (i) {
            case 8:
                if (iArr[7] != this.f[3]) {
                    return false;
                }
            case 7:
                if (iArr[6] != this.f[2]) {
                    return false;
                }
            case 6:
                if (iArr[5] != this.f[1]) {
                    return false;
                }
            case 5:
                if (iArr[4] != this.f[0]) {
                    return false;
                }
            case 4:
                return true;
            default:
                return a(iArr);
        }
    }
}
