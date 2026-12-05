package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Consumer;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxRefCount<T> extends Flux<T> implements Scannable, Fuseable {
    public final ConnectableFlux<? extends T> g;
    public final int h;

    @Nullable
    public RefCountMonitor<T> i;

    public static final class RefCountInner<T> implements Fuseable.QueueSubscription<T>, InnerOperator<T, T> {
        public static final AtomicIntegerFieldUpdater<RefCountInner> g = AtomicIntegerFieldUpdater.newUpdater(RefCountInner.class, "f");
        public final CoreSubscriber<? super T> a;
        public RefCountMonitor<T> b;
        public Subscription c;
        public Fuseable.QueueSubscription<T> d;
        public Throwable e;
        public volatile int f;

        public RefCountInner(CoreSubscriber<? super T> coreSubscriber) {
            this.a = coreSubscriber;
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

        public void I(RefCountMonitor<T> refCountMonitor) {
            int i;
            this.b = refCountMonitor;
            this.a.onSubscribe(this);
            do {
                i = this.f;
                if (b(i)) {
                    return;
                }
                if (H(i)) {
                    refCountMonitor.c();
                    Throwable th = this.e;
                    if (th != null) {
                        this.a.onError(th);
                        return;
                    } else {
                        this.a.onComplete();
                        return;
                    }
                }
            } while (!g.compareAndSet(this, i, 536870912 | i));
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.c.cancel();
            int i = this.f;
            if (H(i) || b(i) || !g.compareAndSet(this, i, Integer.MIN_VALUE | i)) {
                return;
            }
            this.b.b();
        }

        @Override // java.util.Collection
        public void clear() {
            this.d.clear();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.d.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            int i;
            do {
                i = this.f;
                if (H(i) || b(i)) {
                    return;
                }
            } while (!g.compareAndSet(this, i, 1073741824 | i));
            if (u(i)) {
                this.b.c();
                this.a.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            int i;
            this.e = th;
            do {
                i = this.f;
                if (H(i) || b(i)) {
                    Operators.onErrorDropped(th, this.a.currentContext());
                    return;
                }
            } while (!g.compareAndSet(this, i, 1073741824 | i));
            if (u(i)) {
                this.b.c();
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.c, subscription)) {
                this.c = subscription;
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            return this.d.poll();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.c.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            Subscription subscription = this.c;
            if (!(subscription instanceof Fuseable.QueueSubscription)) {
                return 0;
            }
            Fuseable.QueueSubscription<T> queueSubscription = (Fuseable.QueueSubscription) subscription;
            this.d = queueSubscription;
            return queueSubscription.requestFusion(i);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(H(this.f));
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(b(this.f));
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.d.size();
        }
    }

    public static final class RefCountMonitor<T> implements Consumer<Disposable> {
        public static final AtomicReferenceFieldUpdater<RefCountMonitor, Disposable> f = AtomicReferenceFieldUpdater.newUpdater(RefCountMonitor.class, Disposable.class, "e");
        public final FluxRefCount<? extends T> a;
        public long b;
        public boolean c;
        public boolean d;
        public volatile Disposable e;

        public RefCountMonitor(FluxRefCount<? extends T> fluxRefCount) {
            this.a = fluxRefCount;
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Disposable disposable) {
            OperatorDisposables.c(f, this, disposable);
        }

        public void b() {
            this.a.O1(this);
        }

        public void c() {
            this.a.P1(this);
        }
    }

    public FluxRefCount(ConnectableFlux<? extends T> connectableFlux, int i) {
        if (i > 0) {
            Objects.requireNonNull(connectableFlux, "source");
            this.g = connectableFlux;
            this.h = i;
        } else {
            throw new IllegalArgumentException("n > 0 required but it was " + i);
        }
    }

    public void O1(RefCountMonitor refCountMonitor) {
        synchronized (this) {
            try {
                if (refCountMonitor.c) {
                    return;
                }
                long j = refCountMonitor.b - 1;
                refCountMonitor.b = j;
                if (j == 0 && refCountMonitor.d) {
                    Disposable disposable = null;
                    if (refCountMonitor == this.i) {
                        Disposable andSet = RefCountMonitor.f.getAndSet(refCountMonitor, Disposables.disposed());
                        this.i = null;
                        disposable = andSet;
                    }
                    if (disposable != null) {
                        disposable.dispose();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void P1(RefCountMonitor refCountMonitor) {
        synchronized (this) {
            try {
                if (!refCountMonitor.c) {
                    refCountMonitor.c = true;
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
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
        RefCountMonitor<T> refCountMonitor;
        boolean z;
        RefCountInner refCountInner = new RefCountInner(coreSubscriber);
        this.g.subscribe((CoreSubscriber<? super Object>) refCountInner);
        synchronized (this) {
            try {
                refCountMonitor = this.i;
                if (refCountMonitor == null || refCountMonitor.c) {
                    refCountMonitor = new RefCountMonitor<>(this);
                    this.i = refCountMonitor;
                }
                long j = refCountMonitor.b + 1;
                refCountMonitor.b = j;
                if (refCountMonitor.d || j != this.h) {
                    z = false;
                } else {
                    z = true;
                    refCountMonitor.d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        refCountInner.I(refCountMonitor);
        if (z) {
            this.g.connect(refCountMonitor);
        }
    }
}
