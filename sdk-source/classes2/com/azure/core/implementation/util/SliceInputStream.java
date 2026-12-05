package com.azure.core.implementation.util;

import com.azure.core.util.logging.ClientLogger;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class SliceInputStream extends InputStream {
    public static final ClientLogger f = new ClientLogger((Class<?>) SliceInputStream.class);
    public final InputStream a;
    public final long b;
    public final long c;
    public long d = 0;
    public long e = -1;

    public SliceInputStream(InputStream inputStream, long j2, long j3) {
        Objects.requireNonNull(inputStream, "'inputStream' cannot be null");
        this.a = inputStream;
        if (j2 < 0) {
            throw f.logExceptionAsError(new IllegalArgumentException("'position' cannot be negative"));
        }
        if (j3 < 0) {
            throw f.logExceptionAsError(new IllegalArgumentException("'count' cannot be negative"));
        }
        this.b = j2;
        this.c = j2 + j3;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public final long d() throws IOException {
        long j2 = this.b;
        long j3 = this.c;
        if (j2 == j3 || this.d >= j3) {
            return -1L;
        }
        long j4 = 0;
        while (true) {
            long j5 = this.d;
            long j6 = this.b;
            if (j5 >= j6) {
                return j4;
            }
            long jSkip = this.a.skip(j6 - j5);
            j4 += jSkip;
            this.d += jSkip;
            if (jSkip == 0) {
                if (this.a.read() < 0) {
                    return -1L;
                }
                j4++;
                this.d++;
            }
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i2) {
        try {
            d();
            this.a.mark(i2);
            this.e = this.d;
        } catch (IOException e) {
            throw f.logExceptionAsError(new UncheckedIOException(e));
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.a.markSupported();
    }

    @Override // java.io.InputStream
    public synchronized int read() throws IOException {
        if (d() < 0) {
            return -1;
        }
        int i2 = this.a.read();
        if (i2 >= 0) {
            this.d++;
        }
        return i2;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.a.reset();
        this.d = this.e;
    }

    @Override // java.io.InputStream
    public synchronized long skip(long j2) throws IOException {
        if (d() < 0) {
            return 0L;
        }
        long j3 = this.d;
        long j4 = this.c;
        if (j3 > j4) {
            return 0L;
        }
        long jSkip = this.a.skip(Math.min(j2, Math.max(0L, j4 - j3)));
        this.d += jSkip;
        return jSkip;
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i2, int i3) throws IOException {
        if (d() < 0) {
            return -1;
        }
        int i4 = this.a.read(bArr, i2, i3);
        if (i4 > 0) {
            long j2 = i4;
            long j3 = this.d + j2;
            this.d = j3;
            long j4 = this.c;
            if (j3 > j4) {
                return (int) (j2 - (j3 - j4));
            }
        }
        return i4;
    }
}
