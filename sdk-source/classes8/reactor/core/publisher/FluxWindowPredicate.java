package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxWindowPredicate<T> extends InternalFluxOperator<T, Flux<T>> implements Fuseable {
    public final Supplier<? extends Queue<T>> h;
    public final Supplier<? extends Queue<Flux<T>>> i;
    public final FluxBufferPredicate.Mode j;
    public final Predicate<? super T> k;
    public final int l;

    public static final class WindowPredicateMain<T> implements Fuseable.QueueSubscription<Flux<T>>, InnerOperator<T, Flux<T>> {
        public static final AtomicIntegerFieldUpdater<WindowPredicateMain> q = AtomicIntegerFieldUpdater.newUpdater(WindowPredicateMain.class, "i");
        public static final AtomicLongFieldUpdater<WindowPredicateMain> r = AtomicLongFieldUpdater.newUpdater(WindowPredicateMain.class, "j");
        public static final AtomicReferenceFieldUpdater<WindowPredicateMain, Throwable> s = AtomicReferenceFieldUpdater.newUpdater(WindowPredicateMain.class, Throwable.class, "l");
        public static final AtomicIntegerFieldUpdater<WindowPredicateMain> t = AtomicIntegerFieldUpdater.newUpdater(WindowPredicateMain.class, "m");
        public static final AtomicIntegerFieldUpdater<WindowPredicateMain> u = AtomicIntegerFieldUpdater.newUpdater(WindowPredicateMain.class, "n");
        public final CoreSubscriber<? super Flux<T>> a;
        public final Context b;
        public final Supplier<? extends Queue<T>> c;
        public final FluxBufferPredicate.Mode d;
        public final Predicate<? super T> e;
        public final int f;
        public final Queue<Flux<T>> g;
        public WindowFlux<T> h;
        public volatile int i;
        public volatile long j;
        public volatile boolean k;
        public volatile Throwable l;
        public volatile int m;
        public volatile int n;
        public Subscription o;
        public volatile boolean p;

        public WindowPredicateMain(CoreSubscriber<? super Flux<T>> coreSubscriber, Queue<Flux<T>> queue, Supplier<? extends Queue<T>> supplier, int i, Predicate<? super T> predicate, FluxBufferPredicate.Mode mode) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
            this.g = queue;
            this.c = supplier;
            this.f = i;
            this.e = predicate;
            this.d = mode;
            u.lazySet(this, 2);
            M();
        }

        public void H() {
            if (q.getAndIncrement(this) != 0) {
                return;
            }
            if (this.p) {
                I();
            } else {
                J();
            }
        }

        public void I() {
            CoreSubscriber<? super Flux<T>> coreSubscriber = this.a;
            Queue<Flux<T>> queue = this.g;
            int iAddAndGet = 1;
            while (this.m == 0) {
                boolean z = this.k;
                coreSubscriber.onNext(null);
                if (z) {
                    if (this.l != null) {
                        P();
                        return;
                    } else {
                        coreSubscriber.onComplete();
                        return;
                    }
                }
                iAddAndGet = q.addAndGet(this, -iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            queue.clear();
        }

        public void J() {
            CoreSubscriber<? super Flux<T>> coreSubscriber = this.a;
            Queue<Flux<T>> queue = this.g;
            int iAddAndGet = 1;
            do {
                long j = this.j;
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.k;
                    Flux<T> fluxPoll = queue.poll();
                    boolean z2 = fluxPoll == null;
                    if (b(z, z2, coreSubscriber, queue)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    coreSubscriber.onNext(fluxPoll);
                    j2++;
                }
                if (j2 == j && b(this.k, queue.isEmpty(), coreSubscriber, queue)) {
                    return;
                }
                if (j2 != 0) {
                    this.o.request(j2);
                    if (j != Long.MAX_VALUE) {
                        r.addAndGet(this, -j2);
                    }
                }
                iAddAndGet = q.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void K() {
            if (this.n == 0) {
                return;
            }
            this.h = null;
            if (u.decrementAndGet(this) == 0) {
                this.o.cancel();
                u();
            }
        }

        public boolean L(@Nullable WindowFlux<T> windowFlux, T t2) {
            if (windowFlux == null || !windowFlux.s) {
                return true;
            }
            windowFlux.s = false;
            if (this.g.offer(windowFlux)) {
                return true;
            }
            onError(Operators.onOperatorError(this, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), t2, this.b));
            return false;
        }

        public void M() {
            this.h = new WindowFlux<>(this.c.get(), this);
        }

        @Nullable
        public WindowFlux<T> N() {
            if (this.m != 0) {
                return null;
            }
            u.getAndIncrement(this);
            WindowFlux<T> windowFlux = new WindowFlux<>(this.c.get(), this);
            this.h = windowFlux;
            return windowFlux;
        }

        @Override // java.util.Queue
        @Nullable
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public Flux<T> poll() {
            return this.g.poll();
        }

        public void P() {
            Throwable thTerminate = Exceptions.terminate(s, this);
            this.n = 0;
            WindowFlux<T> windowFlux = this.h;
            if (windowFlux != null) {
                windowFlux.onError(thTerminate);
            }
            this.a.onError(thTerminate);
            this.h = null;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super Flux<T>> actual() {
            return this.a;
        }

        public boolean b(boolean z, boolean z2, Subscriber<?> subscriber, Queue<Flux<T>> queue) {
            if (this.m != 0) {
                queue.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.l;
            if (th != null && th != Exceptions.TERMINATED) {
                this.g.clear();
                P();
                return true;
            }
            if (!z2) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            AtomicIntegerFieldUpdater<WindowPredicateMain> atomicIntegerFieldUpdater = t;
            if (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
                if (atomicIntegerFieldUpdater.get(this) == 2 && u.get(this) == 0) {
                    this.o.cancel();
                    u();
                    return;
                }
                return;
            }
            if (u.decrementAndGet(this) == 0) {
                this.o.cancel();
                u();
                return;
            }
            if (this.p || q.getAndIncrement(this) != 0) {
                return;
            }
            WindowFlux<T> windowFlux = this.h;
            while (true) {
                Flux<T> fluxPoll = this.g.poll();
                if (fluxPoll == null) {
                    break;
                } else {
                    ((WindowFlux) fluxPoll).cancel();
                }
            }
            if (windowFlux != null && windowFlux.s) {
                windowFlux.cancel();
            }
            if (q.decrementAndGet(this) != 0) {
                t.set(this, 2);
                J();
            } else if (this.k || u.get(this) != 0) {
                t.set(this, 2);
            } else {
                this.o.cancel();
                u();
            }
        }

        @Override // java.util.Collection
        public void clear() {
            this.g.clear();
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            WindowFlux<T> windowFlux = this.h;
            return windowFlux == null ? Stream.empty() : Stream.of(windowFlux);
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.g.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.k) {
                return;
            }
            u();
            WindowFlux<T> windowFlux = this.h;
            if (windowFlux != null) {
                windowFlux.onComplete();
            }
            this.h = null;
            this.k = true;
            u.decrementAndGet(this);
            H();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!Exceptions.addThrowable(s, this, th)) {
                Operators.onErrorDropped(th, this.b);
                return;
            }
            this.k = true;
            u();
            H();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t2) {
            if (this.k) {
                Operators.onNextDropped(t2, this.b);
                return;
            }
            WindowFlux<T> windowFlux = this.h;
            try {
                boolean zTest = this.e.test(t2);
                if (L(windowFlux, t2)) {
                    H();
                    FluxBufferPredicate.Mode mode = this.d;
                    if (mode == FluxBufferPredicate.Mode.UNTIL && zTest) {
                        if (windowFlux.m) {
                            Operators.onDiscard(t2, this.b);
                            this.o.request(1L);
                        } else {
                            windowFlux.onNext(t2);
                        }
                        windowFlux.onComplete();
                        N();
                        this.o.request(1L);
                        return;
                    }
                    if (mode == FluxBufferPredicate.Mode.UNTIL_CUT_BEFORE && zTest) {
                        windowFlux.onComplete();
                        WindowFlux<T> windowFluxN = N();
                        if (windowFluxN != null) {
                            windowFluxN.onNext(t2);
                            L(windowFluxN, t2);
                            H();
                            return;
                        }
                        return;
                    }
                    if (mode == FluxBufferPredicate.Mode.WHILE && !zTest) {
                        windowFlux.onComplete();
                        N();
                        Operators.onDiscard(t2, this.b);
                        this.o.request(1L);
                        return;
                    }
                    if (!windowFlux.m) {
                        windowFlux.onNext(t2);
                    } else {
                        Operators.onDiscard(t2, this.b);
                        this.o.request(1L);
                    }
                }
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this.o, th, t2, this.b));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.o, subscription)) {
                this.o = subscription;
                this.a.onSubscribe(this);
                if (this.m == 0) {
                    subscription.request(Operators.v(this.f));
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(r, this, j);
                H();
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.p = true;
            return 2;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.o;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.m == 1);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.f);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.k);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.g.size());
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.l;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.j);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.g.size();
        }

        public void u() {
            Predicate<? super T> predicate = this.e;
            if (predicate instanceof Disposable) {
                ((Disposable) predicate).dispose();
            }
        }
    }

    public FluxWindowPredicate(Flux<? extends T> flux, Supplier<? extends Queue<Flux<T>>> supplier, Supplier<? extends Queue<T>> supplier2, int i, Predicate<? super T> predicate, FluxBufferPredicate.Mode mode) {
        super(flux);
        if (i <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
        }
        Objects.requireNonNull(predicate, "predicate");
        this.k = predicate;
        Objects.requireNonNull(supplier, "mainQueueSupplier");
        this.i = supplier;
        Objects.requireNonNull(supplier2, "groupQueueSupplier");
        this.h = supplier2;
        this.j = mode;
        this.l = i;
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
    public CoreSubscriber<? super T> u(CoreSubscriber<? super Flux<T>> coreSubscriber) {
        return new WindowPredicateMain(coreSubscriber, this.i.get(), this.h, this.l, this.k, this.j);
    }

    public static final class WindowFlux<T> extends Flux<T> implements Fuseable, Fuseable.QueueSubscription<T>, InnerOperator<T, T> {
        public static final AtomicReferenceFieldUpdater<WindowFlux, WindowPredicateMain> t = AtomicReferenceFieldUpdater.newUpdater(WindowFlux.class, WindowPredicateMain.class, "h");
        public static final AtomicReferenceFieldUpdater<WindowFlux, CoreSubscriber> u = AtomicReferenceFieldUpdater.newUpdater(WindowFlux.class, CoreSubscriber.class, "k");
        public static final AtomicIntegerFieldUpdater<WindowFlux> v = AtomicIntegerFieldUpdater.newUpdater(WindowFlux.class, "n");
        public static final AtomicIntegerFieldUpdater<WindowFlux> w = AtomicIntegerFieldUpdater.newUpdater(WindowFlux.class, "o");
        public static final AtomicLongFieldUpdater<WindowFlux> x = AtomicLongFieldUpdater.newUpdater(WindowFlux.class, "p");
        public final Queue<T> g;
        public volatile WindowPredicateMain<T> h;
        public volatile boolean i;
        public Throwable j;
        public volatile CoreSubscriber<? super T> k;
        public volatile boolean m;
        public volatile int n;
        public volatile int o;
        public volatile long p;
        public volatile boolean q;
        public int r;
        public volatile Context l = Context.empty();
        public boolean s = true;

        public WindowFlux(Queue<T> queue, WindowPredicateMain<T> windowPredicateMain) {
            this.g = queue;
            this.h = windowPredicateMain;
        }

        public boolean O1(boolean z, boolean z2, Subscriber<?> subscriber, Queue<?> queue) {
            if (this.m) {
                Operators.onDiscardQueueWithClear(queue, this.l, null);
                this.l = Context.empty();
                this.k = null;
                return true;
            }
            if (!z || !z2) {
                return false;
            }
            Throwable th = this.j;
            this.l = Context.empty();
            this.k = null;
            if (th != null) {
                subscriber.onError(th);
            } else {
                subscriber.onComplete();
            }
            return true;
        }

        public void P1() {
            CoreSubscriber<? super T> coreSubscriber = this.k;
            if (coreSubscriber == null || w.getAndIncrement(this) != 0) {
                return;
            }
            if (this.q) {
                Q1(coreSubscriber);
            } else {
                R1(coreSubscriber);
            }
        }

        public void Q1(Subscriber<? super T> subscriber) {
            Queue<T> queue = this.g;
            int iAddAndGet = 1;
            while (!this.m) {
                boolean z = this.i;
                subscriber.onNext(null);
                if (z) {
                    this.l = Context.empty();
                    this.k = null;
                    Throwable th = this.j;
                    if (th != null) {
                        subscriber.onError(th);
                        return;
                    } else {
                        subscriber.onComplete();
                        return;
                    }
                }
                iAddAndGet = w.addAndGet(this, -iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            Operators.onDiscardQueueWithClear(queue, this.l, null);
            this.l = Context.empty();
            this.k = null;
        }

        public void R1(Subscriber<? super T> subscriber) {
            Queue<T> queue = this.g;
            int iAddAndGet = 1;
            do {
                long j = this.p;
                long j2 = 0;
                while (j != j2) {
                    boolean z = this.i;
                    T tPoll = queue.poll();
                    boolean z2 = tPoll == null;
                    if (O1(z, z2, subscriber, queue)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    subscriber.onNext(tPoll);
                    j2++;
                }
                if (j == j2 && O1(this.i, queue.isEmpty(), subscriber, queue)) {
                    return;
                }
                if (j2 != 0) {
                    WindowPredicateMain<T> windowPredicateMain = this.h;
                    if (windowPredicateMain != null) {
                        windowPredicateMain.o.request(j2);
                    }
                    if (j != Long.MAX_VALUE) {
                        x.addAndGet(this, -j2);
                    }
                }
                iAddAndGet = w.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void S1() {
            WindowPredicateMain<T> windowPredicateMain = this.h;
            if (windowPredicateMain == null || !androidx.concurrent.futures.a.a(t, this, windowPredicateMain, (Object) null)) {
                return;
            }
            windowPredicateMain.K();
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.k;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.m) {
                return;
            }
            this.m = true;
            WindowPredicateMain<T> windowPredicateMain = this.h;
            if (windowPredicateMain != null && androidx.concurrent.futures.a.a(t, this, windowPredicateMain, (Object) null)) {
                if (WindowPredicateMain.u.decrementAndGet(windowPredicateMain) == 0) {
                    windowPredicateMain.cancel();
                } else {
                    windowPredicateMain.o.request(1L);
                }
            }
            if (this.q || w.getAndIncrement(this) != 0) {
                return;
            }
            Operators.onDiscardQueueWithClear(this.g, this.l, null);
        }

        @Override // java.util.Collection
        public void clear() {
            Operators.onDiscardQueueWithClear(this.g, this.l, null);
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.g.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.i = true;
            S1();
            P1();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.j = th;
            this.i = true;
            S1();
            P1();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t2) {
            CoreSubscriber<? super T> coreSubscriber = this.k;
            if (!this.g.offer(t2)) {
                onError(Operators.onOperatorError(this, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), t2, this.l));
            } else if (!this.q) {
                P1();
            } else if (coreSubscriber != null) {
                coreSubscriber.onNext(null);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            T tPoll = this.g.poll();
            if (tPoll != null) {
                this.r++;
            } else {
                int i = this.r;
                if (i != 0) {
                    this.r = 0;
                    WindowPredicateMain<T> windowPredicateMain = this.h;
                    if (windowPredicateMain != null) {
                        windowPredicateMain.o.request(i);
                    }
                }
            }
            return tPoll;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(x, this, j);
                P1();
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.q = true;
            return 2;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.h;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.m);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.i);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                Queue<T> queue = this.g;
                return Integer.valueOf(queue == null ? 0 : queue.size());
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.j;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.p);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.g.size();
        }

        @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
        public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
            if (this.n != 0 || !v.compareAndSet(this, 0, 1)) {
                coreSubscriber.onError(new IllegalStateException("This processor allows only a single Subscriber"));
                return;
            }
            coreSubscriber.onSubscribe(this);
            u.lazySet(this, coreSubscriber);
            this.l = coreSubscriber.currentContext();
            P1();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
        }
    }
}
