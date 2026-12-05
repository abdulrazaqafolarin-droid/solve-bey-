package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxSampleTimeout<T, U> extends InternalFluxOperator<T, T> {
    public final Function<? super T, ? extends Publisher<U>> h;
    public final Supplier<Queue<Object>> i;

    public static final class SampleTimeoutMain<T, U> implements InnerOperator<T, T> {
        public static final AtomicReferenceFieldUpdater<SampleTimeoutMain, Subscription> m = AtomicReferenceFieldUpdater.newUpdater(SampleTimeoutMain.class, Subscription.class, "e");
        public static final AtomicReferenceFieldUpdater<SampleTimeoutMain, Subscription> n = AtomicReferenceFieldUpdater.newUpdater(SampleTimeoutMain.class, Subscription.class, "f");
        public static final AtomicLongFieldUpdater<SampleTimeoutMain> o = AtomicLongFieldUpdater.newUpdater(SampleTimeoutMain.class, "g");
        public static final AtomicIntegerFieldUpdater<SampleTimeoutMain> p = AtomicIntegerFieldUpdater.newUpdater(SampleTimeoutMain.class, "h");
        public static final AtomicReferenceFieldUpdater<SampleTimeoutMain, Throwable> q = AtomicReferenceFieldUpdater.newUpdater(SampleTimeoutMain.class, Throwable.class, "i");
        public static final AtomicLongFieldUpdater<SampleTimeoutMain> r = AtomicLongFieldUpdater.newUpdater(SampleTimeoutMain.class, "l");
        public final Function<? super T, ? extends Publisher<U>> a;
        public final Queue<SampleTimeoutOther<T, U>> b;
        public final CoreSubscriber<? super T> c;
        public final Context d;
        public volatile Subscription e;
        public volatile Subscription f;
        public volatile long g;
        public volatile int h;
        public volatile Throwable i;
        public volatile boolean j;
        public volatile boolean k;
        public volatile long l;

        public SampleTimeoutMain(CoreSubscriber<? super T> coreSubscriber, Function<? super T, ? extends Publisher<U>> function, Queue<SampleTimeoutOther<T, U>> queue) {
            this.c = coreSubscriber;
            this.d = coreSubscriber.currentContext();
            this.a = function;
            this.b = queue;
        }

        public void H(long j, Throwable th) {
            if (j != this.l) {
                Operators.onErrorDropped(th, this.d);
            } else {
                Operators.terminate(m, this);
                error(th);
            }
        }

        public void I(SampleTimeoutOther<T, U> sampleTimeoutOther) {
            this.b.offer(sampleTimeoutOther);
            u();
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super T> actual() {
            return this.c;
        }

        public boolean b(boolean z, boolean z2, Subscriber<?> subscriber, Queue<SampleTimeoutOther<T, U>> queue) {
            if (this.k) {
                Operators.onDiscardQueueWithClear(queue, this.d, new c2());
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable thTerminate = Exceptions.terminate(q, this);
            if (thTerminate == null || thTerminate == Exceptions.TERMINATED) {
                if (!z2) {
                    return false;
                }
                subscriber.onComplete();
                return true;
            }
            cancel();
            Operators.onDiscardQueueWithClear(queue, this.d, new c2());
            subscriber.onError(thTerminate);
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.k) {
                return;
            }
            this.k = true;
            Operators.terminate(m, this);
            Operators.terminate(n, this);
            Operators.onDiscardQueueWithClear(this.b, this.d, new c2());
        }

        public void error(Throwable th) {
            if (!Exceptions.addThrowable(q, this, th)) {
                Operators.onErrorDropped(th, this.d);
            } else {
                this.j = true;
                u();
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.f));
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Subscription subscription = this.f;
            if (subscription instanceof SampleTimeoutOther) {
                SampleTimeoutOther sampleTimeoutOther = (SampleTimeoutOther) subscription;
                sampleTimeoutOther.cancel();
                sampleTimeoutOther.onComplete();
            }
            this.j = true;
            u();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            Operators.terminate(n, this);
            error(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            long jIncrementAndGet = r.incrementAndGet(this);
            AtomicReferenceFieldUpdater<SampleTimeoutMain, Subscription> atomicReferenceFieldUpdater = n;
            if (Operators.set(atomicReferenceFieldUpdater, this, Operators.emptySubscription())) {
                try {
                    Publisher<U> publisherApply = this.a.apply(t);
                    Objects.requireNonNull(publisherApply, "throttler returned a null publisher");
                    Publisher<U> publisher = publisherApply;
                    SampleTimeoutOther sampleTimeoutOther = new SampleTimeoutOther(this, t, jIncrementAndGet);
                    if (Operators.replace(atomicReferenceFieldUpdater, this, sampleTimeoutOther)) {
                        publisher.subscribe(sampleTimeoutOther);
                    }
                } catch (Throwable th) {
                    onError(Operators.onOperatorError(this.e, th, t, this.d));
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(m, this, subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(o, this, j);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.j);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.k);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.i;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.g);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.b.size());
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u() {
            if (p.getAndIncrement(this) != 0) {
                return;
            }
            CoreSubscriber<? super T> coreSubscriber = this.c;
            Queue<SampleTimeoutOther<T, U>> queue = this.b;
            int iAddAndGet = 1;
            while (true) {
                boolean z = this.j;
                SampleTimeoutOther<T, U> sampleTimeoutOtherPoll = queue.poll();
                boolean z2 = sampleTimeoutOtherPoll == null;
                if (b(z, z2, coreSubscriber, queue)) {
                    return;
                }
                if (z2) {
                    iAddAndGet = p.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (sampleTimeoutOtherPoll.f == this.l) {
                    long j = this.g;
                    if (j == 0) {
                        cancel();
                        Operators.onDiscardQueueWithClear(queue, this.d, new c2());
                        IllegalStateException illegalStateExceptionFailWithOverflow = Exceptions.failWithOverflow("Could not emit value due to lack of requests");
                        AtomicReferenceFieldUpdater<SampleTimeoutMain, Throwable> atomicReferenceFieldUpdater = q;
                        Exceptions.addThrowable(atomicReferenceFieldUpdater, this, illegalStateExceptionFailWithOverflow);
                        coreSubscriber.onError(Exceptions.terminate(atomicReferenceFieldUpdater, this));
                        return;
                    }
                    coreSubscriber.onNext(sampleTimeoutOtherPoll.e);
                    if (j != Long.MAX_VALUE) {
                        o.decrementAndGet(this);
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public static final class SampleTimeoutOther<T, U> extends Operators.DeferredSubscription implements InnerConsumer<U> {
        public static final AtomicIntegerFieldUpdater<SampleTimeoutOther> h = AtomicIntegerFieldUpdater.newUpdater(SampleTimeoutOther.class, "g");
        public final SampleTimeoutMain<T, U> d;
        public final T e;
        public final long f;
        public volatile int g;

        public SampleTimeoutOther(SampleTimeoutMain<T, U> sampleTimeoutMain, T t, long j) {
            this.d = sampleTimeoutMain;
            this.e = t;
            this.f = j;
        }

        public final Stream<T> b() {
            return Stream.of(this.e);
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.d.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (h.compareAndSet(this, 0, 1)) {
                this.d.I(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (h.compareAndSet(this, 0, 1)) {
                this.d.H(this.f, th);
            } else {
                Operators.onErrorDropped(th, this.d.currentContext());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(U u) {
            if (h.compareAndSet(this, 0, 1)) {
                cancel();
                this.d.I(this);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (set(subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.publisher.Operators.DeferredSubscription, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.g == 1);
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.d;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxSampleTimeout(Flux<? extends T> flux, Function<? super T, ? extends Publisher<U>> function, Supplier<Queue<Object>> supplier) {
        super(flux);
        Objects.requireNonNull(function, "throttler");
        this.h = function;
        Objects.requireNonNull(supplier, "queueSupplier");
        this.i = supplier;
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
        SampleTimeoutMain sampleTimeoutMain = new SampleTimeoutMain(coreSubscriber, this.h, this.i.get());
        coreSubscriber.onSubscribe(sampleTimeoutMain);
        return sampleTimeoutMain;
    }
}
