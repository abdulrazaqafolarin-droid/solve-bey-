package reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxRetry<T> extends InternalFluxOperator<T, T> {
    public final long h;

    public static final class RetrySubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T> {
        public static final AtomicIntegerFieldUpdater<RetrySubscriber> r = AtomicIntegerFieldUpdater.newUpdater(RetrySubscriber.class, "p");
        public final CorePublisher<? extends T> n;
        public long o;
        public volatile int p;
        public long q;

        public RetrySubscriber(CorePublisher<? extends T> corePublisher, CoreSubscriber<? super T> coreSubscriber, long j) {
            super(coreSubscriber);
            this.n = corePublisher;
            this.o = j;
        }

        public void L() {
            if (r.getAndIncrement(this) == 0) {
                while (!isCancelled()) {
                    long j = this.q;
                    if (j != 0) {
                        this.q = 0L;
                        s(j);
                    }
                    this.n.subscribe((CoreSubscriber<? super Object>) this);
                    if (r.decrementAndGet(this) == 0) {
                        return;
                    }
                }
            }
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            long j = this.o;
            if (j != Long.MAX_VALUE) {
                if (j == 0) {
                    this.a.onError(th);
                    return;
                }
                this.o = j - 1;
            }
            L();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.q++;
            this.a.onNext((Object) t);
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxRetry(Flux<? extends T> flux, long j) {
        super(flux);
        if (j >= 0) {
            this.h = j;
            return;
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j);
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        RetrySubscriber retrySubscriber = new RetrySubscriber(this.source, coreSubscriber, this.h);
        coreSubscriber.onSubscribe(retrySubscriber);
        if (retrySubscriber.isCancelled()) {
            return null;
        }
        retrySubscriber.L();
        return null;
    }
}
