package reactor.core.scheduler;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import reactor.core.Disposable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class PeriodicWorkerTask implements Runnable, Disposable, Callable<Void> {
    public static final Disposable.Composite e = new EmptyCompositeDisposable();
    public static final Future<Void> f = new FutureTask(new Callable() { // from class: reactor.core.scheduler.n
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return PeriodicWorkerTask.c();
        }
    });
    public static final AtomicReferenceFieldUpdater<PeriodicWorkerTask, Future> g = AtomicReferenceFieldUpdater.newUpdater(PeriodicWorkerTask.class, Future.class, "b");
    public static final AtomicReferenceFieldUpdater<PeriodicWorkerTask, Disposable.Composite> h = AtomicReferenceFieldUpdater.newUpdater(PeriodicWorkerTask.class, Disposable.Composite.class, "c");
    public final Runnable a;
    public volatile Future<?> b;
    public volatile Disposable.Composite c;
    public Thread d;

    public PeriodicWorkerTask(Runnable runnable, Disposable.Composite composite) {
        this.a = runnable;
        h.lazySet(this, composite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void c() throws Exception {
        return null;
    }

    @Override // java.util.concurrent.Callable
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void call() {
        this.d = Thread.currentThread();
        try {
            this.a.run();
        } catch (Throwable th) {
            try {
                Schedulers.l(th);
            } finally {
                this.d = null;
            }
        }
        return null;
    }

    public void d(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.b;
            if (future2 == f) {
                future.cancel(this.d != Thread.currentThread());
                return;
            }
        } while (!androidx.concurrent.futures.a.a(g, this, future2, future));
    }

    @Override // reactor.core.Disposable
    public void dispose() {
        Disposable.Composite composite;
        Disposable.Composite composite2;
        while (true) {
            Future<?> future = this.b;
            Future<Void> future2 = f;
            if (future == future2) {
                break;
            }
            if (androidx.concurrent.futures.a.a(g, this, future, future2)) {
                if (future == null) {
                    break;
                }
                future.cancel(this.d != Thread.currentThread());
                break;
            }
        }
        do {
            composite = this.c;
            composite2 = e;
            if (composite == composite2 || composite == null) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(h, this, composite, composite2));
        composite.remove(this);
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        return this.b == f;
    }

    @Override // java.lang.Runnable
    public void run() {
        call();
    }
}
