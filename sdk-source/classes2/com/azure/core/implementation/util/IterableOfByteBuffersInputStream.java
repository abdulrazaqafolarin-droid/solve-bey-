package com.azure.core.implementation.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class IterableOfByteBuffersInputStream extends InputStream {
    public final Iterator<ByteBuffer> a;
    public ByteBuffer b;

    public IterableOfByteBuffersInputStream(Iterable<ByteBuffer> iterable) {
        Objects.requireNonNull(iterable, "'buffers' must not be null");
        this.a = iterable.iterator();
    }

    @Override // java.io.InputStream
    public synchronized int available() throws IOException {
        ByteBuffer byteBufferD = d();
        if (byteBufferD == null) {
            return 0;
        }
        return byteBufferD.remaining();
    }

    public final ByteBuffer d() {
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null && byteBuffer.hasRemaining()) {
            return this.b;
        }
        while (this.a.hasNext()) {
            ByteBuffer next = this.a.next();
            if (next.hasRemaining()) {
                ByteBuffer byteBufferDuplicate = next.duplicate();
                this.b = byteBufferDuplicate;
                return byteBufferDuplicate;
            }
        }
        return null;
    }

    @Override // java.io.InputStream
    public synchronized int read() throws IOException {
        ByteBuffer byteBufferD = d();
        if (byteBufferD == null) {
            return -1;
        }
        return byteBufferD.get() & 255;
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i2, int i3) throws IOException {
        ByteBuffer byteBufferD = d();
        if (byteBufferD == null) {
            return -1;
        }
        int i4 = 0;
        while (i3 > 0 && byteBufferD != null) {
            int iMin = Math.min(byteBufferD.remaining(), i3);
            byteBufferD.get(bArr, i2, iMin);
            i4 += iMin;
            i2 += iMin;
            i3 -= iMin;
            byteBufferD = d();
        }
        return i4;
    }
}
