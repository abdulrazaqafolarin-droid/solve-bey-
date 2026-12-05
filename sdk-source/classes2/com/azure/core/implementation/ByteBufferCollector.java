package com.azure.core.implementation;

import com.azure.core.util.logging.ClientLogger;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ByteBufferCollector {
    public static final ClientLogger c = new ClientLogger((Class<?>) ByteBufferCollector.class);
    public byte[] a;
    public int b;

    public ByteBufferCollector() {
        this(1024);
    }

    public final void a(int i2) {
        byte[] bArr = this.a;
        int length = bArr.length;
        int i3 = this.b;
        int i4 = i3 + i2;
        if (((i2 ^ i4) & (i3 ^ i4)) < 0) {
            throw c.logExceptionAsError(new IllegalStateException("Required capacity is greater than Integer.MAX_VALUE."));
        }
        if (length >= i4) {
            return;
        }
        int i5 = length << 1;
        if (i5 - i4 >= 0) {
            i4 = i5;
        }
        if (i4 < 0) {
            i4 = 2147483639;
        }
        this.a = Arrays.copyOf(bArr, i4);
    }

    public byte[] toByteArray() {
        byte[] bArr = this.a;
        int length = bArr.length;
        int i2 = this.b;
        return length == i2 ? bArr : Arrays.copyOf(bArr, i2);
    }

    public void write(ByteBuffer byteBuffer) {
        int iRemaining;
        if (byteBuffer == null || (iRemaining = byteBuffer.remaining()) == 0) {
            return;
        }
        a(iRemaining);
        byteBuffer.get(this.a, this.b, iRemaining);
        this.b += iRemaining;
    }

    public ByteBufferCollector(int i2) {
        if (i2 < 0) {
            throw c.logExceptionAsError(new IllegalArgumentException("'initialSize' cannot be less than 0."));
        }
        this.a = new byte[i2];
        this.b = 0;
    }
}
