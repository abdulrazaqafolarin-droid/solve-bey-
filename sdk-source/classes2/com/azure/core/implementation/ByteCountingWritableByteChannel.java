package com.azure.core.implementation;

import com.azure.core.util.ProgressReporter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ByteCountingWritableByteChannel implements WritableByteChannel {
    public static final AtomicLongFieldUpdater<ByteCountingWritableByteChannel> d = AtomicLongFieldUpdater.newUpdater(ByteCountingWritableByteChannel.class, "c");
    public final WritableByteChannel a;
    public final ProgressReporter b;
    public volatile long c;

    public ByteCountingWritableByteChannel(WritableByteChannel writableByteChannel, ProgressReporter progressReporter) {
        Objects.requireNonNull(writableByteChannel, "'channel' must not be null");
        this.a = writableByteChannel;
        this.b = progressReporter;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public long getBytesWritten() {
        return d.get(this);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.a.isOpen();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        int iWrite = this.a.write(byteBuffer);
        long j2 = iWrite;
        d.addAndGet(this, j2);
        ProgressReporter progressReporter = this.b;
        if (progressReporter != null) {
            progressReporter.reportProgress(j2);
        }
        return iWrite;
    }
}
