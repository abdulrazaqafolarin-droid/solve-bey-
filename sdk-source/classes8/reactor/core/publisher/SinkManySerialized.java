package reactor.core.publisher;

import java.util.Objects;
import java.util.stream.Stream;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class SinkManySerialized<T> extends SinksSpecs.AbstractSerializedSink implements InternalManySink<T>, Scannable {
    public final Sinks.Many<T> e;
    public final ContextHolder f;

    public SinkManySerialized(Sinks.Many<T> many, ContextHolder contextHolder) {
        this.e = many;
        this.f = contextHolder;
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Flux<T> asFlux() {
        return this.e.asFlux();
    }

    @Override // reactor.core.publisher.ContextHolder
    public Context currentContext() {
        return this.f.currentContext();
    }

    @Override // reactor.core.publisher.Sinks.Many
    public int currentSubscriberCount() {
        return this.e.currentSubscriberCount();
    }

    @Override // reactor.core.Scannable
    public Stream<? extends Scannable> inners() {
        return Scannable.from(this.e).inners();
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        return this.e.scanUnsafe(attr);
    }

    public String toString() {
        return this.e.toString();
    }

    @Override // reactor.core.publisher.Sinks.Many
    public final Sinks.EmitResult tryEmitComplete() {
        Thread threadCurrentThread = Thread.currentThread();
        if (!b(threadCurrentThread)) {
            return Sinks.EmitResult.FAIL_NON_SERIALIZED;
        }
        try {
            return this.e.tryEmitComplete();
        } finally {
            if (SinksSpecs.AbstractSerializedSink.c.decrementAndGet(this) == 0) {
                androidx.concurrent.futures.a.a(SinksSpecs.AbstractSerializedSink.d, this, threadCurrentThread, (Object) null);
            }
        }
    }

    @Override // reactor.core.publisher.Sinks.Many
    public final Sinks.EmitResult tryEmitError(Throwable th) {
        Objects.requireNonNull(th, "t is null in sink.error(t)");
        Thread threadCurrentThread = Thread.currentThread();
        if (!b(threadCurrentThread)) {
            return Sinks.EmitResult.FAIL_NON_SERIALIZED;
        }
        try {
            return this.e.tryEmitError(th);
        } finally {
            if (SinksSpecs.AbstractSerializedSink.c.decrementAndGet(this) == 0) {
                androidx.concurrent.futures.a.a(SinksSpecs.AbstractSerializedSink.d, this, threadCurrentThread, (Object) null);
            }
        }
    }

    @Override // reactor.core.publisher.Sinks.Many
    public final Sinks.EmitResult tryEmitNext(T t) {
        Objects.requireNonNull(t, "t is null in sink.next(t)");
        Thread threadCurrentThread = Thread.currentThread();
        if (!b(threadCurrentThread)) {
            return Sinks.EmitResult.FAIL_NON_SERIALIZED;
        }
        try {
            return this.e.tryEmitNext(t);
        } finally {
            if (SinksSpecs.AbstractSerializedSink.c.decrementAndGet(this) == 0) {
                androidx.concurrent.futures.a.a(SinksSpecs.AbstractSerializedSink.d, this, threadCurrentThread, (Object) null);
            }
        }
    }
}
