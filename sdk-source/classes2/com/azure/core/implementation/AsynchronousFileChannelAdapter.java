package com.azure.core.implementation;

import com.azure.core.util.logging.ClientLogger;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousByteChannel;
import java.nio.channels.AsynchronousFileChannel;
import java.nio.channels.CompletionHandler;
import java.nio.channels.ReadPendingException;
import java.nio.channels.WritePendingException;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class AsynchronousFileChannelAdapter implements AsynchronousByteChannel {
    public static final ClientLogger d = new ClientLogger((Class<?>) AsynchronousFileChannelAdapter.class);
    public static final AtomicLongFieldUpdater<AsynchronousFileChannelAdapter> e = AtomicLongFieldUpdater.newUpdater(AsynchronousFileChannelAdapter.class, "b");
    public static final AtomicReferenceFieldUpdater<AsynchronousFileChannelAdapter, Operation> f = AtomicReferenceFieldUpdater.newUpdater(AsynchronousFileChannelAdapter.class, Operation.class, "c");
    public final AsynchronousFileChannel a;
    public volatile long b;
    public volatile Operation c = null;

    /* JADX INFO: renamed from: com.azure.core.implementation.AsynchronousFileChannelAdapter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Operation.values().length];
            a = iArr;
            try {
                iArr[Operation.READ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Operation.WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public final class DelegatingCompletionHandler<T> implements CompletionHandler<Integer, T> {
        public final CompletionHandler<Integer, ? super T> a;
        public final CompletableFuture<Integer> b;
        public final Operation c;

        public /* synthetic */ DelegatingCompletionHandler(AsynchronousFileChannelAdapter asynchronousFileChannelAdapter, CompletionHandler completionHandler, Operation operation, AnonymousClass1 anonymousClass1) {
            this(completionHandler, operation);
        }

        @Override // java.nio.channels.CompletionHandler
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void completed(Integer num, T t) {
            if (num.intValue() > 0) {
                AsynchronousFileChannelAdapter.e.addAndGet(AsynchronousFileChannelAdapter.this, num.intValue());
            }
            AsynchronousFileChannelAdapter.this.g(this.c);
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
            AsynchronousFileChannelAdapter.this.g(this.c);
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

        public /* synthetic */ DelegatingCompletionHandler(AsynchronousFileChannelAdapter asynchronousFileChannelAdapter, CompletableFuture completableFuture, Operation operation, AnonymousClass1 anonymousClass1) {
            this((CompletableFuture<Integer>) completableFuture, operation);
        }

        public DelegatingCompletionHandler(CompletionHandler<Integer, ? super T> completionHandler, Operation operation) {
            this.a = completionHandler;
            this.b = null;
            this.c = operation;
        }

        public DelegatingCompletionHandler(CompletableFuture<Integer> completableFuture, Operation operation) {
            this.a = null;
            this.b = completableFuture;
            this.c = operation;
        }
    }

    public enum Operation {
        READ,
        WRITE
    }

    public AsynchronousFileChannelAdapter(AsynchronousFileChannel asynchronousFileChannel, long j2) {
        Objects.requireNonNull(asynchronousFileChannel);
        this.a = asynchronousFileChannel;
        this.b = j2;
    }

    @Override // java.nio.channels.AsynchronousChannel, java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public final void f(Operation operation) {
        AtomicReferenceFieldUpdater<AsynchronousFileChannelAdapter, Operation> atomicReferenceFieldUpdater = f;
        if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, (Object) null, operation)) {
            return;
        }
        int i2 = AnonymousClass1.a[atomicReferenceFieldUpdater.get(this).ordinal()];
        if (i2 == 1) {
            throw d.logExceptionAsError(new ReadPendingException());
        }
        if (i2 == 2) {
            throw d.logExceptionAsError(new WritePendingException());
        }
        throw d.logExceptionAsError(new IllegalStateException("Unknown channel operation"));
    }

    public final void g(Operation operation) {
        if (androidx.concurrent.futures.a.a(f, this, operation, (Object) null)) {
            return;
        }
        throw d.logExceptionAsError(new IllegalStateException("There's no pending " + operation));
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.a.isOpen();
    }

    @Override // java.nio.channels.AsynchronousByteChannel
    public <A> void read(ByteBuffer byteBuffer, A a, CompletionHandler<Integer, ? super A> completionHandler) {
        Operation operation = Operation.READ;
        f(operation);
        this.a.read(byteBuffer, e.get(this), a, new DelegatingCompletionHandler(this, completionHandler, operation, (AnonymousClass1) null));
    }

    @Override // java.nio.channels.AsynchronousByteChannel
    public <A> void write(ByteBuffer byteBuffer, A a, CompletionHandler<Integer, ? super A> completionHandler) {
        Operation operation = Operation.WRITE;
        f(operation);
        this.a.write(byteBuffer, e.get(this), a, new DelegatingCompletionHandler(this, completionHandler, operation, (AnonymousClass1) null));
    }

    @Override // java.nio.channels.AsynchronousByteChannel
    public Future<Integer> read(ByteBuffer byteBuffer) {
        Operation operation = Operation.READ;
        f(operation);
        CompletableFuture completableFuture = new CompletableFuture();
        this.a.read(byteBuffer, e.get(this), byteBuffer, new DelegatingCompletionHandler(this, completableFuture, operation, (AnonymousClass1) null));
        return completableFuture;
    }

    @Override // java.nio.channels.AsynchronousByteChannel
    public Future<Integer> write(ByteBuffer byteBuffer) {
        Operation operation = Operation.WRITE;
        f(operation);
        CompletableFuture completableFuture = new CompletableFuture();
        this.a.write(byteBuffer, e.get(this), byteBuffer, new DelegatingCompletionHandler(this, completableFuture, operation, (AnonymousClass1) null));
        return completableFuture;
    }
}
