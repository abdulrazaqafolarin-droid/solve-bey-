package reactor.core.scheduler;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ExecutorServiceWorker implements Scheduler.Worker, Disposable, Scannable {
    public final ScheduledExecutorService a;
    public final Disposable.Composite b = Disposables.composite();

    public ExecutorServiceWorker(ScheduledExecutorService scheduledExecutorService) {
        this.a = scheduledExecutorService;
    }

    @Override // reactor.core.Disposable
    public void dispose() {
        this.b.dispose();
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.BUFFERED) {
            return Integer.valueOf(this.b.size());
        }
        if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(isDisposed());
        }
        return attr == Scannable.Attr.NAME ? "ExecutorServiceWorker" : Schedulers.s(this.a, attr);
    }

    @Override // reactor.core.scheduler.Scheduler.Worker
    public Disposable schedule(Runnable runnable) {
        return Schedulers.t(this.a, this.b, runnable, 0L, TimeUnit.MILLISECONDS);
    }

    @Override // reactor.core.scheduler.Scheduler.Worker
    public Disposable schedulePeriodically(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return Schedulers.u(this.a, this.b, runnable, j, j2, timeUnit);
    }

    @Override // reactor.core.scheduler.Scheduler.Worker
    public Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return Schedulers.t(this.a, this.b, runnable, j, timeUnit);
    }
}
