package reactor.core.publisher;

import java.time.Duration;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.Consumer;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.Logger;
import reactor.util.Loggers;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxOnBackpressureBufferTimeout<O> extends InternalFluxOperator<O, O> {
    public static final Logger l = Loggers.getLogger((Class<?>) FluxOnBackpressureBufferTimeout.class);
    public final Duration h;
    public final Scheduler i;
    public final int j;
    public final Consumer<? super O> k;

    public static final class BackpressureBufferTimeoutSubscriber<T> extends ArrayDeque<Object> implements InnerOperator<T, T>, Runnable {
        public static final AtomicIntegerFieldUpdater<BackpressureBufferTimeoutSubscriber> a = AtomicIntegerFieldUpdater.newUpdater(BackpressureBufferTimeoutSubscriber.class, "wip");
        public static final AtomicLongFieldUpdater<BackpressureBufferTimeoutSubscriber> b = AtomicLongFieldUpdater.newUpdater(BackpressureBufferTimeoutSubscriber.class, "requested");
        final CoreSubscriber<? super T> actual;
        final int bufferSizeDouble;
        volatile boolean cancelled;
        final Context ctx;
        volatile boolean done;
        Throwable error;
        final Consumer<? super T> onBufferEviction;
        volatile long requested;
        Subscription s;
        final Duration ttl;
        final Scheduler ttlScheduler;
        volatile int wip;
        final Scheduler.Worker worker;

        public BackpressureBufferTimeoutSubscriber(CoreSubscriber<? super T> coreSubscriber, Duration duration, Scheduler scheduler, int i, Consumer<? super T> consumer) {
            this.actual = coreSubscriber;
            this.ctx = coreSubscriber.currentContext();
            Objects.requireNonNull(consumer, "buffer eviction callback must not be null");
            this.onBufferEviction = consumer;
            this.bufferSizeDouble = i << 1;
            this.ttl = duration;
            Objects.requireNonNull(scheduler, "ttl Scheduler must not be null");
            this.ttlScheduler = scheduler;
            this.worker = scheduler.createWorker();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void H() {
            Object objPoll;
            while (true) {
                synchronized (this) {
                    try {
                        if (isEmpty()) {
                            return;
                        }
                        poll();
                        objPoll = poll();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                J(objPoll);
            }
        }

        public void I() {
            boolean zIsEmpty;
            Object objPoll;
            if (a.getAndIncrement(this) != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                long j = this.requested;
                long j2 = 0;
                while (j2 != j) {
                    if (this.cancelled) {
                        H();
                        return;
                    }
                    boolean z = this.done;
                    synchronized (this) {
                        try {
                            objPoll = poll() != null ? poll() : null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            this.actual.onError(th2);
                        } else {
                            this.actual.onComplete();
                        }
                        this.worker.dispose();
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    this.actual.onNext(objPoll);
                    j2++;
                }
                if (j2 == j) {
                    if (this.cancelled) {
                        H();
                        return;
                    }
                    boolean z3 = this.done;
                    synchronized (this) {
                        zIsEmpty = isEmpty();
                    }
                    if (z3 && zIsEmpty) {
                        Throwable th3 = this.error;
                        if (th3 != null) {
                            this.actual.onError(th3);
                        } else {
                            this.actual.onComplete();
                        }
                        this.worker.dispose();
                        return;
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    b.addAndGet(this, -j2);
                }
                iAddAndGet = a.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void J(@Nullable T t) {
            if (t != null) {
                try {
                    this.onBufferEviction.accept(t);
                } catch (Throwable th) {
                    if (FluxOnBackpressureBufferTimeout.l.isDebugEnabled()) {
                        FluxOnBackpressureBufferTimeout.l.debug("value [{}] couldn't be evicted due to a callback error. This error will be dropped: {}", t, th);
                    }
                    Operators.onErrorDropped(th, this.actual.currentContext());
                }
                Operators.onDiscard(t, this.actual.currentContext());
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.s.cancel();
            this.worker.dispose();
            if (a.getAndIncrement(this) == 0) {
                H();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.done = true;
            I();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            I();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            Object objPoll;
            TimeUnit timeUnit;
            synchronized (this) {
                try {
                    if (size() == this.bufferSizeDouble) {
                        poll();
                        objPoll = poll();
                    } else {
                        objPoll = null;
                    }
                    Scheduler scheduler = this.ttlScheduler;
                    timeUnit = TimeUnit.NANOSECONDS;
                    offer(Long.valueOf(scheduler.now(timeUnit)));
                    offer(t);
                } catch (Throwable th) {
                    throw th;
                }
            }
            J(objPoll);
            try {
                this.worker.schedule(this, this.ttl.toNanos(), timeUnit);
            } catch (RejectedExecutionException e) {
                this.done = true;
                this.error = Operators.onRejectedExecution(e, this, null, t, this.actual.currentContext());
            }
            I();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.s, subscription)) {
                this.s = subscription;
                this.actual.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(b, this, j);
                I();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object objPoll;
            while (!this.cancelled) {
                boolean z = this.done;
                synchronized (this) {
                    try {
                        Long l = (Long) peek();
                        boolean z2 = l == null;
                        if (z2) {
                            objPoll = null;
                        } else {
                            if (l.longValue() > this.ttlScheduler.now(TimeUnit.NANOSECONDS) - this.ttl.toNanos()) {
                                return;
                            }
                            poll();
                            objPoll = poll();
                        }
                        J(objPoll);
                        if (z2) {
                            if (z) {
                                I();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.requested);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.done && isEmpty());
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.cancelled);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(size());
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.DELAY_ERROR) {
                return Boolean.FALSE;
            }
            if (attr == Scannable.Attr.RUN_ON) {
                return this.ttlScheduler;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }
    }

    public FluxOnBackpressureBufferTimeout(Flux<? extends O> flux, Duration duration, Scheduler scheduler, int i, Consumer<? super O> consumer) {
        super(flux);
        this.h = duration;
        this.i = scheduler;
        this.j = i;
        this.k = consumer;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_ON) {
            return this.i;
        }
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super O> u(CoreSubscriber<? super O> coreSubscriber) {
        return new BackpressureBufferTimeoutSubscriber(coreSubscriber, this.h, this.i, this.j, this.k);
    }
}
