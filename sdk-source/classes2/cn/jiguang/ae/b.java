package cn.jiguang.ae;

import androidx.media3.extractor.ogg.OggPageHeader;
import cn.jiguang.ar.u;
import cn.jiguang.r.f;
import java.math.BigInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private static final BigInteger d = BigInteger.ONE.shiftLeft(64);
    private byte[] a;
    private int b;
    private int c;

    public b() {
        this(32);
    }

    private void c(int i2) {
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
        b(i2, 16);
        c(2);
        byte[] bArr = this.a;
        int i3 = this.b;
        int i4 = i3 + 1;
        this.b = i4;
        bArr[i3] = (byte) ((i2 >>> 8) & OggPageHeader.MAX_SEGMENT_COUNT);
        this.b = i3 + 2;
        bArr[i4] = (byte) (i2 & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public b(int i2) {
        this.a = new byte[i2];
        this.b = 0;
        this.c = -1;
    }

    public void a(int i2) {
        b(i2, 8);
        c(1);
        byte[] bArr = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        bArr[i3] = (byte) (i2 & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public void b(int i2, int i3) {
        b(i2, 16);
        if (i3 > this.b - 2) {
            throw new IllegalArgumentException("cannot write past end of data");
        }
        byte[] bArr = this.a;
        bArr[i3] = (byte) ((i2 >>> 8) & OggPageHeader.MAX_SEGMENT_COUNT);
        bArr[i3 + 1] = (byte) (i2 & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public void a(int i2, int i3) {
        b(i2, 8);
        if (i3 > this.b - 1) {
            throw new IllegalArgumentException("cannot write past end of data");
        }
        this.a[i3] = (byte) (i2 & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public void b(long j2) {
        c(8);
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        bArr[i2] = (byte) ((j2 >>> 56) & 255);
        int i4 = i2 + 2;
        this.b = i4;
        bArr[i3] = (byte) ((j2 >>> 48) & 255);
        int i5 = i2 + 3;
        this.b = i5;
        bArr[i4] = (byte) ((j2 >>> 40) & 255);
        int i6 = i2 + 4;
        this.b = i6;
        bArr[i5] = (byte) ((j2 >>> 32) & 255);
        int i7 = i2 + 5;
        this.b = i7;
        bArr[i6] = (byte) ((j2 >>> 24) & 255);
        int i8 = i2 + 6;
        this.b = i8;
        bArr[i7] = (byte) ((j2 >>> 16) & 255);
        int i9 = i2 + 7;
        this.b = i9;
        bArr[i8] = (byte) ((j2 >>> 8) & 255);
        this.b = i2 + 8;
        bArr[i9] = (byte) (j2 & 255);
    }

    private void b(long j2, int i2) {
        long j3 = 1 << i2;
        if (j2 < 0 || j2 > j3) {
            f.i("Outputer", j2 + " out of range for " + i2 + " bit value max:" + j3);
        }
    }

    public void a(long j2) {
        b(j2, 32);
        c(4);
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

    public void a(long j2, int i2) {
        b(j2, 32);
        if (i2 > this.b - 4) {
            throw new IllegalArgumentException("cannot write past end of data");
        }
        byte[] bArr = this.a;
        bArr[i2] = (byte) ((j2 >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((j2 >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((j2 >>> 8) & 255);
        bArr[i2 + 3] = (byte) (j2 & 255);
    }

    public void b(byte[] bArr) {
        b(bArr.length);
        a(bArr, 0, bArr.length);
    }

    public void a(String str) {
        byte[] bArrJ = u.j(str);
        b(bArrJ.length);
        a(bArrJ, 0, bArrJ.length);
    }

    public byte[] b() {
        int i2 = this.b;
        byte[] bArr = new byte[i2];
        System.arraycopy(this.a, 0, bArr, 0, i2);
        return bArr;
    }

    public void a(byte[] bArr) {
        a(bArr, 0, bArr.length);
    }

    public void a(byte[] bArr, int i2, int i3) {
        c(i3);
        System.arraycopy(bArr, i2, this.a, this.b, i3);
        this.b += i3;
    }
}
