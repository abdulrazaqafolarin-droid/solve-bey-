package reactor.core.scheduler;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import reactor.core.Disposable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class InstantPeriodicWorkerTask implements Disposable, Callable<Void> {
    public static final Disposable.Composite g = new EmptyCompositeDisposable();
    public static final Future<Void> h = new FutureTask(new Callable() { // from class: reactor.core.scheduler.i
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return InstantPeriodicWorkerTask.c();
        }
    });
    public static final AtomicReferenceFieldUpdater<InstantPeriodicWorkerTask, Future> i = AtomicReferenceFieldUpdater.newUpdater(InstantPeriodicWorkerTask.class, Future.class, "c");
    public static final AtomicReferenceFieldUpdater<InstantPeriodicWorkerTask, Future> j = AtomicReferenceFieldUpdater.newUpdater(InstantPeriodicWorkerTask.class, Future.class, "d");
    public static final AtomicReferenceFieldUpdater<InstantPeriodicWorkerTask, Disposable.Composite> k = AtomicReferenceFieldUpdater.newUpdater(InstantPeriodicWorkerTask.class, Disposable.Composite.class, "e");
    public final Runnable a;
    public final ExecutorService b;
    public volatile Future<?> c;
    public volatile Future<?> d;
    public volatile Disposable.Composite e;
    public Thread f;

    public InstantPeriodicWorkerTask(Runnable runnable, ExecutorService executorService) {
        this.a = runnable;
        this.b = executorService;
    }

    public static /* synthetic */ Void c() throws Exception {
        return null;
    }

    @Override // java.util.concurrent.Callable
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void call() {
        this.f = Thread.currentThread();
        try {
            this.a.run();
            e(this.b.submit(this));
        } catch (Throwable th) {
            try {
                Schedulers.l(th);
            } finally {
                this.f = null;
            }
        }
        return null;
    }

    public void d(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.d;
            if (future2 == h) {
                future.cancel(this.f != Thread.currentThread());
                return;
            }
        } while (!androidx.concurrent.futures.a.a(j, this, future2, future));
    }

    @Override // reactor.core.Disposable
    public void dispose() {
        Disposable.Composite composite;
        Disposable.Composite composite2;
        while (true) {
            Future<?> future = this.d;
            Future<Void> future2 = h;
            if (future == future2) {
                break;
            }
            if (androidx.concurrent.futures.a.a(j, this, future, future2)) {
                if (future == null) {
                    break;
                }
                future.cancel(this.f != Thread.currentThread());
                break;
            }
        }
        while (true) {
            Future<?> future3 = this.c;
            Future<Void> future4 = h;
            if (future3 == future4) {
                break;
            }
            if (androidx.concurrent.futures.a.a(i, this, future3, future4)) {
                if (future3 == null) {
                    break;
                }
                future3.cancel(this.f != Thread.currentThread());
                break;
            }
        }
        do {
            composite = this.e;
            composite2 = g;
            if (composite == composite2 || composite == null) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(k, this, composite, composite2));
        composite.remove(this);
    }

    public void e(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.c;
            if (future2 == h) {
                future.cancel(this.f != Thread.currentThread());
                return;
            }
        } while (!androidx.concurrent.futures.a.a(i, this, future2, future));
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        return this.c == h;
    }

    public InstantPeriodicWorkerTask(Runnable runnable, ExecutorService executorService, Disposable.Composite composite) {
        this.a = runnable;
        this.b = executorService;
        k.lazySet(this, composite);
    }
}
