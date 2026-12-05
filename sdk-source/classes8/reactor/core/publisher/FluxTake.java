package reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxTake<T> extends InternalFluxOperator<T, T> {
    public final long h;

    public static final class TakeConditionalSubscriber<T> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T> {
        public static final AtomicIntegerFieldUpdater<TakeConditionalSubscriber> g = AtomicIntegerFieldUpdater.newUpdater(TakeConditionalSubscriber.class, "f");
        public final Fuseable.ConditionalSubscriber<? super T> a;
        public final long b;
        public long c;
        public Subscription d;
        public boolean e;
        public volatile int f;

        public TakeConditionalSubscriber(Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, long j) {
            this.a = conditionalSubscriber;
            this.b = j;
            this.c = j;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            long j = this.c;
            if (j == 0) {
                this.d.cancel();
                onComplete();
                return;
            }
            long j2 = j - 1;
            this.c = j2;
            boolean z = j2 == 0;
            this.a.onNext(t);
            if (z) {
                this.d.cancel();
                onComplete();
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.d, subscription)) {
                if (this.b != 0) {
                    this.d = subscription;
                    this.a.onSubscribe(this);
                } else {
                    subscription.cancel();
                    this.e = true;
                    Operators.complete(this.a);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (this.f != 0 || !g.compareAndSet(this, 0, 1)) {
                this.d.request(j);
            } else if (j >= this.b) {
                this.d.request(Long.MAX_VALUE);
            } else {
                this.d.request(j);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.a.currentContext());
                return true;
            }
            long j = this.c;
            if (j == 0) {
                this.d.cancel();
                onComplete();
                return true;
            }
            long j2 = j - 1;
            this.c = j2;
            boolean z = j2 == 0;
            boolean zTryOnNext = this.a.tryOnNext(t);
            if (z) {
                this.d.cancel();
                onComplete();
            }
            return zTryOnNext;
        }
    }

    public static final class TakeFuseableSubscriber<T> implements Fuseable.QueueSubscription<T>, InnerOperator<T, T> {
        public static final AtomicIntegerFieldUpdater<TakeFuseableSubscriber> h = AtomicIntegerFieldUpdater.newUpdater(TakeFuseableSubscriber.class, "f");
        public final CoreSubscriber<? super T> a;
        public final long b;
        public long c;
        public Fuseable.QueueSubscription<T> d;
        public boolean e;
        public volatile int f;
        public int g;

        public TakeFuseableSubscriber(CoreSubscriber<? super T> coreSubscriber, long j) {
            this.a = coreSubscriber;
            this.b = j;
            this.c = j;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.d.cancel();
        }

        @Override // java.util.Collection
        public void clear() {
            this.d.clear();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.c == 0 || this.d.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.g == 2) {
                this.a.onNext(null);
                return;
            }
            if (this.e) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            long j = this.c;
            if (j == 0) {
                this.d.cancel();
                onComplete();
                return;
            }
            long j2 = j - 1;
            this.c = j2;
            boolean z = j2 == 0;
            this.a.onNext(t);
            if (z) {
                this.d.cancel();
                onComplete();
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.d, subscription)) {
                if (this.b != 0) {
                    this.d = (Fuseable.QueueSubscription) subscription;
                    this.a.onSubscribe(this);
                } else {
                    subscription.cancel();
                    this.e = true;
                    Operators.complete(this.a);
                }
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            if (this.e) {
                return null;
            }
            long j = this.c;
            T tPoll = this.d.poll();
            if (j == 0) {
                this.e = true;
                if (this.g == 2) {
                    this.d.cancel();
                    this.a.onComplete();
                }
                return null;
            }
            if (tPoll != null) {
                long j2 = j - 1;
                this.c = j2;
                if (j2 == 0 && !this.e) {
                    this.e = true;
                    if (this.g == 2) {
                        this.d.cancel();
                        this.a.onComplete();
                    }
                }
            }
            return tPoll;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (this.f != 0 || !h.compareAndSet(this, 0, 1)) {
                this.d.request(j);
            } else if (j >= this.b) {
                this.d.request(Long.MAX_VALUE);
            } else {
                this.d.request(j);
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            int iRequestFusion = this.d.requestFusion(i);
            this.g = iRequestFusion;
            return iRequestFusion;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.d.size();
        }
    }

    public static final class TakeSubscriber<T> implements InnerOperator<T, T> {
        public static final AtomicIntegerFieldUpdater<TakeSubscriber> g = AtomicIntegerFieldUpdater.newUpdater(TakeSubscriber.class, "f");
        public final CoreSubscriber<? super T> a;
        public final long b;
        public long c;
        public Subscription d;
        public boolean e;
        public volatile int f;

        public TakeSubscriber(CoreSubscriber<? super T> coreSubscriber, long j) {
            this.a = coreSubscriber;
            this.b = j;
            this.c = j;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            long j = this.c;
            if (j == 0) {
                this.d.cancel();
                onComplete();
                return;
            }
            long j2 = j - 1;
            this.c = j2;
            boolean z = j2 == 0;
            this.a.onNext(t);
            if (z) {
                this.d.cancel();
                onComplete();
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.d, subscription)) {
                if (this.b != 0) {
                    this.d = subscription;
                    this.a.onSubscribe(this);
                } else {
                    subscription.cancel();
                    this.e = true;
                    Operators.complete(this.a);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (this.f != 0 || !g.compareAndSet(this, 0, 1)) {
                this.d.request(j);
            } else if (j >= this.b) {
                this.d.request(Long.MAX_VALUE);
            } else {
                this.d.request(j);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxTake(Flux<? extends T> flux, long j) {
        super(flux);
        if (j >= 0) {
            this.h = j;
            return;
        }
        throw new IllegalArgumentException("n >= 0 required but it was " + j);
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
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new TakeConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this.h) : new TakeSubscriber(coreSubscriber, this.h);
    }
}
