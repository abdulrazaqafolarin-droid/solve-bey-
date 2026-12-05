package reactor.core.scheduler;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Supplier;
import reactor.core.Disposable;
import reactor.core.Scannable;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class SingleScheduler implements Scheduler, Supplier<ScheduledExecutorService>, Scannable, SchedulerState.DisposeAwaiter<ScheduledExecutorService> {
    public static final AtomicLong c = new AtomicLong();
    public static final ScheduledExecutorService d;
    public static final AtomicReferenceFieldUpdater<SingleScheduler, SchedulerState> e;
    public static final SchedulerState<ScheduledExecutorService> f;
    public final ThreadFactory a;
    public volatile SchedulerState<ScheduledExecutorService> b;

    static {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        d = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdownNow();
        e = AtomicReferenceFieldUpdater.newUpdater(SingleScheduler.class, SchedulerState.class, "b");
        f = SchedulerState.b(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
    }

    public SingleScheduler(ThreadFactory threadFactory) {
        this.a = threadFactory;
        e.lazySet(this, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Mono J() {
        SchedulerState<ScheduledExecutorService> schedulerState = this.b;
        ScheduledExecutorService scheduledExecutorService = schedulerState.b;
        ScheduledExecutorService scheduledExecutorService2 = d;
        if (scheduledExecutorService == scheduledExecutorService2) {
            return schedulerState.c;
        }
        SchedulerState schedulerStateD = SchedulerState.d(scheduledExecutorService, scheduledExecutorService2, this);
        androidx.concurrent.futures.a.a(e, this, schedulerState, schedulerStateD);
        ((ScheduledExecutorService) schedulerStateD.a).shutdown();
        return schedulerStateD.c;
    }

    @Override // reactor.core.scheduler.SchedulerState.DisposeAwaiter
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public boolean b(ScheduledExecutorService scheduledExecutorService, long j, TimeUnit timeUnit) throws InterruptedException {
        return scheduledExecutorService.awaitTermination(j, timeUnit);
    }

    @Override // java.util.function.Supplier
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public ScheduledExecutorService get() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) Executors.newScheduledThreadPool(1, this.a);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        scheduledThreadPoolExecutor.setMaximumPoolSize(1);
        return scheduledThreadPoolExecutor;
    }

    @Override // reactor.core.scheduler.Scheduler
    public Scheduler.Worker createWorker() {
        return new ExecutorServiceWorker(this.b.b);
    }

    @Override // reactor.core.scheduler.Scheduler, reactor.core.Disposable
    public void dispose() {
        SchedulerState<ScheduledExecutorService> schedulerState = this.b;
        ScheduledExecutorService scheduledExecutorService = schedulerState.b;
        ScheduledExecutorService scheduledExecutorService2 = d;
        if (scheduledExecutorService == scheduledExecutorService2) {
            schedulerState.a.shutdownNow();
            return;
        }
        SchedulerState schedulerStateD = SchedulerState.d(scheduledExecutorService, scheduledExecutorService2, this);
        androidx.concurrent.futures.a.a(e, this, schedulerState, schedulerStateD);
        ((ScheduledExecutorService) schedulerStateD.a).shutdownNow();
    }

    @Override // reactor.core.scheduler.Scheduler
    public Mono<Void> disposeGracefully() {
        return Mono.defer(new Supplier() { // from class: reactor.core.scheduler.h0
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.J();
            }
        });
    }

    @Override // reactor.core.scheduler.Scheduler
    public void init() {
        SchedulerState<ScheduledExecutorService> schedulerState = this.b;
        SchedulerState<ScheduledExecutorService> schedulerState2 = f;
        if (schedulerState != schedulerState2) {
            if (schedulerState.b == d) {
                throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
            }
            return;
        }
        SchedulerState schedulerStateB = SchedulerState.b(Schedulers.decorateExecutorService(this, get()));
        if (androidx.concurrent.futures.a.a(e, this, schedulerState2, schedulerStateB)) {
            return;
        }
        ((ScheduledExecutorService) schedulerStateB.b).shutdownNow();
        if (isDisposed()) {
            throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
        }
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        SchedulerState<ScheduledExecutorService> schedulerState = this.b;
        return schedulerState != f && schedulerState.b == d;
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(isDisposed());
        }
        if (attr == Scannable.Attr.NAME) {
            return toString();
        }
        if (attr == Scannable.Attr.CAPACITY || attr == Scannable.Attr.BUFFERED) {
            return 1;
        }
        return Schedulers.s(this.b.b, attr);
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedule(Runnable runnable) {
        return Schedulers.j(this.b.b, runnable, null, 0L, TimeUnit.MILLISECONDS);
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedulePeriodically(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return Schedulers.k(this.b.b, runnable, j, j2, timeUnit);
    }

    @Override // reactor.core.scheduler.Scheduler
    public void start() {
        SchedulerState<ScheduledExecutorService> schedulerState = this.b;
        if (schedulerState.b != d) {
            return;
        }
        SchedulerState schedulerStateB = SchedulerState.b(Schedulers.decorateExecutorService(this, get()));
        if (androidx.concurrent.futures.a.a(e, this, schedulerState, schedulerStateB)) {
            return;
        }
        ((ScheduledExecutorService) schedulerStateB.b).shutdownNow();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("single");
        sb.append('(');
        if (this.a instanceof ReactorThreadFactory) {
            sb.append('\"');
            sb.append(((ReactorThreadFactory) this.a).get());
            sb.append('\"');
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return Schedulers.j(this.b.b, runnable, null, j, timeUnit);
    }
}
