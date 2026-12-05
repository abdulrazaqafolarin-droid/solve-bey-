package reactor.core.publisher;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.Callable;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoSingleCallable<T> extends Mono<T> implements Callable<T>, SourceProducer<T> {
    public final Callable<? extends T> b;

    @Nullable
    public final T c;

    public MonoSingleCallable(Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "source");
        this.b = callable;
        this.c = null;
    }

    @Override // reactor.core.publisher.Mono
    public T block() {
        return block(Duration.ZERO);
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        T tCall = this.b.call();
        if (tCall == null && this.c == null) {
            throw new NoSuchElementException("Source was empty");
        }
        return tCall == null ? this.c : tCall;
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        Operators.MonoInnerProducerBase monoInnerProducerBase = new Operators.MonoInnerProducerBase(coreSubscriber);
        coreSubscriber.onSubscribe(monoInnerProducerBase);
        if (monoInnerProducerBase.isCancelled()) {
            return;
        }
        try {
            T tCall = this.b.call();
            if (tCall == null && this.c == null) {
                coreSubscriber.onError(new NoSuchElementException("Source was empty"));
            } else if (tCall == null) {
                monoInnerProducerBase.complete(this.c);
            } else {
                monoInnerProducerBase.complete(tCall);
            }
        } catch (Throwable th) {
            coreSubscriber.onError(Operators.onOperatorError(th, coreSubscriber.currentContext()));
        }
    }

    @Override // reactor.core.publisher.Mono
    public T block(Duration duration) {
        try {
            T tCall = this.b.call();
            if (tCall == null && this.c == null) {
                throw new NoSuchElementException("Source was empty");
            }
            return tCall == null ? this.c : tCall;
        } catch (Throwable th) {
            throw Exceptions.propagate(th);
        }
    }

    public MonoSingleCallable(Callable<? extends T> callable, T t) {
        Objects.requireNonNull(callable, "source");
        this.b = callable;
        Objects.requireNonNull(t, "defaultValue");
        this.c = t;
    }
}
