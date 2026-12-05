package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxConcatMap<T, R> extends InternalFluxOperator<T, R> {
    public final Function<? super T, ? extends Publisher<? extends R>> h;
    public final Supplier<? extends Queue<T>> i;
    public final int j;
    public final ErrorMode k;

    /* JADX INFO: renamed from: reactor.core.publisher.FluxConcatMap$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ErrorMode.values().length];
            a = iArr;
            try {
                iArr[ErrorMode.BOUNDARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ErrorMode.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static final class ConcatMapDelayed<T, R> implements FluxConcatMapSupport<T, R> {
        public static final AtomicReferenceFieldUpdater<ConcatMapDelayed, Throwable> q = AtomicReferenceFieldUpdater.newUpdater(ConcatMapDelayed.class, Throwable.class, "m");
        public static final AtomicIntegerFieldUpdater<ConcatMapDelayed> r = AtomicIntegerFieldUpdater.newUpdater(ConcatMapDelayed.class, "o");
        public final CoreSubscriber<? super R> a;
        public final ConcatMapInner<R> b = new ConcatMapInner<>(this);
        public final Function<? super T, ? extends Publisher<? extends R>> c;
        public final Supplier<? extends Queue<T>> d;
        public final int e;
        public final int f;
        public final boolean g;
        public Subscription h;
        public int i;
        public volatile Queue<T> j;
        public volatile boolean k;
        public volatile boolean l;
        public volatile Throwable m;
        public volatile boolean n;
        public volatile int o;
        public int p;

        public ConcatMapDelayed(CoreSubscriber<? super R> coreSubscriber, Function<? super T, ? extends Publisher<? extends R>> function, Supplier<? extends Queue<T>> supplier, int i, boolean z) {
            this.a = coreSubscriber;
            this.c = function;
            this.d = supplier;
            this.e = i;
            this.f = Operators.t(i);
            this.g = z;
        }

        @Override // reactor.core.publisher.FluxConcatMap.FluxConcatMapSupport
        public void a(Throwable th) {
            Throwable thOnNextInnerError = Operators.onNextInnerError(th, currentContext(), this.h);
            if (thOnNextInnerError == null) {
                this.n = false;
                return;
            }
            if (!Exceptions.addThrowable(q, this, thOnNextInnerError)) {
                Operators.onErrorDropped(thOnNextInnerError, this.a.currentContext());
                return;
            }
            if (!this.g) {
                this.h.cancel();
                this.k = true;
            }
            this.n = false;
            b();
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super R> actual() {
            return this.a;
        }

        public void b() {
            if (r.getAndIncrement(this) == 0) {
                Context contextCurrentContext = null;
                while (!this.l) {
                    if (!this.n) {
                        boolean z = this.k;
                        if (z && !this.g && this.m != null) {
                            Throwable thTerminate = Exceptions.terminate(q, this);
                            if (thTerminate != Exceptions.TERMINATED) {
                                this.a.onError(thTerminate);
                                return;
                            }
                            return;
                        }
                        try {
                            T tPoll = this.j.poll();
                            boolean z2 = tPoll == null;
                            if (z && z2) {
                                Throwable thTerminate2 = Exceptions.terminate(q, this);
                                if (thTerminate2 == null || thTerminate2 == Exceptions.TERMINATED) {
                                    this.a.onComplete();
                                    return;
                                } else {
                                    this.a.onError(thTerminate2);
                                    return;
                                }
                            }
                            if (!z2) {
                                try {
                                    Publisher<? extends R> publisherApply = this.c.apply(tPoll);
                                    Objects.requireNonNull(publisherApply, "The mapper returned a null Publisher");
                                    Publisher<? extends R> publisher = publisherApply;
                                    if (this.p != 1) {
                                        int i = this.i + 1;
                                        if (i == this.f) {
                                            this.i = 0;
                                            this.h.request(i);
                                        } else {
                                            this.i = i;
                                        }
                                    }
                                    if (publisher instanceof Callable) {
                                        try {
                                            Object objCall = ((Callable) publisher).call();
                                            if (objCall == null) {
                                                continue;
                                            } else if (this.b.H()) {
                                                this.a.onNext(objCall);
                                            } else {
                                                this.n = true;
                                                ConcatMapInner<R> concatMapInner = this.b;
                                                concatMapInner.J(new WeakScalarSubscription(objCall, concatMapInner));
                                            }
                                        } catch (Throwable th) {
                                            if (contextCurrentContext == null) {
                                                contextCurrentContext = this.a.currentContext();
                                            }
                                            Throwable thOnNextError = Operators.onNextError(tPoll, th, contextCurrentContext);
                                            if (thOnNextError == null) {
                                                continue;
                                            } else if (!this.g || !Exceptions.addThrowable(q, this, thOnNextError)) {
                                                this.a.onError(Operators.onOperatorError(this.h, thOnNextError, tPoll, contextCurrentContext));
                                                return;
                                            }
                                        }
                                    } else {
                                        this.n = true;
                                        publisher.subscribe(this.b);
                                    }
                                } catch (Throwable th2) {
                                    if (contextCurrentContext == null) {
                                        contextCurrentContext = this.a.currentContext();
                                    }
                                    Operators.onDiscard(tPoll, contextCurrentContext);
                                    if (Operators.onNextError(tPoll, th2, contextCurrentContext, this.h) != null) {
                                        this.a.onError(Operators.onOperatorError(this.h, th2, tPoll, contextCurrentContext));
                                        return;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            CoreSubscriber<? super R> coreSubscriber = this.a;
                            coreSubscriber.onError(Operators.onOperatorError(this.h, th3, coreSubscriber.currentContext()));
                            return;
                        }
                    }
                    if (r.decrementAndGet(this) == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.l) {
                return;
            }
            this.l = true;
            this.b.cancel();
            this.h.cancel();
            Operators.onDiscardQueueWithClear(this.j, this.a.currentContext(), null);
        }

        @Override // reactor.core.publisher.FluxConcatMap.FluxConcatMapSupport
        public void k() {
            this.n = false;
            b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.k = true;
            b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!Exceptions.addThrowable(q, this, th)) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.k = true;
                b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.p == 2) {
                b();
            } else {
                if (this.j.offer(t)) {
                    b();
                    return;
                }
                Context contextCurrentContext = this.a.currentContext();
                onError(Operators.onOperatorError(this.h, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), t, contextCurrentContext));
                Operators.onDiscard(t, contextCurrentContext);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.h, subscription)) {
                this.h = subscription;
                if (subscription instanceof Fuseable.QueueSubscription) {
                    Fuseable.QueueSubscription queueSubscription = (Fuseable.QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.p = 1;
                        this.j = queueSubscription;
                        this.k = true;
                        this.a.onSubscribe(this);
                        b();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.p = 2;
                        this.j = queueSubscription;
                    } else {
                        this.j = this.d.get();
                    }
                } else {
                    this.j = this.d.get();
                }
                this.a.onSubscribe(this);
                subscription.request(Operators.v(this.e));
            }
        }

        @Override // reactor.core.publisher.FluxConcatMap.FluxConcatMapSupport
        public void r(R r2) {
            this.a.onNext(r2);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.b.request(j);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.h;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.k);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.l);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.e);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.j != null ? this.j.size() : 0);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.m;
            }
            if (attr == Scannable.Attr.DELAY_ERROR) {
                return Boolean.TRUE;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static final class ConcatMapImmediate<T, R> implements FluxConcatMapSupport<T, R> {
        public static final AtomicReferenceFieldUpdater<ConcatMapImmediate, Throwable> r = AtomicReferenceFieldUpdater.newUpdater(ConcatMapImmediate.class, Throwable.class, "m");
        public static final AtomicIntegerFieldUpdater<ConcatMapImmediate> s = AtomicIntegerFieldUpdater.newUpdater(ConcatMapImmediate.class, "o");
        public static final AtomicIntegerFieldUpdater<ConcatMapImmediate> t = AtomicIntegerFieldUpdater.newUpdater(ConcatMapImmediate.class, "p");
        public final CoreSubscriber<? super R> a;
        public final Context b;
        public final ConcatMapInner<R> c = new ConcatMapInner<>(this);
        public final Function<? super T, ? extends Publisher<? extends R>> d;
        public final Supplier<? extends Queue<T>> e;
        public final int f;
        public final int g;
        public Subscription h;
        public int i;
        public volatile Queue<T> j;
        public volatile boolean k;
        public volatile boolean l;
        public volatile Throwable m;
        public volatile boolean n;
        public volatile int o;
        public volatile int p;
        public int q;

        public ConcatMapImmediate(CoreSubscriber<? super R> coreSubscriber, Function<? super T, ? extends Publisher<? extends R>> function, Supplier<? extends Queue<T>> supplier, int i) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
            this.d = function;
            this.e = supplier;
            this.f = i;
            this.g = Operators.t(i);
        }

        @Override // reactor.core.publisher.FluxConcatMap.FluxConcatMapSupport
        public void a(Throwable th) {
            Throwable thTerminate;
            Throwable thOnNextInnerError = Operators.onNextInnerError(th, currentContext(), this.h);
            if (thOnNextInnerError == null) {
                this.n = false;
                b();
                return;
            }
            AtomicReferenceFieldUpdater<ConcatMapImmediate, Throwable> atomicReferenceFieldUpdater = r;
            if (!Exceptions.addThrowable(atomicReferenceFieldUpdater, this, thOnNextInnerError)) {
                Operators.onErrorDropped(thOnNextInnerError, this.b);
                return;
            }
            this.h.cancel();
            if (t.getAndIncrement(this) != 0 || (thTerminate = Exceptions.terminate(atomicReferenceFieldUpdater, this)) == Exceptions.TERMINATED) {
                return;
            }
            this.a.onError(thTerminate);
            Operators.onDiscardQueueWithClear(this.j, this.b, null);
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super R> actual() {
            return this.a;
        }

        public void b() {
            if (s.getAndIncrement(this) == 0) {
                while (!this.l) {
                    if (!this.n) {
                        boolean z = this.k;
                        try {
                            T tPoll = this.j.poll();
                            boolean z2 = tPoll == null;
                            if (z && z2) {
                                this.a.onComplete();
                                return;
                            }
                            if (!z2) {
                                try {
                                    Publisher<? extends R> publisherApply = this.d.apply(tPoll);
                                    Objects.requireNonNull(publisherApply, "The mapper returned a null Publisher");
                                    Publisher<? extends R> publisher = publisherApply;
                                    if (this.q != 1) {
                                        int i = this.i + 1;
                                        if (i == this.g) {
                                            this.i = 0;
                                            this.h.request(i);
                                        } else {
                                            this.i = i;
                                        }
                                    }
                                    if (publisher instanceof Callable) {
                                        try {
                                            Object objCall = ((Callable) publisher).call();
                                            if (objCall == null) {
                                                continue;
                                            } else if (!this.c.H()) {
                                                this.n = true;
                                                ConcatMapInner<R> concatMapInner = this.c;
                                                concatMapInner.J(new WeakScalarSubscription(objCall, concatMapInner));
                                            } else if (this.p == 0) {
                                                AtomicIntegerFieldUpdater<ConcatMapImmediate> atomicIntegerFieldUpdater = t;
                                                if (atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
                                                    this.a.onNext(objCall);
                                                    if (!atomicIntegerFieldUpdater.compareAndSet(this, 1, 0)) {
                                                        Throwable thTerminate = Exceptions.terminate(r, this);
                                                        if (thTerminate != Exceptions.TERMINATED) {
                                                            this.a.onError(thTerminate);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            } else {
                                                continue;
                                            }
                                        } catch (Throwable th) {
                                            if (Operators.onNextError(tPoll, th, this.b, this.h) != null) {
                                                this.a.onError(Operators.onOperatorError(this.h, th, tPoll, this.b));
                                                Operators.onDiscardQueueWithClear(this.j, this.b, null);
                                                return;
                                            }
                                        }
                                    } else {
                                        this.n = true;
                                        publisher.subscribe(this.c);
                                    }
                                } catch (Throwable th2) {
                                    Operators.onDiscard(tPoll, this.b);
                                    if (Operators.onNextError(tPoll, th2, this.b, this.h) != null) {
                                        this.a.onError(Operators.onOperatorError(this.h, th2, tPoll, this.b));
                                        return;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            this.a.onError(Operators.onOperatorError(this.h, th3, this.b));
                            return;
                        }
                    }
                    if (s.decrementAndGet(this) == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.l) {
                return;
            }
            this.l = true;
            this.c.cancel();
            this.h.cancel();
            Operators.onDiscardQueueWithClear(this.j, this.b, null);
        }

        @Override // reactor.core.publisher.FluxConcatMap.FluxConcatMapSupport
        public void k() {
            this.n = false;
            b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.k = true;
            b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            Throwable thTerminate;
            AtomicReferenceFieldUpdater<ConcatMapImmediate, Throwable> atomicReferenceFieldUpdater = r;
            if (!Exceptions.addThrowable(atomicReferenceFieldUpdater, this, th)) {
                Operators.onErrorDropped(th, this.b);
                return;
            }
            this.c.cancel();
            if (t.getAndIncrement(this) != 0 || (thTerminate = Exceptions.terminate(atomicReferenceFieldUpdater, this)) == Exceptions.TERMINATED) {
                return;
            }
            this.a.onError(thTerminate);
            Operators.onDiscardQueueWithClear(this.j, this.b, null);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t2) {
            if (this.q == 2) {
                b();
            } else if (this.j.offer(t2)) {
                b();
            } else {
                onError(Operators.onOperatorError(this.h, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), t2, this.b));
                Operators.onDiscard(t2, this.b);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.h, subscription)) {
                this.h = subscription;
                if (subscription instanceof Fuseable.QueueSubscription) {
                    Fuseable.QueueSubscription queueSubscription = (Fuseable.QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.q = 1;
                        this.j = queueSubscription;
                        this.k = true;
                        this.a.onSubscribe(this);
                        b();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.q = 2;
                        this.j = queueSubscription;
                    } else {
                        this.j = this.e.get();
                    }
                } else {
                    this.j = this.e.get();
                }
                this.a.onSubscribe(this);
                subscription.request(Operators.v(this.f));
            }
        }

        @Override // reactor.core.publisher.FluxConcatMap.FluxConcatMapSupport
        public void r(R r2) {
            Throwable thTerminate;
            if (this.p == 0) {
                AtomicIntegerFieldUpdater<ConcatMapImmediate> atomicIntegerFieldUpdater = t;
                if (atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
                    this.a.onNext(r2);
                    if (atomicIntegerFieldUpdater.compareAndSet(this, 1, 0) || (thTerminate = Exceptions.terminate(r, this)) == Exceptions.TERMINATED) {
                        return;
                    }
                    this.a.onError(thTerminate);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.c.request(j);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.h;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.k || this.m == Exceptions.TERMINATED);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.l);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.f);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.j != null ? this.j.size() : 0);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.m;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static final class ConcatMapInner<R> extends Operators.MultiSubscriptionSubscriber<R, R> {
        public final FluxConcatMapSupport<?, R> n;
        public long o;

        public ConcatMapInner(FluxConcatMapSupport<?, R> fluxConcatMapSupport) {
            super(Operators.emptySubscriber());
            this.n = fluxConcatMapSupport;
        }

        @Override // reactor.core.publisher.InnerOperator, reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.n.currentContext();
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            long j = this.o;
            if (j != 0) {
                this.o = 0L;
                s(j);
            }
            this.n.k();
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            long j = this.o;
            if (j != 0) {
                this.o = 0L;
                s(j);
            }
            this.n.a(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(R r) {
            this.o++;
            this.n.r(r);
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.ACTUAL) {
                return this.n;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public enum ErrorMode {
        IMMEDIATE,
        BOUNDARY,
        END
    }

    public interface FluxConcatMapSupport<I, T> extends InnerOperator<I, T> {
        void a(Throwable th);

        void k();

        void r(T t);
    }

    public static final class WeakScalarSubscription<T> implements Subscription {
        public final CoreSubscriber<? super T> a;
        public final T b;
        public boolean c;

        public WeakScalarSubscription(T t, CoreSubscriber<? super T> coreSubscriber) {
            this.b = t;
            this.a = coreSubscriber;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Operators.onDiscard(this.b, this.a.currentContext());
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (j <= 0 || this.c) {
                return;
            }
            this.c = true;
            CoreSubscriber<? super T> coreSubscriber = this.a;
            coreSubscriber.onNext(this.b);
            coreSubscriber.onComplete();
        }
    }

    public FluxConcatMap(Flux<? extends T> flux, Function<? super T, ? extends Publisher<? extends R>> function, Supplier<? extends Queue<T>> supplier, int i, ErrorMode errorMode) {
        super(flux);
        if (i <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
        }
        Objects.requireNonNull(function, "mapper");
        this.h = function;
        Objects.requireNonNull(supplier, "queueSupplier");
        this.i = supplier;
        this.j = i;
        Objects.requireNonNull(errorMode, "errorMode");
        this.k = errorMode;
    }

    public static <T, R> CoreSubscriber<T> O1(CoreSubscriber<? super R> coreSubscriber, Function<? super T, ? extends Publisher<? extends R>> function, Supplier<? extends Queue<T>> supplier, int i, ErrorMode errorMode) {
        int i2 = AnonymousClass1.a[errorMode.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? new ConcatMapImmediate(coreSubscriber, function, supplier, i) : new ConcatMapDelayed(coreSubscriber, function, supplier, i, true);
        }
        return new ConcatMapDelayed(coreSubscriber, function, supplier, i, false);
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.j;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        if (FluxFlatMap.O1(this.source, coreSubscriber, this.h, false, true)) {
            return null;
        }
        return O1(coreSubscriber, this.h, this.i, this.j, this.k);
    }
}
