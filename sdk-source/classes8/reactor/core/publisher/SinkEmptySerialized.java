package reactor.core.publisher;

import java.util.Objects;
import java.util.stream.Stream;
import reactor.core.Scannable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
class SinkEmptySerialized<T> extends SinksSpecs.AbstractSerializedSink implements InternalEmptySink<T>, ContextHolder {
    public final Sinks.Empty<T> e;
    public final ContextHolder f;

    public SinkEmptySerialized(Sinks.Empty<T> empty, ContextHolder contextHolder) {
        this.e = empty;
        this.f = contextHolder;
    }

    @Override // reactor.core.publisher.Sinks.Empty
    public Mono<T> asMono() {
        return this.e.asMono();
    }

    @Override // reactor.core.publisher.ContextHolder
    public Context currentContext() {
        return this.f.currentContext();
    }

    @Override // reactor.core.publisher.Sinks.Empty
    public int currentSubscriberCount() {
        return this.e.currentSubscriberCount();
    }

    @Override // reactor.core.Scannable
    public Stream<? extends Scannable> inners() {
        return this.e.inners();
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return this.e.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.Sinks.Empty
    public final Sinks.EmitResult tryEmitEmpty() {
        Thread threadCurrentThread = Thread.currentThread();
        if (!b(threadCurrentThread)) {
            return Sinks.EmitResult.FAIL_NON_SERIALIZED;
        }
        try {
            return this.e.tryEmitEmpty();
        } finally {
            if (SinksSpecs.AbstractSerializedSink.c.decrementAndGet(this) == 0) {
                androidx.concurrent.futures.a.a(SinksSpecs.AbstractSerializedSink.d, this, threadCurrentThread, (Object) null);
            }
        }
    }

    @Override // reactor.core.publisher.Sinks.Empty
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
}
