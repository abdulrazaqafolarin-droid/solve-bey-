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
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxMergeSequential<T, R> extends InternalFluxOperator<T, R> {
    public final FluxConcatMap.ErrorMode h;
    public final Function<? super T, ? extends Publisher<? extends R>> i;
    public final int j;
    public final int k;
    public final Supplier<Queue<MergeSequentialInner<R>>> l;

    public static final class MergeSequentialInner<R> implements InnerConsumer<R> {
        public static final AtomicReferenceFieldUpdater<MergeSequentialInner, Subscription> i = AtomicReferenceFieldUpdater.newUpdater(MergeSequentialInner.class, Subscription.class, "e");
        public final MergeSequentialMain<?, R> a;
        public final int b;
        public final int c;
        public volatile Queue<R> d;
        public volatile Subscription e;
        public volatile boolean f;
        public long g;
        public int h;

        public MergeSequentialInner(MergeSequentialMain<?, R> mergeSequentialMain, int i2) {
            this.a = mergeSequentialMain;
            this.b = i2;
            this.c = Operators.t(i2);
        }

        public Queue<R> H() {
            return this.d;
        }

        public void I() {
            if (this.h != 1) {
                long j = this.g + 1;
                if (j != this.c) {
                    this.g = j;
                } else {
                    this.g = 0L;
                    this.e.request(j);
                }
            }
        }

        public void J() {
            this.f = true;
        }

        public void b() {
            Operators.set(i, this, Operators.cancelledSubscription());
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.I(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.J(this, th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(R r) {
            if (this.h == 0) {
                this.a.K(this, r);
            } else {
                this.a.u();
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(i, this, subscription)) {
                if (subscription instanceof Fuseable.QueueSubscription) {
                    Fuseable.QueueSubscription queueSubscription = (Fuseable.QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.h = iRequestFusion;
                        this.d = queueSubscription;
                        this.f = true;
                        this.a.I(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.h = iRequestFusion;
                        this.d = queueSubscription;
                        subscription.request(Operators.v(this.b));
                        return;
                    }
                }
                this.d = (Queue) Queues.get(this.b).get();
                subscription.request(Operators.v(this.b));
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            boolean z = true;
            if (attr == Scannable.Attr.TERMINATED) {
                if (!this.f || (this.d != null && !this.d.isEmpty())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.e == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.d != null ? this.d.size() : 0);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.b);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        public boolean u() {
            return this.f;
        }
    }

    public static final class MergeSequentialMain<T, R> implements InnerOperator<T, R> {
        public static final AtomicReferenceFieldUpdater<MergeSequentialMain, Throwable> n = AtomicReferenceFieldUpdater.newUpdater(MergeSequentialMain.class, Throwable.class, "j");
        public static final AtomicIntegerFieldUpdater<MergeSequentialMain> o = AtomicIntegerFieldUpdater.newUpdater(MergeSequentialMain.class, "l");
        public static final AtomicLongFieldUpdater<MergeSequentialMain> p = AtomicLongFieldUpdater.newUpdater(MergeSequentialMain.class, "m");
        public final Function<? super T, ? extends Publisher<? extends R>> a;
        public final int b;
        public final int c;
        public final Queue<MergeSequentialInner<R>> d;
        public final FluxConcatMap.ErrorMode e;
        public final CoreSubscriber<? super R> f;
        public Subscription g;
        public volatile boolean h;
        public volatile boolean i;
        public volatile Throwable j;
        public MergeSequentialInner<R> k;
        public volatile int l;
        public volatile long m;

        public MergeSequentialMain(CoreSubscriber<? super R> coreSubscriber, Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2, FluxConcatMap.ErrorMode errorMode, Supplier<Queue<MergeSequentialInner<R>>> supplier) {
            this.f = coreSubscriber;
            this.a = function;
            this.b = i;
            this.c = i2;
            this.e = errorMode;
            this.d = supplier.get();
        }

        public void H() {
            if (o.getAndIncrement(this) == 0) {
                do {
                    b();
                } while (o.decrementAndGet(this) != 0);
            }
        }

        public void I(MergeSequentialInner<R> mergeSequentialInner) {
            mergeSequentialInner.J();
            u();
        }

        public void J(MergeSequentialInner<R> mergeSequentialInner, Throwable th) {
            Throwable thOnNextInnerError = Operators.onNextInnerError(th, currentContext(), this.g);
            if (thOnNextInnerError == null) {
                mergeSequentialInner.J();
                u();
            } else {
                if (!Exceptions.addThrowable(n, this, thOnNextInnerError)) {
                    Operators.onErrorDropped(thOnNextInnerError, this.f.currentContext());
                    return;
                }
                mergeSequentialInner.J();
                if (this.e != FluxConcatMap.ErrorMode.END) {
                    this.g.cancel();
                }
                u();
            }
        }

        public void K(MergeSequentialInner<R> mergeSequentialInner, R r) {
            if (mergeSequentialInner.H().offer(r)) {
                u();
            } else {
                mergeSequentialInner.b();
                onError(Operators.onOperatorError(null, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), r, this.f.currentContext()));
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super R> actual() {
            return this.f;
        }

        public void b() {
            MergeSequentialInner<R> mergeSequentialInner = this.k;
            if (mergeSequentialInner != null) {
                mergeSequentialInner.b();
            }
            while (true) {
                MergeSequentialInner<R> mergeSequentialInnerPoll = this.d.poll();
                if (mergeSequentialInnerPoll == null) {
                    return;
                } else {
                    mergeSequentialInnerPoll.b();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.i) {
                return;
            }
            this.i = true;
            this.g.cancel();
            H();
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of(this.d.peek());
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.h = true;
            u();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!Exceptions.addThrowable(n, this, th)) {
                Operators.onErrorDropped(th, this.f.currentContext());
            } else {
                this.h = true;
                u();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            try {
                Publisher<? extends R> publisherApply = this.a.apply(t);
                Objects.requireNonNull(publisherApply, "publisher");
                Publisher<? extends R> publisher = publisherApply;
                MergeSequentialInner<R> mergeSequentialInner = new MergeSequentialInner<>(this, this.c);
                if (this.i) {
                    return;
                }
                if (this.d.offer(mergeSequentialInner)) {
                    if (this.i) {
                        return;
                    }
                    publisher.subscribe(mergeSequentialInner);
                    if (this.i) {
                        mergeSequentialInner.b();
                        H();
                        return;
                    }
                    return;
                }
                int size = this.d.size();
                mergeSequentialInner.b();
                H();
                onError(Operators.onOperatorError(this.g, new IllegalStateException("Too many subscribers for fluxMergeSequential on item: " + t + "; subscribers: " + size), t, this.f.currentContext()));
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this.g, th, t, this.f.currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.g, subscription)) {
                this.g = subscription;
                this.f.onSubscribe(this);
                int i = this.b;
                subscription.request(i == Integer.MAX_VALUE ? Long.MAX_VALUE : i);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(p, this, j);
                u();
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.j;
            }
            boolean z = false;
            if (attr == Scannable.Attr.TERMINATED) {
                if (this.h && this.d.isEmpty()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            if (attr == Scannable.Attr.DELAY_ERROR) {
                return Boolean.valueOf(this.e != FluxConcatMap.ErrorMode.IMMEDIATE);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.b);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.m);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.d.size());
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u() {
            int i;
            boolean z;
            long j;
            long j2;
            Queue<R> queueH;
            Throwable th;
            Throwable th2;
            Throwable th3;
            if (o.getAndIncrement(this) != 0) {
                return;
            }
            MergeSequentialInner<R> mergeSequentialInnerPoll = this.k;
            CoreSubscriber<? super R> coreSubscriber = this.f;
            FluxConcatMap.ErrorMode errorMode = this.e;
            int iAddAndGet = 1;
            while (true) {
                long j3 = this.m;
                if (mergeSequentialInnerPoll != null) {
                    mergeSequentialInnerPoll = mergeSequentialInnerPoll;
                } else {
                    if (errorMode != FluxConcatMap.ErrorMode.END && (th3 = this.j) != null) {
                        b();
                        coreSubscriber.onError(th3);
                        return;
                    }
                    boolean z2 = this.h;
                    mergeSequentialInnerPoll = this.d.poll();
                    if (z2 && mergeSequentialInnerPoll == null) {
                        Throwable th4 = this.j;
                        if (th4 != null) {
                            coreSubscriber.onError(th4);
                            return;
                        } else {
                            coreSubscriber.onComplete();
                            return;
                        }
                    }
                    if (mergeSequentialInnerPoll != null) {
                        this.k = mergeSequentialInnerPoll;
                    }
                }
                if (mergeSequentialInnerPoll == null || (queueH = mergeSequentialInnerPoll.H()) == null) {
                    i = iAddAndGet;
                    z = false;
                    j = 0;
                    j2 = 0;
                } else {
                    j2 = 0;
                    while (true) {
                        i = iAddAndGet;
                        if (j2 != j3) {
                            if (this.i) {
                                b();
                                return;
                            }
                            if (errorMode == FluxConcatMap.ErrorMode.IMMEDIATE && (th2 = this.j) != null) {
                                this.k = null;
                                mergeSequentialInnerPoll.b();
                                b();
                                coreSubscriber.onError(th2);
                                return;
                            }
                            boolean zU = mergeSequentialInnerPoll.u();
                            try {
                                R rPoll = queueH.poll();
                                boolean z3 = rPoll == null;
                                if (zU && z3) {
                                    this.k = null;
                                    this.g.request(1L);
                                    mergeSequentialInnerPoll = null;
                                    z = true;
                                    break;
                                }
                                if (!z3) {
                                    coreSubscriber.onNext(rPoll);
                                    j2++;
                                    mergeSequentialInnerPoll.I();
                                    iAddAndGet = i;
                                }
                            } catch (Throwable th5) {
                                this.k = null;
                                mergeSequentialInnerPoll.b();
                                Throwable thOnOperatorError = Operators.onOperatorError(th5, this.f.currentContext());
                                b();
                                coreSubscriber.onError(thOnOperatorError);
                                return;
                            }
                        }
                        z = false;
                        break;
                    }
                    if (j2 == j3) {
                        if (this.i) {
                            b();
                            return;
                        }
                        if (errorMode == FluxConcatMap.ErrorMode.IMMEDIATE && (th = this.j) != null) {
                            this.k = null;
                            mergeSequentialInnerPoll.b();
                            b();
                            coreSubscriber.onError(th);
                            return;
                        }
                        boolean zU2 = mergeSequentialInnerPoll.u();
                        boolean zIsEmpty = queueH.isEmpty();
                        if (zU2 && zIsEmpty) {
                            this.k = null;
                            this.g.request(1L);
                            mergeSequentialInnerPoll = null;
                            z = true;
                        }
                    }
                    j = 0;
                }
                if (j2 != j && j3 != Long.MAX_VALUE) {
                    p.addAndGet(this, -j2);
                }
                if (z) {
                    iAddAndGet = i;
                } else {
                    iAddAndGet = o.addAndGet(this, -i);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }
    }

    public FluxMergeSequential(Flux<? extends T> flux, Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2, FluxConcatMap.ErrorMode errorMode) {
        this(flux, function, i, i2, errorMode, Queues.get(Math.max(i2, i)));
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        if (FluxFlatMap.O1(this.source, coreSubscriber, this.i, false, false)) {
            return null;
        }
        return new MergeSequentialMain(coreSubscriber, this.i, this.j, this.k, this.h, this.l);
    }

    public FluxMergeSequential(Flux<? extends T> flux, Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2, FluxConcatMap.ErrorMode errorMode, Supplier<Queue<MergeSequentialInner<R>>> supplier) {
        super(flux);
        if (i2 <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i2);
        }
        if (i > 0) {
            Objects.requireNonNull(function, "mapper");
            this.i = function;
            this.j = i;
            this.k = i2;
            this.h = errorMode;
            this.l = supplier;
            return;
        }
        throw new IllegalArgumentException("maxConcurrency > 0 required but it was " + i);
    }
}
