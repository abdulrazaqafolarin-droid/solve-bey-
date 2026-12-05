package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxInterval extends Flux<Long> implements SourceProducer<Long> {
    public final Scheduler g;
    public final long h;
    public final long i;
    public final TimeUnit j;

    public static final class IntervalRunnable implements Runnable, Subscription, InnerProducer<Long> {
        public static final AtomicLongFieldUpdater<IntervalRunnable> f = AtomicLongFieldUpdater.newUpdater(IntervalRunnable.class, "c");
        public final CoreSubscriber<? super Long> a;
        public final Scheduler.Worker b;
        public volatile long c;
        public long d;
        public volatile boolean e;

        public IntervalRunnable(CoreSubscriber<? super Long> coreSubscriber, Scheduler.Worker worker) {
            this.a = coreSubscriber;
            this.b = worker;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super Long> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.b.dispose();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(f, this, j);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.e) {
                return;
            }
            if (this.c != 0) {
                CoreSubscriber<? super Long> coreSubscriber = this.a;
                long j = this.d;
                this.d = 1 + j;
                coreSubscriber.onNext(Long.valueOf(j));
                if (this.c != Long.MAX_VALUE) {
                    f.decrementAndGet(this);
                    return;
                }
                return;
            }
            cancel();
            this.a.onError(Exceptions.failWithOverflow("Could not emit tick " + this.d + " due to lack of requests (interval doesn't support small downstream requests that replenish slower than the ticks)"));
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.e);
            }
            if (attr == Scannable.Attr.RUN_ON) {
                return this.b;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }
    }

    public FluxInterval(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        if (j2 < 0) {
            throw new IllegalArgumentException("period >= 0 required but it was " + j2);
        }
        this.h = j;
        this.i = j2;
        Objects.requireNonNull(timeUnit, "unit");
        this.j = timeUnit;
        Objects.requireNonNull(scheduler, "timedScheduler");
        this.g = scheduler;
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_ON) {
            return this.g;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super Long> coreSubscriber) {
        Scheduler.Worker workerCreateWorker = this.g.createWorker();
        IntervalRunnable intervalRunnable = new IntervalRunnable(coreSubscriber, workerCreateWorker);
        coreSubscriber.onSubscribe(intervalRunnable);
        try {
            workerCreateWorker.schedulePeriodically(intervalRunnable, this.h, this.i, this.j);
        } catch (RejectedExecutionException e) {
            if (intervalRunnable.e) {
                return;
            }
            coreSubscriber.onError(Operators.onRejectedExecution(e, intervalRunnable, null, null, coreSubscriber.currentContext()));
        }
    }
}
