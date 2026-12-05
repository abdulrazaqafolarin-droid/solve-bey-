package com.azure.core.implementation;

import com.azure.core.util.ProgressReporter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousByteChannel;
import java.nio.channels.CompletionHandler;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ByteCountingAsynchronousByteChannel implements AsynchronousByteChannel {
    public static final AtomicLongFieldUpdater<ByteCountingAsynchronousByteChannel> f = AtomicLongFieldUpdater.newUpdater(ByteCountingAsynchronousByteChannel.class, "d");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicLongFieldUpdater<ByteCountingAsynchronousByteChannel> f1207g = AtomicLongFieldUpdater.newUpdater(ByteCountingAsynchronousByteChannel.class, "e");
    public final AsynchronousByteChannel a;
    public final ProgressReporter b;
    public final ProgressReporter c;
    public volatile long d;
    public volatile long e;

    public ByteCountingAsynchronousByteChannel(AsynchronousByteChannel asynchronousByteChannel, ProgressReporter progressReporter, ProgressReporter progressReporter2) {
        Objects.requireNonNull(asynchronousByteChannel, "'channel' must not be null");
        this.a = asynchronousByteChannel;
        this.b = progressReporter;
        this.c = progressReporter2;
    }

    @Override // java.nio.channels.AsynchronousChannel, java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public long getBytesRead() {
        return f1207g.get(this);
    }

    public long getBytesWritten() {
        return f.get(this);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.a.isOpen();
    }

    @Override // java.nio.channels.AsynchronousByteChannel
    public <A> void read(ByteBuffer byteBuffer, A a, CompletionHandler<Integer, ? super A> completionHandler) {
        this.a.read(byteBuffer, a, new DelegatingCompletionHandler(completionHandler, f1207g, this.b));
    }

    @Override // java.nio.channels.AsynchronousByteChannel
    public <A> void write(ByteBuffer byteBuffer, A a, CompletionHandler<Integer, ? super A> completionHandler) {
        this.a.write(byteBuffer, a, new DelegatingCompletionHandler(completionHandler, f, this.c));
    }

    public final class DelegatingCompletionHandler<T> implements CompletionHandler<Integer, T> {
        public final CompletionHandler<Integer, ? super T> a;
        public final CompletableFuture<Integer> b;
        public final AtomicLongFieldUpdater<ByteCountingAsynchronousByteChannel> c;
        public final ProgressReporter d;

        @Override // java.nio.channels.CompletionHandler
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void completed(Integer num, T t) {
            if (num.intValue() > 0) {
                this.c.addAndGet(ByteCountingAsynchronousByteChannel.this, num.intValue());
                ProgressReporter progressReporter = this.d;
                if (progressReporter != null) {
                    progressReporter.reportProgress(num.intValue());
                }
            }
            CompletionHandler<Integer, ? super T> completionHandler = this.a;
            if (completionHandler != null) {
                completionHandler.completed(num, t);
                return;
            }
            CompletableFuture<Integer> completableFuture = this.b;
            if (completableFuture != null) {
                completableFuture.complete(num);
            }
        }

        @Override // java.nio.channels.CompletionHandler
        public void failed(Throwable th, T t) {
            CompletionHandler<Integer, ? super T> completionHandler = this.a;
            if (completionHandler != null) {
                completionHandler.failed(th, t);
                return;
            }
            CompletableFuture<Integer> completableFuture = this.b;
            if (completableFuture != null) {
                completableFuture.completeExceptionally(th);
            }
        }

        public DelegatingCompletionHandler(CompletionHandler<Integer, ? super T> completionHandler, AtomicLongFieldUpdater<ByteCountingAsynchronousByteChannel> atomicLongFieldUpdater, ProgressReporter progressReporter) {
            this.a = completionHandler;
            this.b = null;
            this.c = atomicLongFieldUpdater;
            this.d = progressReporter;
        }

        public DelegatingCompletionHandler(CompletableFuture<Integer> completableFuture, AtomicLongFieldUpdater<ByteCountingAsynchronousByteChannel> atomicLongFieldUpdater, ProgressReporter progressReporter) {
            this.a = null;
            this.b = completableFuture;
            this.c = atomicLongFieldUpdater;
            this.d = progressReporter;
        }
    }

    @Override // java.nio.channels.AsynchronousByteChannel
    public Future<Integer> read(ByteBuffer byteBuffer) {
        CompletableFuture completableFuture = new CompletableFuture();
        this.a.read(byteBuffer, byteBuffer, new DelegatingCompletionHandler(completableFuture, f1207g, this.b));
        return completableFuture;
    }

    @Override // java.nio.channels.AsynchronousByteChannel
    public Future<Integer> write(ByteBuffer byteBuffer) {
        CompletableFuture completableFuture = new CompletableFuture();
        this.a.write(byteBuffer, byteBuffer, new DelegatingCompletionHandler(completableFuture, f, this.c));
        return completableFuture;
    }
}
