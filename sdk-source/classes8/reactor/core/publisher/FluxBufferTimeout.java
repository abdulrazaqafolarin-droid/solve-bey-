package reactor.core.publisher;

import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.Supplier;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxBufferTimeout<T, C extends Collection<? super T>> extends InternalFluxOperator<T, C> {
    public final int h;
    public final Supplier<C> i;
    public final Scheduler j;
    public final long k;
    public final TimeUnit l;

    public static final class BufferTimeoutSubscriber<T, C extends Collection<? super T>> implements InnerOperator<T, C> {
        public static final AtomicIntegerFieldUpdater<BufferTimeoutSubscriber> o = AtomicIntegerFieldUpdater.newUpdater(BufferTimeoutSubscriber.class, "h");
        public static final AtomicLongFieldUpdater<BufferTimeoutSubscriber> p = AtomicLongFieldUpdater.newUpdater(BufferTimeoutSubscriber.class, "i");
        public static final AtomicLongFieldUpdater<BufferTimeoutSubscriber> q = AtomicLongFieldUpdater.newUpdater(BufferTimeoutSubscriber.class, "j");
        public static final AtomicIntegerFieldUpdater<BufferTimeoutSubscriber> r = AtomicIntegerFieldUpdater.newUpdater(BufferTimeoutSubscriber.class, "k");
        public final CoreSubscriber<? super C> a;
        public final int b;
        public final long c;
        public final TimeUnit d;
        public final Scheduler.Worker e;
        public Subscription g;
        public volatile long i;
        public volatile long j;
        public volatile Disposable l;
        public final Supplier<C> m;
        public volatile C n;
        public volatile int h = 0;
        public volatile int k = 0;
        public final Runnable f = new Runnable() { // from class: reactor.core.publisher.i1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.J();
            }
        };

        public BufferTimeoutSubscriber(CoreSubscriber<? super C> coreSubscriber, int i, long j, TimeUnit timeUnit, Scheduler.Worker worker, Supplier<C> supplier) {
            this.a = coreSubscriber;
            this.c = j;
            this.d = timeUnit;
            this.e = worker;
            this.b = i;
            this.m = supplier;
        }

        public void H() {
            this.n = this.m.get();
        }

        public void I(@Nullable T t) {
            C c;
            boolean z;
            synchronized (this) {
                try {
                    c = this.n;
                    if (c == null || c.isEmpty()) {
                        z = false;
                    } else {
                        this.n = this.m.get();
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                long j = this.i;
                if (j != 0) {
                    if (j == Long.MAX_VALUE) {
                        this.a.onNext(c);
                        return;
                    }
                    long j2 = j;
                    while (!p.compareAndSet(this, j2, j2 - 1)) {
                        j2 = this.i;
                        if (j2 <= 0) {
                        }
                    }
                    this.a.onNext(c);
                    return;
                }
                cancel();
                this.a.onError(Exceptions.failWithOverflow("Could not emit buffer due to lack of requests"));
                Operators.onDiscardMultiple(c, this.a.currentContext());
            }
        }

        public final /* synthetic */ void J() {
            int i;
            if (this.h == 0) {
                do {
                    i = this.k;
                    if (i == 0) {
                        return;
                    }
                } while (!r.compareAndSet(this, i, 0));
                I(null);
            }
        }

        public void K(T t) {
            synchronized (this) {
                try {
                    if (q.decrementAndGet(this) < 0) {
                        this.a.onError(Exceptions.failWithOverflow("Unrequested element received"));
                        Context contextCurrentContext = this.a.currentContext();
                        Operators.onDiscard(t, contextCurrentContext);
                        Operators.onDiscardMultiple(this.n, contextCurrentContext);
                        return;
                    }
                    C c = this.n;
                    if (c == null) {
                        C c2 = this.m.get();
                        Objects.requireNonNull(c2, "The bufferSupplier returned a null buffer");
                        c = c2;
                        this.n = c;
                    }
                    c.add(t);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void L(long j) {
            Subscription subscription = this.g;
            if (subscription != null) {
                Operators.addCap(q, this, j);
                subscription.request(j);
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super C> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (o.compareAndSet(this, 0, 3)) {
                this.e.dispose();
                Subscription subscription = this.g;
                if (subscription != null) {
                    this.g = null;
                    subscription.cancel();
                }
                C c = this.n;
                if (c != null) {
                    Operators.onDiscardMultiple(c, this.a.currentContext());
                    c.clear();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (o.compareAndSet(this, 0, 1)) {
                this.e.dispose();
                u();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (o.compareAndSet(this, 0, 2)) {
                this.e.dispose();
                Context contextCurrentContext = this.a.currentContext();
                synchronized (this) {
                    try {
                        C c = this.n;
                        if (c != null) {
                            Operators.onDiscardMultiple(c, contextCurrentContext);
                            c.clear();
                            this.n = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            int i;
            int i2;
            do {
                i = this.k;
                i2 = i + 1;
            } while (!r.compareAndSet(this, i, i2));
            if (i2 == 1) {
                try {
                    this.l = this.e.schedule(this.f, this.c, this.d);
                } catch (RejectedExecutionException e) {
                    Context contextCurrentContext = this.a.currentContext();
                    onError(Operators.onRejectedExecution(e, this.g, null, t, contextCurrentContext));
                    Operators.onDiscard(t, contextCurrentContext);
                    return;
                }
            }
            K(t);
            if (this.k % this.b == 0) {
                this.k = 0;
                if (this.l != null) {
                    this.l.dispose();
                    this.l = null;
                }
                I(t);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.g, subscription)) {
                this.g = subscription;
                H();
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(p, this, j);
                if (this.h != 0) {
                    return;
                }
                if (this.b == Integer.MAX_VALUE || j == Long.MAX_VALUE) {
                    L(Long.MAX_VALUE);
                    return;
                }
                long jMultiplyCap = Operators.multiplyCap(this.i, this.b);
                if (jMultiplyCap > this.j) {
                    L(jMultiplyCap - this.j);
                }
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.h == 3);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.h == 2 || this.h == 1);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.i);
            }
            if (attr == Scannable.Attr.CAPACITY) {
                return Integer.valueOf(this.b);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.b - this.k);
            }
            if (attr == Scannable.Attr.RUN_ON) {
                return this.e;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }

        public void u() {
            try {
                I(null);
            } finally {
                this.a.onComplete();
            }
        }
    }

    public FluxBufferTimeout(Flux<T> flux, int i, long j, TimeUnit timeUnit, Scheduler scheduler, Supplier<C> supplier) {
        super(flux);
        if (j <= 0) {
            throw new IllegalArgumentException("Timeout period must be strictly positive");
        }
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize must be strictly positive");
        }
        Objects.requireNonNull(scheduler, "Timer");
        this.j = scheduler;
        this.k = j;
        Objects.requireNonNull(timeUnit, "unit");
        this.l = timeUnit;
        this.h = i;
        Objects.requireNonNull(supplier, "bufferSupplier");
        this.i = supplier;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_ON) {
            return this.j;
        }
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super C> coreSubscriber) {
        return new BufferTimeoutSubscriber(Operators.serialize(coreSubscriber), this.h, this.k, this.l, this.j.createWorker(), this.i);
    }
}
