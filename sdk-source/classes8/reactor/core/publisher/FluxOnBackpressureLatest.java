package reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxOnBackpressureLatest<T> extends InternalFluxOperator<T, T> {

    public static final class LatestSubscriber<T> implements InnerOperator<T, T> {
        public static final AtomicLongFieldUpdater<LatestSubscriber> j = AtomicLongFieldUpdater.newUpdater(LatestSubscriber.class, "c");
        public static final AtomicIntegerFieldUpdater<LatestSubscriber> k = AtomicIntegerFieldUpdater.newUpdater(LatestSubscriber.class, "d");
        public static final AtomicReferenceFieldUpdater<LatestSubscriber, Object> l = AtomicReferenceFieldUpdater.newUpdater(LatestSubscriber.class, Object.class, "i");
        public final CoreSubscriber<? super T> a;
        public final Context b;
        public volatile long c;
        public volatile int d;
        public Subscription e;
        public Throwable f;
        public volatile boolean g;
        public volatile boolean h;
        public volatile T i;

        public LatestSubscriber(CoreSubscriber<? super T> coreSubscriber) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public boolean b(boolean z, boolean z2, Subscriber<? super T> subscriber) {
            if (this.h) {
                Object andSet = l.getAndSet(this, null);
                if (andSet != null) {
                    Operators.onDiscard(andSet, this.b);
                }
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.f;
            if (th == null) {
                if (!z2) {
                    return false;
                }
                subscriber.onComplete();
                return true;
            }
            Object andSet2 = l.getAndSet(this, null);
            if (andSet2 != null) {
                Operators.onDiscard(andSet2, this.b);
            }
            subscriber.onError(th);
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Object andSet;
            if (this.h) {
                return;
            }
            this.h = true;
            this.e.cancel();
            if (k.getAndIncrement(this) != 0 || (andSet = l.getAndSet(this, null)) == null) {
                return;
            }
            Operators.onDiscard(andSet, this.b);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.g = true;
            u();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f = th;
            this.g = true;
            u();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            Object andSet = l.getAndSet(this, t);
            if (andSet != null) {
                Operators.onDiscard(andSet, this.b);
            }
            u();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.e, subscription)) {
                this.e = subscription;
                this.a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            if (Operators.validate(j2)) {
                Operators.addCap(j, this, j2);
                u();
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.c);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.g);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.h);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.i != null ? 1 : 0);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.f;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u() {
            if (k.getAndIncrement(this) != 0) {
                return;
            }
            CoreSubscriber<? super T> coreSubscriber = this.a;
            int iAddAndGet = 1;
            do {
                if (b(this.g, this.i == null, coreSubscriber)) {
                    return;
                }
                long j2 = this.c;
                long j3 = 0;
                while (j2 != j3) {
                    boolean z = this.g;
                    Object andSet = l.getAndSet(this, null);
                    boolean z2 = andSet == null;
                    if (b(z, z2, coreSubscriber)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    coreSubscriber.onNext(andSet);
                    j3++;
                }
                if (j2 == j3) {
                    if (b(this.g, this.i == null, coreSubscriber)) {
                        return;
                    }
                }
                if (j3 != 0 && j2 != Long.MAX_VALUE) {
                    Operators.produced(j, this, j3);
                }
                iAddAndGet = k.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    public FluxOnBackpressureLatest(Flux<? extends T> flux) {
        super(flux);
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new LatestSubscriber(coreSubscriber);
    }
}
