package reactor.core.publisher;

import java.util.Objects;
import java.util.StringJoiner;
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
final class FluxSwitchMapNoPrefetch<T, R> extends InternalFluxOperator<T, R> {
    public static int i = 32;
    public static int j = 4;
    public static long k = -1;
    public static long l = 1;
    public static long m = 2;
    public static long n = 4;
    public static long o = 8;
    public static long p = 4294967280L;
    public static int q = 268435455;
    public final Function<? super T, ? extends Publisher<? extends R>> h;

    public static final class SwitchMapInner<T, R> implements InnerConsumer<R> {

        @Nullable
        public final StateLogger a;
        public final SwitchMapMain<T, R> b;
        public final CoreSubscriber<? super R> c;
        public final int d;
        public Subscription e;
        public long f;
        public long g;
        public boolean h;
        public T i;
        public SwitchMapInner<T, R> j;

        public SwitchMapInner(SwitchMapMain<T, R> switchMapMain, CoreSubscriber<? super R> coreSubscriber, int i, @Nullable StateLogger stateLogger) {
            this.b = switchMapMain;
            this.c = coreSubscriber;
            this.d = i;
            this.a = stateLogger;
        }

        public void H(long j) {
            this.g = Operators.addCap(this.g, j);
            this.e.request(j);
        }

