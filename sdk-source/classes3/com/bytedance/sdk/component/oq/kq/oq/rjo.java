package com.bytedance.sdk.component.oq.kq.oq;

import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
final class rjo extends fou {
    final transient byte[][] rjo;
    final transient int[] syt;

    public rjo(kq kqVar, int i) {
        super(null);
        dgq.kq(kqVar.oq, 0L, i);
        csi csiVar = kqVar.kq;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = csiVar.bob;
            int i6 = csiVar.oq;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            csiVar = csiVar.rhi;
        }
        this.rjo = new byte[i4][];
        this.syt = new int[i4 * 2];
        csi csiVar2 = kqVar.kq;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.rjo;
            bArr[i7] = csiVar2.kq;
            int i8 = csiVar2.bob;
            int i9 = csiVar2.oq;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.syt;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            csiVar2.fou = true;
            i7++;
            csiVar2 = csiVar2.rhi;
        }
    }

    private fou csi() {
        return new fou(fou());
    }

    @Override // com.bytedance.sdk.component.oq.kq.oq.fou
    public int bob() {
        return this.syt[this.rjo.length - 1];
    }

    @Override // com.bytedance.sdk.component.oq.kq.oq.fou
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fou) {
            fou fouVar = (fou) obj;
            if (fouVar.bob() == bob() && kq(0, fouVar, 0, bob())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.oq.kq.oq.fou
    public byte[] fou() {
        int[] iArr = this.syt;
        byte[][] bArr = this.rjo;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.syt;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.rjo[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.bytedance.sdk.component.oq.kq.oq.fou
    public int hashCode() {
        int i = this.csi;
        if (i != 0) {
            return i;
        }
        int length = this.rjo.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.rjo[i2];
            int[] iArr = this.syt;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.csi = i3;
        return i3;
    }

    @Override // com.bytedance.sdk.component.oq.kq.oq.fou
    public String kq() {
        return csi().kq();
    }

    @Override // com.bytedance.sdk.component.oq.kq.oq.fou
    public String oq() {
        return csi().oq();
    }

    @Override // com.bytedance.sdk.component.oq.kq.oq.fou
    public String toString() {
        return csi().toString();
    }

    private int oq(int i) {
        int iBinarySearch = Arrays.binarySearch(this.syt, 0, this.rjo.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.bytedance.sdk.component.oq.kq.oq.fou
    public fou kq(int i, int i2) {
        return csi().kq(i, i2);
    }

    @Override // com.bytedance.sdk.component.oq.kq.oq.fou
    public byte kq(int i) {
        dgq.kq(this.syt[this.rjo.length - 1], i, 1L);
        int iOq = oq(i);
        int i2 = iOq == 0 ? 0 : this.syt[iOq - 1];
        int[] iArr = this.syt;
        byte[][] bArr = this.rjo;
        return bArr[iOq][(i - i2) + iArr[bArr.length + iOq]];
    }

    @Override // com.bytedance.sdk.component.oq.kq.oq.fou
    public boolean kq(int i, fou fouVar, int i2, int i3) {
        if (i < 0 || i > bob() - i3) {
            return false;
        }
        int iOq = oq(i);
        while (i3 > 0) {
            int i4 = iOq == 0 ? 0 : this.syt[iOq - 1];
            int iMin = Math.min(i3, ((this.syt[iOq] - i4) + i4) - i);
            int[] iArr = this.syt;
            byte[][] bArr = this.rjo;
            if (!fouVar.kq(i2, bArr[iOq], (i - i4) + iArr[bArr.length + iOq], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iOq++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.oq.kq.oq.fou
    public boolean kq(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > bob() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iOq = oq(i);
        while (i3 > 0) {
            int i4 = iOq == 0 ? 0 : this.syt[iOq - 1];
            int iMin = Math.min(i3, ((this.syt[iOq] - i4) + i4) - i);
            int[] iArr = this.syt;
            byte[][] bArr2 = this.rjo;
            if (!dgq.kq(bArr2[iOq], (i - i4) + iArr[bArr2.length + iOq], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iOq++;
        }
        return true;
    }
}
