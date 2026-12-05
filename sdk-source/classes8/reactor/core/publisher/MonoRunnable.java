package reactor.core.publisher;

import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoRunnable<T> extends Mono<T> implements Callable<Void>, SourceProducer<T> {
    public final Runnable b;

    public MonoRunnable(Runnable runnable) {
        Objects.requireNonNull(runnable, "run");
        this.b = runnable;
    }

    @Override // reactor.core.publisher.Mono
    @Nullable
    public T block(Duration duration) {
        this.b.run();
        return null;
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
        MonoRunnableEagerSubscription monoRunnableEagerSubscription = new MonoRunnableEagerSubscription();
        coreSubscriber.onSubscribe(monoRunnableEagerSubscription);
        if (monoRunnableEagerSubscription.isCancelled()) {
            return;
        }
        try {
            this.b.run();
            coreSubscriber.onComplete();
        } catch (Throwable th) {
            coreSubscriber.onError(Operators.onOperatorError(th, coreSubscriber.currentContext()));
        }
    }

    @Override // java.util.concurrent.Callable
    @Nullable
    /* JADX INFO: renamed from: w1, reason: merged with bridge method [inline-methods] */
    public Void call() throws Exception {
        this.b.run();
        return null;
    }

    @Override // reactor.core.publisher.Mono
    @Nullable
    public T block() {
        this.b.run();
        return null;
    }

    public static final class MonoRunnableEagerSubscription extends AtomicBoolean implements Subscription {
        @Override // org.reactivestreams.Subscription
        public void cancel() {
            set(true);
        }

        public boolean isCancelled() {
            return get();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
        }
    }
}
