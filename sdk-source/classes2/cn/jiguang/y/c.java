package cn.jiguang.y;

import androidx.media3.extractor.ogg.OggPageHeader;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private byte[] a;
    private int b;
    private int c;

    public c() {
        this(32);
    }

    private void d(int i2) {
        byte[] bArr = this.a;
        int length = bArr.length;
        int i3 = this.b;
        if (length - i3 >= i2) {
            return;
        }
        int length2 = bArr.length * 2;
        if (length2 < i3 + i2) {
            length2 = i3 + i2;
        }
        byte[] bArr2 = new byte[length2];
        System.arraycopy(bArr, 0, bArr2, 0, i3);
        this.a = bArr2;
    }

    public int a() {
        return this.b;
    }

    public void b(int i2) {
        a(i2, 8);
        d(1);
        byte[] bArr = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        bArr[i3] = (byte) (i2 & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public void c(int i2) {
        a(i2, 16);
        d(2);
        byte[] bArr = this.a;
        int i3 = this.b;
        int i4 = i3 + 1;
        this.b = i4;
        bArr[i3] = (byte) ((i2 >>> 8) & OggPageHeader.MAX_SEGMENT_COUNT);
        this.b = i3 + 2;
        bArr[i4] = (byte) (i2 & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public c(int i2) {
        this.a = new byte[i2];
        this.b = 0;
        this.c = -1;
    }

    public void a(int i2) {
        if (i2 > this.b) {
            throw new IllegalArgumentException("cannot jump past end of data");
        }
        this.b = i2;
    }

    public byte[] b() {
        int i2 = this.b;
        byte[] bArr = new byte[i2];
        System.arraycopy(this.a, 0, bArr, 0, i2);
        return bArr;
    }

    public void a(int i2, int i3) {
        a(i2, 16);
        if (i3 > this.b - 2) {
            throw new IllegalArgumentException("cannot write past end of data");
        }
        byte[] bArr = this.a;
        bArr[i3] = (byte) ((i2 >>> 8) & OggPageHeader.MAX_SEGMENT_COUNT);
        bArr[i3 + 1] = (byte) (i2 & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public void a(long j2) {
        a(j2, 32);
        d(4);
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        bArr[i2] = (byte) ((j2 >>> 24) & 255);
        int i4 = i2 + 2;
        this.b = i4;
        bArr[i3] = (byte) ((j2 >>> 16) & 255);
        int i5 = i2 + 3;
        this.b = i5;
        bArr[i4] = (byte) ((j2 >>> 8) & 255);
        this.b = i2 + 4;
        bArr[i5] = (byte) (j2 & 255);
    }

    private void a(long j2, int i2) {
        long j3 = 1 << i2;
        if (j2 < 0 || j2 > j3) {
            throw new IllegalArgumentException(j2 + " out of range for " + i2 + " bit value");
        }
    }

    public void a(byte[] bArr) {
        a(bArr, 0, bArr.length);
    }

    public void a(byte[] bArr, int i2, int i3) {
        d(i3);
        System.arraycopy(bArr, i2, this.a, this.b, i3);
        this.b += i3;
    }
}
