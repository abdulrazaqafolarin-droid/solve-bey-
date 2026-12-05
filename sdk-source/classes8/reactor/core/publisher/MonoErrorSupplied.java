package reactor.core.publisher;

import java.time.Duration;
import java.util.Objects;
import java.util.function.Supplier;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoErrorSupplied<T> extends Mono<T> implements Fuseable.ScalarCallable<T>, SourceProducer<T> {
    public final Supplier<? extends Throwable> b;

    public MonoErrorSupplied(Supplier<? extends Throwable> supplier) {
        Objects.requireNonNull(supplier, "errorSupplier");
        this.b = supplier;
    }

    @Override // reactor.core.publisher.Mono
    public T block(Duration duration) {
        Throwable th = this.b.get();
        Objects.requireNonNull(th, "the errorSupplier returned null");
        throw Exceptions.propagate(th);
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        Throwable th = this.b.get();
        Objects.requireNonNull(th, "the errorSupplier returned null");
        Throwable th2 = th;
        if (th2 instanceof Exception) {
            throw ((Exception) th2);
        }
        throw Exceptions.propagate(th2);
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
        Throwable th = this.b.get();
        Objects.requireNonNull(th, "the errorSupplier returned null");
        Operators.error(coreSubscriber, th);
    }

    @Override // reactor.core.publisher.Mono
    public T block() {
        Throwable th = this.b.get();
        Objects.requireNonNull(th, "the errorSupplier returned null");
        throw Exceptions.propagate(th);
    }
}
