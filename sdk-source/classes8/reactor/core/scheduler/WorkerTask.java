package reactor.core.scheduler;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import reactor.core.Disposable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class WorkerTask implements Runnable, Disposable, Callable<Void> {
    public static final Disposable.Composite e = new EmptyCompositeDisposable();
    public static final Disposable.Composite f = new EmptyCompositeDisposable();
    public static final Future<Void> g = new FutureTask(new Callable() { // from class: reactor.core.scheduler.i0
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return WorkerTask.e();
        }
    });
    public static final Future<Void> h = new FutureTask(new Callable() { // from class: reactor.core.scheduler.j0
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return WorkerTask.f();
        }
    });
    public static final Future<Void> i = new FutureTask(new Callable() { // from class: reactor.core.scheduler.k0
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return WorkerTask.g();
        }
    });
    public static final AtomicReferenceFieldUpdater<WorkerTask, Future> j = AtomicReferenceFieldUpdater.newUpdater(WorkerTask.class, Future.class, "b");
    public static final AtomicReferenceFieldUpdater<WorkerTask, Disposable.Composite> k = AtomicReferenceFieldUpdater.newUpdater(WorkerTask.class, Disposable.Composite.class, "c");
    public static final AtomicReferenceFieldUpdater<WorkerTask, Thread> l = AtomicReferenceFieldUpdater.newUpdater(WorkerTask.class, Thread.class, "d");
    public final Runnable a;
    public volatile Future<?> b;
    public volatile Disposable.Composite c;
    public volatile Thread d;

    public WorkerTask(Runnable runnable, Disposable.Composite composite) {
        this.a = runnable;
        k.lazySet(this, composite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void e() throws Exception {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void f() throws Exception {
        return null;
    }

    public static /* synthetic */ Void g() throws Exception {
        return null;
    }

    @Override // java.util.concurrent.Callable
    @Nullable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Void call() {
        Future<?> future;
        Future<Void> future2;
        l.lazySet(this, Thread.currentThread());
        try {
            this.a.run();
        } catch (Throwable th) {
            try {
                Schedulers.l(th);
            } finally {
                l.lazySet(this, null);
                Disposable.Composite composite = this.c;
                if (composite != e && androidx.concurrent.futures.a.a(k, this, composite, f) && composite != null) {
                    composite.remove(this);
                }
                do {
                    future = this.b;
                    if (future == h || future == i) {
                        break;
                    }
                } while (!androidx.concurrent.futures.a.a(j, this, future, g));
            }
        }
        l.lazySet(this, null);
        Disposable.Composite composite2 = this.c;
        if (composite2 != e && androidx.concurrent.futures.a.a(k, this, composite2, f) && composite2 != null) {
            composite2.remove(this);
        }
        do {
            future = this.b;
            Future<Void> future3 = h;
            if (future == future3) {
                break;
            }
            if (future == future2) {
                break;
            }
        } while (!androidx.concurrent.futures.a.a(j, this, future, g));
        return null;
    }

    @Override // reactor.core.Disposable
    public void dispose() {
        Disposable.Composite composite;
        Disposable.Composite composite2;
        Future<Void> future;
        Future<Void> future2;
        while (true) {
            Future<?> future3 = this.b;
            if (future3 == g || future3 == (future = h) || future3 == (future2 = i)) {
                break;
            }
            boolean z = this.d != Thread.currentThread();
            AtomicReferenceFieldUpdater<WorkerTask, Future> atomicReferenceFieldUpdater = j;
            if (z) {
                future = future2;
            }
            if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, future3, future)) {
                if (future3 == null) {
                    break;
                }
                future3.cancel(z);
                break;
            }
        }
        do {
            composite = this.c;
            if (composite == f || composite == (composite2 = e) || composite == null) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(k, this, composite, composite2));
        composite.remove(this);
    }

    public void h(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.b;
            if (future2 == g) {
                return;
            }
            if (future2 == h) {
                future.cancel(false);
                return;
            } else if (future2 == i) {
                future.cancel(true);
                return;
            }
        } while (!androidx.concurrent.futures.a.a(j, this, future2, future));
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        Disposable.Composite composite = k.get(this);
        return composite == e || composite == f;
    }

    @Override // java.lang.Runnable
    public void run() {
        call();
    }
}
