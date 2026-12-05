package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.stream.Stream;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxWindowTimeout<T> extends InternalFluxOperator<T, Flux<T>> {
    public final int h;
    public final long i;
    public final TimeUnit j;
    public final Scheduler k;
    public final boolean l;

    public static final class InnerWindow<T> extends Flux<T> implements InnerProducer<T>, Runnable {
        public static final Disposable t = Disposables.disposed();
        public static final AtomicLongFieldUpdater<InnerWindow> u = AtomicLongFieldUpdater.newUpdater(InnerWindow.class, "m");
        public static final AtomicLongFieldUpdater<InnerWindow> v = AtomicLongFieldUpdater.newUpdater(InnerWindow.class, "n");
        public static final AtomicReferenceFieldUpdater<InnerWindow, Disposable> w = AtomicReferenceFieldUpdater.newUpdater(InnerWindow.class, Disposable.class, "o");

        @Nullable
        public final StateLogger g;
        public final WindowTimeoutWithBackpressureSubscriber<T> h;
        public final int i;
        public final Queue<T> j;
        public final long k;
        public final int l;
        public volatile long m;
        public volatile long n;
        public volatile Disposable o;
        public CoreSubscriber<? super T> p;
        public Throwable q;
        public int r = 0;
        public int s = 0;

        public InnerWindow(int i, WindowTimeoutWithBackpressureSubscriber<T> windowTimeoutWithBackpressureSubscriber, int i2, boolean z, @Nullable StateLogger stateLogger) {
            this.i = i;
            this.h = windowTimeoutWithBackpressureSubscriber;
            this.j = (Queue) Queues.get(i).get();
            this.l = i2;
            this.g = stateLogger;
            if (z) {
                v.lazySet(this, 36028797018963968L);
                if (stateLogger != null) {
                    stateLogger.d(toString(), "mct", 0L, 36028797018963968L);
                }
            } else if (stateLogger != null) {
                stateLogger.b(toString(), "mct", 0, 0);
            }
            this.k = windowTimeoutWithBackpressureSubscriber.U();
        }

        public static boolean S1(long j) {
            return (j & 144115188075855872L) == 144115188075855872L;
        }

        public static boolean T1(long j) {
            return (j & 72057594037927936L) == 72057594037927936L;
        }

        public static boolean U1(long j) {
            return (j & 288230376151711744L) == 288230376151711744L;
        }

        public static boolean V1(long j) {
            return (j & 16777215) > 0;
        }

        public static long W1(long j) {
            return ((j >> 24) + 1) << 24;
        }

        public static long X1(long j) {
            if (j == 16777215) {
                return 1L;
            }
            return 1 + j;
        }

        public static boolean Y1(long j) {
            return (j & LockFreeTaskQueueCore.FROZEN_MASK) == LockFreeTaskQueueCore.FROZEN_MASK;
        }

        public static boolean Z1(long j) {
            return (j & LockFreeTaskQueueCore.CLOSED_MASK) == LockFreeTaskQueueCore.CLOSED_MASK;
        }

        public static boolean a2(long j) {
            return (j & Long.MIN_VALUE) == Long.MIN_VALUE;
        }

        public static boolean b2(long j) {
            return (j & 36028797018963968L) == 0;
        }

        public static boolean c2(long j) {
            return (j & 4611686018427387904L) == 4611686018427387904L;
        }

        public static boolean d2(long j) {
            return (j & 576460752303423488L) == 576460752303423488L;
        }

        public static <T> long e2(InnerWindow<T> innerWindow) {
            long j;
            long jX1;
            do {
                j = innerWindow.n;
                if (!Y1(j) && !a2(j)) {
                    jX1 = ((-16777216) & j) | 1224979098644774912L | X1(16777215 & j);
                }
                return j;
            } while (!v.compareAndSet(innerWindow, j, jX1));
            StateLogger stateLogger = innerWindow.g;
            if (stateLogger != null) {
                stateLogger.d(innerWindow.toString(), "mcd", j, jX1);
            }
            return j;
        }

        public static <T> long g2(InnerWindow<T> innerWindow) {
            long j;
            long jX1;
            do {
                j = innerWindow.n;
                if (!Y1(j) && !a2(j)) {
                    jX1 = ((-16777216) & j) | 72057594037927936L | (U1(j) ? X1(16777215 & j) : 0L);
                }
                return j;
            } while (!v.compareAndSet(innerWindow, j, jX1));
            StateLogger stateLogger = innerWindow.g;
            if (stateLogger != null) {
                stateLogger.d(innerWindow.toString(), "mhr", j, jX1);
            }
            return j;
        }

        public static <T> long h2(InnerWindow<T> innerWindow) {
            long j;
            long jW1;
            long jX1;
            long j2;
            do {
                j = innerWindow.n;
                if (a2(j)) {
                    StateLogger stateLogger = innerWindow.g;
                    if (stateLogger != null) {
                        stateLogger.d(innerWindow.toString(), "fhv", j, j);
                    }
                    return j;
                }
                if (T1(j)) {
                    jW1 = W1(36028797002186752L & j) | 288230376151711744L | ((-36028797018963968L) & j);
                    jX1 = X1(j & 16777215);
                } else {
                    jW1 = W1(36028797002186752L & j) | 288230376151711744L | ((-36028797018963968L) & j);
                    jX1 = V1(j) ? X1(j & 16777215) : 0L;
                }
                j2 = jX1 | jW1;
            } while (!v.compareAndSet(innerWindow, j, j2));
            StateLogger stateLogger2 = innerWindow.g;
            if (stateLogger2 != null) {
                stateLogger2.d(innerWindow.toString(), "mhv", j, j2);
            }
            return j;
        }

        public static <T> long i2(InnerWindow<T> innerWindow) {
            long j;
            long jW1;
            long jX1;
            long j2;
            do {
                j = innerWindow.n;
                if (a2(j)) {
                    StateLogger stateLogger = innerWindow.g;
                    if (stateLogger != null) {
                        stateLogger.d(innerWindow.toString(), "fht", j, j);
                    }
                    return j;
                }
                long j3 = (-36028797018963968L) & j;
                if (T1(j)) {
                    jW1 = j3 | 4899916394579099648L | W1(36028797002186752L & j);
                    jX1 = X1(j & 16777215);
                } else {
                    jW1 = j3 | 4899916394579099648L | W1(36028797002186752L & j);
                    jX1 = V1(j) ? X1(j & 16777215) : 0L;
                }
                j2 = jW1 | jX1;
            } while (!v.compareAndSet(innerWindow, j, j2));
            StateLogger stateLogger2 = innerWindow.g;
            if (stateLogger2 != null) {
                stateLogger2.d(innerWindow.toString(), "hvt", j, j2);
            }
            return j;
        }

        public static <T> long j2(InnerWindow<T> innerWindow) {
            long j;
            long j2;
            do {
                j = innerWindow.n;
                if (Y1(j)) {
                    return j;
                }
                long j3 = 36028797018963968L ^ j;
                long jX1 = 0;
                if (d2(j) || c2(j)) {
                    if (T1(j)) {
                        jX1 = U1(j) ? X1(16777215 & j) : Long.MIN_VALUE;
                    }
                    jX1 |= 4611686018427387904L;
                }
                j2 = j3 | jX1;
            } while (!v.compareAndSet(innerWindow, j, j2));
            StateLogger stateLogger = innerWindow.g;
            if (stateLogger != null) {
                stateLogger.d(innerWindow.toString(), "mst", j, j2);
            }
            return j;
        }

        public static <T> long k2(InnerWindow<T> innerWindow) {
            long j;
            long j2;
            do {
                j = innerWindow.n;
                if (S1(j)) {
                    return j;
                }
                j2 = j | 144115188075855872L;
            } while (!v.compareAndSet(innerWindow, j, j2));
            StateLogger stateLogger = innerWindow.g;
            if (stateLogger != null) {
                stateLogger.d(innerWindow.toString(), "mso", j, j2);
            }
            return j;
        }

        public static <T> long l2(InnerWindow<T> innerWindow) {
            long j;
            long j2;
            do {
                j = innerWindow.n;
                if (!a2(j) && !V1(j)) {
                    j2 = 72057594037927936L | j | ((!c2(j) || U1(j)) ? 0L : Long.MIN_VALUE);
                }
                return j;
            } while (!v.compareAndSet(innerWindow, j, j2));
            StateLogger stateLogger = innerWindow.g;
            if (stateLogger != null) {
                stateLogger.d(innerWindow.toString(), "mss", j, j2);
            }
            return j;
        }

        public static <T> long m2(InnerWindow<T> innerWindow) {
            long j;
            long jX1;
            long j2;
            do {
                j = innerWindow.n;
                if (!a2(j) && !c2(j)) {
                    long j3 = ((-16777216) & j) | 4611686018427387904L;
                    if (T1(j)) {
                        jX1 = U1(j) ? X1(16777215 & j) : Long.MIN_VALUE;
                    } else {
                        jX1 = 0;
                    }
                    j2 = j3 | jX1;
                }
                return j;
            } while (!v.compareAndSet(innerWindow, j, j2));
            StateLogger stateLogger = innerWindow.g;
            if (stateLogger != null) {
                stateLogger.d(innerWindow.toString(), "mtd", j, j2);
            }
            return j;
        }

        public static <T> long n2(InnerWindow<T> innerWindow) {
            long j;
            long j2;
            do {
                j = innerWindow.n;
                if (c2(j)) {
                    return j;
                }
                j2 = j | 576460752303423488L;
            } while (!v.compareAndSet(innerWindow, j, j2));
            StateLogger stateLogger = innerWindow.g;
            if (stateLogger != null) {
                stateLogger.d(innerWindow.toString(), "mtt", j, j2);
            }
            return j;
        }

        public static <T> long o2(InnerWindow<T> innerWindow, long j, boolean z) {
            long j2 = innerWindow.n;
            if (j != j2) {
                return j2;
            }
            long j3 = ((z ? 0L : 288230376151711744L) ^ j2) & (-16777216);
            if (!v.compareAndSet(innerWindow, j2, j3)) {
                return innerWindow.n;
            }
            StateLogger stateLogger = innerWindow.g;
            if (stateLogger != null) {
                stateLogger.d(innerWindow.toString(), "mwd", j2, j3);
            }
            return j3;
        }

        public static long p2(long j) {
            return (j & 36028797002186752L) >> 24;
        }

        public boolean O1(int i, CoreSubscriber<? super T> coreSubscriber, @Nullable T t2) {
            long j = this.n;
            if (Y1(j)) {
                if (t2 != null) {
                    Operators.onDiscard(t2, coreSubscriber.currentContext());
                }
                P1();
                return true;
            }
            if (t2 != null || p2(j) > i || !c2(j) || !f2(j)) {
                return false;
            }
            Throwable th = this.q;
            if (th != null) {
                coreSubscriber.onError(th);
            } else {
                coreSubscriber.onComplete();
            }
            return true;
        }

        public void P1() {
            long j;
            do {
                j = this.n;
                Q1();
                if (a2(j)) {
                    return;
                }
            } while (!v.compareAndSet(this, j, (U1(j) ? 288230376151711744L : 0L) ^ ((Long.MIN_VALUE | j) & (-16777216))));
        }

        public void Q1() {
            Queue<T> queue = this.j;
            CoreSubscriber<? super T> coreSubscriber = this.p;
            Context contextCurrentContext = coreSubscriber != null ? coreSubscriber.currentContext() : this.h.currentContext();
            while (true) {
                T tPoll = queue.poll();
                if (tPoll == null) {
                    return;
                } else {
                    Operators.onDiscard(tPoll, contextCurrentContext);
                }
            }
        }

        public void R1(long j) {
            Queue<T> queue = this.j;
            CoreSubscriber<? super T> coreSubscriber = this.p;
            do {
                long j2 = this.m;
                int i = 0;
                boolean z = false;
                while (i < j2) {
                    T tPoll = queue.poll();
                    boolean z2 = tPoll == null;
                    if (O1(this.s + i, coreSubscriber, tPoll)) {
                        return;
                    }
                    if (z2) {
                        z = z2;
                        break;
                    } else {
                        coreSubscriber.onNext(tPoll);
                        i++;
                        z = z2;
                    }
                }
                int i2 = this.s + i;
                this.s = i2;
                if (O1(i2, coreSubscriber, null)) {
                    return;
                }
                if (i != 0 && j2 != Long.MAX_VALUE) {
                    u.addAndGet(this, -i);
                }
                j = o2(this, j, !z);
                if (Y1(j)) {
                    P1();
                    return;
                }
            } while (V1(j));
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.p;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            long jE2 = e2(this);
            if (Y1(jE2) || a2(jE2) || V1(jE2)) {
                return;
            }
            P1();
        }

        public boolean f2(long j) {
            return v.compareAndSet(this, j, ((Long.MIN_VALUE | j) & (-16777216)) ^ (U1(j) ? 288230376151711744L : 0L));
        }

        public void q2() {
            Disposable disposableV = this.h.V(this, this.k);
            if (androidx.concurrent.futures.a.a(w, this, (Object) null, disposableV)) {
                return;
            }
            disposableV.dispose();
        }

        public long r2() {
            long j;
            long jX1;
            long j2;
            Disposable andSet;
            do {
                j = this.n;
                if (Z1(j)) {
                    return j;
                }
                long j3 = ((-16777216) & j) | 6917529027641081856L;
                if (T1(j)) {
                    jX1 = U1(j) ? X1(16777215 & j) : Long.MIN_VALUE;
                } else {
                    jX1 = 0;
                }
                j2 = j3 | jX1;
            } while (!v.compareAndSet(this, j, j2));
            if (a2(j)) {
                return j;
            }
            if (!d2(j) && (andSet = w.getAndSet(this, t)) != null) {
                andSet.dispose();
            }
            if (!T1(j) || V1(j)) {
                return j;
            }
            if (Y1(j)) {
                P1();
                return j;
            }
            if (U1(j)) {
                R1(j2);
            } else {
                this.p.onComplete();
            }
            return j;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            Operators.addCap(u, this, j);
            long jG2 = g2(this);
            if (V1(jG2) || Y1(jG2) || a2(jG2) || !U1(jG2)) {
                return;
            }
            R1((jG2 | 72057594037927936L) + 1);
        }

        @Override // java.lang.Runnable
        public void run() {
            long jN2 = n2(this);
            if (c2(jN2) || Z1(jN2)) {
                return;
            }
            this.h.W(this.l);
        }

        public long s2() {
            Disposable andSet;
            long jM2 = m2(this);
            if (!a2(jM2) && !c2(jM2)) {
                if (!d2(jM2) && (andSet = w.getAndSet(this, t)) != null) {
                    andSet.dispose();
                }
                if (!T1(jM2) || V1(jM2)) {
                    return jM2;
                }
                if (Y1(jM2)) {
                    P1();
                    return jM2;
                }
                if (U1(jM2)) {
                    R1((4611686018427387904L | jM2) + 1);
                } else {
                    this.p.onComplete();
                }
            }
            return jM2;
        }

        @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
        public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
            if (S1(k2(this))) {
                Operators.error(coreSubscriber, new IllegalStateException("Only one subscriber allowed"));
                return;
            }
            this.p = coreSubscriber;
            coreSubscriber.onSubscribe(this);
            long jL2 = l2(this);
            if (a2(jL2) || V1(jL2) || U1(jL2) || !c2(jL2)) {
                return;
            }
            Throwable th = this.q;
            if (th != null) {
                coreSubscriber.onError(th);
            } else {
                coreSubscriber.onComplete();
            }
        }

        public long t2(Throwable th) {
            Disposable andSet;
            this.q = th;
            long jM2 = m2(this);
            if (!a2(jM2) && !c2(jM2)) {
                if (!d2(jM2) && (andSet = w.getAndSet(this, t)) != null) {
                    andSet.dispose();
                }
                if (!T1(jM2) || V1(jM2)) {
                    return jM2;
                }
                if (Y1(jM2)) {
                    P1();
                    return jM2;
                }
                if (U1(jM2)) {
                    R1((4611686018427387904L | jM2) + 1);
                } else {
                    this.p.onError(th);
                }
            }
            return jM2;
        }

        @Override // reactor.core.publisher.Flux
        public String toString() {
            return super.toString() + " " + this.l;
        }

        public boolean u2(T t2) {
            long jH2;
            long j;
            int i = this.r + 1;
            if (i > this.i) {
                return false;
            }
            this.r = i;
            this.j.offer(t2);
            if (i == this.i) {
                jH2 = i2(this);
                j = (4899916394579099648L | jH2) + 1;
                if (!d2(jH2)) {
                    Disposable andSet = w.getAndSet(this, t);
                    if (andSet != null) {
                        andSet.dispose();
                    }
                    if (!Z1(jH2)) {
                        this.h.W(this.l);
                    }
                }
            } else {
                jH2 = h2(this);
                j = (288230376151711744L | jH2) + 1;
            }
            if (a2(jH2)) {
                if (Z1(jH2)) {
                    Q1();
                    return true;
                }
                if (Y1(jH2)) {
                    Q1();
                    this.h.m.request(1L);
                    return true;
                }
                if (this.j.poll() == t2) {
                    return false;
                }
                this.h.m.request(1L);
                return true;
            }
            if (d2(jH2) && c2(jH2)) {
                this.h.m.request(1L);
            }
            if (!T1(jH2) || V1(jH2)) {
                return true;
            }
            if (Y1(jH2)) {
                P1();
                return true;
            }
            R1(j);
            return true;
        }

        public long v2() {
            long jJ2 = j2(this);
            if (a2(jJ2) || !((c2(jJ2) || d2(jJ2)) && T1(jJ2) && !V1(jJ2))) {
                return jJ2;
            }
            if (Y1(jJ2)) {
                P1();
                return jJ2;
            }
            if (U1(jJ2)) {
                R1(((36028797018963968L ^ jJ2) | 4611686018427387904L) + 1);
            } else {
                this.p.onComplete();
            }
            return jJ2;
        }
    }

    public static final class WindowTimeoutSubscriber<T> implements InnerOperator<T, Flux<T>> {
        public static final AtomicLongFieldUpdater<WindowTimeoutSubscriber> s = AtomicLongFieldUpdater.newUpdater(WindowTimeoutSubscriber.class, "k");
        public static final AtomicIntegerFieldUpdater<WindowTimeoutSubscriber> t = AtomicIntegerFieldUpdater.newUpdater(WindowTimeoutSubscriber.class, "l");
        public static final AtomicReferenceFieldUpdater<WindowTimeoutSubscriber, Disposable> u = AtomicReferenceFieldUpdater.newUpdater(WindowTimeoutSubscriber.class, Disposable.class, "r");
        public final CoreSubscriber<? super Flux<T>> a;
        public final long b;
        public final TimeUnit c;
        public final Scheduler d;
        public final int e;
        public final Scheduler.Worker f;
        public final Queue<Object> g = (Queue) Queues.unboundedMultiproducer().get();
        public Throwable h;
        public volatile boolean i;
        public volatile boolean j;
        public volatile long k;
        public volatile int l;
        public int m;
        public long n;
        public Subscription o;
        public Sinks.Many<T> p;
        public volatile boolean q;
        public volatile Disposable r;

        public static final class ConsumerIndexHolder implements Runnable {
            public final long a;
            public final WindowTimeoutSubscriber<?> b;

            public ConsumerIndexHolder(long j, WindowTimeoutSubscriber<?> windowTimeoutSubscriber) {
                this.a = j;
                this.b = windowTimeoutSubscriber;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindowTimeoutSubscriber<?> windowTimeoutSubscriber = this.b;
                if (windowTimeoutSubscriber.j) {
                    windowTimeoutSubscriber.q = true;
                    windowTimeoutSubscriber.r.dispose();
                    windowTimeoutSubscriber.f.dispose();
                } else {
                    windowTimeoutSubscriber.g.offer(this);
                }
                if (windowTimeoutSubscriber.D()) {
                    windowTimeoutSubscriber.b();
                }
            }
        }

        public WindowTimeoutSubscriber(CoreSubscriber<? super Flux<T>> coreSubscriber, int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.a = coreSubscriber;
            this.b = j;
            this.c = timeUnit;
            this.d = scheduler;
            this.e = i;
            this.f = scheduler.createWorker();
        }

        public boolean D() {
            return t.getAndIncrement(this) == 0;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super Flux<T>> actual() {
            return this.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void b() {
            Queue<Object> queue = this.g;
            CoreSubscriber<? super Flux<T>> coreSubscriber = this.a;
            Sinks.Many<T> manyOnBackpressureBuffer = this.p;
            int iAddAndGet = 1;
            while (!this.q) {
                boolean z = this.i;
                Object objPoll = queue.poll();
                boolean z2 = objPoll == null;
                boolean z3 = objPoll instanceof ConsumerIndexHolder;
                if (z && (z2 || z3)) {
                    this.p = null;
                    queue.clear();
                    Throwable th = this.h;
                    if (th != null) {
                        manyOnBackpressureBuffer.emitError(th, Sinks.EmitFailureHandler.FAIL_FAST);
                    } else {
                        manyOnBackpressureBuffer.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                    }
                    this.r.dispose();
                    this.f.dispose();
                    return;
                }
                if (z2) {
                    iAddAndGet = t.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (z3) {
                    manyOnBackpressureBuffer.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                    this.m = 0;
                    manyOnBackpressureBuffer = Sinks.unsafe().many().unicast().onBackpressureBuffer();
                    this.p = manyOnBackpressureBuffer;
                    long j = this.k;
                    if (j == 0) {
                        this.p = null;
                        this.g.clear();
                        coreSubscriber.onError(Operators.onOperatorError(this.o, Exceptions.failWithOverflow(), this.a.currentContext()));
                        this.r.dispose();
                        this.f.dispose();
                        return;
                    }
                    coreSubscriber.onNext(manyOnBackpressureBuffer.asFlux());
                    if (j != Long.MAX_VALUE) {
                        s.decrementAndGet(this);
                    }
                } else {
                    Sinks.EmitFailureHandler emitFailureHandler = Sinks.EmitFailureHandler.FAIL_FAST;
                    manyOnBackpressureBuffer.emitNext(objPoll, emitFailureHandler);
                    int i = this.m + 1;
                    if (i >= this.e) {
                        this.n++;
                        this.m = 0;
                        manyOnBackpressureBuffer.emitComplete(emitFailureHandler);
                        long j2 = this.k;
                        if (j2 == 0) {
                            this.p = null;
                            coreSubscriber.onError(Operators.onOperatorError(this.o, Exceptions.failWithOverflow(), objPoll, this.a.currentContext()));
                            this.r.dispose();
                            this.f.dispose();
                            return;
                        }
                        manyOnBackpressureBuffer = Sinks.unsafe().many().unicast().onBackpressureBuffer();
                        this.p = manyOnBackpressureBuffer;
                        this.a.onNext(manyOnBackpressureBuffer.asFlux());
                        if (j2 != Long.MAX_VALUE) {
                            s.decrementAndGet(this);
                        }
                        Disposable disposable = this.r;
                        disposable.dispose();
                        Disposable disposableU = u();
                        if (!androidx.concurrent.futures.a.a(u, this, disposable, disposableU)) {
                            disposableU.dispose();
                        }
                    } else {
                        this.m = i;
                    }
                }
            }
            this.o.cancel();
            queue.clear();
            this.r.dispose();
            this.f.dispose();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.j = true;
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            Sinks.Many<T> many = this.p;
            return many == null ? Stream.empty() : Stream.of(Scannable.from(many));
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.i = true;
            if (D()) {
                b();
            }
            this.a.onComplete();
            this.r.dispose();
            this.f.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.h = th;
            this.i = true;
            if (D()) {
                b();
            }
            this.a.onError(th);
            this.r.dispose();
            this.f.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t2) {
            if (this.q) {
                return;
            }
            AtomicIntegerFieldUpdater<WindowTimeoutSubscriber> atomicIntegerFieldUpdater = t;
            if (atomicIntegerFieldUpdater.get(this) == 0 && atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
                Sinks.Many<T> many = this.p;
                Sinks.EmitFailureHandler emitFailureHandler = Sinks.EmitFailureHandler.FAIL_FAST;
                many.emitNext(t2, emitFailureHandler);
                int i = this.m + 1;
                if (i >= this.e) {
                    this.n++;
                    this.m = 0;
                    many.emitComplete(emitFailureHandler);
                    long j = this.k;
                    if (j == 0) {
                        this.p = null;
                        this.a.onError(Operators.onOperatorError(this.o, Exceptions.failWithOverflow(), t2, this.a.currentContext()));
                        this.r.dispose();
                        this.f.dispose();
                        return;
                    }
                    Sinks.Many<T> manyOnBackpressureBuffer = Sinks.unsafe().many().unicast().onBackpressureBuffer();
                    this.p = manyOnBackpressureBuffer;
                    this.a.onNext(manyOnBackpressureBuffer.asFlux());
                    if (j != Long.MAX_VALUE) {
                        s.decrementAndGet(this);
                    }
                    Disposable disposable = this.r;
                    disposable.dispose();
                    Disposable disposableU = u();
                    if (!androidx.concurrent.futures.a.a(u, this, disposable, disposableU)) {
                        disposableU.dispose();
                    }
                } else {
                    this.m = i;
                }
                if (atomicIntegerFieldUpdater.decrementAndGet(this) == 0) {
                    return;
                }
            } else {
                this.g.offer(t2);
                if (!D()) {
                    return;
                }
            }
            b();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.o, subscription)) {
                this.o = subscription;
                CoreSubscriber<? super Flux<T>> coreSubscriber = this.a;
                coreSubscriber.onSubscribe(this);
                if (this.j) {
                    return;
                }
                Sinks.Many<T> manyOnBackpressureBuffer = Sinks.unsafe().many().unicast().onBackpressureBuffer();
                this.p = manyOnBackpressureBuffer;
                long j = this.k;
                if (j == 0) {
                    coreSubscriber.onError(Operators.onOperatorError(subscription, Exceptions.failWithOverflow(), this.a.currentContext()));
                    return;
                }
                coreSubscriber.onNext(manyOnBackpressureBuffer.asFlux());
                if (j != Long.MAX_VALUE) {
                    s.decrementAndGet(this);
                }
                if (OperatorDisposables.c(u, this, u())) {
                    subscription.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(s, this, j);
            }
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.o;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.j);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.i);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.k);
            }
            if (attr == Scannable.Attr.CAPACITY) {
                return Integer.valueOf(this.e);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.g.size());
            }
            if (attr == Scannable.Attr.RUN_ON) {
                return this.f;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }

        public Disposable u() {
            try {
                Scheduler.Worker worker = this.f;
                ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.n, this);
                long j = this.b;
                return worker.schedulePeriodically(consumerIndexHolder, j, j, this.c);
            } catch (Exception e) {
                CoreSubscriber<? super Flux<T>> coreSubscriber = this.a;
                coreSubscriber.onError(Operators.onRejectedExecution(e, this.o, null, null, coreSubscriber.currentContext()));
                return Disposables.disposed();
            }
        }
    }

    public static final class WindowTimeoutWithBackpressureSubscriber<T> implements InnerOperator<T, Flux<T>> {
        public static final AtomicLongFieldUpdater<WindowTimeoutWithBackpressureSubscriber> o = AtomicLongFieldUpdater.newUpdater(WindowTimeoutWithBackpressureSubscriber.class, "i");
        public static final AtomicLongFieldUpdater<WindowTimeoutWithBackpressureSubscriber> p = AtomicLongFieldUpdater.newUpdater(WindowTimeoutWithBackpressureSubscriber.class, "j");

        @Nullable
        public final StateLogger a;
        public final CoreSubscriber<? super Flux<T>> b;
        public final long c;
        public final TimeUnit d;
        public final Scheduler e;
        public final int f;
        public final Scheduler.Worker g;
        public final int h;
        public volatile long i;
        public volatile long j;
        public boolean k;
        public Throwable l;
        public Subscription m;
        public InnerWindow<T> n;

        public WindowTimeoutWithBackpressureSubscriber(CoreSubscriber<? super Flux<T>> coreSubscriber, int i, long j, TimeUnit timeUnit, Scheduler scheduler, @Nullable StateLogger stateLogger) {
            this.b = coreSubscriber;
            this.c = j;
            this.d = timeUnit;
            this.e = scheduler;
            this.f = i;
            this.h = Operators.t(i);
            this.g = scheduler.createWorker();
            this.a = stateLogger;
            p.lazySet(this, 1L);
        }

        public static <T> long H(WindowTimeoutWithBackpressureSubscriber<T> windowTimeoutWithBackpressureSubscriber, long j, boolean z) {
            long j2;
            long jL;
            do {
                j2 = windowTimeoutWithBackpressureSubscriber.j;
                jL = (((-2305844108724273153L) & j2) ^ (j == j2 ? LockFreeTaskQueueCore.FROZEN_MASK : 0L)) | L(j2) | (z ? LockFreeTaskQueueCore.CLOSED_MASK : 0L);
            } while (!p.compareAndSet(windowTimeoutWithBackpressureSubscriber, j2, jL));
            StateLogger stateLogger = windowTimeoutWithBackpressureSubscriber.a;
            if (stateLogger != null) {
                stateLogger.d(windowTimeoutWithBackpressureSubscriber.toString(), "ctw", j2, jL);
            }
            return j2;
        }

        public static boolean J(long j) {
            return (j & LockFreeTaskQueueCore.CLOSED_MASK) == LockFreeTaskQueueCore.CLOSED_MASK;
        }

        public static boolean K(long j) {
            return (j & LockFreeTaskQueueCore.FROZEN_MASK) == LockFreeTaskQueueCore.FROZEN_MASK;
        }

        public static long L(long j) {
            return ((((j & 1099510579200L) >> 20) + 1) << 20) & 1099510579200L;
        }

        public static long M(long j) {
            return ((j & 1048575) + 1) & 1048575;
        }

        public static long N(long j) {
            return ((((j & 1152920405095219200L) >> 40) + 1) << 40) & 1152920405095219200L;
        }

        public static boolean O(long j) {
            return (j & Long.MIN_VALUE) == Long.MIN_VALUE;
        }

        public static boolean P(long j) {
            return (j & 4611686018427387904L) == 4611686018427387904L;
        }

        public static <T> long Q(WindowTimeoutWithBackpressureSubscriber<T> windowTimeoutWithBackpressureSubscriber) {
            long j;
            do {
                j = windowTimeoutWithBackpressureSubscriber.j;
                if ((!K(j) && P(j) && !J(j)) || O(j)) {
                    return j;
                }
            } while (!p.compareAndSet(windowTimeoutWithBackpressureSubscriber, j, j | Long.MIN_VALUE));
            return j;
        }

        public static <T> long R(WindowTimeoutWithBackpressureSubscriber<T> windowTimeoutWithBackpressureSubscriber) {
            long j;
            long j2;
            do {
                j = windowTimeoutWithBackpressureSubscriber.j;
                if (!P(j) && !O(j)) {
                    j2 = j | 4611686018427387904L;
                }
                return j;
            } while (!p.compareAndSet(windowTimeoutWithBackpressureSubscriber, j, j2));
            StateLogger stateLogger = windowTimeoutWithBackpressureSubscriber.a;
            if (stateLogger != null) {
                stateLogger.d(windowTimeoutWithBackpressureSubscriber.toString(), "mtd", j, j2);
            }
            return j;
        }

        public static <T> long S(WindowTimeoutWithBackpressureSubscriber<T> windowTimeoutWithBackpressureSubscriber, long j) {
            long j2;
            long j3;
            do {
                j2 = windowTimeoutWithBackpressureSubscriber.j;
                if (j != j2) {
                    StateLogger stateLogger = windowTimeoutWithBackpressureSubscriber.a;
                    if (stateLogger != null) {
                        stateLogger.d(windowTimeoutWithBackpressureSubscriber.toString(), "fwd", j2, j2);
                    }
                    return j2;
                }
                j3 = j2 ^ LockFreeTaskQueueCore.FROZEN_MASK;
            } while (!p.compareAndSet(windowTimeoutWithBackpressureSubscriber, j2, j3));
            StateLogger stateLogger2 = windowTimeoutWithBackpressureSubscriber.a;
            if (stateLogger2 != null) {
                stateLogger2.d(windowTimeoutWithBackpressureSubscriber.toString(), "mwd", j2, j3);
            }
            return j3;
        }

        public static int T(long j) {
            return (int) (j & 1048575);
        }

        public static int b(long j) {
            return (int) ((j & 1099510579200L) >> 20);
        }

        public static <T> long u(WindowTimeoutWithBackpressureSubscriber<T> windowTimeoutWithBackpressureSubscriber, long j) {
            long j2;
            long j3;
            do {
                j2 = windowTimeoutWithBackpressureSubscriber.j;
                j3 = ((-2305843009213693953L) & j2) ^ (j == j2 ? LockFreeTaskQueueCore.FROZEN_MASK : 0L);
            } while (!p.compareAndSet(windowTimeoutWithBackpressureSubscriber, j2, j3));
            StateLogger stateLogger = windowTimeoutWithBackpressureSubscriber.a;
            if (stateLogger != null) {
                stateLogger.d(windowTimeoutWithBackpressureSubscriber.toString(), "cts", j2, j3);
            }
            return j2;
        }

        public void I(long j, long j2) {
            long j3;
            long jL;
            long jH;
            long jL2;
            long j4 = j;
            long jS = j2;
            while (true) {
                long jDecrementAndGet = this.i;
                StateLogger stateLogger = this.a;
                if (stateLogger != null) {
                    stateLogger.d(toString(), "dr" + jDecrementAndGet, j4, jS);
                }
                boolean zJ = J(j4);
                int iB = b(jS);
                int iT = T(jS);
                if (iB != iT || zJ) {
                    long j5 = LockFreeTaskQueueCore.CLOSED_MASK;
                    if (jDecrementAndGet <= 0) {
                        long j6 = jS;
                        if (jDecrementAndGet != 0 || zJ) {
                            long jS2 = S(this, j6);
                            long j7 = LockFreeTaskQueueCore.FROZEN_MASK | jS2;
                            if (O(jS2)) {
                                InnerWindow<T> innerWindow = this.n;
                                if (InnerWindow.b2(innerWindow.r2())) {
                                    return;
                                }
                                innerWindow.cancel();
                                return;
                            }
                            if (P(jS2) && !J(jS2)) {
                                Throwable th = this.l;
                                if (th != null) {
                                    this.b.onError(th);
                                    return;
                                } else {
                                    this.b.onComplete();
                                    return;
                                }
                            }
                            if (!K(jS2)) {
                                return;
                            }
                            jS = jS2;
                            j4 = j7;
                        } else {
                            InnerWindow<T> innerWindow2 = new InnerWindow<>(this.f, this, iT, true, this.a);
                            InnerWindow<T> innerWindow3 = this.n;
                            this.n = innerWindow2;
                            long jH2 = H(this, j6, true);
                            jL2 = ((jH2 & (-2305844108724273153L)) ^ (j6 == jH2 ? LockFreeTaskQueueCore.FROZEN_MASK : 0L)) | L(jH2) | LockFreeTaskQueueCore.CLOSED_MASK;
                            jH = jH2 | LockFreeTaskQueueCore.CLOSED_MASK;
                            if (O(jL2)) {
                                innerWindow3.r2();
                                innerWindow2.r2();
                                innerWindow2.cancel();
                                return;
                            }
                            try {
                                innerWindow2.q2();
                                long jP2 = InnerWindow.p2(innerWindow3.s2());
                                if (jP2 > 0) {
                                    this.m.request(jP2);
                                }
                                if (!K(jL2)) {
                                    return;
                                }
                                j4 = jH;
                                jS = jL2;
                            } catch (Exception e) {
                                if (!K(jL2)) {
                                    onError(Operators.onOperatorError(this.m, e, this.b.currentContext()));
                                    return;
                                } else {
                                    CoreSubscriber<? super Flux<T>> coreSubscriber = this.b;
                                    coreSubscriber.onError(Operators.onOperatorError(this.m, e, coreSubscriber.currentContext()));
                                    return;
                                }
                            }
                        }
                    } else if (zJ) {
                        InnerWindow<T> innerWindow4 = this.n;
                        this.b.onNext(innerWindow4);
                        if (jDecrementAndGet != Long.MAX_VALUE) {
                            jDecrementAndGet = o.decrementAndGet(this);
                            StateLogger stateLogger2 = this.a;
                            if (stateLogger2 != null) {
                                stateLogger2.d(toString(), "dec", jDecrementAndGet, jDecrementAndGet);
                            }
                        }
                        long j8 = jDecrementAndGet;
                        long jV2 = innerWindow4.v2();
                        if (P(jS)) {
                            Throwable th2 = this.l;
                            if (th2 != null) {
                                if (!P(jV2)) {
                                    innerWindow4.t2(th2);
                                }
                                this.b.onError(th2);
                                return;
                            } else {
                                if (!P(jV2)) {
                                    innerWindow4.s2();
                                }
                                this.b.onComplete();
                                return;
                            }
                        }
                        if (iT <= iB || !(InnerWindow.d2(jV2) || InnerWindow.c2(jV2))) {
                            long j9 = jS;
                            long jU = u(this, j9);
                            long j10 = jU & (-2305843009213693953L);
                            long j11 = j10 ^ (j9 == jU ? LockFreeTaskQueueCore.FROZEN_MASK : 0L);
                            if (O(j11)) {
                                return;
                            }
                            if (P(j11)) {
                                Throwable th3 = this.l;
                                if (th3 != null) {
                                    this.b.onError(th3);
                                    return;
                                } else {
                                    this.b.onComplete();
                                    return;
                                }
                            }
                            if (!K(j11)) {
                                return;
                            }
                            j3 = j10;
                            jL = j11;
                        } else {
                            boolean z = j8 == 0;
                            long j12 = jS;
                            InnerWindow<T> innerWindow5 = new InnerWindow<>(this.f, this, iT, z, this.a);
                            this.n = innerWindow5;
                            if (!z) {
                                this.b.onNext(innerWindow5);
                                if (j8 != Long.MAX_VALUE) {
                                    o.decrementAndGet(this);
                                }
                            }
                            long jH3 = H(this, j12, z);
                            jL = ((jH3 & (-2305844108724273153L)) ^ (j12 == jH3 ? LockFreeTaskQueueCore.FROZEN_MASK : 0L)) | L(jH3) | (z ? 2305843009213693952L : 0L);
                            long j13 = jH3 & (-2305843009213693953L);
                            if (!z) {
                                j5 = 0;
                            }
                            j3 = j13 | j5;
                            if (O(jL)) {
                                innerWindow5.r2();
                                if (z) {
                                    innerWindow5.cancel();
                                    return;
                                }
                                return;
                            }
                            if (P(jL) && !z) {
                                Throwable th4 = this.l;
                                if (th4 != null) {
                                    innerWindow5.t2(th4);
                                    this.b.onError(th4);
                                    return;
                                } else {
                                    innerWindow5.s2();
                                    this.b.onComplete();
                                    return;
                                }
                            }
                            try {
                                innerWindow5.q2();
                                long jP3 = InnerWindow.p2(jV2);
                                if (jP3 > 0) {
                                    this.m.request(jP3);
                                }
                                if (!K(jL)) {
                                    return;
                                }
                            } catch (Exception e3) {
                                if (!K(jL)) {
                                    onError(Operators.onOperatorError(this.m, e3, this.b.currentContext()));
                                    return;
                                } else {
                                    CoreSubscriber<? super Flux<T>> coreSubscriber2 = this.b;
                                    coreSubscriber2.onError(Operators.onOperatorError(this.m, e3, coreSubscriber2.currentContext()));
                                    return;
                                }
                            }
                        }
                        j4 = j3;
                        jS = jL;
                    } else {
                        long j14 = jS;
                        InnerWindow<T> innerWindow6 = new InnerWindow<>(this.f, this, iT, false, this.a);
                        InnerWindow<T> innerWindow7 = this.n;
                        this.n = innerWindow6;
                        this.b.onNext(innerWindow6);
                        if (jDecrementAndGet != Long.MAX_VALUE) {
                            o.decrementAndGet(this);
                        }
                        jH = H(this, j14, false);
                        jL2 = ((jH & (-2305844108724273153L)) ^ (j14 == jH ? LockFreeTaskQueueCore.FROZEN_MASK : 0L)) | L(jH);
                        if (O(jL2)) {
                            innerWindow7.r2();
                            innerWindow6.r2();
                            return;
                        }
                        if (P(jL2)) {
                            Throwable th5 = this.l;
                            if (th5 != null) {
                                innerWindow7.t2(th5);
                                innerWindow6.t2(th5);
                                this.b.onError(th5);
                                return;
                            } else {
                                innerWindow7.s2();
                                innerWindow6.s2();
                                this.b.onComplete();
                                return;
                            }
                        }
                        try {
                            innerWindow6.q2();
                            long jP4 = innerWindow7 == null ? this.f : InnerWindow.p2(innerWindow7.s2());
                            if (jP4 > 0) {
                                this.m.request(jP4);
                            }
                            if (!K(jL2)) {
                                return;
                            }
                            j4 = jH;
                            jS = jL2;
                        } catch (Exception e4) {
                            if (!K(jL2)) {
                                onError(Operators.onOperatorError(this.m, e4, this.b.currentContext()));
                                return;
                            } else {
                                CoreSubscriber<? super Flux<T>> coreSubscriber3 = this.b;
                                coreSubscriber3.onError(Operators.onOperatorError(this.m, e4, coreSubscriber3.currentContext()));
                                return;
                            }
                        }
                    }
                } else {
                    jS = S(this, jS);
                    j4 = jS | LockFreeTaskQueueCore.FROZEN_MASK;
                    if (O(jS)) {
                        return;
                    }
                    if (P(jS)) {
                        Throwable th6 = this.l;
                        if (th6 != null) {
                            this.b.onError(th6);
                            return;
                        } else {
                            this.b.onComplete();
                            return;
                        }
                    }
                    if (!K(jS)) {
                        return;
                    }
                }
            }
        }

        public long U() {
            return this.e.now(TimeUnit.NANOSECONDS);
        }

        public Disposable V(Runnable runnable, long j) {
            if (this.d.toNanos(this.c) - (this.e.now(TimeUnit.NANOSECONDS) - j) > 0) {
                return this.g.schedule(runnable, this.c, this.d);
            }
            runnable.run();
            return InnerWindow.t;
        }

        public void W(int i) {
            long j;
            boolean zK;
            long jM;
            do {
                j = this.j;
                if (O(j) || T(j) != i) {
                    return;
                }
                zK = K(j);
                if (!zK && P(j) && !J(j)) {
                    return;
                } else {
                    jM = ((-1048576) & j) | M(j) | LockFreeTaskQueueCore.FROZEN_MASK;
                }
            } while (!p.compareAndSet(this, j, jM));
            if (zK) {
                return;
            }
            I(j, jM);
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super Flux<T>> actual() {
            return this.b;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            long jQ = Q(this);
            if ((K(jQ) || !P(jQ) || J(jQ)) && !O(jQ)) {
                this.m.cancel();
                InnerWindow<T> innerWindow = this.n;
                if (innerWindow == null || InnerWindow.b2(innerWindow.r2()) || K(jQ)) {
                    return;
                }
                innerWindow.cancel();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.k) {
                return;
            }
            this.k = true;
            long jR = R(this);
            if (O(jR) || P(jR)) {
                return;
            }
            InnerWindow<T> innerWindow = this.n;
            if (innerWindow != null) {
                innerWindow.s2();
                if (J(jR)) {
                    return;
                }
            }
            if (K(jR)) {
                return;
            }
            this.b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.k) {
                Operators.onErrorDropped(th, this.b.currentContext());
                return;
            }
            this.l = th;
            this.k = true;
            long jR = R(this);
            if (O(jR) || P(jR)) {
                return;
            }
            InnerWindow<T> innerWindow = this.n;
            if (innerWindow != null) {
                innerWindow.t2(th);
                if (J(jR)) {
                    return;
                }
            }
            if (K(jR)) {
                return;
            }
            this.b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.k) {
                Operators.onNextDropped(t, this.b.currentContext());
                return;
            }
            while (!O(this.j)) {
                if (this.n.u2(t)) {
                    return;
                }
            }
            Operators.onDiscard(t, this.b.currentContext());
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.m, subscription)) {
                this.m = subscription;
                this.b.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.addCap(o, this, j) == Long.MAX_VALUE) {
                return;
            }
            while (true) {
                long j2 = this.j;
                if (O(j2)) {
                    return;
                }
                if (K(j2)) {
                    long jN = ((-1152920405095219201L) & j2) | N(j2);
                    if (p.compareAndSet(this, j2, jN)) {
                        StateLogger stateLogger = this.a;
                        if (stateLogger != null) {
                            stateLogger.d(toString(), "mre", j2, jN);
                            return;
                        }
                        return;
                    }
                } else {
                    if (!J(j2) && (P(j2) || b(j2) == T(j2))) {
                        return;
                    }
                    long j3 = ((-2305843009213693953L) & j2) | LockFreeTaskQueueCore.FROZEN_MASK;
                    if (p.compareAndSet(this, j2, j3)) {
                        StateLogger stateLogger2 = this.a;
                        if (stateLogger2 != null) {
                            stateLogger2.d(toString(), "mre", j2, j3);
                        }
                        I(j2, j3);
                        return;
                    }
                }
            }
        }
    }

    public FluxWindowTimeout(Flux<T> flux, int i, long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        super(flux);
        if (j <= 0) {
            throw new IllegalArgumentException("Timeout period must be strictly positive");
        }
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize must be strictly positive");
        }
        this.l = z;
        Objects.requireNonNull(scheduler, "Timer");
        this.k = scheduler;
        this.i = j;
        Objects.requireNonNull(timeUnit, "unit");
        this.j = timeUnit;
        this.h = i;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_ON) {
            return this.k;
        }
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super Flux<T>> coreSubscriber) {
        return this.l ? new WindowTimeoutWithBackpressureSubscriber(coreSubscriber, this.h, this.i, this.j, this.k, null) : new WindowTimeoutSubscriber(coreSubscriber, this.h, this.i, this.j, this.k);
    }
}
