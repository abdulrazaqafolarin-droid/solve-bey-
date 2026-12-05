package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.function.BiFunction;
import okhttp3.internal.ws.RealWebSocket;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxSwitchOnFirst<T, R> extends InternalFluxOperator<T, R> {
    public final BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends R>> h;
    public final boolean i;

    public static abstract class AbstractSwitchOnFirstMain<T, R> extends Flux<T> implements InnerOperator<T, R> {
        public static final AtomicIntegerFieldUpdater<AbstractSwitchOnFirstMain> r = AtomicIntegerFieldUpdater.newUpdater(AbstractSwitchOnFirstMain.class, "q");

        @Nullable
        public final StateLogger g;
        public final SwitchOnFirstControlSubscriber<? super R> h;
        public final BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends R>> i;
        public Subscription j;
        public boolean k;
        public boolean l;
        public T m;
        public Throwable n;
        public boolean o;
        public CoreSubscriber<? super T> p;
        public volatile int q;

        public AbstractSwitchOnFirstMain(CoreSubscriber<? super R> coreSubscriber, BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends R>> biFunction, boolean z, @Nullable StateLogger stateLogger) {
            this.h = coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new SwitchOnFirstConditionalControlSubscriber<>(this, (Fuseable.ConditionalSubscriber) coreSubscriber, z) : new SwitchOnFirstControlSubscriber<>(this, coreSubscriber, z);
            this.i = biFunction;
            this.g = stateLogger;
        }

        public final void O1() {
            long jD2 = FluxSwitchOnFirst.d2(this);
            if (FluxSwitchOnFirst.Q1(jD2) || FluxSwitchOnFirst.V1(jD2)) {
                return;
            }
            this.j.cancel();
            if (!FluxSwitchOnFirst.O1(jD2) || FluxSwitchOnFirst.P1(jD2)) {
                if (FluxSwitchOnFirst.U1(jD2)) {
                    synchronized (this) {
                        this.p.onError(new CancellationException("FluxSwitchOnFirst has already been cancelled"));
                    }
                    return;
                }
                return;
            }
            if (FluxSwitchOnFirst.S1(jD2)) {
                return;
            }
            T t = this.m;
            this.m = null;
            Operators.onDiscard(t, currentContext());
            if (FluxSwitchOnFirst.U1(jD2)) {
                this.p.onError(new CancellationException("FluxSwitchOnFirst has already been cancelled"));
            }
        }

        public abstract CoreSubscriber<? super T> P1(CoreSubscriber<? super T> coreSubscriber);

        public final boolean Q1(T t) {
            CoreSubscriber<? super T> coreSubscriber = this.p;
            boolean zR1 = R1(coreSubscriber, t);
            long jA2 = FluxSwitchOnFirst.a2(this);
            if (FluxSwitchOnFirst.Q1(jA2)) {
                return zR1;
            }
            if (FluxSwitchOnFirst.R1(jA2)) {
                coreSubscriber.onError(new CancellationException("FluxSwitchOnFirst has already been cancelled"));
                return zR1;
            }
            if (FluxSwitchOnFirst.V1(jA2)) {
                Throwable th = this.n;
                if (th != null) {
                    coreSubscriber.onError(th);
                } else {
                    coreSubscriber.onComplete();
                }
            }
            return zR1;
        }

        public abstract boolean R1(CoreSubscriber<? super T> coreSubscriber, T t);

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super R> actual() {
            return this.h;
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            long jB2 = FluxSwitchOnFirst.b2(this);
            if (FluxSwitchOnFirst.Q1(jB2) || FluxSwitchOnFirst.V1(jB2) || FluxSwitchOnFirst.R1(jB2)) {
                return;
            }
            this.j.cancel();
            if (!FluxSwitchOnFirst.O1(jB2) || FluxSwitchOnFirst.S1(jB2)) {
                return;
            }
            T t = this.m;
            this.m = null;
            Operators.onDiscard(t, currentContext());
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.o) {
                return;
            }
            this.o = true;
            long jH2 = FluxSwitchOnFirst.h2(this);
            if (FluxSwitchOnFirst.Q1(jH2) || FluxSwitchOnFirst.V1(jH2) || FluxSwitchOnFirst.R1(jH2)) {
                return;
            }
            if (FluxSwitchOnFirst.P1(jH2)) {
                synchronized (this) {
                    this.p.onComplete();
                }
            } else {
                if (FluxSwitchOnFirst.O1(jH2)) {
                    return;
                }
                SwitchOnFirstControlSubscriber<? super R> switchOnFirstControlSubscriber = this.h;
                try {
                    Publisher<? extends R> publisherApply = this.i.apply(Signal.complete(switchOnFirstControlSubscriber.currentContext()), this);
                    Objects.requireNonNull(publisherApply, "The transformer returned a null value");
                    publisherApply.subscribe(switchOnFirstControlSubscriber);
                } catch (Throwable th) {
                    switchOnFirstControlSubscriber.onError(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.o) {
                Operators.onErrorDropped(th, this.h.currentContext());
                return;
            }
            this.o = true;
            this.n = th;
            long jH2 = FluxSwitchOnFirst.h2(this);
            if (FluxSwitchOnFirst.Q1(jH2) || FluxSwitchOnFirst.V1(jH2) || FluxSwitchOnFirst.R1(jH2)) {
                Operators.onErrorDropped(th, this.h.currentContext());
                return;
            }
            if (FluxSwitchOnFirst.P1(jH2)) {
                synchronized (this) {
                    this.p.onError(th);
                }
            } else {
                if (FluxSwitchOnFirst.O1(jH2)) {
                    return;
                }
                SwitchOnFirstControlSubscriber<? super R> switchOnFirstControlSubscriber = this.h;
                try {
                    Publisher<? extends R> publisherApply = this.i.apply(Signal.error(th, switchOnFirstControlSubscriber.currentContext()), this);
                    Objects.requireNonNull(publisherApply, "The transformer returned a null value");
                    publisherApply.subscribe(switchOnFirstControlSubscriber);
                } catch (Throwable th2) {
                    switchOnFirstControlSubscriber.onError(Exceptions.addSuppressed(th, th2));
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.o) {
                Operators.onNextDropped(t, currentContext());
                return;
            }
            if (this.l) {
                synchronized (this) {
                    this.p.onNext(t);
                }
                return;
            }
            this.l = true;
            this.m = t;
            long jZ1 = FluxSwitchOnFirst.Z1(this);
            if (FluxSwitchOnFirst.Q1(jZ1) || FluxSwitchOnFirst.R1(jZ1)) {
                this.m = null;
                Operators.onDiscard(t, this.h.currentContext());
                return;
            }
            SwitchOnFirstControlSubscriber<? super R> switchOnFirstControlSubscriber = this.h;
            try {
                Publisher<? extends R> publisherApply = this.i.apply(Signal.next(t, switchOnFirstControlSubscriber.currentContext()), this);
                Objects.requireNonNull(publisherApply, "The transformer returned a null value");
                publisherApply.subscribe(switchOnFirstControlSubscriber);
            } catch (Throwable th) {
                this.o = true;
                long jC2 = FluxSwitchOnFirst.c2(this);
                if (FluxSwitchOnFirst.Q1(jC2) || FluxSwitchOnFirst.W1(jC2)) {
                    Operators.onErrorDropped(th, switchOnFirstControlSubscriber.currentContext());
                    return;
                }
                this.m = null;
                Operators.onDiscard(t, switchOnFirstControlSubscriber.currentContext());
                switchOnFirstControlSubscriber.b(Operators.onOperatorError(this.j, th, t, switchOnFirstControlSubscriber.currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.j, subscription)) {
                this.j = subscription;
                this.h.u();
                if (FluxSwitchOnFirst.Q1(this.q)) {
                    return;
                }
                subscription.request(1L);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (Operators.validate(j)) {
                if (!this.k) {
                    this.k = true;
                    if (this.l) {
                        long jE2 = FluxSwitchOnFirst.e2(this);
                        if (FluxSwitchOnFirst.Q1(jE2) || FluxSwitchOnFirst.R1(jE2)) {
                            return;
                        }
                        T t = this.m;
                        this.m = null;
                        if (Q1(t) && j != Long.MAX_VALUE) {
                            long j2 = j - 1;
                            if (j2 > 0) {
                                this.j.request(j2);
                                return;
                            }
                            return;
                        }
                    }
                }
                this.j.request(j);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public final Object scanUnsafe(Scannable.Attr attr) {
            boolean z = true;
            if (attr == Scannable.Attr.CANCELLED) {
                if (!FluxSwitchOnFirst.Q1(this.q) && !FluxSwitchOnFirst.R1(this.q)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            if (attr != Scannable.Attr.TERMINATED) {
                return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
            }
            if (!FluxSwitchOnFirst.V1(this.q) && !FluxSwitchOnFirst.R1(this.q)) {
                z = false;
            }
            return Boolean.valueOf(z);
        }

        @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
        public final void subscribe(CoreSubscriber<? super T> coreSubscriber) {
            long jF2 = FluxSwitchOnFirst.f2(this);
            if (FluxSwitchOnFirst.T1(jF2)) {
                Operators.error(coreSubscriber, new IllegalStateException("FluxSwitchOnFirst allows only one Subscriber"));
                return;
            }
            if (FluxSwitchOnFirst.R1(jF2)) {
                Operators.error(coreSubscriber, new CancellationException("FluxSwitchOnFirst has already been cancelled"));
                return;
            }
            if (!FluxSwitchOnFirst.O1(jF2)) {
                Throwable th = this.n;
                if (th != null) {
                    Operators.error(coreSubscriber, th);
                    return;
                } else {
                    Operators.complete(coreSubscriber);
                    return;
                }
            }
            this.p = P1(coreSubscriber);
            coreSubscriber.onSubscribe(this);
            long jG2 = FluxSwitchOnFirst.g2(this);
            if (FluxSwitchOnFirst.R1(jG2)) {
                if ((!FluxSwitchOnFirst.S1(jG2) || FluxSwitchOnFirst.P1(jG2)) && !FluxSwitchOnFirst.Q1(jG2)) {
                    coreSubscriber.onError(new CancellationException("FluxSwitchOnFirst has already been cancelled"));
                }
            }
        }
    }

    public static final class SwitchOnFirstConditionalControlSubscriber<T> extends SwitchOnFirstControlSubscriber<T> implements InnerOperator<T, T>, Fuseable.ConditionalSubscriber<T> {
        public final Fuseable.ConditionalSubscriber<? super T> h;

        public SwitchOnFirstConditionalControlSubscriber(AbstractSwitchOnFirstMain<?, T> abstractSwitchOnFirstMain, Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, boolean z) {
            super(abstractSwitchOnFirstMain, conditionalSubscriber, z);
            this.h = conditionalSubscriber;
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (!this.g) {
                return this.h.tryOnNext(t);
            }
            Operators.onNextDropped(t, currentContext());
            return true;
        }
    }

    public static final class SwitchOnFirstConditionalMain<T, R> extends AbstractSwitchOnFirstMain<T, R> implements Fuseable.ConditionalSubscriber<T> {
        public SwitchOnFirstConditionalMain(Fuseable.ConditionalSubscriber<? super R> conditionalSubscriber, BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends R>> biFunction, boolean z, @Nullable StateLogger stateLogger) {
            super(conditionalSubscriber, biFunction, z, stateLogger);
        }

        @Override // reactor.core.publisher.FluxSwitchOnFirst.AbstractSwitchOnFirstMain
        public CoreSubscriber<? super T> P1(CoreSubscriber<? super T> coreSubscriber) {
            return Operators.toConditionalSubscriber(coreSubscriber);
        }

        @Override // reactor.core.publisher.FluxSwitchOnFirst.AbstractSwitchOnFirstMain
        public boolean R1(CoreSubscriber<? super T> coreSubscriber, T t) {
            return ((Fuseable.ConditionalSubscriber) coreSubscriber).tryOnNext(t);
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            boolean zTryOnNext;
            if (this.o) {
                Operators.onNextDropped(t, currentContext());
                return false;
            }
            if (this.l) {
                synchronized (this) {
                    zTryOnNext = ((Fuseable.ConditionalSubscriber) this.p).tryOnNext(t);
                }
                return zTryOnNext;
            }
            this.l = true;
            this.m = t;
            if (FluxSwitchOnFirst.Q1(FluxSwitchOnFirst.Z1(this))) {
                this.m = null;
                Operators.onDiscard(t, this.h.currentContext());
                return true;
            }
            SwitchOnFirstControlSubscriber<? super R> switchOnFirstControlSubscriber = this.h;
            try {
                Publisher<? extends R> publisherApply = this.i.apply(Signal.next(t, switchOnFirstControlSubscriber.currentContext()), this);
                Objects.requireNonNull(publisherApply, "The transformer returned a null value");
                publisherApply.subscribe(switchOnFirstControlSubscriber);
                return true;
            } catch (Throwable th) {
                this.o = true;
                long jC2 = FluxSwitchOnFirst.c2(this);
                if (FluxSwitchOnFirst.Q1(jC2) || FluxSwitchOnFirst.W1(jC2)) {
                    Operators.onErrorDropped(th, switchOnFirstControlSubscriber.currentContext());
                    return true;
                }
                this.m = null;
                Operators.onDiscard(t, switchOnFirstControlSubscriber.currentContext());
                switchOnFirstControlSubscriber.b(Operators.onOperatorError(this.j, th, t, switchOnFirstControlSubscriber.currentContext()));
                return true;
            }
        }
    }

    public static class SwitchOnFirstControlSubscriber<T> extends Operators.DeferredSubscription implements InnerOperator<T, T>, CoreSubscriber<T> {
        public final AbstractSwitchOnFirstMain<?, T> d;
        public final CoreSubscriber<? super T> e;
        public final boolean f;
        public boolean g;

        public SwitchOnFirstControlSubscriber(AbstractSwitchOnFirstMain<?, T> abstractSwitchOnFirstMain, CoreSubscriber<? super T> coreSubscriber, boolean z) {
            this.d = abstractSwitchOnFirstMain;
            this.e = coreSubscriber;
            this.f = z;
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super T> actual() {
            return this.e;
        }

        public final void b(Throwable th) {
            this.g = true;
            this.e.onError(th);
        }

        @Override // reactor.core.publisher.Operators.DeferredSubscription, org.reactivestreams.Subscription
        public final void cancel() {
            Operators.DeferredSubscription.c.lazySet(this, -2L);
            long jI2 = FluxSwitchOnFirst.i2(this.d);
            if (FluxSwitchOnFirst.W1(jI2) || FluxSwitchOnFirst.Y1(jI2)) {
                return;
            }
            boolean z = (FluxSwitchOnFirst.V1(jI2) || FluxSwitchOnFirst.Q1(jI2)) ? false : true;
            if (!FluxSwitchOnFirst.X1(jI2)) {
                if (z) {
                    this.d.cancel();
                }
            } else {
                this.a.cancel();
                if (z) {
                    this.d.O1();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.g) {
                return;
            }
            this.g = true;
            AbstractSwitchOnFirstMain<?, T> abstractSwitchOnFirstMain = this.d;
            long jK2 = FluxSwitchOnFirst.k2(abstractSwitchOnFirstMain);
            if (this.f && !FluxSwitchOnFirst.Q1(jK2) && !FluxSwitchOnFirst.V1(jK2)) {
                abstractSwitchOnFirstMain.O1();
            }
            this.e.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.g) {
                Operators.onErrorDropped(th, currentContext());
                return;
            }
            this.g = true;
            AbstractSwitchOnFirstMain<?, T> abstractSwitchOnFirstMain = this.d;
            long jK2 = FluxSwitchOnFirst.k2(abstractSwitchOnFirstMain);
            if (FluxSwitchOnFirst.W1(jK2) || FluxSwitchOnFirst.Y1(jK2)) {
                Operators.onErrorDropped(th, this.e.currentContext());
                return;
            }
            if (!FluxSwitchOnFirst.Q1(jK2) && !FluxSwitchOnFirst.V1(jK2)) {
                abstractSwitchOnFirstMain.O1();
            }
            this.e.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.g) {
                Operators.onNextDropped(t, currentContext());
            } else {
                this.e.onNext(t);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (set(subscription) && FluxSwitchOnFirst.W1(FluxSwitchOnFirst.j2(this.d))) {
                subscription.cancel();
            }
        }

        @Override // reactor.core.publisher.Operators.DeferredSubscription, reactor.core.Scannable
        public final Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.e;
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(FluxSwitchOnFirst.W1(this.d.q));
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(FluxSwitchOnFirst.Y1(this.d.q));
            }
            return null;
        }

        public final void u() {
            this.e.onSubscribe(this);
        }
    }

    public FluxSwitchOnFirst(Flux<? extends T> flux, BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends R>> biFunction, boolean z) {
        super(flux);
        Objects.requireNonNull(biFunction, "transformer");
        this.h = biFunction;
        this.i = z;
    }

    public static boolean O1(long j) {
        return (j & 1) == 1;
    }

    public static boolean P1(long j) {
        return (j & 16) == 16;
    }

    public static boolean Q1(long j) {
        return (j & 32) == 32;
    }

    public static boolean R1(long j) {
        return (j & 64) == 64;
    }

    public static boolean S1(long j) {
        return (j & 8) == 8;
    }

    public static boolean T1(long j) {
        return (j & 2) == 2;
    }

    public static boolean U1(long j) {
        return (j & 4) == 4;
    }

    public static boolean V1(long j) {
        return (j & 128) == 128;
    }

    public static boolean W1(long j) {
        return (j & 512) == 512;
    }

    public static boolean X1(long j) {
        return (j & 256) == 256;
    }

    public static boolean Y1(long j) {
        return (j & RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) == RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
    }

    public static <T, R> long Z1(AbstractSwitchOnFirstMain<T, R> abstractSwitchOnFirstMain) {
        int i;
        int i2;
        do {
            i = abstractSwitchOnFirstMain.q;
            long j = i;
            if (!Q1(j) && !R1(j)) {
                i2 = i | 1;
            }
            return j;
        } while (!AbstractSwitchOnFirstMain.r.compareAndSet(abstractSwitchOnFirstMain, i, i2));
        StateLogger stateLogger = abstractSwitchOnFirstMain.g;
        if (stateLogger != null) {
            stateLogger.b(abstractSwitchOnFirstMain.toString(), "mfvr", i, i2);
        }
        return j;
    }

    public static <T, R> long a2(AbstractSwitchOnFirstMain<T, R> abstractSwitchOnFirstMain) {
        int i;
        int i2;
        do {
            i = abstractSwitchOnFirstMain.q;
            long j = i;
            if (!Q1(j) && !R1(j)) {
                i2 = i | 16;
            }
            return j;
        } while (!AbstractSwitchOnFirstMain.r.compareAndSet(abstractSwitchOnFirstMain, i, i2));
        StateLogger stateLogger = abstractSwitchOnFirstMain.g;
        if (stateLogger != null) {
            stateLogger.b(abstractSwitchOnFirstMain.toString(), "mfvs", i, i2);
        }
        return j;
    }

    public static <T, R> long b2(AbstractSwitchOnFirstMain<T, R> abstractSwitchOnFirstMain) {
        int i;
        long j;
        int i2;
        do {
            i = abstractSwitchOnFirstMain.q;
            j = i;
            if (Q1(j)) {
                return j;
            }
            i2 = i | 32;
        } while (!AbstractSwitchOnFirstMain.r.compareAndSet(abstractSwitchOnFirstMain, i, i2));
        StateLogger stateLogger = abstractSwitchOnFirstMain.g;
        if (stateLogger != null) {
            stateLogger.b(abstractSwitchOnFirstMain.toString(), "micd", i, i2);
        }
        return j;
    }

    public static <T, R> long c2(AbstractSwitchOnFirstMain<T, R> abstractSwitchOnFirstMain) {
        int i;
        int i2;
        do {
            i = abstractSwitchOnFirstMain.q;
            long j = i;
            if (!Q1(j) && !W1(j)) {
                i2 = i | 1056;
            }
            return j;
        } while (!AbstractSwitchOnFirstMain.r.compareAndSet(abstractSwitchOnFirstMain, i, i2));
        StateLogger stateLogger = abstractSwitchOnFirstMain.g;
        if (stateLogger != null) {
            stateLogger.b(abstractSwitchOnFirstMain.toString(), "icot", i, i2);
        }
        return j;
    }

    public static <T, R> long d2(AbstractSwitchOnFirstMain<T, R> abstractSwitchOnFirstMain) {
        int i;
        int i2;
        do {
            i = abstractSwitchOnFirstMain.q;
            long j = i;
            if (!V1(j) && !Q1(j)) {
                i2 = i | 64;
            }
            return j;
        } while (!AbstractSwitchOnFirstMain.r.compareAndSet(abstractSwitchOnFirstMain, i, i2));
        StateLogger stateLogger = abstractSwitchOnFirstMain.g;
        if (stateLogger != null) {
            stateLogger.b(abstractSwitchOnFirstMain.toString(), "micp", i, i2);
        }
        return j;
    }

    public static <T, R> long e2(AbstractSwitchOnFirstMain<T, R> abstractSwitchOnFirstMain) {
        int i;
        int i2;
        do {
            i = abstractSwitchOnFirstMain.q;
            long j = i;
            if (!Q1(j) && !R1(j)) {
                i2 = i | 8;
            }
            return j;
        } while (!AbstractSwitchOnFirstMain.r.compareAndSet(abstractSwitchOnFirstMain, i, i2));
        StateLogger stateLogger = abstractSwitchOnFirstMain.g;
        if (stateLogger != null) {
            stateLogger.b(abstractSwitchOnFirstMain.toString(), "miro", i, i2);
        }
        return j;
    }

    public static <T, R> long f2(AbstractSwitchOnFirstMain<T, R> abstractSwitchOnFirstMain) {
        int i;
        long j;
        int i2;
        do {
            i = abstractSwitchOnFirstMain.q;
            j = i;
            if (T1(j)) {
                return j;
            }
            i2 = i | 2;
        } while (!AbstractSwitchOnFirstMain.r.compareAndSet(abstractSwitchOnFirstMain, i, i2));
        StateLogger stateLogger = abstractSwitchOnFirstMain.g;
        if (stateLogger != null) {
            stateLogger.b(abstractSwitchOnFirstMain.toString(), "miso", i, i2);
        }
        return j;
    }

    public static <T, R> long g2(AbstractSwitchOnFirstMain<T, R> abstractSwitchOnFirstMain) {
        int i;
        int i2;
        do {
            i = abstractSwitchOnFirstMain.q;
            long j = i;
            if (!Q1(j) && !R1(j)) {
                i2 = i | 4;
            }
            return j;
        } while (!AbstractSwitchOnFirstMain.r.compareAndSet(abstractSwitchOnFirstMain, i, i2));
        StateLogger stateLogger = abstractSwitchOnFirstMain.g;
        if (stateLogger != null) {
            stateLogger.b(abstractSwitchOnFirstMain.toString(), "miss", i, i2);
        }
        return j;
    }

    public static <T, R> long h2(AbstractSwitchOnFirstMain<T, R> abstractSwitchOnFirstMain) {
        int i;
        int i2;
        do {
            i = abstractSwitchOnFirstMain.q;
            long j = i;
            if (!Q1(j) && !R1(j)) {
                i2 = i | 128;
            }
            return j;
        } while (!AbstractSwitchOnFirstMain.r.compareAndSet(abstractSwitchOnFirstMain, i, i2));
        StateLogger stateLogger = abstractSwitchOnFirstMain.g;
        if (stateLogger != null) {
            stateLogger.b(abstractSwitchOnFirstMain.toString(), "mitd", i, i2);
        }
        return j;
    }

    public static <T, R> long i2(AbstractSwitchOnFirstMain<T, R> abstractSwitchOnFirstMain) {
        int i;
        int i2;
        do {
            i = abstractSwitchOnFirstMain.q;
            long j = i;
            if (!Y1(j) && !W1(j)) {
                i2 = i | 512;
            }
            return j;
        } while (!AbstractSwitchOnFirstMain.r.compareAndSet(abstractSwitchOnFirstMain, i, i2));
        StateLogger stateLogger = abstractSwitchOnFirstMain.g;
        if (stateLogger != null) {
            stateLogger.b(abstractSwitchOnFirstMain.toString(), "mocd", i, i2);
        }
        return j;
    }

    public static <T, R> long j2(AbstractSwitchOnFirstMain<T, R> abstractSwitchOnFirstMain) {
        int i;
        long j;
        int i2;
        do {
            i = abstractSwitchOnFirstMain.q;
            j = i;
            if (W1(j)) {
                return j;
            }
            i2 = i | 256;
        } while (!AbstractSwitchOnFirstMain.r.compareAndSet(abstractSwitchOnFirstMain, i, i2));
        StateLogger stateLogger = abstractSwitchOnFirstMain.g;
        if (stateLogger != null) {
            stateLogger.b(abstractSwitchOnFirstMain.toString(), "mosd", i, i2);
        }
        return j;
    }

    public static <T, R> long k2(AbstractSwitchOnFirstMain<T, R> abstractSwitchOnFirstMain) {
        int i;
        int i2;
        do {
            i = abstractSwitchOnFirstMain.q;
            long j = i;
            if (!W1(j) && !Y1(j)) {
                i2 = i | 1024;
            }
            return j;
        } while (!AbstractSwitchOnFirstMain.r.compareAndSet(abstractSwitchOnFirstMain, i, i2));
        StateLogger stateLogger = abstractSwitchOnFirstMain.g;
        if (stateLogger != null) {
            stateLogger.b(abstractSwitchOnFirstMain.toString(), "motd", i, i2);
        }
        return j;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return 1;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new SwitchOnFirstConditionalMain((Fuseable.ConditionalSubscriber) coreSubscriber, this.h, this.i, null) : new SwitchOnFirstMain(coreSubscriber, this.h, this.i);
    }

    public static final class SwitchOnFirstMain<T, R> extends AbstractSwitchOnFirstMain<T, R> {
        public SwitchOnFirstMain(CoreSubscriber<? super R> coreSubscriber, BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends R>> biFunction, boolean z) {
            super(coreSubscriber, biFunction, z, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // reactor.core.publisher.FluxSwitchOnFirst.AbstractSwitchOnFirstMain
        public boolean R1(CoreSubscriber<? super T> coreSubscriber, T t) {
            coreSubscriber.onNext(t);
            return true;
        }

        @Override // reactor.core.publisher.FluxSwitchOnFirst.AbstractSwitchOnFirstMain
        public CoreSubscriber<? super T> P1(CoreSubscriber<? super T> coreSubscriber) {
            return coreSubscriber;
        }
    }
}
