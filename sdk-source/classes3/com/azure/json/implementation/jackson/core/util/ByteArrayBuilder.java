package com.azure.json.implementation.jackson.core.util;

import java.io.OutputStream;
import java.util.LinkedList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class ByteArrayBuilder extends OutputStream {
    public static final byte[] NO_BYTES = new byte[0];
    public final BufferRecycler a;
    public final LinkedList<byte[]> b;
    public int c;
    public byte[] d;
    public int e;

    public ByteArrayBuilder() {
        this((BufferRecycler) null);
    }

    public static ByteArrayBuilder fromInitial(byte[] bArr, int i) {
        return new ByteArrayBuilder(null, bArr, i);
    }

    public void append(int i) {
        if (this.e >= this.d.length) {
            d();
        }
        byte[] bArr = this.d;
        int i2 = this.e;
        this.e = i2 + 1;
        bArr[i2] = (byte) i;
    }

    public void appendFourBytes(int i) {
        int i2 = this.e;
        int i3 = i2 + 3;
        byte[] bArr = this.d;
        if (i3 >= bArr.length) {
            append(i >> 24);
            append(i >> 16);
            append(i >> 8);
            append(i);
            return;
        }
        int i4 = i2 + 1;
        this.e = i4;
        bArr[i2] = (byte) (i >> 24);
        int i5 = i2 + 2;
        this.e = i5;
        bArr[i4] = (byte) (i >> 16);
        int i6 = i2 + 3;
        this.e = i6;
        bArr[i5] = (byte) (i >> 8);
        this.e = i2 + 4;
        bArr[i6] = (byte) i;
    }

    public void appendThreeBytes(int i) {
        int i2 = this.e;
        int i3 = i2 + 2;
        byte[] bArr = this.d;
        if (i3 >= bArr.length) {
            append(i >> 16);
            append(i >> 8);
            append(i);
            return;
        }
        int i4 = i2 + 1;
        this.e = i4;
        bArr[i2] = (byte) (i >> 16);
        int i5 = i2 + 2;
        this.e = i5;
        bArr[i4] = (byte) (i >> 8);
        this.e = i2 + 3;
        bArr[i5] = (byte) i;
    }

    public void appendTwoBytes(int i) {
        int i2 = this.e;
        int i3 = i2 + 1;
        byte[] bArr = this.d;
        if (i3 >= bArr.length) {
            append(i >> 8);
            append(i);
            return;
        }
        int i4 = i2 + 1;
        this.e = i4;
        bArr[i2] = (byte) (i >> 8);
        this.e = i2 + 2;
        bArr[i4] = (byte) i;
    }

    public byte[] completeAndCoalesce(int i) {
        this.e = i;
        return toByteArray();
    }

    public final void d() {
        int length = this.c + this.d.length;
        if (length < 0) {
            throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
        }
        this.c = length;
        int iMax = Math.max(length >> 1, 1000);
        if (iMax > 131072) {
            iMax = 131072;
        }
        this.b.add(this.d);
        this.d = new byte[iMax];
        this.e = 0;
    }

    public byte[] finishCurrentSegment() {
        d();
        return this.d;
    }

    public byte[] getCurrentSegment() {
        return this.d;
    }

    public int getCurrentSegmentLength() {
        return this.e;
    }

    public void release() {
        byte[] bArr;
        reset();
        BufferRecycler bufferRecycler = this.a;
        if (bufferRecycler == null || (bArr = this.d) == null) {
            return;
        }
        bufferRecycler.releaseByteBuffer(2, bArr);
        this.d = null;
    }

    public void reset() {
        this.c = 0;
        this.e = 0;
        if (this.b.isEmpty()) {
            return;
        }
        this.b.clear();
    }

    public byte[] resetAndGetFirstSegment() {
        reset();
        return this.d;
    }

    public void setCurrentSegmentLength(int i) {
        this.e = i;
    }

    public int size() {
        return this.c + this.e;
    }

    public byte[] toByteArray() {
        int i = this.c + this.e;
        if (i == 0) {
            return NO_BYTES;
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (byte[] bArr2 : this.b) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i2, length);
            i2 += length;
        }
        System.arraycopy(this.d, 0, bArr, i2, this.e);
        int i3 = i2 + this.e;
        if (i3 == i) {
            if (!this.b.isEmpty()) {
                reset();
            }
            return bArr;
        }
        throw new RuntimeException("Internal error: total len assumed to be " + i + ", copied " + i3 + " bytes");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public ByteArrayBuilder(BufferRecycler bufferRecycler) {
        this(bufferRecycler, 500);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        while (true) {
            int iMin = Math.min(this.d.length - this.e, i2);
            if (iMin > 0) {
                System.arraycopy(bArr, i, this.d, this.e, iMin);
                i += iMin;
                this.e += iMin;
                i2 -= iMin;
            }
            if (i2 <= 0) {
                return;
            } else {
                d();
            }
        }
    }

    public ByteArrayBuilder(int i) {
        this(null, i);
    }

    public ByteArrayBuilder(BufferRecycler bufferRecycler, int i) {
        this.b = new LinkedList<>();
        this.a = bufferRecycler;
        this.d = bufferRecycler == null ? new byte[i > 131072 ? 131072 : i] : bufferRecycler.allocByteBuffer(2);
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        append(i);
    }

    public ByteArrayBuilder(BufferRecycler bufferRecycler, byte[] bArr, int i) {
        this.b = new LinkedList<>();
        this.a = null;
        this.d = bArr;
        this.e = i;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }
}
