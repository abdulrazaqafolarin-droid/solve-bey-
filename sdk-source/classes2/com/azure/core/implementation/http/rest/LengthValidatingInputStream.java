package com.azure.core.implementation.http.rest;

import com.azure.core.exception.UnexpectedLengthException;
import com.azure.core.util.logging.ClientLogger;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class LengthValidatingInputStream extends InputStream {
    public static final ClientLogger e = new ClientLogger((Class<?>) LengthValidatingInputStream.class);
    public final InputStream a;
    public final long b;
    public long c;
    public long d = -1;

    public LengthValidatingInputStream(InputStream inputStream, long j2) {
        Objects.requireNonNull(inputStream, "'inputStream' cannot be null.");
        this.a = inputStream;
        if (j2 < 0) {
            throw e.logExceptionAsError(new IllegalArgumentException("'expectedReadSize' cannot be less than 0."));
        }
        this.b = j2;
    }

    public final void a(int i2) {
        if (i2 != -1) {
            this.c += (long) i2;
            return;
        }
        long j2 = this.c;
        long j3 = this.b;
        if (j2 > j3) {
            throw e.logExceptionAsError(new UnexpectedLengthException(String.format(RestProxyUtils.BODY_TOO_LARGE, Long.valueOf(this.c), Long.valueOf(this.b)), this.c, this.b));
        }
        if (j2 < j3) {
            throw e.logExceptionAsError(new UnexpectedLengthException(String.format(RestProxyUtils.BODY_TOO_SMALL, Long.valueOf(this.c), Long.valueOf(this.b)), this.c, this.b));
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i2) {
        this.a.mark(i2);
        this.d = this.c;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.a.markSupported();
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4;
        i4 = 0;
        do {
            int i5 = this.a.read(bArr, i2 + i4, i3 - i4);
            a(i5);
            if (i5 != -1) {
                i4 += i5;
            } else if (i4 == 0) {
                i4 = -1;
            }
            if (i5 == -1) {
                break;
            }
        } while (i4 != i3);
        return i4;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.a.reset();
        this.c = this.d;
    }

    @Override // java.io.InputStream
    public synchronized long skip(long j2) throws IOException {
        long jSkip;
        jSkip = this.a.skip(j2);
        this.c += jSkip;
        return jSkip;
    }

    @Override // java.io.InputStream
    public synchronized int read() throws IOException {
        int i2;
        i2 = this.a.read();
        int i3 = -1;
        if (i2 != -1) {
            i3 = 1;
        }
        a(i3);
        return i2;
    }
}
