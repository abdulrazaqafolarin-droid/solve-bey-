package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxSampleFirst<T, U> extends InternalFluxOperator<T, T> {
    public final Function<? super T, ? extends Publisher<U>> h;

    public static final class SampleFirstMain<T, U> implements InnerOperator<T, T> {
        public static final AtomicReferenceFieldUpdater<SampleFirstMain, Subscription> j = AtomicReferenceFieldUpdater.newUpdater(SampleFirstMain.class, Subscription.class, "e");
        public static final AtomicReferenceFieldUpdater<SampleFirstMain, Subscription> k = AtomicReferenceFieldUpdater.newUpdater(SampleFirstMain.class, Subscription.class, "f");
        public static final AtomicLongFieldUpdater<SampleFirstMain> l = AtomicLongFieldUpdater.newUpdater(SampleFirstMain.class, "g");
        public static final AtomicIntegerFieldUpdater<SampleFirstMain> m = AtomicIntegerFieldUpdater.newUpdater(SampleFirstMain.class, "h");
        public static final AtomicReferenceFieldUpdater<SampleFirstMain, Throwable> n = AtomicReferenceFieldUpdater.newUpdater(SampleFirstMain.class, Throwable.class, "i");
        public final Function<? super T, ? extends Publisher<U>> a;
        public final CoreSubscriber<? super T> b;
        public final Context c;
        public volatile boolean d;
        public volatile Subscription e;
        public volatile Subscription f;
        public volatile long g;
        public volatile int h;
        public volatile Throwable i;

        public SampleFirstMain(CoreSubscriber<? super T> coreSubscriber, Function<? super T, ? extends Publisher<U>> function) {
            this.b = coreSubscriber;
            this.c = coreSubscriber.currentContext();
            this.a = function;
        }

        public void H() {
            this.d = false;
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super T> actual() {
            return this.b;
        }

        public void b() {
            Throwable thTerminate = Exceptions.terminate(n, this);
            if (thTerminate == null || thTerminate == Exceptions.TERMINATED) {
                this.b.onComplete();
            } else {
                this.b.onError(thTerminate);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Operators.terminate(j, this);
            Operators.terminate(k, this);
        }

        public void error(Throwable th) {
            if (!Exceptions.addThrowable(n, this, th)) {
                Operators.onErrorDropped(th, this.c);
            } else if (m.getAndIncrement(this) == 0) {
                b();
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.f));
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Operators.terminate(k, this);
            if (m.getAndIncrement(this) == 0) {
                b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            Operators.terminate(k, this);
            error(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.d) {
                Operators.onDiscard(t, this.c);
                return;
            }
            this.d = true;
            if (this.h == 0) {
                AtomicIntegerFieldUpdater<SampleFirstMain> atomicIntegerFieldUpdater = m;
                if (atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
                    this.b.onNext(t);
                    if (atomicIntegerFieldUpdater.decrementAndGet(this) != 0) {
                        b();
                        return;
                    }
                    try {
                        Publisher<U> publisherApply = this.a.apply(t);
                        Objects.requireNonNull(publisherApply, "The throttler returned a null publisher");
                        Publisher<U> publisher = publisherApply;
                        SampleFirstOther sampleFirstOther = new SampleFirstOther(this);
                        if (Operators.replace(k, this, sampleFirstOther)) {
                            publisher.subscribe(sampleFirstOther);
                        }
                    } catch (Throwable th) {
                        Operators.terminate(j, this);
                        error(Operators.onOperatorError(null, th, t, this.c));
                    }
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(j, this, subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            if (Operators.validate(j2)) {
                Operators.addCap(l, this, j2);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.e == Operators.cancelledSubscription());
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
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u(Throwable th) {
            Operators.terminate(j, this);
            error(th);
        }
    }

    public static final class SampleFirstOther<U> extends Operators.DeferredSubscription implements InnerConsumer<U> {
        public final SampleFirstMain<?, U> d;

        public SampleFirstOther(SampleFirstMain<?, U> sampleFirstMain) {
            this.d = sampleFirstMain;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.d.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.d.H();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.d.u(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(U u) {
            cancel();
            this.d.H();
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
            if (attr == Scannable.Attr.ACTUAL) {
                return this.d;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxSampleFirst(Flux<? extends T> flux, Function<? super T, ? extends Publisher<U>> function) {
        super(flux);
        Objects.requireNonNull(function, "throttler");
        this.h = function;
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
        SampleFirstMain sampleFirstMain = new SampleFirstMain(coreSubscriber, this.h);
        coreSubscriber.onSubscribe(sampleFirstMain);
        return sampleFirstMain;
    }
}
