package reactor.core.scheduler;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import reactor.core.Disposable;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class SingleWorkerScheduler implements Scheduler, Executor, Scannable {
    public final Scheduler.Worker a;

    public SingleWorkerScheduler(Scheduler scheduler) {
        this.a = scheduler.createWorker();
    }

    @Override // reactor.core.scheduler.Scheduler
    public Scheduler.Worker createWorker() {
        return new ExecutorScheduler.ExecutorSchedulerWorker(this);
    }

    @Override // reactor.core.scheduler.Scheduler, reactor.core.Disposable
    public void dispose() {
        this.a.dispose();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.a.schedule(runnable);
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        return this.a.isDisposed();
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(isDisposed());
        }
        if (attr == Scannable.Attr.PARENT) {
            return this.a;
        }
        return attr == Scannable.Attr.NAME ? toString() : Scannable.from(this.a).scanUnsafe(attr);
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedule(Runnable runnable) {
        return this.a.schedule(runnable);
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedulePeriodically(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.a.schedulePeriodically(runnable, j, j2, timeUnit);
    }

    public String toString() {
        Scannable scannableFrom = Scannable.from(this.a);
        if (scannableFrom.isScanAvailable()) {
            return "singleWorker(" + scannableFrom.scanUnsafe(Scannable.Attr.NAME) + ")";
        }
        return "singleWorker(" + this.a.toString() + ")";
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.a.schedule(runnable, j, timeUnit);
    }
}
