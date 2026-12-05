package com.google.zxing.datamatrix.decoder;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class DataBlock {
    public final int a;
    public final byte[] b;

    public DataBlock(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    public static DataBlock[] b(byte[] bArr, Version version) {
        Version.ECBlocks eCBlocksB = version.b();
        Version.ECB[] ecbArrA = eCBlocksB.a();
        int iA = 0;
        for (Version.ECB ecb : ecbArrA) {
            iA += ecb.a();
        }
        DataBlock[] dataBlockArr = new DataBlock[iA];
        int i = 0;
        for (Version.ECB ecb2 : ecbArrA) {
            int i2 = 0;
            while (i2 < ecb2.a()) {
                int iB = ecb2.b();
                dataBlockArr[i] = new DataBlock(iB, new byte[eCBlocksB.b() + iB]);
                i2++;
                i++;
            }
        }
        int length = dataBlockArr[0].b.length - eCBlocksB.b();
        int i3 = length - 1;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = 0;
            while (i6 < i) {
                dataBlockArr[i6].b[i5] = bArr[i4];
                i6++;
                i4++;
            }
        }
        boolean z = version.getVersionNumber() == 24;
        int i7 = z ? 8 : i;
        int i8 = 0;
        while (i8 < i7) {
            dataBlockArr[i8].b[i3] = bArr[i4];
            i8++;
            i4++;
        }
        int length2 = dataBlockArr[0].b.length;
        while (length < length2) {
            int i9 = 0;
            while (i9 < i) {
                int i10 = z ? (i9 + 8) % i : i9;
                dataBlockArr[i10].b[(!z || i10 <= 7) ? length : length - 1] = bArr[i4];
                i9++;
                i4++;
            }
            length++;
        }
        if (i4 == bArr.length) {
            return dataBlockArr;
        }
        throw new IllegalArgumentException();
    }

    public byte[] a() {
        return this.b;
    }

    public int c() {
        return this.a;
    }
}
