package com.google.common.io;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@Beta
@GwtIncompatible
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
public final class FileBackedOutputStream extends OutputStream {
    public final int a;
    public final boolean b;
    public final ByteSource c;

    @GuardedBy("this")
    public OutputStream d;

    @CheckForNull
    @GuardedBy("this")
    public MemoryOutput e;

    @CheckForNull
    @GuardedBy("this")
    public File f;

    public static class MemoryOutput extends ByteArrayOutputStream {
        public MemoryOutput() {
        }

        public byte[] d() {
            return ((ByteArrayOutputStream) this).buf;
        }

        public int getCount() {
            return ((ByteArrayOutputStream) this).count;
        }
    }

    public FileBackedOutputStream(int i) {
        this(i, false);
    }

    public ByteSource asByteSource() {
        return this.c;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.d.close();
    }

    public final synchronized InputStream d() throws IOException {
        if (this.f != null) {
            return new FileInputStream(this.f);
        }
        Objects.requireNonNull(this.e);
        return new ByteArrayInputStream(this.e.d(), 0, this.e.getCount());
    }

    @GuardedBy("this")
    public final void e(int i) throws IOException {
        MemoryOutput memoryOutput = this.e;
        if (memoryOutput == null || memoryOutput.getCount() + i <= this.a) {
            return;
        }
        File fileB = TempFileCreator.a.b("FileBackedOutputStream");
        if (this.b) {
            fileB.deleteOnExit();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileB);
            fileOutputStream.write(this.e.d(), 0, this.e.getCount());
            fileOutputStream.flush();
            this.d = fileOutputStream;
            this.f = fileB;
            this.e = null;
        } catch (IOException e) {
            fileB.delete();
            throw e;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public synchronized void flush() throws IOException {
        this.d.flush();
    }

    public synchronized void reset() throws IOException {
        try {
            try {
                close();
                MemoryOutput memoryOutput = this.e;
                if (memoryOutput == null) {
                    this.e = new MemoryOutput();
                } else {
                    memoryOutput.reset();
                }
                this.d = this.e;
                File file = this.f;
                if (file != null) {
                    this.f = null;
                    if (!file.delete()) {
                        throw new IOException("Could not delete: " + file);
                    }
                }
            } catch (Throwable th) {
                if (this.e == null) {
                    this.e = new MemoryOutput();
                } else {
                    this.e.reset();
                }
                this.d = this.e;
                File file2 = this.f;
                if (file2 != null) {
                    this.f = null;
                    if (!file2.delete()) {
                        throw new IOException("Could not delete: " + file2);
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i) throws IOException {
        e(1);
        this.d.write(i);
    }

    public FileBackedOutputStream(int i, boolean z) {
        Preconditions.checkArgument(i >= 0, "fileThreshold must be non-negative, but was %s", i);
        this.a = i;
        this.b = z;
        MemoryOutput memoryOutput = new MemoryOutput();
        this.e = memoryOutput;
        this.d = memoryOutput;
        if (z) {
            this.c = new ByteSource() { // from class: com.google.common.io.FileBackedOutputStream.1
                public void finalize() {
                    try {
                        FileBackedOutputStream.this.reset();
                    } catch (Throwable th) {
                        th.printStackTrace(System.err);
                    }
                }

                @Override // com.google.common.io.ByteSource
                public InputStream openStream() throws IOException {
                    return FileBackedOutputStream.this.d();
                }
            };
        } else {
            this.c = new ByteSource() { // from class: com.google.common.io.FileBackedOutputStream.2
                @Override // com.google.common.io.ByteSource
                public InputStream openStream() throws IOException {
                    return FileBackedOutputStream.this.d();
                }
            };
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) throws IOException {
        e(i2);
        this.d.write(bArr, i, i2);
    }
}
