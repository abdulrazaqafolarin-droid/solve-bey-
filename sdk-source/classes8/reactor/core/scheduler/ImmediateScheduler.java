package reactor.core.scheduler;

import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.Exceptions;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ImmediateScheduler implements Scheduler, Scannable {
    public static final ImmediateScheduler a;
    public static final Disposable b;

    public static final class ImmediateSchedulerWorker implements Scheduler.Worker, Scannable {
        public volatile boolean a;

        @Override // reactor.core.Disposable
        public void dispose() {
            this.a = true;
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return this.a;
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.a);
            }
            if (attr == Scannable.Attr.NAME) {
                return "immediate.worker";
            }
            return null;
        }

        @Override // reactor.core.scheduler.Scheduler.Worker
        public Disposable schedule(Runnable runnable) {
            if (this.a) {
                throw Exceptions.failWithRejected();
            }
            runnable.run();
            return ImmediateScheduler.b;
        }
    }

    static {
        ImmediateScheduler immediateScheduler = new ImmediateScheduler();
        a = immediateScheduler;
        immediateScheduler.init();
        b = Disposables.disposed();
    }

    public static Scheduler b() {
        return a;
    }

    @Override // reactor.core.scheduler.Scheduler
    public Scheduler.Worker createWorker() {
        return new ImmediateSchedulerWorker();
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(isDisposed());
        }
        if (attr == Scannable.Attr.NAME) {
            return "immediate";
        }
        return null;
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedule(Runnable runnable) {
        runnable.run();
        return b;
    }

    @Override // reactor.core.scheduler.Scheduler, reactor.core.Disposable
    public void dispose() {
    }
}
