package org.tensorflow.lite;

import java.io.Closeable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public interface Delegate extends Closeable {
    long getNativeHandle();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    default void close() {
    }
}
