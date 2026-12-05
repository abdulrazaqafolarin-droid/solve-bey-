package reactor.core.publisher;

import java.util.stream.Stream;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public class SinkOneSerialized<T> extends SinkEmptySerialized<T> implements InternalOneSink<T>, ContextHolder {
    public final Sinks.One<T> g;

    public SinkOneSerialized(Sinks.One<T> one, ContextHolder contextHolder) {
        super(one, contextHolder);
        this.g = one;
    }

    @Override // reactor.core.publisher.SinkEmptySerialized, reactor.core.publisher.Sinks.Empty
    public /* bridge */ /* synthetic */ Mono asMono() {
        return super.asMono();
    }

    @Override // reactor.core.publisher.SinkEmptySerialized, reactor.core.publisher.ContextHolder
    public /* bridge */ /* synthetic */ Context currentContext() {
        return super.currentContext();
    }

    @Override // reactor.core.publisher.SinkEmptySerialized, reactor.core.publisher.Sinks.Empty
    public /* bridge */ /* synthetic */ int currentSubscriberCount() {
        return super.currentSubscriberCount();
    }

    @Override // reactor.core.publisher.InternalEmptySink, reactor.core.publisher.Sinks.Empty
    public /* bridge */ /* synthetic */ void emitEmpty(Sinks.EmitFailureHandler emitFailureHandler) {
        super.emitEmpty(emitFailureHandler);
    }

    @Override // reactor.core.publisher.InternalEmptySink, reactor.core.publisher.Sinks.Empty
    public /* bridge */ /* synthetic */ void emitError(Throwable th, Sinks.EmitFailureHandler emitFailureHandler) {
        super.emitError(th, emitFailureHandler);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // reactor.core.publisher.InternalOneSink, reactor.core.publisher.Sinks.One
    public /* bridge */ /* synthetic */ void emitValue(@Nullable Object obj, Sinks.EmitFailureHandler emitFailureHandler) {
        super.emitValue(obj, emitFailureHandler);
    }

    @Override // reactor.core.publisher.SinkEmptySerialized, reactor.core.Scannable
    public /* bridge */ /* synthetic */ Stream inners() {
        return super.inners();
    }

    @Override // reactor.core.publisher.SinkEmptySerialized, reactor.core.Scannable
    public /* bridge */ /* synthetic */ Object scanUnsafe(Scannable.Attr attr) {
        return super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.Sinks.One
    public Sinks.EmitResult tryEmitValue(T t) {
        Thread threadCurrentThread = Thread.currentThread();
        if (!b(threadCurrentThread)) {
            return Sinks.EmitResult.FAIL_NON_SERIALIZED;
        }
        try {
            return this.g.tryEmitValue(t);
        } finally {
            if (SinksSpecs.AbstractSerializedSink.c.decrementAndGet(this) == 0) {
                androidx.concurrent.futures.a.a(SinksSpecs.AbstractSerializedSink.d, this, threadCurrentThread, (Object) null);
            }
        }
    }
}
