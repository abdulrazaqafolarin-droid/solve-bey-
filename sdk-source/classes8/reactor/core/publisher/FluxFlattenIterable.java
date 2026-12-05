package reactor.core.publisher;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Queue;
import java.util.Spliterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Consumer;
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
final class FluxFlattenIterable<T, R> extends InternalFluxOperator<T, R> implements Fuseable {
    public final Function<? super T, ? extends Iterable<? extends R>> h;
    public final int i;
    public final Supplier<Queue<T>> j;

    public static final class FlattenIterableSubscriber<T, R> implements InnerOperator<T, R>, Fuseable.QueueSubscription<R>, Consumer<R> {
        public static final AtomicIntegerFieldUpdater<FlattenIterableSubscriber> s = AtomicIntegerFieldUpdater.newUpdater(FlattenIterableSubscriber.class, "f");
        public static final AtomicLongFieldUpdater<FlattenIterableSubscriber> t = AtomicLongFieldUpdater.newUpdater(FlattenIterableSubscriber.class, "g");
        public static final AtomicReferenceFieldUpdater<FlattenIterableSubscriber, Throwable> u = AtomicReferenceFieldUpdater.newUpdater(FlattenIterableSubscriber.class, Throwable.class, "l");
        public final CoreSubscriber<? super R> a;
        public final Function<? super T, ? extends Iterable<? extends R>> b;
        public final int c;
        public final int d;
        public final Supplier<Queue<T>> e;
        public volatile int f;
        public volatile long g;
        public Subscription h;
        public Queue<T> i;
        public volatile boolean j;
        public volatile boolean k;
        public volatile Throwable l;

        @Nullable
        public Spliterator<? extends R> m;
        public boolean n;
        public boolean o = false;
        public R p;
        public int q;
        public int r;

        public FlattenIterableSubscriber(CoreSubscriber<? super R> coreSubscriber, Function<? super T, ? extends Iterable<? extends R>> function, int i, Supplier<Queue<T>> supplier) {
            this.a = coreSubscriber;
            this.b = function;
            this.c = i;
            this.e = supplier;
            this.d = Operators.t(i);
        }

