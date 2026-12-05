package reactor.core.publisher;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Consumer;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxRefCountGrace<T> extends Flux<T> implements Scannable, Fuseable {
    public final ConnectableFlux<T> g;
    public final int h;
    public final Duration i;
    public final Scheduler j;
    public RefConnection k;

    public static final class RefConnection implements Runnable, Consumer<Disposable> {
        public static final AtomicReferenceFieldUpdater<RefConnection, Disposable> g = AtomicReferenceFieldUpdater.newUpdater(RefConnection.class, Disposable.class, "f");
        public final FluxRefCountGrace<?> a;
        public Disposable b;
        public long c;
        public boolean d;
        public boolean e;
        public volatile Disposable f;

        public RefConnection(FluxRefCountGrace<?> fluxRefCountGrace) {
            this.a = fluxRefCountGrace;
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Disposable disposable) {
            OperatorDisposables.c(g, this, disposable);
        }

        public boolean b() {
            Disposable disposable = this.f;
            return this.e || (disposable != null && disposable.isDisposed());
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.Q1(this);
        }
    }

    public static final class RefCountInner<T> implements Fuseable.QueueSubscription<T>, InnerOperator<T, T> {
        public static final AtomicIntegerFieldUpdater<RefCountInner> h = AtomicIntegerFieldUpdater.newUpdater(RefCountInner.class, "g");
        public final CoreSubscriber<? super T> a;
        public final FluxRefCountGrace<T> b;
        public RefConnection c;
        public Subscription d;
        public Fuseable.QueueSubscription<T> e;
        public Throwable f;
        public volatile int g;

        public RefCountInner(CoreSubscriber<? super T> coreSubscriber, FluxRefCountGrace<T> fluxRefCountGrace) {
            this.a = coreSubscriber;
            this.b = fluxRefCountGrace;
        }

        public static boolean H(int i) {
            return (i & 1073741824) == 1073741824;
        }

        public static boolean b(int i) {
            return (i & Queues.CAPACITY_UNSURE) == Integer.MIN_VALUE;
        }

        public static boolean u(int i) {
            return (i & 536870912) == 536870912;
        }

        public void I(RefConnection refConnection) {
            int i;
            this.c = refConnection;
            this.a.onSubscribe(this);
            do {
                i = this.g;
                if (b(i)) {
                    return;
                }
                if (H(i)) {
                    this.b.P1(refConnection);
                    Throwable th = this.f;
                    if (th != null) {
                        this.a.onError(th);
                        return;
                    } else {
                        this.a.onComplete();
                        return;
                    }
                }
            } while (!h.compareAndSet(this, i, 536870912 | i));
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.d.cancel();
            int i = this.g;
            if (H(i) || b(i) || !h.compareAndSet(this, i, Integer.MIN_VALUE | i)) {
                return;
            }
            this.b.O1(this.c);
        }

        @Override // java.util.Collection
        public void clear() {
            this.e.clear();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.e.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            int i;
            do {
                i = this.g;
                if (H(i) || b(i)) {
                    return;
                }
            } while (!h.compareAndSet(this, i, 1073741824 | i));
            if (u(i)) {
                this.b.P1(this.c);
                this.a.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            int i;
            this.f = th;
            do {
                i = this.g;
                if (H(i) || b(i)) {
                    Operators.onErrorDropped(th, this.a.currentContext());
                    return;
                }
            } while (!h.compareAndSet(this, i, 1073741824 | i));
            if (u(i)) {
                this.b.P1(this.c);
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.d, subscription)) {
                this.d = subscription;
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            return this.e.poll();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.d.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            Subscription subscription = this.d;
            if (!(subscription instanceof Fuseable.QueueSubscription)) {
                return 0;
            }
            Fuseable.QueueSubscription<T> queueSubscription = (Fuseable.QueueSubscription) subscription;
            this.e = queueSubscription;
            return queueSubscription.requestFusion(i);
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(H(this.g));
            }
            return attr == Scannable.Attr.CANCELLED ? Boolean.valueOf(b(this.g)) : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.e.size();
        }
    }

    public FluxRefCountGrace(ConnectableFlux<T> connectableFlux, int i, Duration duration, Scheduler scheduler) {
        this.g = connectableFlux;
        this.h = i;
        this.i = duration;
        this.j = scheduler;
    }

    public void O1(RefConnection refConnection) {
        boolean z;
        Disposable.Swap swap;
        synchronized (this) {
            try {
                if (refConnection.e) {
                    return;
                }
                long j = refConnection.c - 1;
                refConnection.c = j;
                if (j == 0 && refConnection.d) {
                    Disposable andSet = null;
                    if (this.i.isZero()) {
                        z = false;
                        if (refConnection == this.k) {
                            this.k = null;
                            andSet = RefConnection.g.getAndSet(refConnection, Disposables.disposed());
                            swap = null;
                        } else {
                            swap = null;
                        }
                    } else {
                        swap = Disposables.swap();
                        refConnection.b = swap;
                        z = true;
                    }
                    if (z) {
                        swap.replace(this.j.schedule(refConnection, this.i.toNanos(), TimeUnit.NANOSECONDS));
                    } else if (andSet != null) {
                        andSet.dispose();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void P1(RefConnection refConnection) {
        synchronized (this) {
            try {
                if (!refConnection.e) {
                    refConnection.e = true;
                    this.k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Q1(RefConnection refConnection) {
        Disposable andSet;
        synchronized (this) {
            try {
                andSet = null;
                if (refConnection.c == 0 && refConnection == this.k) {
                    this.k = null;
                    andSet = RefConnection.g.getAndSet(refConnection, Disposables.disposed());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (andSet != null) {
            andSet.dispose();
        }
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.g.getPrefetch();
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(getPrefetch());
        }
        if (attr == Scannable.Attr.PARENT) {
            return this.g;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        RefConnection refConnection;
        boolean z;
        Disposable disposable;
        RefCountInner refCountInner = new RefCountInner(coreSubscriber, this);
        this.g.subscribe((CoreSubscriber) refCountInner);
        synchronized (this) {
            try {
                refConnection = this.k;
                if (refConnection == null || refConnection.b()) {
                    refConnection = new RefConnection(this);
                    this.k = refConnection;
                }
                long j = refConnection.c;
                if (j == 0 && (disposable = refConnection.b) != null) {
                    disposable.dispose();
                }
                long j2 = j + 1;
                refConnection.c = j2;
                if (refConnection.d || j2 != this.h) {
                    z = false;
                } else {
                    z = true;
                    refConnection.d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        refCountInner.I(refConnection);
        if (z) {
            this.g.connect(refConnection);
        }
    }
}
