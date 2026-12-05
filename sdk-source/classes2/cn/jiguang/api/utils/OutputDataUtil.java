package cn.jiguang.api.utils;

import androidx.media3.extractor.ogg.OggPageHeader;
import cn.jiguang.ap.d;
import java.math.BigInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class OutputDataUtil {
    private static final String TAG = "OutputDataUtil";
    private static final BigInteger TWO_64 = BigInteger.ONE.shiftLeft(64);
    private byte[] array;
    private int pos;
    private int saved_pos;

    public OutputDataUtil() {
        this(32);
    }

    private void check(long j2, int i2) {
        long j3 = 1 << i2;
        if (j2 < 0 || j2 > j3) {
            d.c(TAG, j2 + " out of range for " + i2 + " bit value max:" + j3);
        }
    }

    public static int encodeZigZag32(int i2) {
        return (i2 >> 31) ^ (i2 << 1);
    }

    public static long encodeZigZag64(long j2) {
        return (j2 >> 63) ^ (j2 << 1);
    }

    private void need(int i2) {
        byte[] bArr = this.array;
        int length = bArr.length;
        int i3 = this.pos;
        if (length - i3 >= i2) {
            return;
        }
        int length2 = bArr.length * 2;
        if (length2 < i3 + i2) {
            length2 = i3 + i2;
        }
        byte[] bArr2 = new byte[length2];
        System.arraycopy(bArr, 0, bArr2, 0, i3);
        this.array = bArr2;
    }

    public int current() {
        return this.pos;
    }

    public void jump(int i2) {
        if (i2 > this.pos) {
            throw new IllegalArgumentException("cannot jump past end of data");
        }
        this.pos = i2;
    }

    public void restore() {
        int i2 = this.saved_pos;
        if (i2 < 0) {
            throw new IllegalStateException("no previous state");
        }
        this.pos = i2;
        this.saved_pos = -1;
    }

    public void save() {
        this.saved_pos = this.pos;
    }

    public byte[] toByteArray() {
        int i2 = this.pos;
        byte[] bArr = new byte[i2];
        System.arraycopy(this.array, 0, bArr, 0, i2);
        return bArr;
    }

    public void writeByteArray(byte[] bArr) {
        writeByteArray(bArr, 0, bArr.length);
    }

    public void writeByteArrayincludeLength(byte[] bArr) {
        writeU16(bArr.length);
        writeByteArray(bArr, 0, bArr.length);
    }

    public void writeCountedString(byte[] bArr) {
        if (bArr.length > 255) {
            throw new IllegalArgumentException("Invalid counted string");
        }
        need(bArr.length + 1);
        byte[] bArr2 = this.array;
        int i2 = this.pos;
        this.pos = i2 + 1;
        bArr2[i2] = (byte) (255 & bArr.length);
        writeByteArray(bArr, 0, bArr.length);
    }

    public void writeRawLittleEndian16(int i2) {
        byte[] bArr = this.array;
        int i3 = this.pos;
        int i4 = i3 + 1;
        this.pos = i4;
        bArr[i3] = (byte) (i2 & OggPageHeader.MAX_SEGMENT_COUNT);
        this.pos = i3 + 2;
        bArr[i4] = (byte) ((i2 >> 8) & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public void writeRawLittleEndian32(int i2) {
        byte[] bArr = this.array;
        int i3 = this.pos;
        int i4 = i3 + 1;
        this.pos = i4;
        bArr[i3] = (byte) (i2 & OggPageHeader.MAX_SEGMENT_COUNT);
        int i5 = i3 + 2;
        this.pos = i5;
        bArr[i4] = (byte) ((i2 >> 8) & OggPageHeader.MAX_SEGMENT_COUNT);
        int i6 = i3 + 3;
        this.pos = i6;
        bArr[i5] = (byte) ((i2 >> 16) & OggPageHeader.MAX_SEGMENT_COUNT);
        this.pos = i3 + 4;
        bArr[i6] = (byte) ((i2 >> 24) & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public void writeRawLittleEndian64(long j2) {
        byte[] bArr = this.array;
        int i2 = this.pos;
        int i3 = i2 + 1;
        this.pos = i3;
        bArr[i2] = (byte) (((int) j2) & OggPageHeader.MAX_SEGMENT_COUNT);
        int i4 = i2 + 2;
        this.pos = i4;
        bArr[i3] = (byte) (((int) (j2 >> 8)) & OggPageHeader.MAX_SEGMENT_COUNT);
        int i5 = i2 + 3;
        this.pos = i5;
        bArr[i4] = (byte) (((int) (j2 >> 16)) & OggPageHeader.MAX_SEGMENT_COUNT);
        int i6 = i2 + 4;
        this.pos = i6;
        bArr[i5] = (byte) (((int) (j2 >> 24)) & OggPageHeader.MAX_SEGMENT_COUNT);
        int i7 = i2 + 5;
        this.pos = i7;
        bArr[i6] = (byte) (((int) (j2 >> 32)) & OggPageHeader.MAX_SEGMENT_COUNT);
        int i8 = i2 + 6;
        this.pos = i8;
        bArr[i7] = (byte) (((int) (j2 >> 40)) & OggPageHeader.MAX_SEGMENT_COUNT);
        int i9 = i2 + 7;
        this.pos = i9;
        bArr[i8] = (byte) (((int) (j2 >> 48)) & OggPageHeader.MAX_SEGMENT_COUNT);
        this.pos = i2 + 8;
        bArr[i9] = (byte) (((int) (j2 >> 56)) & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public void writeU16(int i2) {
        check(i2, 16);
        need(2);
        byte[] bArr = this.array;
        int i3 = this.pos;
        int i4 = i3 + 1;
        this.pos = i4;
        bArr[i3] = (byte) ((i2 >>> 8) & OggPageHeader.MAX_SEGMENT_COUNT);
        this.pos = i3 + 2;
        bArr[i4] = (byte) (i2 & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public void writeU16At(int i2, int i3) {
        check(i2, 16);
        if (i3 > this.pos - 2) {
            throw new IllegalArgumentException("cannot write past end of data");
        }
        byte[] bArr = this.array;
        bArr[i3] = (byte) ((i2 >>> 8) & OggPageHeader.MAX_SEGMENT_COUNT);
        bArr[i3 + 1] = (byte) (i2 & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public void writeU32(long j2) {
        check(j2, 32);
        need(4);
        byte[] bArr = this.array;
        int i2 = this.pos;
        int i3 = i2 + 1;
        this.pos = i3;
        bArr[i2] = (byte) ((j2 >>> 24) & 255);
        int i4 = i2 + 2;
        this.pos = i4;
        bArr[i3] = (byte) ((j2 >>> 16) & 255);
        int i5 = i2 + 3;
        this.pos = i5;
        bArr[i4] = (byte) ((j2 >>> 8) & 255);
        this.pos = i2 + 4;
        bArr[i5] = (byte) (j2 & 255);
    }

    public void writeU32At(long j2, int i2) {
        check(j2, 32);
        if (i2 > this.pos - 4) {
            throw new IllegalArgumentException("cannot write past end of data");
        }
        byte[] bArr = this.array;
        bArr[i2] = (byte) ((j2 >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((j2 >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((j2 >>> 8) & 255);
        bArr[i2 + 3] = (byte) (j2 & 255);
    }

    public void writeU64(long j2) {
        need(8);
        byte[] bArr = this.array;
        int i2 = this.pos;
        int i3 = i2 + 1;
        this.pos = i3;
        bArr[i2] = (byte) ((j2 >>> 56) & 255);
        int i4 = i2 + 2;
        this.pos = i4;
        bArr[i3] = (byte) ((j2 >>> 48) & 255);
        int i5 = i2 + 3;
        this.pos = i5;
        bArr[i4] = (byte) ((j2 >>> 40) & 255);
        int i6 = i2 + 4;
        this.pos = i6;
        bArr[i5] = (byte) ((j2 >>> 32) & 255);
        int i7 = i2 + 5;
        this.pos = i7;
        bArr[i6] = (byte) ((j2 >>> 24) & 255);
        int i8 = i2 + 6;
        this.pos = i8;
        bArr[i7] = (byte) ((j2 >>> 16) & 255);
        int i9 = i2 + 7;
        this.pos = i9;
        bArr[i8] = (byte) ((j2 >>> 8) & 255);
        this.pos = i2 + 8;
        bArr[i9] = (byte) (j2 & 255);
    }

    public void writeU64At(long j2, int i2) {
        byte[] bArr = this.array;
        bArr[i2] = (byte) ((j2 >>> 56) & 255);
        bArr[i2 + 1] = (byte) ((j2 >>> 48) & 255);
        bArr[i2 + 2] = (byte) ((j2 >>> 40) & 255);
        bArr[i2 + 3] = (byte) ((j2 >>> 32) & 255);
        bArr[i2 + 4] = (byte) ((j2 >>> 24) & 255);
        bArr[i2 + 5] = (byte) ((j2 >>> 16) & 255);
        bArr[i2 + 6] = (byte) ((j2 >>> 8) & 255);
        bArr[i2 + 7] = (byte) (j2 & 255);
    }

    public void writeU8(int i2) {
        check(i2, 8);
        need(1);
        byte[] bArr = this.array;
        int i3 = this.pos;
        this.pos = i3 + 1;
        bArr[i3] = (byte) (i2 & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public void writeU8At(int i2, int i3) {
        check(i2, 8);
        if (i3 > this.pos - 1) {
            throw new IllegalArgumentException("cannot write past end of data");
        }
        this.array[i3] = (byte) (i2 & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public OutputDataUtil(int i2) {
        this.array = new byte[i2];
        this.pos = 0;
        this.saved_pos = -1;
    }

    public void writeByteArray(byte[] bArr, int i2, int i3) {
        need(i3);
        System.arraycopy(bArr, i2, this.array, this.pos, i3);
        this.pos += i3;
    }
}
