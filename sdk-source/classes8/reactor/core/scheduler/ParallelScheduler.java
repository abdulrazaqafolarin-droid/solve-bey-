package reactor.core.scheduler;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import reactor.core.Disposable;
import reactor.core.Scannable;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelScheduler implements Scheduler, Supplier<ScheduledExecutorService>, SchedulerState.DisposeAwaiter<ScheduledExecutorService[]>, Scannable {
    public static final ScheduledExecutorService e;
    public static final ScheduledExecutorService[] f = new ScheduledExecutorService[0];
    public static final AtomicLong g = new AtomicLong();
    public static final AtomicReferenceFieldUpdater<ParallelScheduler, SchedulerState> h;
    public final int a;
    public final ThreadFactory b;
    public volatile SchedulerState<ScheduledExecutorService[]> c;
    public int d;

    static {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        e = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdownNow();
        h = AtomicReferenceFieldUpdater.newUpdater(ParallelScheduler.class, SchedulerState.class, "c");
    }

    public ParallelScheduler(int i, ThreadFactory threadFactory) {
        if (i > 0) {
            this.a = i;
            this.b = threadFactory;
        } else {
            throw new IllegalArgumentException("n > 0 required but it was " + i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Mono L() {
        SchedulerState<ScheduledExecutorService[]> schedulerState = this.c;
        if (schedulerState != null && schedulerState.b == f) {
            return schedulerState.c;
        }
        SchedulerState schedulerStateD = SchedulerState.d(schedulerState == null ? null : schedulerState.b, f, this);
        androidx.concurrent.futures.a.a(h, this, schedulerState, schedulerStateD);
        T t = schedulerStateD.a;
        if (t != 0) {
            for (ScheduledExecutorService scheduledExecutorService : (ScheduledExecutorService[]) t) {
                scheduledExecutorService.shutdown();
            }
        }
        return schedulerStateD.c;
    }

    public static /* synthetic */ Scannable M(final ScheduledExecutorService scheduledExecutorService) {
        return new Scannable() { // from class: reactor.core.scheduler.l
            @Override // reactor.core.Scannable
            public final Object scanUnsafe(Scannable.Attr attr) {
                return Schedulers.s(scheduledExecutorService, attr);
            }
        };
    }

    @Override // reactor.core.scheduler.SchedulerState.DisposeAwaiter
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public boolean b(ScheduledExecutorService[] scheduledExecutorServiceArr, long j, TimeUnit timeUnit) throws InterruptedException {
        for (ScheduledExecutorService scheduledExecutorService : scheduledExecutorServiceArr) {
            if (!scheduledExecutorService.awaitTermination(j, timeUnit)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.function.Supplier
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public ScheduledExecutorService get() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, this.b);
        scheduledThreadPoolExecutor.setMaximumPoolSize(1);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        return scheduledThreadPoolExecutor;
    }

    public ScheduledExecutorService O() {
        SchedulerState<ScheduledExecutorService[]> schedulerState = this.c;
        if (schedulerState == null) {
            init();
            schedulerState = this.c;
            if (schedulerState == null) {
                throw new IllegalStateException("executors uninitialized after implicit init()");
            }
        }
        ScheduledExecutorService[] scheduledExecutorServiceArr = schedulerState.b;
        if (scheduledExecutorServiceArr == f) {
            return e;
        }
        int i = this.d;
        if (i == this.a) {
            this.d = 1;
            i = 0;
        } else {
            this.d = i + 1;
        }
        return scheduledExecutorServiceArr[i];
    }

    @Override // reactor.core.scheduler.Scheduler
    public Scheduler.Worker createWorker() {
        return new ExecutorServiceWorker(O());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // reactor.core.scheduler.Scheduler, reactor.core.Disposable
    public void dispose() {
        SchedulerState<ScheduledExecutorService[]> schedulerState = this.c;
        int i = 0;
        if (schedulerState != null && schedulerState.b == f) {
            ScheduledExecutorService[] scheduledExecutorServiceArr = schedulerState.a;
            if (scheduledExecutorServiceArr != null) {
                ScheduledExecutorService[] scheduledExecutorServiceArr2 = scheduledExecutorServiceArr;
                int length = scheduledExecutorServiceArr2.length;
                while (i < length) {
                    scheduledExecutorServiceArr2[i].shutdownNow();
                    i++;
                }
                return;
            }
            return;
        }
        SchedulerState schedulerStateD = SchedulerState.d(schedulerState == null ? null : schedulerState.b, f, this);
        androidx.concurrent.futures.a.a(h, this, schedulerState, schedulerStateD);
        T t = schedulerStateD.a;
        if (t != 0) {
            ScheduledExecutorService[] scheduledExecutorServiceArr3 = (ScheduledExecutorService[]) t;
            int length2 = scheduledExecutorServiceArr3.length;
            while (i < length2) {
                scheduledExecutorServiceArr3[i].shutdownNow();
                i++;
            }
        }
    }

    @Override // reactor.core.scheduler.Scheduler
    public Mono<Void> disposeGracefully() {
        return Mono.defer(new Supplier() { // from class: reactor.core.scheduler.j
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.L();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // reactor.core.scheduler.Scheduler
    public void init() {
        SchedulerState<ScheduledExecutorService[]> schedulerState = this.c;
        if (schedulerState != null) {
            if (schedulerState.b == f) {
                throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
            }
            return;
        }
        SchedulerState schedulerStateB = SchedulerState.b(new ScheduledExecutorService[this.a]);
        for (int i = 0; i < this.a; i++) {
            ((ScheduledExecutorService[]) schedulerStateB.b)[i] = Schedulers.decorateExecutorService(this, get());
        }
        if (androidx.concurrent.futures.a.a(h, this, (Object) null, schedulerStateB)) {
            return;
        }
        for (ScheduledExecutorService scheduledExecutorService : (ScheduledExecutorService[]) schedulerStateB.b) {
            scheduledExecutorService.shutdownNow();
        }
        if (isDisposed()) {
            throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
        }
    }

    @Override // reactor.core.Scannable
    public Stream<? extends Scannable> inners() {
        return Stream.of((Object[]) this.c.b).map(new Function() { // from class: reactor.core.scheduler.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ParallelScheduler.M((ScheduledExecutorService) obj);
            }
        });
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        SchedulerState<ScheduledExecutorService[]> schedulerState = this.c;
        return schedulerState != null && schedulerState.b == f;
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(isDisposed());
        }
        if (attr == Scannable.Attr.CAPACITY || attr == Scannable.Attr.BUFFERED) {
            return Integer.valueOf(this.a);
        }
        if (attr == Scannable.Attr.NAME) {
            return toString();
        }
        return null;
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedule(Runnable runnable) {
        return Schedulers.j(O(), runnable, null, 0L, TimeUnit.MILLISECONDS);
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedulePeriodically(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return Schedulers.k(O(), runnable, j, j2, timeUnit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // reactor.core.scheduler.Scheduler
    public void start() {
        SchedulerState<ScheduledExecutorService[]> schedulerState = this.c;
        if (schedulerState == null || schedulerState.b == f) {
            SchedulerState schedulerStateB = SchedulerState.b(new ScheduledExecutorService[this.a]);
            for (int i = 0; i < this.a; i++) {
                ((ScheduledExecutorService[]) schedulerStateB.b)[i] = Schedulers.decorateExecutorService(this, get());
            }
            if (androidx.concurrent.futures.a.a(h, this, schedulerState, schedulerStateB)) {
                return;
            }
            for (ScheduledExecutorService scheduledExecutorService : (ScheduledExecutorService[]) schedulerStateB.b) {
                scheduledExecutorService.shutdownNow();
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("parallel");
        sb.append('(');
        sb.append(this.a);
        if (this.b instanceof ReactorThreadFactory) {
            sb.append(",\"");
            sb.append(((ReactorThreadFactory) this.b).get());
            sb.append('\"');
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return Schedulers.j(O(), runnable, null, j, timeUnit);
    }
}
