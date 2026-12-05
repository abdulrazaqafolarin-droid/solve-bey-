package reactor.core.publisher;

import android.R;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxFlatMap<T, R> extends InternalFluxOperator<T, R> {
    public final Function<? super T, ? extends Publisher<? extends R>> h;
    public final boolean i;
    public final int j;
    public final Supplier<? extends Queue<R>> k;
    public final int l;
    public final Supplier<? extends Queue<R>> m;

    public static final class FlatMapInner<R> implements InnerConsumer<R>, Subscription {
        public static final AtomicReferenceFieldUpdater<FlatMapInner, Subscription> j = AtomicReferenceFieldUpdater.newUpdater(FlatMapInner.class, Subscription.class, "d");
        public final FlatMapMain<?, R> a;
        public final int b;
        public final int c;
        public volatile Subscription d;
        public long e;
        public volatile Queue<R> f;
        public volatile boolean g;
        public int h;
        public int i;

        public FlatMapInner(FlatMapMain<?, R> flatMapMain, int i) {
            this.a = flatMapMain;
            this.b = i;
            this.c = Operators.t(i);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Operators.terminate(j, this);
            Operators.onDiscardQueueWithClear(this.f, this.a.currentContext(), null);
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.g = true;
            this.a.X(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.Y(this, th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(R r) {
            if (this.h == 2) {
                this.a.R(r);
                return;
            }
            if (this.g) {
                Operators.onNextDropped(r, this.a.currentContext());
            } else if (this.d == Operators.cancelledSubscription()) {
                Operators.onDiscard(r, this.a.currentContext());
            } else {
                this.a.c0(this, r);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(j, this, subscription)) {
                if (subscription instanceof Fuseable.QueueSubscription) {
                    Fuseable.QueueSubscription queueSubscription = (Fuseable.QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.h = 1;
                        this.f = queueSubscription;
                        this.g = true;
                        this.a.R(null);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.h = 2;
                        this.f = queueSubscription;
                    }
                }
                subscription.request(Operators.v(this.b));
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            if (this.h == 1) {
                return;
            }
            long j3 = this.e + j2;
            if (j3 < this.c) {
                this.e = j3;
            } else {
                this.e = 0L;
                this.d.request(j3);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            boolean z = true;
            if (attr == Scannable.Attr.TERMINATED) {
                if (!this.g || (this.f != null && !this.f.isEmpty())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.f != null ? this.f.size() : 0);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.b);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public static final class FlatMapMain<T, R> extends FlatMapTracker<FlatMapInner<R>> implements InnerOperator<T, R> {
        public final boolean h;
        public final int i;
        public final int j;
        public final int k;
        public final Function<? super T, ? extends Publisher<? extends R>> l;
        public final Supplier<? extends Queue<R>> m;
        public final Supplier<? extends Queue<R>> n;
        public final CoreSubscriber<? super R> o;
        public volatile Queue<R> p;
        public volatile Throwable q;
        public volatile boolean r;
        public volatile boolean s;
        public Subscription t;
        public volatile long u;
        public volatile int v;
        public int w;
        public int x;
        public static final AtomicReferenceFieldUpdater<FlatMapMain, Throwable> y = AtomicReferenceFieldUpdater.newUpdater(FlatMapMain.class, Throwable.class, "q");
        public static final AtomicLongFieldUpdater<FlatMapMain> z = AtomicLongFieldUpdater.newUpdater(FlatMapMain.class, "u");
        public static final AtomicIntegerFieldUpdater<FlatMapMain> A = AtomicIntegerFieldUpdater.newUpdater(FlatMapMain.class, "v");
        public static final FlatMapInner[] B = new FlatMapInner[0];
        public static final FlatMapInner[] C = new FlatMapInner[0];

        public FlatMapMain(CoreSubscriber<? super R> coreSubscriber, Function<? super T, ? extends Publisher<? extends R>> function, boolean z2, int i, Supplier<? extends Queue<R>> supplier, int i2, Supplier<? extends Queue<R>> supplier2) {
            this.o = coreSubscriber;
            this.l = function;
            this.h = z2;
            this.i = i;
            this.m = supplier;
            this.j = i2;
            this.n = supplier2;
            this.k = Operators.t(i);
        }

        public boolean Q(boolean z2, boolean z3, Subscriber<?> subscriber, @Nullable R r) {
            if (this.s) {
                Context contextCurrentContext = this.o.currentContext();
                Operators.onDiscard(r, contextCurrentContext);
                Operators.onDiscardQueueWithClear(this.p, contextCurrentContext, null);
                this.p = null;
                this.t.cancel();
                O();
                return true;
            }
            if (this.h) {
                if (!z2 || !z3) {
                    return false;
                }
                Throwable th = this.q;
                if (th == null || th == Exceptions.TERMINATED) {
                    subscriber.onComplete();
                } else {
                    subscriber.onError(Exceptions.terminate(y, this));
                }
                return true;
            }
            if (!z2) {
                return false;
            }
            Throwable th2 = this.q;
            if (th2 == null || th2 == Exceptions.TERMINATED) {
                if (!z3) {
                    return false;
                }
                subscriber.onComplete();
                return true;
            }
            Throwable thTerminate = Exceptions.terminate(y, this);
            Context contextCurrentContext2 = this.o.currentContext();
            Operators.onDiscard(r, contextCurrentContext2);
            Operators.onDiscardQueueWithClear(this.p, contextCurrentContext2, null);
            this.p = null;
            this.t.cancel();
            O();
            subscriber.onError(thTerminate);
            return true;
        }

        public void R(@Nullable R r) {
            if (A.getAndIncrement(this) == 0) {
                S();
            } else {
                if (r == null || !this.s) {
                    return;
                }
                Operators.onDiscard(r, this.o.currentContext());
            }
        }

        /* JADX WARN: Code duplicated, block: B:101:0x0170  */
        /* JADX WARN: Code duplicated, block: B:103:0x0174  */
        /* JADX WARN: Code duplicated, block: B:163:0x0158 A[EDGE_INSN: B:163:0x0158->B:93:0x0158 BREAK  A[LOOP:2: B:41:0x008f->B:104:0x0175], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:165:0x0175 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:0x013a  */
        /* JADX WARN: Code duplicated, block: B:97:0x0167  */
        /* JADX WARN: Multi-variable type inference failed */
        public void S() {
            int i;
            boolean z2;
            long j;
            long j2;
            long j3;
            int i2;
            long j4;
            boolean z3;
            long j5;
            long j6;
            R.color colorVar;
            Subscriber<?> subscriber = this.o;
            int iAddAndGet = 1;
            while (true) {
                boolean z4 = this.r;
                FlatMapInner[] flatMapInnerArr = (FlatMapInner[]) u();
                int length = flatMapInnerArr.length;
                Queue<R> queue = this.p;
                boolean zH = H();
                int i3 = 0;
                Function function = (Queue<R>) null;
                if (Q(z4, zH && (queue == null || queue.isEmpty()), subscriber, null)) {
                    return;
                }
                long jAddAndGet = this.u;
                long j7 = 0;
                if (jAddAndGet == 0 || queue == null) {
                    i = iAddAndGet;
                    z2 = false;
                    j = jAddAndGet;
                    j2 = 0;
                    j3 = 0;
                } else {
                    i = iAddAndGet;
                    j2 = 0;
                    while (j2 != jAddAndGet) {
                        boolean z5 = this.r;
                        R rPoll = queue.poll();
                        boolean z6 = rPoll == 0;
                        if (Q(z5, false, subscriber, rPoll)) {
                            return;
                        }
                        if (z6) {
                            break;
                        }
                        subscriber.onNext(rPoll);
                        j2++;
                    }
                    if (j2 != 0) {
                        if (jAddAndGet != Long.MAX_VALUE) {
                            jAddAndGet = z.addAndGet(this, -j2);
                        }
                        j = jAddAndGet;
                        j3 = 0;
                        z2 = true;
                    } else {
                        z2 = false;
                        j = jAddAndGet;
                        j3 = j2;
                        j2 = 0;
                    }
                }
                if (j == 0 || zH) {
                    long j8 = j2;
                    i2 = 0;
                    j4 = j8;
                } else {
                    int i4 = this.w;
                    long jAddAndGet2 = j;
                    long j9 = j3;
                    j4 = j2;
                    int i5 = 0;
                    boolean z7 = z2;
                    while (true) {
                        if (i5 >= length) {
                            z3 = z7;
                            i2 = i3;
                            break;
                        }
                        if (this.s) {
                            Operators.onDiscardQueueWithClear(this.p, this.o.currentContext(), function);
                            this.p = (Queue<R>) function;
                            this.t.cancel();
                            O();
                            return;
                        }
                        FlatMapInner flatMapInner = flatMapInnerArr[i4];
                        if (flatMapInner != null) {
                            boolean z8 = flatMapInner.g;
                            Queue<R> queue2 = flatMapInner.f;
                            if (z8 && queue2 == null) {
                                L(flatMapInner.i);
                                j4++;
                                i2 = i3;
                                j5 = j7;
                                z3 = true;
                            } else if (queue2 != null) {
                                long j10 = j9;
                                while (true) {
                                    if (j10 == jAddAndGet2) {
                                        z3 = z7;
                                        i2 = i3;
                                        break;
                                    }
                                    boolean z9 = flatMapInner.g;
                                    try {
                                        colorVar = (Object) queue2.poll();
                                    } catch (Throwable th) {
                                        Throwable thOnOperatorError = Operators.onOperatorError(flatMapInner, th, this.o.currentContext());
                                        if (!Exceptions.addThrowable(y, this, thOnOperatorError)) {
                                            Operators.onErrorDropped(thOnOperatorError, this.o.currentContext());
                                        }
                                        z9 = true;
                                        colorVar = null;
                                    }
                                    z3 = z7;
                                    i2 = 0;
                                    boolean z10 = colorVar == null;
                                    if (Q(z9, false, subscriber, colorVar)) {
                                        return;
                                    }
                                    if (z9 && z10) {
                                        L(flatMapInner.i);
                                        j4++;
                                        z3 = true;
                                        break;
                                    } else {
                                        if (z10) {
                                            break;
                                        }
                                        subscriber.onNext(colorVar);
                                        j10++;
                                        i3 = 0;
                                        z7 = z3;
                                    }
                                }
                                if (j10 == jAddAndGet2) {
                                    boolean z11 = flatMapInner.g;
                                    boolean zIsEmpty = queue2.isEmpty();
                                    if (z11 && zIsEmpty) {
                                        L(flatMapInner.i);
                                        j4++;
                                        j6 = 0;
                                        z3 = true;
                                    } else {
                                        j6 = 0;
                                    }
                                } else {
                                    j6 = 0;
                                }
                                if (j10 != j6) {
                                    if (!flatMapInner.g) {
                                        flatMapInner.request(j10);
                                    }
                                    if (jAddAndGet2 != Long.MAX_VALUE) {
                                        jAddAndGet2 = z.addAndGet(this, -j10);
                                        j5 = 0;
                                        if (jAddAndGet2 == 0) {
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                    j5 = 0;
                                    j9 = j5;
                                } else {
                                    j5 = 0;
                                    j9 = j10;
                                }
                            } else {
                                z3 = z7;
                                i2 = i3;
                                j5 = j7;
                            }
                            if (jAddAndGet2 == j5) {
                                break;
                            }
                            i4++;
                            if (i4 == length) {
                                i4 = i2;
                            }
                            i5++;
                            i3 = i2;
                            z7 = z3;
                            function = (Queue<R>) null;
                            j7 = 0;
                        } else {
                            z3 = z7;
                            i2 = i3;
                            j5 = j7;
                            if (jAddAndGet2 == j5) {
                                break;
                                break;
                            }
                            i4++;
                            if (i4 == length) {
                                i4 = i2;
                            }
                            i5++;
                            i3 = i2;
                            z7 = z3;
                            function = (Queue<R>) null;
                            j7 = 0;
                        }
                    }
                    j = jAddAndGet2;
                    z2 = z3;
                    this.w = i4;
                }
                if (j == 0 && !zH) {
                    FlatMapInner[] flatMapInnerArr2 = (FlatMapInner[]) u();
                    int length2 = flatMapInnerArr2.length;
                    for (int i6 = i2; i6 < length2; i6++) {
                        if (this.s) {
                            Operators.onDiscardQueueWithClear(this.p, this.o.currentContext(), null);
                            this.p = null;
                            this.t.cancel();
                            O();
                            return;
                        }
                        FlatMapInner flatMapInner2 = flatMapInnerArr2[i6];
                        if (flatMapInner2 != null) {
                            boolean z12 = flatMapInner2.g;
                            Queue<R> queue3 = flatMapInner2.f;
                            int i7 = (queue3 == null || queue3.isEmpty()) ? 1 : i2;
                            if (i7 == 0) {
                                break;
                            }
                            if (z12 && i7 != 0) {
                                L(flatMapInner2.i);
                                j4++;
                                z2 = true;
                            }
                        }
                    }
                }
                if (j4 != 0 && !this.r && !this.s) {
                    this.t.request(j4);
                }
                if (z2) {
                    iAddAndGet = i;
                } else {
                    iAddAndGet = A.addAndGet(this, -i);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // reactor.core.publisher.FlatMapTracker
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public FlatMapInner<R>[] b() {
            return B;
        }

        public boolean U(R r, Subscription subscription) {
            Throwable thOnOperatorError = Operators.onOperatorError(subscription, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), r, this.o.currentContext());
            Operators.onDiscard(r, this.o.currentContext());
            if (Exceptions.addThrowable(y, this, thOnOperatorError)) {
                return true;
            }
            Operators.onErrorDropped(thOnOperatorError, this.o.currentContext());
            return false;
        }

        public Queue<R> V(FlatMapInner<R> flatMapInner) {
            Queue<R> queue = flatMapInner.f;
            if (queue != null) {
                return queue;
            }
            Queue<R> queue2 = this.n.get();
            flatMapInner.f = queue2;
            return queue2;
        }

        public Queue<R> W() {
            Queue<R> queue = this.p;
            if (queue != null) {
                return queue;
            }
            Queue<R> queue2 = this.m.get();
            this.p = queue2;
            return queue2;
        }

        public void X(FlatMapInner<R> flatMapInner) {
            if (A.getAndIncrement(this) != 0) {
                return;
            }
            S();
        }

        public void Y(FlatMapInner<R> flatMapInner, Throwable th) {
            Throwable thOnNextInnerError = Operators.onNextInnerError(th, currentContext(), this.t);
            if (thOnNextInnerError == null) {
                flatMapInner.g = true;
                R(null);
            } else if (!Exceptions.addThrowable(y, this, thOnNextInnerError)) {
                flatMapInner.g = true;
                Operators.onErrorDropped(thOnNextInnerError, this.o.currentContext());
            } else {
                if (!this.h) {
                    this.r = true;
                }
                flatMapInner.g = true;
                R(null);
            }
        }

        @Override // reactor.core.publisher.FlatMapTracker
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public FlatMapInner<R>[] I(int i) {
            return new FlatMapInner[i];
        }

        @Override // reactor.core.publisher.FlatMapTracker
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public void M(FlatMapInner<R> flatMapInner, int i) {
            flatMapInner.i = i;
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super R> actual() {
            return this.o;
        }

        @Override // reactor.core.publisher.FlatMapTracker
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public FlatMapInner<R>[] N() {
            return C;
        }

        public void c0(FlatMapInner<R> flatMapInner, R r) {
            if (this.v == 0) {
                AtomicIntegerFieldUpdater<FlatMapMain> atomicIntegerFieldUpdater = A;
                if (atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
                    long j = this.u;
                    Queue<R> queueV = flatMapInner.f;
                    if (j == 0 || !(queueV == null || queueV.isEmpty())) {
                        if (queueV == null) {
                            queueV = V(flatMapInner);
                        }
                        if (!queueV.offer(r) && U(r, flatMapInner)) {
                            flatMapInner.g = true;
                            S();
                            return;
                        }
                    } else {
                        this.o.onNext(r);
                        if (j != Long.MAX_VALUE) {
                            z.decrementAndGet(this);
                        }
                        flatMapInner.request(1L);
                    }
                    if (atomicIntegerFieldUpdater.decrementAndGet(this) != 0) {
                        S();
                        return;
                    } else {
                        if (this.s) {
                            Operators.onDiscard(r, this.o.currentContext());
                            return;
                        }
                        return;
                    }
                }
            }
            if (!V(flatMapInner).offer(r) && U(r, flatMapInner)) {
                flatMapInner.g = true;
            }
            R(r);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.s) {
                return;
            }
            this.s = true;
            if (A.getAndIncrement(this) == 0) {
                Operators.onDiscardQueueWithClear(this.p, this.o.currentContext(), null);
                this.p = null;
                this.t.cancel();
                O();
            }
        }

        public void d0(@Nullable R r) {
            if (r == null) {
                if (this.i != Integer.MAX_VALUE) {
                    int i = this.x + 1;
                    if (i != this.k) {
                        this.x = i;
                        return;
                    } else {
                        this.x = 0;
                        this.t.request(i);
                        return;
                    }
                }
                return;
            }
            if (this.v == 0) {
                AtomicIntegerFieldUpdater<FlatMapMain> atomicIntegerFieldUpdater = A;
                if (atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
                    long j = this.u;
                    Queue<R> queueW = this.p;
                    if (j == 0 || !(queueW == null || queueW.isEmpty())) {
                        if (queueW == null) {
                            queueW = W();
                        }
                        if (!queueW.offer(r) && U(r, this.t)) {
                            this.r = true;
                            S();
                            return;
                        }
                    } else {
                        this.o.onNext(r);
                        if (j != Long.MAX_VALUE) {
                            z.decrementAndGet(this);
                        }
                        if (this.i != Integer.MAX_VALUE) {
                            int i2 = this.x + 1;
                            if (i2 == this.k) {
                                this.x = 0;
                                this.t.request(i2);
                            } else {
                                this.x = i2;
                            }
                        }
                    }
                    if (atomicIntegerFieldUpdater.decrementAndGet(this) != 0) {
                        S();
                        return;
                    } else {
                        if (this.s) {
                            Operators.onDiscard(r, this.o.currentContext());
                            return;
                        }
                        return;
                    }
                }
            }
            if (!W().offer(r) && U(r, this.t)) {
                this.r = true;
            }
            R(r);
        }

        @Override // reactor.core.publisher.FlatMapTracker
        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
        public void P(FlatMapInner<R> flatMapInner) {
            flatMapInner.cancel();
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) this.a).filter(new Predicate() { // from class: reactor.core.publisher.o1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return Objects.nonNull((FluxFlatMap.FlatMapInner) obj);
                }
            });
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.r) {
                return;
            }
            this.r = true;
            R(null);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.r) {
                Operators.onErrorDropped(th, this.o.currentContext());
            } else if (!Exceptions.addThrowable(y, this, th)) {
                Operators.onErrorDropped(th, this.o.currentContext());
            } else {
                this.r = true;
                R(null);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.r) {
                Operators.onNextDropped(t, this.o.currentContext());
                return;
            }
            try {
                Publisher<? extends R> publisherApply = this.l.apply(t);
                Objects.requireNonNull(publisherApply, "The mapper returned a null Publisher");
                Publisher<? extends R> publisher = publisherApply;
                if (!(publisher instanceof Callable)) {
                    FlatMapInner flatMapInner = new FlatMapInner(this, this.j);
                    if (add(flatMapInner)) {
                        publisher.subscribe(flatMapInner);
                        return;
                    } else {
                        Operators.onDiscard(t, this.o.currentContext());
                        return;
                    }
                }
                try {
                    d0(((Callable) publisher).call());
                } catch (Throwable th) {
                    Context contextCurrentContext = this.o.currentContext();
                    Throwable thOnNextError = Operators.onNextError(t, th, contextCurrentContext);
                    if (thOnNextError == null) {
                        d0(null);
                    } else if (!this.h || !Exceptions.addThrowable(y, this, thOnNextError)) {
                        onError(Operators.onOperatorError(this.t, thOnNextError, t, contextCurrentContext));
                    }
                    Operators.onDiscard(t, contextCurrentContext);
                    d0(null);
                }
            } catch (Throwable th2) {
                Context contextCurrentContext2 = this.o.currentContext();
                Throwable thOnNextError2 = Operators.onNextError(t, th2, contextCurrentContext2, this.t);
                Operators.onDiscard(t, contextCurrentContext2);
                if (thOnNextError2 != null) {
                    onError(thOnNextError2);
                } else {
                    d0(null);
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.t, subscription)) {
                this.t = subscription;
                this.o.onSubscribe(this);
                subscription.request(Operators.v(this.i));
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(z, this, j);
                R(null);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.t;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.s);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.q;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.r && (this.p == null || this.p.isEmpty()));
            }
            if (attr == Scannable.Attr.DELAY_ERROR) {
                return Boolean.valueOf(this.h);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.i);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.u);
            }
            if (attr == Scannable.Attr.LARGE_BUFFERED) {
                return Long.valueOf((this.p != null ? this.p.size() : 0L) + ((long) this.e));
            }
            if (attr != Scannable.Attr.BUFFERED) {
                return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
            }
            long size = (this.p != null ? this.p.size() : 0L) + ((long) this.e);
            return size <= 2147483647L ? Integer.valueOf((int) size) : Integer.valueOf(Queues.CAPACITY_UNSURE);
        }
    }

    public FluxFlatMap(Flux<? extends T> flux, Function<? super T, ? extends Publisher<? extends R>> function, boolean z, int i, Supplier<? extends Queue<R>> supplier, int i2, Supplier<? extends Queue<R>> supplier2) {
        super(flux);
        if (i2 <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i2);
        }
        if (i <= 0) {
            throw new IllegalArgumentException("maxConcurrency > 0 required but it was " + i);
        }
        Objects.requireNonNull(function, "mapper");
        this.h = function;
        this.i = z;
        this.l = i2;
        this.j = i;
        Objects.requireNonNull(supplier, "mainQueueSupplier");
        this.k = supplier;
        Objects.requireNonNull(supplier2, "innerQueueSupplier");
        this.m = supplier2;
    }

    public static <T, R> boolean O1(Publisher<? extends T> publisher, CoreSubscriber<? super R> coreSubscriber, Function<? super T, ? extends Publisher<? extends R>> function, boolean z, boolean z2) {
        if (!(publisher instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) publisher).call();
            R.bool boolVar = (Object) objCall;
            if (boolVar == null) {
                Operators.complete(coreSubscriber);
                return true;
            }
            try {
                Publisher<? extends R> publisherApply = function.apply(boolVar);
                Objects.requireNonNull(publisherApply, "The mapper returned a null Publisher");
                Publisher<? extends R> publisher2 = publisherApply;
                if (publisher2 instanceof Callable) {
                    try {
                        Object objCall2 = ((Callable) publisher2).call();
                        if (objCall2 != null) {
                            coreSubscriber.onSubscribe(Operators.scalarSubscription(coreSubscriber, objCall2));
                        } else {
                            Operators.complete(coreSubscriber);
                        }
                    } catch (Throwable th) {
                        Context contextCurrentContext = coreSubscriber.currentContext();
                        Throwable thOnNextError = z2 ? Operators.onNextError(boolVar, th, contextCurrentContext) : Operators.onOperatorError(null, th, boolVar, contextCurrentContext);
                        if (thOnNextError != null) {
                            Operators.error(coreSubscriber, thOnNextError);
                        } else {
                            Operators.complete(coreSubscriber);
                        }
                        return true;
                    }
                } else if (!z || (publisher2 instanceof Fuseable)) {
                    publisher2.subscribe(coreSubscriber);
                } else {
                    publisher2.subscribe(new FluxHide.SuppressFuseableSubscriber(coreSubscriber));
                }
                return true;
            } catch (Throwable th2) {
                Context contextCurrentContext2 = coreSubscriber.currentContext();
                Throwable thOnNextError2 = z2 ? Operators.onNextError(boolVar, th2, contextCurrentContext2) : Operators.onOperatorError(null, th2, boolVar, contextCurrentContext2);
                if (thOnNextError2 != null) {
                    Operators.error(coreSubscriber, thOnNextError2);
                } else {
                    Operators.complete(coreSubscriber);
                }
                return true;
            }
        } catch (Throwable th3) {
            Context contextCurrentContext3 = coreSubscriber.currentContext();
            Throwable thOnNextError3 = z2 ? Operators.onNextError(null, th3, contextCurrentContext3) : Operators.onOperatorError(th3, contextCurrentContext3);
            if (thOnNextError3 != null) {
                Operators.error(coreSubscriber, thOnNextError3);
            } else {
                Operators.complete(coreSubscriber);
            }
            return true;
        }
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.l;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        if (O1(this.source, coreSubscriber, this.h, false, true)) {
            return null;
        }
        return new FlatMapMain(coreSubscriber, this.h, this.i, this.j, this.k, this.l, this.m);
    }
}
