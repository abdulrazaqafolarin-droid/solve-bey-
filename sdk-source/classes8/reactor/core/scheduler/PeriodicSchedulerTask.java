package reactor.core.scheduler;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import reactor.core.Disposable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class PeriodicSchedulerTask implements Runnable, Disposable, Callable<Void> {
    public static final Future<Void> d = new FutureTask(new Callable() { // from class: reactor.core.scheduler.m
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return PeriodicSchedulerTask.c();
        }
    });
    public static final AtomicReferenceFieldUpdater<PeriodicSchedulerTask, Future> e = AtomicReferenceFieldUpdater.newUpdater(PeriodicSchedulerTask.class, Future.class, "b");
    public final Runnable a;
    public volatile Future<?> b;
    public Thread c;

    public PeriodicSchedulerTask(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void c() throws Exception {
        return null;
    }

    @Override // java.util.concurrent.Callable
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void call() {
        this.c = Thread.currentThread();
        try {
            this.a.run();
        } catch (Throwable th) {
            try {
                Schedulers.l(th);
            } finally {
                this.c = null;
            }
        }
        return null;
    }

    public void d(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.b;
            if (future2 == d) {
                future.cancel(this.c != Thread.currentThread());
                return;
            }
        } while (!androidx.concurrent.futures.a.a(e, this, future2, future));
    }

    @Override // reactor.core.Disposable
    public void dispose() {
        Future<?> future;
        Future<Void> future2;
        do {
            future = this.b;
            future2 = d;
            if (future == future2) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(e, this, future, future2));
        if (future != null) {
            future.cancel(this.c != Thread.currentThread());
        }
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        return this.b == d;
    }

    @Override // java.lang.Runnable
    public void run() {
        call();
    }
}