        public void H() {
            CoreSubscriber<? super R> coreSubscriber = this.a;
            Spliterator<? extends R> spliterator = this.m;
            boolean zO1 = this.n;
            int iAddAndGet = 1;
            while (true) {
                boolean z = false;
                if (spliterator == null) {
                    if (this.k) {
                        Operators.onDiscardQueueWithClear(this.i, this.a.currentContext(), null);
                        return;
                    }
                    boolean z2 = this.j;
                    Queue<T> queue = this.i;
                    try {
                        T tPoll = queue.poll();
                        boolean z3 = tPoll == null;
                        if (z2 && z3) {
                            coreSubscriber.onComplete();
                            return;
                        }
                        if (!z3) {
                            try {
                                spliterator = this.b.apply(tPoll).spliterator();
                                zO1 = FluxIterable.O1(spliterator);
                                if (zO1) {
                                    if (spliterator.estimateSize() == 0) {
                                        zO1 = false;
                                        spliterator = null;
                                    }
                                } else if (!I(spliterator)) {
                                    zO1 = false;
                                    spliterator = null;
                                }
                            } catch (Throwable th) {
                                K();
                                Context contextCurrentContext = this.a.currentContext();
                                Throwable thOnNextError = Operators.onNextError(tPoll, th, contextCurrentContext, this.h);
                                Operators.onDiscard(tPoll, contextCurrentContext);
                                if (thOnNextError != null) {
                                    coreSubscriber.onError(thOnNextError);
                                    return;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        K();
                        Operators.onDiscardQueueWithClear(queue, this.a.currentContext(), null);
                        coreSubscriber.onError(th2);
                        return;
                    }
                }
                if (spliterator != null) {
                    long j = this.g;
                    long j2 = 0;
                    while (j2 != j) {
                        if (this.k) {
                            K();
                            Context contextCurrentContext2 = this.a.currentContext();
                            Operators.onDiscardQueueWithClear(this.i, contextCurrentContext2, null);
                            Operators.onDiscard(this.p, contextCurrentContext2);
                            Operators.onDiscardMultiple(spliterator, zO1, contextCurrentContext2);
                            return;
                        }
                        try {
                            R rJ = J(spliterator);
                            Objects.requireNonNull(rJ, "iterator returned null");
                            coreSubscriber.onNext(rJ);
                            if (this.k) {
                                K();
                                Context contextCurrentContext3 = this.a.currentContext();
                                Operators.onDiscardQueueWithClear(this.i, contextCurrentContext3, null);
                                Operators.onDiscard(this.p, contextCurrentContext3);
                                Operators.onDiscardMultiple(spliterator, zO1, contextCurrentContext3);
                                return;
                            }
                            j2++;
                            try {
                                if (!I(spliterator)) {
                                    K();
                                    zO1 = false;
                                    spliterator = null;
                                    break;
                                }
                            } catch (Throwable th3) {
                                K();
                                coreSubscriber.onError(Operators.onOperatorError(this.h, th3, this.a.currentContext()));
                                return;
                            }
                        } catch (Throwable th4) {
                            K();
                            coreSubscriber.onError(Operators.onOperatorError(this.h, th4, this.a.currentContext()));
                            return;
                        }
                    }
                    if (j2 == j) {
                        if (this.k) {
                            K();
                            Context contextCurrentContext4 = this.a.currentContext();
                            Operators.onDiscardQueueWithClear(this.i, contextCurrentContext4, null);
                            Operators.onDiscard(this.p, contextCurrentContext4);
                            Operators.onDiscardMultiple(spliterator, zO1, contextCurrentContext4);
                            return;
                        }
                        boolean z4 = this.j;
                        if (this.i.isEmpty() && spliterator == null) {
                            z = true;
                        }
                        if (z4 && z) {
                            K();
                            coreSubscriber.onComplete();
                            return;
                        }
                    }
                    if (j2 != 0 && j != Long.MAX_VALUE) {
                        t.addAndGet(this, -j2);
                    }
                    if (spliterator == null) {
                        continue;
                    }
                }
                this.m = spliterator;
                this.n = zO1;
                iAddAndGet = s.addAndGet(this, -iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        public boolean I(Spliterator<? extends R> spliterator) {
            if (!this.o) {
                spliterator.tryAdvance(this);
            }
            return this.o;
        }

        public R J(Spliterator<? extends R> spliterator) {
            if (!this.o && !I(spliterator)) {
                throw new NoSuchElementException();
            }
            this.o = false;
            R r = this.p;
            this.p = null;
            return r;
        }

        public final void K() {
            this.m = null;
            this.n = false;
        }

        @Override // java.util.function.Consumer
        public void accept(R r) {
            this.o = true;
            this.p = r;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super R> actual() {
            return this.a;
        }

        public void b(@Nullable T t2) {
            if (s.getAndIncrement(this) != 0) {
                if (t2 == null || !this.k) {
                    return;
                }
                Operators.onDiscard(t2, this.a.currentContext());
                return;
            }
            if (this.r == 1) {
                H();
            } else {
                u();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.k) {
                return;
            }
            this.k = true;
            this.h.cancel();
            if (s.getAndIncrement(this) == 0) {
                Context contextCurrentContext = this.a.currentContext();
                Operators.onDiscardQueueWithClear(this.i, contextCurrentContext, null);
                Operators.onDiscard(this.p, contextCurrentContext);
                Operators.onDiscardMultiple(this.m, this.n, contextCurrentContext);
            }
        }

        @Override // java.util.Collection
        public void clear() {
            Context contextCurrentContext = this.a.currentContext();
            Operators.onDiscard(this.p, contextCurrentContext);
            Operators.onDiscardMultiple(this.m, this.n, contextCurrentContext);
            K();
            Operators.onDiscardQueueWithClear(this.i, contextCurrentContext, null);
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            Spliterator<? extends R> spliterator = this.m;
            return spliterator != null ? !I(spliterator) : this.i.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.j = true;
            b(null);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!Exceptions.addThrowable(u, this, th)) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.j = true;
                b(null);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t2) {
            if (this.r == 2 || this.i.offer(t2)) {
                b(t2);
                return;
            }
            Context contextCurrentContext = this.a.currentContext();
            onError(Operators.onOperatorError(this.h, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), contextCurrentContext));
            Operators.onDiscard(t2, contextCurrentContext);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.h, subscription)) {
                this.h = subscription;
                if (subscription instanceof Fuseable.QueueSubscription) {
                    Fuseable.QueueSubscription queueSubscription = (Fuseable.QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.r = iRequestFusion;
                        this.i = queueSubscription;
                        this.j = true;
                        this.a.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.r = iRequestFusion;
                        this.i = queueSubscription;
                        this.a.onSubscribe(this);
                        subscription.request(Operators.v(this.c));
                        return;
                    }
                }
                this.i = this.e.get();
                this.a.onSubscribe(this);
                subscription.request(Operators.v(this.c));
            }
        }

        @Override // java.util.Queue
        @Nullable
        public R poll() {
            Spliterator<? extends R> spliterator = this.m;
            while (true) {
                Spliterator<? extends R> spliterator2 = null;
                if (spliterator != null) {
                    if (I(spliterator)) {
                        break;
                    }
                    spliterator = spliterator2;
                } else {
                    T tPoll = this.i.poll();
                    if (tPoll == null) {
                        return null;
                    }
                    try {
                        spliterator2 = this.b.apply(tPoll).spliterator();
                        boolean zO1 = FluxIterable.O1(spliterator2);
                        if (I(spliterator2)) {
                            this.m = spliterator2;
                            this.n = zO1;
                            spliterator = spliterator2;
                            break;
                        }
                        spliterator = spliterator2;
                    } catch (Throwable th) {
                        Operators.onDiscard(tPoll, this.a.currentContext());
                        throw th;
                    }
                }
            }
            R rJ = J(spliterator);
            Objects.requireNonNull(rJ, "iterator returned null");
            if (!I(spliterator)) {
                K();
            }
            return rJ;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(t, this, j);
                b(null);
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            return ((i & 1) == 0 || this.r != 1) ? 0 : 1;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.h;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.j);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.l;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.g);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.k);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.c);
            }
            if (attr != Scannable.Attr.BUFFERED) {
                return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
            }
            Queue<T> queue = this.i;
            return Integer.valueOf(queue != null ? queue.size() : 0);
        }

        @Override // java.util.Collection
        public int size() {
            return this.i.size();
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0079  */
        /* JADX WARN: Code duplicated, block: B:35:0x0082  */
        public void u() {
            int i;
            CoreSubscriber<? super R> coreSubscriber = this.a;
            Queue<T> queue = this.i;
            Spliterator<? extends R> spliterator = this.m;
            boolean zO1 = this.n;
            int iAddAndGet = 1;
            while (true) {
                boolean z = false;
                if (spliterator == null) {
                    if (this.k) {
                        Operators.onDiscardQueueWithClear(queue, this.a.currentContext(), null);
                        return;
                    }
                    if (this.l != null) {
                        Throwable thTerminate = Exceptions.terminate(u, this);
                        K();
                        Operators.onDiscardQueueWithClear(queue, this.a.currentContext(), null);
                        coreSubscriber.onError(thTerminate);
                        return;
                    }
                    boolean z2 = this.j;
                    try {
                        T tPoll = queue.poll();
                        boolean z3 = tPoll == null;
                        if (z2 && z3) {
                            coreSubscriber.onComplete();
                            return;
                        }
                        if (!z3) {
                            try {
                                spliterator = this.b.apply(tPoll).spliterator();
                                zO1 = FluxIterable.O1(spliterator);
                                if (zO1) {
                                    if (spliterator.estimateSize() == 0) {
                                        i = this.q + 1;
                                        if (i == this.d) {
                                            this.q = 0;
                                            this.h.request(i);
                                        } else {
                                            this.q = i;
                                        }
                                        zO1 = false;
                                        spliterator = null;
                                    }
                                } else if (!I(spliterator)) {
                                    i = this.q + 1;
                                    if (i == this.d) {
                                        this.q = 0;
                                        this.h.request(i);
                                    } else {
                                        this.q = i;
                                    }
                                    zO1 = false;
                                    spliterator = null;
                                }
                            } catch (Throwable th) {
                                Context contextCurrentContext = this.a.currentContext();
                                Throwable thOnNextError = Operators.onNextError(tPoll, th, contextCurrentContext, this.h);
                                Operators.onDiscard(tPoll, contextCurrentContext);
                                if (thOnNextError != null) {
                                    onError(thOnNextError);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        K();
                        Operators.onDiscardQueueWithClear(queue, this.a.currentContext(), null);
                        coreSubscriber.onError(th2);
                        return;
                    }
                }
                boolean z4 = zO1;
                Spliterator<? extends R> spliterator2 = spliterator;
                if (spliterator2 != null) {
                    long j = this.g;
                    long j2 = 0;
                    while (true) {
                        if (j2 == j) {
                            spliterator = spliterator2;
                            zO1 = z4;
                            break;
                        }
                        if (this.k) {
                            K();
                            Context contextCurrentContext2 = this.a.currentContext();
                            Operators.onDiscardQueueWithClear(queue, contextCurrentContext2, null);
                            Operators.onDiscard(this.p, contextCurrentContext2);
                            Operators.onDiscardMultiple(spliterator2, z4, contextCurrentContext2);
                            return;
                        }
                        if (this.l != null) {
                            Throwable thTerminate2 = Exceptions.terminate(u, this);
                            K();
                            Context contextCurrentContext3 = this.a.currentContext();
                            Operators.onDiscardQueueWithClear(queue, contextCurrentContext3, null);
                            Operators.onDiscard(this.p, contextCurrentContext3);
                            Operators.onDiscardMultiple(spliterator2, z4, contextCurrentContext3);
                            coreSubscriber.onError(thTerminate2);
                            return;
                        }
                        try {
                            R rJ = J(spliterator2);
                            Objects.requireNonNull(rJ, "iterator returned null");
                            coreSubscriber.onNext(rJ);
                            if (this.k) {
                                K();
                                Context contextCurrentContext4 = this.a.currentContext();
                                Operators.onDiscardQueueWithClear(queue, contextCurrentContext4, null);
                                Operators.onDiscard(this.p, contextCurrentContext4);
                                Operators.onDiscardMultiple(spliterator2, z4, contextCurrentContext4);
                                return;
                            }
                            j2++;
                            try {
                                if (!I(spliterator2)) {
                                    int i2 = this.q + 1;
                                    if (i2 == this.d) {
                                        this.q = 0;
                                        this.h.request(i2);
                                    } else {
                                        this.q = i2;
                                    }
                                    K();
                                    zO1 = false;
                                    spliterator = null;
                                    break;
                                }
                            } catch (Throwable th3) {
                                onError(Operators.onOperatorError(this.h, th3, this.a.currentContext()));
                            }
                        } catch (Throwable th4) {
                            onError(Operators.onOperatorError(this.h, th4, this.a.currentContext()));
                        }
                    }
                    if (j2 == j) {
                        if (this.k) {
                            K();
                            Context contextCurrentContext5 = this.a.currentContext();
                            Operators.onDiscardQueueWithClear(queue, contextCurrentContext5, null);
                            Operators.onDiscard(this.p, contextCurrentContext5);
                            Operators.onDiscardMultiple(spliterator, zO1, contextCurrentContext5);
                            return;
                        }
                        if (this.l != null) {
                            Throwable thTerminate3 = Exceptions.terminate(u, this);
                            K();
                            Context contextCurrentContext6 = this.a.currentContext();
                            Operators.onDiscardQueueWithClear(queue, contextCurrentContext6, null);
                            Operators.onDiscard(this.p, contextCurrentContext6);
                            Operators.onDiscardMultiple(spliterator, zO1, contextCurrentContext6);
                            coreSubscriber.onError(thTerminate3);
                            return;
                        }
                        boolean z5 = this.j;
                        if (queue.isEmpty() && spliterator == null) {
                            z = true;
                        }
                        if (z5 && z) {
                            K();
                            coreSubscriber.onComplete();
                            return;
                        }
                    }
                    if (j2 != 0 && j != Long.MAX_VALUE) {
                        t.addAndGet(this, -j2);
                    }
                    if (spliterator == null) {
                        continue;
                    }
                } else {
                    spliterator = spliterator2;
                    zO1 = z4;
                }
                this.m = spliterator;
                this.n = zO1;
                iAddAndGet = s.addAndGet(this, -iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    public FluxFlattenIterable(Flux<? extends T> flux, Function<? super T, ? extends Iterable<? extends R>> function, int i, Supplier<Queue<T>> supplier) {
        super(flux);
        if (i <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
        }
        Objects.requireNonNull(function, "mapper");
        this.h = function;
        this.i = i;
        Objects.requireNonNull(supplier, "queueSupplier");
        this.j = supplier;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.i;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) throws Exception {
        Publisher publisher = this.source;
        if (!(publisher instanceof Callable)) {
            return new FlattenIterableSubscriber(coreSubscriber, this.h, this.i, this.j);
        }
        Object objCall = ((Callable) publisher).call();
        if (objCall == null) {
            Operators.complete(coreSubscriber);
            return null;
        }
        try {
            Spliterator<? extends R> spliterator = this.h.apply(objCall).spliterator();
            FluxIterable.P1(coreSubscriber, spliterator, FluxIterable.O1(spliterator));
            return null;
        } catch (Throwable th) {
            Context contextCurrentContext = coreSubscriber.currentContext();
            Throwable thOnNextError = Operators.onNextError(objCall, th, contextCurrentContext);
            Operators.onDiscard(objCall, contextCurrentContext);
            if (thOnNextError != null) {
                Operators.error(coreSubscriber, thOnNextError);
            } else {
                Operators.complete(coreSubscriber);
            }
            return null;
        }
    }
}
