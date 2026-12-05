package reactor.core.publisher;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.Predicate;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxOnErrorReturn<T> extends InternalFluxOperator<T, T> {

    @Nullable
    public final Predicate<? super Throwable> h;

    @Nullable
    public final T i;

    public static final class ReturnSubscriber<T> implements InnerOperator<T, T> {
        public static final AtomicLongFieldUpdater<ReturnSubscriber> g = AtomicLongFieldUpdater.newUpdater(ReturnSubscriber.class, "f");
        public final CoreSubscriber<? super T> a;
        public final boolean b;
        public Subscription c;

        @Nullable
        public final Predicate<? super Throwable> d;

        @Nullable
        public final T e;
        public volatile long f;

        public ReturnSubscriber(CoreSubscriber<? super T> coreSubscriber, @Nullable Predicate<? super Throwable> predicate, @Nullable T t, boolean z) {
            this.a = coreSubscriber;
            this.d = predicate;
            this.e = t;
            this.b = z;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public void b() {
            AtomicLongFieldUpdater<ReturnSubscriber> atomicLongFieldUpdater;
            long j;
            do {
                atomicLongFieldUpdater = g;
                j = atomicLongFieldUpdater.get(this);
                if (j == Long.MAX_VALUE || j <= 0) {
                    return;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j, j - 1));
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (g.getAndSet(this, -3L) != -3) {
                this.c.cancel();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f != -3) {
                g.set(this, -2L);
                this.a.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            Predicate<? super Throwable> predicate = this.d;
            if (predicate != null && !predicate.test(th)) {
                if (this.f != -3) {
                    g.set(this, -2L);
                    this.a.onError(th);
                    return;
                }
                return;
            }
            if (this.e == null) {
                if (this.f != -3) {
                    g.set(this, -2L);
                    this.a.onComplete();
                    return;
                }
                return;
            }
            if (this.f > 0) {
                g.set(this, -2L);
                this.a.onNext(this.e);
                this.a.onComplete();
                return;
            }
            AtomicLongFieldUpdater<ReturnSubscriber> atomicLongFieldUpdater = g;
            if (atomicLongFieldUpdater.compareAndSet(this, 0L, -1L) || this.f <= 0) {
                return;
            }
            atomicLongFieldUpdater.set(this, -2L);
            this.a.onNext(this.e);
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            b();
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.c, subscription)) {
                this.c = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            AtomicLongFieldUpdater<ReturnSubscriber> atomicLongFieldUpdater;
            long j2;
            do {
                atomicLongFieldUpdater = g;
                j2 = atomicLongFieldUpdater.get(this);
                if (j2 == Long.MAX_VALUE || j2 < -1) {
                    return;
                }
                if (j2 == -1) {
                    if (atomicLongFieldUpdater.compareAndSet(this, j2, -2L)) {
                        T t = this.e;
                        if (t != null) {
                            this.a.onNext(t);
                        }
                        this.a.onComplete();
                        if (this.b) {
                            this.c.request(j);
                            this.c.cancel();
                            return;
                        }
                        return;
                    }
                    return;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j2, Operators.addCap(j2, j)));
            this.c.request(j);
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            long j = this.f;
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(j == -3);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(j == -2);
            }
            if (attr != Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return super.scanUnsafe(attr);
            }
            if (j <= 0) {
                j = 0;
            }
            return Long.valueOf(j);
        }
    }

    public FluxOnErrorReturn(Flux<? extends T> flux, @Nullable Predicate<? super Throwable> predicate, @Nullable T t) {
        super(flux);
        this.h = predicate;
        this.i = t;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new ReturnSubscriber(coreSubscriber, this.h, this.i, false);
    }
}
