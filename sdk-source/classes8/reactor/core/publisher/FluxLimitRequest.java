package reactor.core.publisher;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxLimitRequest<T> extends InternalFluxOperator<T, T> {
    public final long h;

    public static class FluxLimitRequestSubscriber<T> implements InnerOperator<T, T> {
        public static final AtomicLongFieldUpdater<FluxLimitRequestSubscriber> f = AtomicLongFieldUpdater.newUpdater(FluxLimitRequestSubscriber.class, "e");
        public final CoreSubscriber<? super T> a;
        public Subscription b;
        public long c;
        public boolean d;
        public volatile long e;

        public FluxLimitRequestSubscriber(CoreSubscriber<? super T> coreSubscriber, long j) {
            this.a = coreSubscriber;
            this.c = j;
            this.e = j;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.b.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.d) {
                Operators.onErrorDropped(th, currentContext());
            } else {
                this.d = true;
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.d) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            long j = this.c;
            if (j > 0) {
                long j2 = j - 1;
                this.c = j2;
                this.a.onNext(t);
                if (j2 == 0) {
                    this.d = true;
                    this.b.cancel();
                    this.a.onComplete();
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.b, subscription)) {
                this.b = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            long j2;
            long j3;
            do {
                j2 = this.e;
                j3 = j2 <= j ? j2 : j;
            } while (!f.compareAndSet(this, j2, j2 - j3));
            if (j3 != 0) {
                this.b.request(j3);
            }
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.b;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.d);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxLimitRequest(Flux<T> flux, long j) {
        super(flux);
        if (j >= 0) {
            this.h = j;
            return;
        }
        throw new IllegalArgumentException("cap >= 0 required but it was " + j);
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return 0;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
            return Long.valueOf(this.h);
        }
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    @Nullable
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        if (this.h != 0) {
            return new FluxLimitRequestSubscriber(coreSubscriber, this.h);
        }
        Operators.complete(coreSubscriber);
        return null;
    }
}
