package reactor.core.scheduler;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Supplier;
import reactor.core.Disposable;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.core.publisher.Mono;
import reactor.util.annotation.NonNull;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class DelegateServiceScheduler implements Scheduler, SchedulerState.DisposeAwaiter<ScheduledExecutorService>, Scannable {
    public static final ScheduledExecutorService d;
    public static final AtomicReferenceFieldUpdater<DelegateServiceScheduler, SchedulerState> e;
    public final String a;
    public final ScheduledExecutorService b;

    @Nullable
    public volatile SchedulerState<ScheduledExecutorService> c;

    public static final class UnsupportedScheduledExecutorService implements ScheduledExecutorService, Supplier<ExecutorService> {
        public final ExecutorService a;

        public UnsupportedScheduledExecutorService(ExecutorService executorService) {
            this.a = executorService;
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j, @NonNull TimeUnit timeUnit) throws InterruptedException {
            return this.a.awaitTermination(j, timeUnit);
        }

        @Override // java.util.function.Supplier
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ExecutorService get() {
            return this.a;
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            this.a.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        @NonNull
        public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
            return this.a.invokeAll(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        @NonNull
        public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
            return (T) this.a.invokeAny(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            return this.a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            return this.a.isTerminated();
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        @NonNull
        public ScheduledFuture<?> schedule(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
            throw Exceptions.failWithRejectedNotTimeCapable();
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        @NonNull
        public ScheduledFuture<?> scheduleAtFixedRate(@NonNull Runnable runnable, long j, long j2, @NonNull TimeUnit timeUnit) {
            throw Exceptions.failWithRejectedNotTimeCapable();
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        @NonNull
        public ScheduledFuture<?> scheduleWithFixedDelay(@NonNull Runnable runnable, long j, long j2, @NonNull TimeUnit timeUnit) {
            throw Exceptions.failWithRejectedNotTimeCapable();
        }

        @Override // java.util.concurrent.ExecutorService
        public void shutdown() {
            this.a.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        @NonNull
        public List<Runnable> shutdownNow() {
            return this.a.shutdownNow();
        }

        @Override // java.util.concurrent.ExecutorService
        @NonNull
        public <T> Future<T> submit(@NonNull Callable<T> callable) {
            return this.a.submit(callable);
        }

        public String toString() {
            return this.a.toString();
        }

        @Override // java.util.concurrent.ExecutorService
        @NonNull
        public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j, @NonNull TimeUnit timeUnit) throws InterruptedException {
            return this.a.invokeAll(collection, j, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (T) this.a.invokeAny(collection, j, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        @NonNull
        public <V> ScheduledFuture<V> schedule(@NonNull Callable<V> callable, long j, @NonNull TimeUnit timeUnit) {
            throw Exceptions.failWithRejectedNotTimeCapable();
        }

        @Override // java.util.concurrent.ExecutorService
        @NonNull
        public <T> Future<T> submit(@NonNull Runnable runnable, T t) {
            return this.a.submit(runnable, t);
        }

        @Override // java.util.concurrent.ExecutorService
        @NonNull
        public Future<?> submit(@NonNull Runnable runnable) {
            return this.a.submit(runnable);
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        d = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdownNow();
        e = AtomicReferenceFieldUpdater.newUpdater(DelegateServiceScheduler.class, SchedulerState.class, "c");
    }

    public DelegateServiceScheduler(String str, ExecutorService executorService) {
        this.a = str;
        this.b = I(executorService);
    }

    public static ScheduledExecutorService I(ExecutorService executorService) {
        return executorService instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorService : new UnsupportedScheduledExecutorService(executorService);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Mono K() {
        SchedulerState<ScheduledExecutorService> schedulerState = this.c;
        if (schedulerState != null && schedulerState.b == d) {
            return schedulerState.c;
        }
        SchedulerState schedulerStateD = SchedulerState.d(schedulerState == null ? null : schedulerState.b, d, this);
        androidx.concurrent.futures.a.a(e, this, schedulerState, schedulerStateD);
        T t = schedulerStateD.a;
        if (t != 0) {
            ((ScheduledExecutorService) t).shutdown();
        }
        return schedulerStateD.c;
    }

    @Override // reactor.core.scheduler.SchedulerState.DisposeAwaiter
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public boolean b(ScheduledExecutorService scheduledExecutorService, long j, TimeUnit timeUnit) throws InterruptedException {
        return scheduledExecutorService.awaitTermination(j, timeUnit);
    }

    public ScheduledExecutorService J() {
        SchedulerState<ScheduledExecutorService> schedulerState = this.c;
        if (schedulerState == null) {
            init();
            schedulerState = this.c;
            if (schedulerState == null) {
                throw new IllegalStateException("executor is null after implicit start()");
            }
        }
        return schedulerState.b;
    }

    @Override // reactor.core.scheduler.Scheduler
    public Scheduler.Worker createWorker() {
        return new ExecutorServiceWorker(J());
    }

    @Override // reactor.core.scheduler.Scheduler, reactor.core.Disposable
    public void dispose() {
        SchedulerState<ScheduledExecutorService> schedulerState = this.c;
        if (schedulerState != null && schedulerState.b == d) {
            schedulerState.a.shutdownNow();
            return;
        }
        SchedulerState schedulerStateD = SchedulerState.d(schedulerState == null ? null : schedulerState.b, d, this);
        androidx.concurrent.futures.a.a(e, this, schedulerState, schedulerStateD);
        T t = schedulerStateD.a;
        if (t != 0) {
            ((ScheduledExecutorService) t).shutdownNow();
        }
    }

    @Override // reactor.core.scheduler.Scheduler
    public Mono<Void> disposeGracefully() {
        return Mono.defer(new Supplier() { // from class: reactor.core.scheduler.e
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.K();
            }
        });
    }

    @Override // reactor.core.scheduler.Scheduler
    public void init() {
        SchedulerState<ScheduledExecutorService> schedulerState = this.c;
        if (schedulerState != null) {
            if (schedulerState.b == d) {
                throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
            }
        } else if (!androidx.concurrent.futures.a.a(e, this, (Object) null, SchedulerState.b(Schedulers.decorateExecutorService(this, this.b))) && isDisposed()) {
            throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
        }
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        SchedulerState<ScheduledExecutorService> schedulerState = this.c;
        return schedulerState != null && schedulerState.b == d;
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(isDisposed());
        }
        if (attr == Scannable.Attr.NAME) {
            return toString();
        }
        SchedulerState<ScheduledExecutorService> schedulerState = this.c;
        if (schedulerState != null) {
            return Schedulers.s(schedulerState.b, attr);
        }
        return null;
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedule(Runnable runnable) {
        return Schedulers.j(J(), runnable, null, 0L, TimeUnit.MILLISECONDS);
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedulePeriodically(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return Schedulers.k(J(), runnable, j, j2, timeUnit);
    }

    @Override // reactor.core.scheduler.Scheduler
    public void start() {
        androidx.concurrent.futures.a.a(e, this, (Object) null, SchedulerState.b(Schedulers.decorateExecutorService(this, this.b)));
    }

    public String toString() {
        return "fromExecutorService(" + this.a + ')';
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return Schedulers.j(J(), runnable, null, j, timeUnit);
    }
}
