package reactor.core.scheduler;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class SchedulerTask implements Runnable, Disposable, Callable<Void> {
    public static final Future<Void> e = new FutureTask(new Callable() { // from class: reactor.core.scheduler.y
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return SchedulerTask.d();
        }
    });
    public static final Future<Void> f = new FutureTask(new Callable() { // from class: reactor.core.scheduler.z
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return SchedulerTask.e();
        }
    });
    public static final Disposable g = Disposables.disposed();
    public static final AtomicReferenceFieldUpdater<SchedulerTask, Future> h = AtomicReferenceFieldUpdater.newUpdater(SchedulerTask.class, Future.class, "b");
    public static final AtomicReferenceFieldUpdater<SchedulerTask, Disposable> i = AtomicReferenceFieldUpdater.newUpdater(SchedulerTask.class, Disposable.class, "c");
    public final Runnable a;
    public volatile Future<?> b;
    public volatile Disposable c;
    public Thread d;

    public SchedulerTask(Runnable runnable, @Nullable Disposable disposable) {
        this.a = runnable;
        i.lazySet(this, disposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void d() throws Exception {
        return null;
    }

    public static /* synthetic */ Void e() throws Exception {
        return null;
    }

    @Override // java.util.concurrent.Callable
    @Nullable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Void call() {
        Future<?> future;
        Disposable disposable;
        Future<?> future2;
        this.d = Thread.currentThread();
        Disposable disposable2 = null;
        do {
            try {
                disposable2 = this.c;
                disposable = g;
                if (disposable2 == disposable || disposable2 == null) {
                    break;
                    break;
                }
            } catch (Throwable th) {
                this.d = null;
                do {
                    future = this.b;
                    if (future == f) {
                        break;
                    }
                } while (!androidx.concurrent.futures.a.a(h, this, future, e));
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                throw th;
            }
        } while (!androidx.concurrent.futures.a.a(i, this, disposable2, disposable));
        try {
            this.a.run();
        } catch (Throwable th2) {
            Schedulers.l(th2);
        }
        this.d = null;
        do {
            future2 = this.b;
            if (future2 == f) {
                break;
            }
        } while (!androidx.concurrent.futures.a.a(h, this, future2, e));
        if (disposable2 != null) {
            disposable2.dispose();
        }
        return null;
    }

    @Override // reactor.core.Disposable
    public void dispose() {
        Disposable disposable;
        Disposable disposable2;
        Future<Void> future;
        while (true) {
            Future<?> future2 = this.b;
            if (future2 == e || future2 == (future = f)) {
                break;
            }
            if (androidx.concurrent.futures.a.a(h, this, future2, future)) {
                if (future2 == null) {
                    break;
                }
                future2.cancel(this.d != Thread.currentThread());
                break;
            }
        }
        do {
            disposable = this.c;
            disposable2 = g;
            if (disposable == disposable2 || disposable == null) {
                return;
            }
        } while (!androidx.concurrent.futures.a.a(i, this, disposable, disposable2));
        disposable.dispose();
    }

    public void f(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.b;
            if (future2 == e) {
                return;
            }
            if (future2 == f) {
                future.cancel(this.d != Thread.currentThread());
                return;
            }
        } while (!androidx.concurrent.futures.a.a(h, this, future2, future));
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        Future<?> future = this.b;
        return e == future || f == future;
    }

    @Override // java.lang.Runnable
    public void run() {
        call();
    }
}
