package com.bytedance.sdk.component.oq.kq.oq;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class kq implements bob, oq, Cloneable, ByteChannel {
    private static final byte[] bob = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    csi kq;
    long oq;

    public String bob() {
        try {
            return kq(this.oq, dgq.kq);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final fou csi() {
        long j = this.oq;
        if (j <= 2147483647L) {
            return fou((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.oq);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kq)) {
            return false;
        }
        kq kqVar = (kq) obj;
        long j = this.oq;
        if (j != kqVar.oq) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        csi csiVar = this.kq;
        csi csiVar2 = kqVar.kq;
        int i = csiVar.oq;
        int i2 = csiVar2.oq;
        while (j2 < this.oq) {
            long jMin = Math.min(csiVar.bob - i, csiVar2.bob - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (csiVar.kq[i] != csiVar2.kq[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == csiVar.bob) {
                csiVar = csiVar.rhi;
                i = csiVar.oq;
            }
            if (i2 == csiVar2.bob) {
                csiVar2 = csiVar2.rhi;
                i2 = csiVar2.oq;
            }
            j2 += jMin;
        }
        return true;
    }

    /* JADX INFO: renamed from: fou, reason: merged with bridge method [inline-methods] */
    public kq clone() {
        kq kqVar = new kq();
        if (this.oq == 0) {
            return kqVar;
        }
        csi csiVarKq = this.kq.kq();
        kqVar.kq = csiVarKq;
        csiVarKq.rjo = csiVarKq;
        csiVarKq.rhi = csiVarKq;
        csi csiVar = this.kq;
        while (true) {
            csiVar = csiVar.rhi;
            if (csiVar == this.kq) {
                kqVar.oq = this.oq;
                return kqVar;
            }
            kqVar.kq.rjo.kq(csiVar.kq());
        }
    }

    public int hashCode() {
        csi csiVar = this.kq;
        if (csiVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = csiVar.bob;
            for (int i3 = csiVar.oq; i3 < i2; i3++) {
                i = (i * 31) + csiVar.kq[i3];
            }
            csiVar = csiVar.rhi;
        } while (csiVar != this.kq);
        return i;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public boolean kq() {
        return this.oq == 0;
    }

    public byte oq() {
        long j = this.oq;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        csi csiVar = this.kq;
        int i = csiVar.oq;
        int i2 = csiVar.bob;
        int i3 = i + 1;
        byte b = csiVar.kq[i];
        this.oq = j - 1;
        if (i3 == i2) {
            this.kq = csiVar.oq();
            rhi.kq(csiVar);
        } else {
            csiVar.oq = i3;
        }
        return b;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        csi csiVar = this.kq;
        if (csiVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), csiVar.bob - csiVar.oq);
        byteBuffer.put(csiVar.kq, csiVar.oq, iMin);
        int i = csiVar.oq + iMin;
        csiVar.oq = i;
        this.oq -= (long) iMin;
        if (i == csiVar.bob) {
            this.kq = csiVar.oq();
            rhi.kq(csiVar);
        }
        return iMin;
    }

    public String toString() {
        return csi().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            csi csiVarBob = bob(1);
            int iMin = Math.min(i, 8192 - csiVarBob.bob);
            byteBuffer.get(csiVarBob.kq, csiVarBob.bob, iMin);
            i -= iMin;
            csiVarBob.bob += iMin;
        }
        this.oq += (long) iRemaining;
        return iRemaining;
    }

    public String kq(long j, Charset charset) throws EOFException {
        dgq.kq(this.oq, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        csi csiVar = this.kq;
        int i = csiVar.oq;
        if (((long) i) + j > csiVar.bob) {
            return new String(kq(j), charset);
        }
        String str = new String(csiVar.kq, i, (int) j, charset);
        int i2 = (int) (((long) csiVar.oq) + j);
        csiVar.oq = i2;
        this.oq -= j;
        if (i2 == csiVar.bob) {
            this.kq = csiVar.oq();
            rhi.kq(csiVar);
        }
        return str;
    }

    public csi bob(int i) {
        if (i > 0 && i <= 8192) {
            csi csiVar = this.kq;
            if (csiVar == null) {
                csi csiVarKq = rhi.kq();
                this.kq = csiVarKq;
                csiVarKq.rjo = csiVarKq;
                csiVarKq.rhi = csiVarKq;
                return csiVarKq;
            }
            csi csiVar2 = csiVar.rjo;
            return (csiVar2.bob + i > 8192 || !csiVar2.csi) ? csiVar2.kq(rhi.kq()) : csiVar2;
        }
        throw new IllegalArgumentException();
    }

    public final fou fou(int i) {
        if (i == 0) {
            return fou.bob;
        }
        return new rjo(this, i);
    }

    public kq oq(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            dgq.kq(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                csi csiVarBob = bob(1);
                int iMin = Math.min(i3 - i, 8192 - csiVarBob.bob);
                System.arraycopy(bArr, i, csiVarBob.kq, csiVarBob.bob, iMin);
                i += iMin;
                csiVarBob.bob += iMin;
            }
            this.oq += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public byte[] kq(long j) throws EOFException {
        dgq.kq(this.oq, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            kq(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public void kq(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iKq = kq(bArr, i, bArr.length - i);
            if (iKq == -1) {
                throw new EOFException();
            }
            i += iKq;
        }
    }

    public kq oq(int i) {
        csi csiVarBob = bob(1);
        byte[] bArr = csiVarBob.kq;
        int i2 = csiVarBob.bob;
        csiVarBob.bob = i2 + 1;
        bArr[i2] = (byte) i;
        this.oq++;
        return this;
    }

    public int kq(byte[] bArr, int i, int i2) {
        dgq.kq(bArr.length, i, i2);
        csi csiVar = this.kq;
        if (csiVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, csiVar.bob - csiVar.oq);
        System.arraycopy(csiVar.kq, csiVar.oq, bArr, i, iMin);
        int i3 = csiVar.oq + iMin;
        csiVar.oq = i3;
        this.oq -= (long) iMin;
        if (i3 == csiVar.bob) {
            this.kq = csiVar.oq();
            rhi.kq(csiVar);
        }
        return iMin;
    }

    public kq oq(long j) {
        if (j == 0) {
            return oq(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        csi csiVarBob = bob(iNumberOfTrailingZeros);
        byte[] bArr = csiVarBob.kq;
        int i = csiVarBob.bob;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = bob[(int) (15 & j)];
            j >>>= 4;
        }
        csiVarBob.bob += iNumberOfTrailingZeros;
        this.oq += (long) iNumberOfTrailingZeros;
        return this;
    }

    public kq kq(String str) {
        return kq(str, 0, str.length());
    }

    public kq kq(String str, int i, int i2) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            while (i < i2) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 < 128) {
                    csi csiVarBob = bob(1);
                    byte[] bArr = csiVarBob.kq;
                    int i3 = csiVarBob.bob - i;
                    int iMin = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt2;
                    while (true) {
                        i = i4;
                        if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                            break;
                        }
                        i4 = i + 1;
                        bArr[i + i3] = (byte) cCharAt;
                    }
                    int i5 = csiVarBob.bob;
                    int i6 = (i3 + i) - i5;
                    csiVarBob.bob = i5 + i6;
                    this.oq += (long) i6;
                } else {
                    if (cCharAt2 < 2048) {
                        oq((cCharAt2 >> 6) | 192);
                        oq((cCharAt2 & '?') | 128);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i7 = i + 1;
                        char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (cCharAt2 <= 56319 && cCharAt3 >= 56320 && cCharAt3 <= 57343) {
                            int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                            oq((i8 >> 18) | 240);
                            oq(((i8 >> 12) & 63) | 128);
                            oq(((i8 >> 6) & 63) | 128);
                            oq((i8 & 63) | 128);
                            i += 2;
                        } else {
                            oq(63);
                            i = i7;
                        }
                    } else {
                        oq((cCharAt2 >> '\f') | 224);
                        oq(((cCharAt2 >> 6) & 63) | 128);
                        oq((cCharAt2 & '?') | 128);
                    }
                    i++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }

    public kq kq(int i) {
        if (i < 128) {
            oq(i);
        } else if (i < 2048) {
            oq((i >> 6) | 192);
            oq((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                oq(63);
            } else {
                oq((i >> 12) | 224);
                oq(((i >> 6) & 63) | 128);
                oq((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            oq((i >> 18) | 240);
            oq(((i >> 12) & 63) | 128);
            oq(((i >> 6) & 63) | 128);
            oq((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    public kq kq(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
            }
            if (charset != null) {
                if (charset.equals(dgq.kq)) {
                    return kq(str, i, i2);
                }
                byte[] bytes = str.substring(i, i2).getBytes(charset);
                return oq(bytes, 0, bytes.length);
            }
            throw new IllegalArgumentException("charset == null");
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
    }
}
