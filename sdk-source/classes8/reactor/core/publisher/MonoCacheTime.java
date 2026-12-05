package reactor.core.publisher;

import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.function.Supplier;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;
import reactor.util.Logger;
import reactor.util.Loggers;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
class MonoCacheTime<T> extends InternalMonoOperator<T, T> implements Runnable {
    public static final Duration f = Duration.ofMillis(Long.MAX_VALUE);
    public static final Logger g = Loggers.getLogger((Class<?>) MonoCacheTime.class);
    public static final AtomicReferenceFieldUpdater<MonoCacheTime, Signal> h = AtomicReferenceFieldUpdater.newUpdater(MonoCacheTime.class, Signal.class, "e");
    public static final Signal<?> i = new ImmutableSignal(Context.empty(), SignalType.ON_NEXT, null, null, null);
    public final Function<? super Signal<T>, Duration> c;
    public final Scheduler d;
    public volatile Signal<T> e;

    public static final class CacheMonoSubscriber<T> extends Operators.MonoSubscriber<T, T> {
        public CoordinatorSubscriber<T> c;

        public CacheMonoSubscriber(CoreSubscriber<? super T> coreSubscriber) {
            super(coreSubscriber);
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            CoordinatorSubscriber<T> coordinatorSubscriber = this.c;
            if (coordinatorSubscriber != null) {
                coordinatorSubscriber.u(this);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static final class CoordinatorSubscriber<T> implements InnerConsumer<T>, Signal<T> {
        public static final AtomicReferenceFieldUpdater<CoordinatorSubscriber, Subscription> d = AtomicReferenceFieldUpdater.newUpdater(CoordinatorSubscriber.class, Subscription.class, "b");
        public static final AtomicReferenceFieldUpdater<CoordinatorSubscriber, Operators.MonoSubscriber[]> e = AtomicReferenceFieldUpdater.newUpdater(CoordinatorSubscriber.class, Operators.MonoSubscriber[].class, "c");
        public static final Operators.MonoSubscriber[] f = new Operators.MonoSubscriber[0];
        public static final Operators.MonoSubscriber[] g = new Operators.MonoSubscriber[0];
        public final MonoCacheTime<T> a;
        public volatile Subscription b;
        public volatile Operators.MonoSubscriber<T, T>[] c = g;

        public CoordinatorSubscriber(MonoCacheTime<T> monoCacheTime) {
            this.a = monoCacheTime;
        }

        public final void H(Signal<T> signal) {
            Signal<T> signalError;
            Duration durationApply;
            if (androidx.concurrent.futures.a.a(MonoCacheTime.h, this.a, this, signal)) {
                try {
                    durationApply = this.a.c.apply(signal);
                    signalError = signal;
                } catch (Throwable th) {
                    signalError = Signal.error(th);
                    MonoCacheTime.h.set(this.a, signalError);
                    if (signal.isOnError()) {
                        Exceptions.addSuppressed(th, signal.getThrowable());
                    }
                    durationApply = null;
                }
                if (durationApply == null) {
                    if (signal.isOnNext()) {
                        Operators.onNextDropped(signal.get(), currentContext());
                    }
                    this.a.run();
                } else if (durationApply.isZero()) {
                    this.a.run();
                } else if (!durationApply.equals(MonoCacheTime.f)) {
                    MonoCacheTime<T> monoCacheTime = this.a;
                    monoCacheTime.d.schedule(monoCacheTime, durationApply.toNanos(), TimeUnit.NANOSECONDS);
                }
                signal = signalError;
            }
            for (Operators.MonoSubscriber monoSubscriber : e.getAndSet(this, f)) {
                if (signal.isOnNext()) {
                    monoSubscriber.complete(signal.get());
                } else if (signal.isOnError()) {
                    monoSubscriber.onError(signal.getThrowable());
                } else {
                    monoSubscriber.onComplete();
                }
            }
        }

        public final boolean b(Operators.MonoSubscriber<T, T> monoSubscriber) {
            Operators.MonoSubscriber<T, T>[] monoSubscriberArr;
            Operators.MonoSubscriber[] monoSubscriberArr2;
            do {
                monoSubscriberArr = this.c;
                if (monoSubscriberArr == f) {
                    return false;
                }
                int length = monoSubscriberArr.length;
                monoSubscriberArr2 = new Operators.MonoSubscriber[length + 1];
                System.arraycopy(monoSubscriberArr, 0, monoSubscriberArr2, 0, length);
                monoSubscriberArr2[length] = monoSubscriber;
            } while (!androidx.concurrent.futures.a.a(e, this, monoSubscriberArr, monoSubscriberArr2));
            return true;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return Operators.o(this.c);
        }

        @Override // reactor.core.publisher.Signal, java.util.function.Supplier
        public T get() {
            throw new UnsupportedOperationException("illegal signal use");
        }

        @Override // reactor.core.publisher.Signal
        public ContextView getContextView() {
            throw new UnsupportedOperationException("illegal signal use: getContextView");
        }

        @Override // reactor.core.publisher.Signal
        public Subscription getSubscription() {
            throw new UnsupportedOperationException("illegal signal use");
        }

        @Override // reactor.core.publisher.Signal
        public Throwable getThrowable() {
            throw new UnsupportedOperationException("illegal signal use");
        }

        @Override // reactor.core.publisher.Signal
        public SignalType getType() {
            throw new UnsupportedOperationException("illegal signal use");
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            H(Signal.complete());
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.a.e != this) {
                Operators.p(th, this.c);
            } else {
                H(Signal.error(th));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.a.e != this) {
                Operators.q(t, this.c);
            } else {
                H(Signal.next(t));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.b, subscription)) {
                this.b = subscription;
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        public final void u(Operators.MonoSubscriber<T, T> monoSubscriber) {
            Operators.MonoSubscriber<T, T>[] monoSubscriberArr;
            Operators.MonoSubscriber[] monoSubscriberArr2;
            do {
                monoSubscriberArr = this.c;
                if (monoSubscriberArr == f || monoSubscriberArr == g) {
                    return;
                }
                int length = monoSubscriberArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (monoSubscriberArr[i] == monoSubscriber) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    monoSubscriberArr2 = g;
                } else {
                    Operators.MonoSubscriber[] monoSubscriberArr3 = new Operators.MonoSubscriber[length - 1];
                    System.arraycopy(monoSubscriberArr, 0, monoSubscriberArr3, 0, i);
                    System.arraycopy(monoSubscriberArr, i + 1, monoSubscriberArr3, i, (length - i) - 1);
                    monoSubscriberArr2 = monoSubscriberArr3;
                }
            } while (!androidx.concurrent.futures.a.a(e, this, monoSubscriberArr, monoSubscriberArr2));
        }
    }

    public MonoCacheTime(Mono<? extends T> mono, final Duration duration, Scheduler scheduler) {
        super(mono);
        Objects.requireNonNull(duration, "ttl must not be null");
        Objects.requireNonNull(scheduler, "clock must not be null");
        this.c = new Function() { // from class: reactor.core.publisher.d4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MonoCacheTime.A1(duration, (Signal) obj);
            }
        };
        this.d = scheduler;
        this.e = (Signal<T>) i;
    }

