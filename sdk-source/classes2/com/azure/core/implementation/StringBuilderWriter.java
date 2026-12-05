package com.azure.core.implementation;

import com.azure.core.util.logging.ClientLogger;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class StringBuilderWriter extends Writer {
    public static final ClientLogger c = new ClientLogger((Class<?>) StringBuilderWriter.class);
    public final StringBuilder a;
    public boolean b = false;

    public StringBuilderWriter(StringBuilder sb) {
        Objects.requireNonNull(sb, "'builder' cannot be null.");
        this.a = sb;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b = true;
    }

    public final void d() throws IOException {
        if (this.b) {
            throw ((IOException) c.logThrowableAsError(new IOException("Writer has been closed.")));
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        d();
    }

    public String toString() {
        return this.a.toString();
    }

    @Override // java.io.Writer
    public void write(int i2) throws IOException {
        d();
        this.a.append(i2);
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        d();
        this.a.append(cArr);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        d();
        this.a.append(charSequence);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        d();
        this.a.append(str);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i2, int i3) throws IOException {
        d();
        this.a.append(charSequence, i2, i3);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int i2, int i3) throws IOException {
        d();
        this.a.append((CharSequence) str, i2, i3);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c2) throws IOException {
        d();
        this.a.append(c2);
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i2, int i3) throws IOException {
        d();
        this.a.append(cArr, i2, i3);
    }
}