        public void b() {
            this.e.cancel();
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.b.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.h) {
                return;
            }
            this.h = true;
            SwitchMapMain<T, R> switchMapMain = this.b;
            int i = this.d;
            long jB2 = FluxSwitchMapNoPrefetch.b2(switchMapMain, i);
            if (jB2 != FluxSwitchMapNoPrefetch.k && FluxSwitchMapNoPrefetch.T1(jB2) == i) {
                long j = this.f;
                if (j > 0) {
                    this.f = 0L;
                    this.g = 0L;
                    SwitchMapMain.k.addAndGet(switchMapMain, -j);
                }
                if (FluxSwitchMapNoPrefetch.Q1(jB2)) {
                    this.c.onComplete();
                    return;
                }
                long jX1 = FluxSwitchMapNoPrefetch.X1(switchMapMain);
                if (jX1 == FluxSwitchMapNoPrefetch.k) {
                    return;
                }
                int iT1 = FluxSwitchMapNoPrefetch.T1(jX1);
                if (i != iT1) {
                    switchMapMain.b(this.i, this.j, iT1);
                } else if (FluxSwitchMapNoPrefetch.Q1(jX1)) {
                    this.c.onComplete();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.h) {
                Operators.onErrorDropped(th, this.c.currentContext());
                return;
            }
            this.h = true;
            SwitchMapMain<T, R> switchMapMain = this.b;
            AtomicReferenceFieldUpdater<SwitchMapMain, Throwable> atomicReferenceFieldUpdater = SwitchMapMain.j;
            if (!Exceptions.addThrowable(atomicReferenceFieldUpdater, switchMapMain, th)) {
                Operators.onErrorDropped(th, this.c.currentContext());
                return;
            }
            long jA2 = FluxSwitchMapNoPrefetch.a2(switchMapMain);
            if (jA2 == FluxSwitchMapNoPrefetch.k) {
                return;
            }
            if (!FluxSwitchMapNoPrefetch.Q1(jA2)) {
                switchMapMain.d.cancel();
            }
            this.c.onError(Exceptions.terminate(atomicReferenceFieldUpdater, switchMapMain));
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(R r) {
            long j;
            boolean z;
            if (this.h) {
                Operators.onNextDropped(r, this.c.currentContext());
                return;
            }
            SwitchMapMain<T, R> switchMapMain = this.b;
            Subscription subscription = this.e;
            int i = this.d;
            long jAddAndGet = this.g;
            long jB2 = FluxSwitchMapNoPrefetch.b2(switchMapMain, i);
            if (jB2 == FluxSwitchMapNoPrefetch.k) {
                Operators.onDiscard(r, this.c.currentContext());
                return;
            }
            if (FluxSwitchMapNoPrefetch.T1(jB2) != i) {
                Operators.onDiscard(r, this.c.currentContext());
                return;
            }
            this.c.onNext(r);
            int iR1 = FluxSwitchMapNoPrefetch.R1(jB2);
            if (jAddAndGet != Long.MAX_VALUE) {
                j = this.f + 1;
                this.f = j;
                if (iR1 > 1) {
                    long j2 = switchMapMain.h;
                    long j3 = j2 - jAddAndGet;
                    if (j3 > 0) {
                        this.g = j2;
                        if (j2 == Long.MAX_VALUE) {
                            this.f = 0L;
                            subscription.request(Long.MAX_VALUE);
                            jAddAndGet = j2;
                            j = 0;
                        } else {
                            subscription.request(j3);
                            jAddAndGet = j2;
                        }
                    }
                }
                z = j == jAddAndGet;
                if (z) {
                    this.f = 0L;
                    jAddAndGet = SwitchMapMain.k.addAndGet(switchMapMain, -j);
                    this.g = jAddAndGet;
                    boolean z2 = jAddAndGet == 0;
                    if (!z2) {
                        subscription.request(jAddAndGet);
                    }
                    z = z2;
                    j = 0;
                }
            } else {
                j = 0;
                z = false;
            }
            while (true) {
                long jD2 = FluxSwitchMapNoPrefetch.d2(switchMapMain, i, z, iR1);
                if (jD2 == FluxSwitchMapNoPrefetch.k) {
                    return;
                }
                int iT1 = FluxSwitchMapNoPrefetch.T1(jD2);
                if (i != iT1) {
                    if (j > 0) {
                        this.f = 0L;
                        this.g = 0L;
                        SwitchMapMain.k.addAndGet(switchMapMain, -j);
                    }
                    switchMapMain.b(this.i, this.j, iT1);
                    return;
                }
                iR1 = FluxSwitchMapNoPrefetch.R1(jD2);
                if (!z || iR1 >= iR1) {
                    return;
                }
                long j4 = switchMapMain.h;
                long j5 = j4 - jAddAndGet;
                if (j5 > 0) {
                    this.g = j4;
                    subscription.request(j4 == Long.MAX_VALUE ? Long.MAX_VALUE : j5);
                    jAddAndGet = j4;
                    z = false;
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.e, subscription)) {
                this.e = subscription;
                int i = this.d;
                SwitchMapMain<T, R> switchMapMain = this.b;
                long jY1 = FluxSwitchMapNoPrefetch.Y1(switchMapMain, i);
                if (jY1 == FluxSwitchMapNoPrefetch.k) {
                    subscription.cancel();
                    return;
                }
                int iT1 = FluxSwitchMapNoPrefetch.T1(jY1);
                if (i != iT1) {
                    subscription.cancel();
                    switchMapMain.b(this.i, this.j, iT1);
                } else if (FluxSwitchMapNoPrefetch.R1(jY1) > 0) {
                    long j = switchMapMain.h;
                    this.g = j;
                    subscription.request(j);
                }
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(u());
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.b;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.c;
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        public String toString() {
            return new StringJoiner(", ", SwitchMapInner.class.getSimpleName() + "[", "]").add("index=" + this.d).toString();
        }

        public boolean u() {
            long j = this.b.i;
            return !(this.d == FluxSwitchMapNoPrefetch.T1(j) || this.h) || (!this.b.e && j == FluxSwitchMapNoPrefetch.k);
        }
    }

    public static final class SwitchMapMain<T, R> implements InnerOperator<T, R> {
        public static final AtomicReferenceFieldUpdater<SwitchMapMain, Throwable> j = AtomicReferenceFieldUpdater.newUpdater(SwitchMapMain.class, Throwable.class, "g");
        public static final AtomicLongFieldUpdater<SwitchMapMain> k = AtomicLongFieldUpdater.newUpdater(SwitchMapMain.class, "h");
        public static final AtomicLongFieldUpdater<SwitchMapMain> l = AtomicLongFieldUpdater.newUpdater(SwitchMapMain.class, "i");

        @Nullable
        public final StateLogger a;
        public final Function<? super T, ? extends Publisher<? extends R>> b;
        public final CoreSubscriber<? super R> c;
        public Subscription d;
        public boolean e;
        public SwitchMapInner<T, R> f;
        public volatile Throwable g;
        public volatile long h;
        public volatile long i;

        public SwitchMapMain(CoreSubscriber<? super R> coreSubscriber, Function<? super T, ? extends Publisher<? extends R>> function) {
            this(coreSubscriber, function, null);
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super R> actual() {
            return this.c;
        }

        public void b(T t, SwitchMapInner<T, R> switchMapInner, int i) {
            Context contextCurrentContext = this.c.currentContext();
            while (switchMapInner.d != i) {
                Operators.onDiscard(t, contextCurrentContext);
                t = switchMapInner.i;
                switchMapInner = switchMapInner.j;
            }
            try {
                Publisher<? extends R> publisherApply = this.b.apply(t);
                Objects.requireNonNull(publisherApply, "The mapper returned a null publisher");
                publisherApply.subscribe(switchMapInner);
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this.d, th, t, contextCurrentContext));
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            long jA2 = FluxSwitchMapNoPrefetch.a2(this);
            if (jA2 == FluxSwitchMapNoPrefetch.k) {
                return;
            }
            SwitchMapInner<T, R> switchMapInner = this.f;
            if (switchMapInner != null && FluxSwitchMapNoPrefetch.U1(jA2) && !FluxSwitchMapNoPrefetch.P1(jA2) && switchMapInner.d == FluxSwitchMapNoPrefetch.T1(jA2)) {
                switchMapInner.b();
            }
            if (FluxSwitchMapNoPrefetch.Q1(jA2)) {
                return;
            }
            this.d.cancel();
            Throwable thTerminate = Exceptions.terminate(j, this);
            if (thTerminate != null) {
                Operators.onErrorDropped(thTerminate, this.c.currentContext());
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of(this.f);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            long jZ1 = FluxSwitchMapNoPrefetch.Z1(this);
            if (jZ1 == FluxSwitchMapNoPrefetch.k) {
                return;
            }
            if (this.f == null || FluxSwitchMapNoPrefetch.P1(jZ1)) {
                this.c.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, this.c.currentContext());
                return;
            }
            this.e = true;
            AtomicReferenceFieldUpdater<SwitchMapMain, Throwable> atomicReferenceFieldUpdater = j;
            if (!Exceptions.addThrowable(atomicReferenceFieldUpdater, this, th)) {
                Operators.onErrorDropped(th, this.c.currentContext());
                return;
            }
            long jA2 = FluxSwitchMapNoPrefetch.a2(this);
            if (jA2 == FluxSwitchMapNoPrefetch.k) {
                return;
            }
            SwitchMapInner<T, R> switchMapInner = this.f;
            if (switchMapInner != null && FluxSwitchMapNoPrefetch.U1(jA2)) {
                switchMapInner.b();
            }
            this.c.onError(Exceptions.terminate(atomicReferenceFieldUpdater, this));
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.c.currentContext());
                return;
            }
            SwitchMapInner<T, R> switchMapInner = this.f;
            if (switchMapInner == null) {
                SwitchMapInner<T, R> switchMapInner2 = new SwitchMapInner<>(this, this.c, 0, this.a);
                this.f = switchMapInner2;
                b(t, switchMapInner2, 0);
                return;
            }
            int i = switchMapInner.d + 1;
            SwitchMapInner<T, R> switchMapInner3 = new SwitchMapInner<>(this, this.c, i, this.a);
            this.f = switchMapInner3;
            switchMapInner.j = switchMapInner3;
            switchMapInner.i = t;
            long jS1 = FluxSwitchMapNoPrefetch.S1(this);
            if (jS1 == FluxSwitchMapNoPrefetch.k) {
                Operators.onDiscard(t, this.c.currentContext());
                return;
            }
            if (FluxSwitchMapNoPrefetch.U1(jS1)) {
                switchMapInner.b();
                if (FluxSwitchMapNoPrefetch.V1(jS1)) {
                    return;
                }
                long j2 = switchMapInner.f;
                if (j2 > 0) {
                    switchMapInner.f = 0L;
                    if (this.h != Long.MAX_VALUE) {
                        switchMapInner.g = 0L;
                        k.addAndGet(this, -j2);
                    }
                }
                b(t, switchMapInner3, i);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.d, subscription)) {
                this.d = subscription;
                this.c.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            if (Operators.validate(j2)) {
                long jO1 = FluxSwitchMapNoPrefetch.O1(this, Operators.addCap(k, this, j2));
                if (jO1 != FluxSwitchMapNoPrefetch.k && FluxSwitchMapNoPrefetch.R1(jO1) == 1 && FluxSwitchMapNoPrefetch.U1(jO1) && !FluxSwitchMapNoPrefetch.P1(jO1)) {
                    SwitchMapInner<T, R> switchMapInner = this.f;
                    if (switchMapInner.d == FluxSwitchMapNoPrefetch.T1(jO1)) {
                        switchMapInner.H(j2);
                    }
                }
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            long j2 = this.i;
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(!this.e && j2 == FluxSwitchMapNoPrefetch.k);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.g;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.h);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public SwitchMapMain(CoreSubscriber<? super R> coreSubscriber, Function<? super T, ? extends Publisher<? extends R>> function, @Nullable StateLogger stateLogger) {
            this.c = coreSubscriber;
            this.b = function;
            this.a = stateLogger;
        }
    }

    public FluxSwitchMapNoPrefetch(Flux<? extends T> flux, Function<? super T, ? extends Publisher<? extends R>> function) {
        super(flux);
        Objects.requireNonNull(function, "mapper");
        this.h = function;
    }

    public static long O1(SwitchMapMain<?, ?> switchMapMain, long j2) {
        long j3;
        long jC2;
        do {
            j3 = switchMapMain.i;
            long j4 = k;
            if (j3 == j4) {
                return j4;
            }
            int iR1 = R1(j3);
            if (iR1 == 0 && j2 > 0) {
                return j3;
            }
            jC2 = c2(T1(j3), V1(j3), iR1 + 1, U1(j3), Q1(j3), P1(j3));
        } while (!SwitchMapMain.l.compareAndSet(switchMapMain, j3, jC2));
        StateLogger stateLogger = switchMapMain.a;
        if (stateLogger != null) {
            stateLogger.d(switchMapMain.toString(), "adr", j3, jC2);
        }
        return jC2;
    }

    public static boolean P1(long j2) {
        long j3 = n;
        return (j2 & j3) == j3;
    }

    public static boolean Q1(long j2) {
        long j3 = o;
        return (j2 & j3) == j3;
    }

    public static int R1(long j2) {
        return ((int) (j2 & p)) >> j;
    }

    public static long S1(SwitchMapMain<?, ?> switchMapMain) {
        long j2;
        long j3 = switchMapMain.i;
        long j4 = k;
        if (j3 == j4) {
            return j4;
        }
        int iW1 = W1(j3);
        do {
            long jC2 = c2(iW1, V1(j3), R1(j3), false, false, false);
            if (SwitchMapMain.l.compareAndSet(switchMapMain, j3, jC2)) {
                StateLogger stateLogger = switchMapMain.a;
                if (stateLogger != null) {
                    stateLogger.d(switchMapMain.toString(), "ini", j3, jC2);
                }
                return j3;
            }
            j3 = switchMapMain.i;
            j2 = k;
        } while (j3 != j2);
        return j2;
    }

    public static int T1(long j2) {
        return (int) (j2 >>> i);
    }

    public static boolean U1(long j2) {
        long j3 = m;
        return (j2 & j3) == j3;
    }

    public static boolean V1(long j2) {
        long j3 = l;
        return (j2 & j3) == j3;
    }

    public static int W1(long j2) {
        return ((int) (j2 >>> i)) + 1;
    }

    public static long X1(SwitchMapMain<?, ?> switchMapMain) {
        long j2;
        long jC2;
        do {
            j2 = switchMapMain.i;
            long j3 = k;
            if (j2 == j3) {
                return j3;
            }
            boolean zU1 = U1(j2);
            jC2 = c2(T1(j2), false, R1(j2), zU1, Q1(j2), zU1);
        } while (!SwitchMapMain.l.compareAndSet(switchMapMain, j2, jC2));
        StateLogger stateLogger = switchMapMain.a;
        if (stateLogger != null) {
            stateLogger.d(switchMapMain.toString(), "sic", j2, jC2);
        }
        return j2;
    }

    public static long Y1(SwitchMapMain<?, ?> switchMapMain, int i2) {
        long j2;
        long jC2;
        do {
            j2 = switchMapMain.i;
            long j3 = k;
            if (j2 == j3) {
                return j3;
            }
            if (i2 != T1(j2)) {
                return j2;
            }
            jC2 = c2(i2, false, R1(j2), true, Q1(j2), false);
        } while (!SwitchMapMain.l.compareAndSet(switchMapMain, j2, jC2));
        StateLogger stateLogger = switchMapMain.a;
        if (stateLogger != null) {
            stateLogger.d(switchMapMain.toString(), "sns", j2, jC2);
        }
        return j2;
    }

    public static long Z1(SwitchMapMain<?, ?> switchMapMain) {
        long j2;
        long j3;
        do {
            j2 = switchMapMain.i;
            long j4 = k;
            if (j2 == j4) {
                return j4;
            }
            long j5 = o;
            if ((j2 & j5) == j5) {
                return j2;
            }
            j3 = j2 | j5;
        } while (!SwitchMapMain.l.compareAndSet(switchMapMain, j2, j3));
        StateLogger stateLogger = switchMapMain.a;
        if (stateLogger != null) {
            stateLogger.d(switchMapMain.toString(), "smc", j2, j3);
        }
        return j2;
    }

    public static long a2(SwitchMapMain<?, ?> switchMapMain) {
        long j2;
        do {
            j2 = switchMapMain.i;
            long j3 = k;
            if (j2 == j3) {
                return j3;
            }
        } while (!SwitchMapMain.l.compareAndSet(switchMapMain, j2, k));
        StateLogger stateLogger = switchMapMain.a;
        if (stateLogger != null) {
            stateLogger.d(switchMapMain.toString(), "std", j2, k);
        }
        return j2;
    }

    public static long b2(SwitchMapMain<?, ?> switchMapMain, int i2) {
        long j2;
        long jC2;
        do {
            j2 = switchMapMain.i;
            long j3 = k;
            if (j2 == j3) {
                return j3;
            }
            if (i2 != T1(j2)) {
                return j2;
            }
            jC2 = c2(i2, true, R1(j2), true, Q1(j2), false);
        } while (!SwitchMapMain.l.compareAndSet(switchMapMain, j2, jC2));
        StateLogger stateLogger = switchMapMain.a;
        if (stateLogger != null) {
            stateLogger.d(switchMapMain.toString(), "swp", j2, jC2);
        }
        return j2;
    }

    public static long c2(int i2, boolean z, int i3, boolean z2, boolean z3, boolean z4) {
        return (z ? l : 0L) | (((long) i2) << i) | (((long) Math.max(Math.min(i3, q), 0)) << j) | (z2 ? m : 0L) | (z3 ? o : 0L) | (z4 ? n : 0L);
    }

    public static long d2(SwitchMapMain<?, ?> switchMapMain, int i2, boolean z, int i3) {
        long j2;
        long jC2;
        do {
            j2 = switchMapMain.i;
            long j3 = k;
            if (j2 == j3) {
                return j3;
            }
            int iT1 = T1(j2);
            int iR1 = R1(j2);
            boolean z2 = i2 == iT1;
            if (z && i3 < iR1 && z2) {
                return j2;
            }
            jC2 = c2(iT1, false, (z && i3 == iR1) ? 0 : iR1, U1(j2), Q1(j2), false);
        } while (!SwitchMapMain.l.compareAndSet(switchMapMain, j2, jC2));
        StateLogger stateLogger = switchMapMain.a;
        if (stateLogger != null) {
            stateLogger.d(switchMapMain.toString(), "uwp", j2, jC2);
        }
        return j2;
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
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        if (FluxFlatMap.O1(this.source, coreSubscriber, this.h, false, false)) {
            return null;
        }
        return new SwitchMapMain(coreSubscriber, this.h);
    }
}