    public static /* synthetic */ Duration B1(Signal signal) {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Duration C1(Function function, Function function2, Supplier supplier, Signal signal) {
        if (signal.isOnNext()) {
            return (Duration) function.apply(signal.get());
        }
        return signal.isOnError() ? (Duration) function2.apply(signal.getThrowable()) : (Duration) supplier.get();
    }

    @Override // java.lang.Runnable
    public void run() {
        g.debug("expired {}", this.e);
        this.e = (Signal<T>) i;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        CoordinatorSubscriber<T> coordinatorSubscriber;
        boolean z;
        CacheMonoSubscriber cacheMonoSubscriber = new CacheMonoSubscriber(coreSubscriber);
        coreSubscriber.onSubscribe(cacheMonoSubscriber);
        while (true) {
            Signal<T> signal = this.e;
            Signal<?> signal2 = i;
            if (signal != signal2 && !(signal instanceof CoordinatorSubscriber)) {
                if (signal.isOnNext()) {
                    cacheMonoSubscriber.complete(signal.get());
                    return null;
                }
                if (signal.isOnComplete()) {
                    cacheMonoSubscriber.onComplete();
                    return null;
                }
                cacheMonoSubscriber.onError(signal.getThrowable());
                return null;
            }
            if (signal == signal2) {
                coordinatorSubscriber = new CoordinatorSubscriber<>(this);
                if (androidx.concurrent.futures.a.a(h, this, signal2, coordinatorSubscriber)) {
                    z = true;
                } else {
                    continue;
                }
            } else {
                coordinatorSubscriber = (CoordinatorSubscriber) signal;
                z = false;
            }
            if (coordinatorSubscriber.b(cacheMonoSubscriber)) {
                if (cacheMonoSubscriber.isCancelled()) {
                    coordinatorSubscriber.u(cacheMonoSubscriber);
                } else {
                    cacheMonoSubscriber.c = coordinatorSubscriber;
                }
                if (!z) {
                    return null;
                }
                this.source.subscribe((CoreSubscriber<? super Object>) coordinatorSubscriber);
                return null;
            }
        }
    }

    public MonoCacheTime(Mono<? extends T> mono) {
        this(mono, new Function() { // from class: reactor.core.publisher.e4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MonoCacheTime.B1((Signal) obj);
            }
        }, Schedulers.immediate());
    }

    public MonoCacheTime(Mono<? extends T> mono, Function<? super Signal<T>, Duration> function, Scheduler scheduler) {
        super(mono);
        this.c = function;
        this.d = scheduler;
        this.e = (Signal<T>) i;
    }

    public MonoCacheTime(Mono<? extends T> mono, final Function<? super T, Duration> function, final Function<Throwable, Duration> function2, final Supplier<Duration> supplier, Scheduler scheduler) {
        super(mono);
        Objects.requireNonNull(function, "valueTtlGenerator must not be null");
        Objects.requireNonNull(function2, "errorTtlGenerator must not be null");
        Objects.requireNonNull(supplier, "emptyTtlGenerator must not be null");
        Objects.requireNonNull(scheduler, "clock must not be null");
        this.c = new Function() { // from class: reactor.core.publisher.c4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MonoCacheTime.C1(function, function2, supplier, (Signal) obj);
            }
        };
        this.d = scheduler;
        this.e = (Signal<T>) i;
    }

    public static /* synthetic */ Duration A1(Duration duration, Signal signal) {
        return duration;
    }
}
