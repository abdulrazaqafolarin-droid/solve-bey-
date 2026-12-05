package reactor.core.scheduler;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.Exceptions;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ExecutorScheduler implements Scheduler, Scannable {
    public final Executor a;
    public final boolean b;
    public volatile boolean c;

    public static final class ExecutorPlainRunnable extends AtomicBoolean implements Runnable, Disposable {
        private static final long serialVersionUID = 5116223460201378097L;
        final Runnable task;

        public ExecutorPlainRunnable(Runnable runnable) {
            this.task = runnable;
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            set(true);
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return get();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get()) {
                return;
            }
            try {
                this.task.run();
            } catch (Throwable th) {
                try {
                    Schedulers.l(th);
                } finally {
                    lazySet(true);
                }
            }
        }
    }

    public static final class ExecutorSchedulerTrampolineWorker implements Scheduler.Worker, WorkerDelete, Runnable, Scannable {
        public static final AtomicIntegerFieldUpdater<ExecutorSchedulerTrampolineWorker> f = AtomicIntegerFieldUpdater.newUpdater(ExecutorSchedulerTrampolineWorker.class, "e");
        public final boolean a;
        public final Executor b;
        public final Queue<ExecutorTrackedRunnable> c = new ConcurrentLinkedQueue();
        public volatile boolean d;
        public volatile int e;

        public ExecutorSchedulerTrampolineWorker(Executor executor) {
            this.b = executor;
            this.a = !(executor instanceof Scheduler);
        }

        @Override // reactor.core.scheduler.ExecutorScheduler.WorkerDelete
        public void b(ExecutorTrackedRunnable executorTrackedRunnable) {
            synchronized (this) {
                try {
                    if (!this.d) {
                        this.c.remove(executorTrackedRunnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            if (this.d) {
                return;
            }
            this.d = true;
            Queue<ExecutorTrackedRunnable> queue = this.c;
            while (true) {
                ExecutorTrackedRunnable executorTrackedRunnablePoll = queue.poll();
                if (executorTrackedRunnablePoll == null || queue.isEmpty()) {
                    return;
                } else {
                    executorTrackedRunnablePoll.dispose();
                }
            }
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return this.d;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            Queue<ExecutorTrackedRunnable> queue = this.c;
            do {
                int i2 = this.e;
                i = 0;
                while (i != i2) {
                    if (this.d) {
                        return;
                    }
                    ExecutorTrackedRunnable executorTrackedRunnablePoll = queue.poll();
                    if (executorTrackedRunnablePoll == null) {
                        break;
                    }
                    executorTrackedRunnablePoll.run();
                    i++;
                }
                if (i == i2 && this.d) {
                    return;
                }
            } while (f.addAndGet(this, -i) != 0);
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(isDisposed());
            }
            if (attr == Scannable.Attr.PARENT) {
                Executor executor = this.b;
                if (executor instanceof Scannable) {
                    return executor;
                }
                return null;
            }
            if (attr != Scannable.Attr.NAME) {
                return (attr == Scannable.Attr.BUFFERED || attr == Scannable.Attr.LARGE_BUFFERED) ? Integer.valueOf(this.c.size()) : Schedulers.s(this.b, attr);
            }
            return "fromExecutor(" + this.b + ",trampolining).worker";
        }

        @Override // reactor.core.scheduler.Scheduler.Worker
        public Disposable schedule(Runnable runnable) {
            Objects.requireNonNull(runnable, "task");
            if (this.d) {
                throw Exceptions.failWithRejected();
            }
            if (this.a) {
                runnable = Schedulers.onSchedule(runnable);
            }
            ExecutorTrackedRunnable executorTrackedRunnable = new ExecutorTrackedRunnable(runnable, this, false);
            synchronized (this) {
                if (this.d) {
                    throw Exceptions.failWithRejected();
                }
                this.c.offer(executorTrackedRunnable);
            }
            if (f.getAndIncrement(this) == 0) {
                try {
                    this.b.execute(this);
                } catch (Throwable th) {
                    executorTrackedRunnable.dispose();
                    Schedulers.l(th);
                    throw Exceptions.failWithRejected(th);
                }
            }
            return executorTrackedRunnable;
        }
    }

    public static final class ExecutorSchedulerWorker implements Scheduler.Worker, WorkerDelete, Scannable {
        public final boolean a;
        public final Executor b;
        public final Disposable.Composite c = Disposables.composite();

        public ExecutorSchedulerWorker(Executor executor) {
            this.b = executor;
            this.a = !(executor instanceof Scheduler);
        }

        @Override // reactor.core.scheduler.ExecutorScheduler.WorkerDelete
        public void b(ExecutorTrackedRunnable executorTrackedRunnable) {
            this.c.remove(executorTrackedRunnable);
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            this.c.dispose();
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(isDisposed());
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.c.size());
            }
            if (attr == Scannable.Attr.PARENT) {
                Executor executor = this.b;
                if (executor instanceof Scannable) {
                    return executor;
                }
                return null;
            }
            if (attr != Scannable.Attr.NAME) {
                return Schedulers.s(this.b, attr);
            }
            if (this.b instanceof SingleWorkerScheduler) {
                return this.b + ".worker";
            }
            return "fromExecutor(" + this.b + ").worker";
        }

        @Override // reactor.core.scheduler.Scheduler.Worker
        public Disposable schedule(Runnable runnable) {
            Objects.requireNonNull(runnable, "task");
            if (this.a) {
                runnable = Schedulers.onSchedule(runnable);
            }
            ExecutorTrackedRunnable executorTrackedRunnable = new ExecutorTrackedRunnable(runnable, this, true);
            if (!this.c.add(executorTrackedRunnable)) {
                throw Exceptions.failWithRejected();
            }
            try {
                this.b.execute(executorTrackedRunnable);
                return executorTrackedRunnable;
            } catch (Throwable th) {
                this.c.remove(executorTrackedRunnable);
                Schedulers.l(th);
                throw Exceptions.failWithRejected(th);
            }
        }
    }

    public static final class ExecutorTrackedRunnable extends AtomicBoolean implements Runnable, Disposable {
        private static final long serialVersionUID = 3503344795919906192L;
        final boolean callRemoveOnFinish;
        final WorkerDelete parent;
        final Runnable task;

        public ExecutorTrackedRunnable(Runnable runnable, WorkerDelete workerDelete, boolean z) {
            this.task = runnable;
            this.parent = workerDelete;
            this.callRemoveOnFinish = z;
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.parent.b(this);
            }
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return get();
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x001e, code lost:
        
            if (r3.callRemoveOnFinish != false) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
        
            if (r3.callRemoveOnFinish != false) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
        
            dispose();
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
        
            lazySet(true);
         */
        /* JADX WARN: Undo finally extract visitor
        java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
        	at jadx.core.utils.Pair.hashCode(Pair.java:35)
        	at java.base/java.util.HashMap.hash(HashMap.java:338)
        	at java.base/java.util.HashMap.getNode(HashMap.java:576)
        	at java.base/java.util.HashMap.containsKey(HashMap.java:602)
        	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
        	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
        	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
        	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
        	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r3 = this;
                boolean r0 = r3.get()
                if (r0 != 0) goto L2e
                r0 = 1
                java.lang.Runnable r1 = r3.task     // Catch: java.lang.Throwable -> L18
                r1.run()     // Catch: java.lang.Throwable -> L18
                boolean r1 = r3.callRemoveOnFinish
                if (r1 == 0) goto L14
            L10:
                r3.dispose()
                goto L2e
            L14:
                r3.lazySet(r0)
                goto L2e
            L18:
                r1 = move-exception
                reactor.core.scheduler.Schedulers.l(r1)     // Catch: java.lang.Throwable -> L21
                boolean r1 = r3.callRemoveOnFinish
                if (r1 == 0) goto L14
                goto L10
            L21:
                r1 = move-exception
                boolean r2 = r3.callRemoveOnFinish
                if (r2 == 0) goto L2a
                r3.dispose()
                goto L2d
            L2a:
                r3.lazySet(r0)
            L2d:
                throw r1
            L2e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: reactor.core.scheduler.ExecutorScheduler.ExecutorTrackedRunnable.run():void");
        }
    }

    public interface WorkerDelete {
        void b(ExecutorTrackedRunnable executorTrackedRunnable);
    }

    public ExecutorScheduler(Executor executor, boolean z) {
        this.a = executor;
        this.b = z;
    }

    @Override // reactor.core.scheduler.Scheduler
    public Scheduler.Worker createWorker() {
        return this.b ? new ExecutorSchedulerTrampolineWorker(this.a) : new ExecutorSchedulerWorker(this.a);
    }

    @Override // reactor.core.scheduler.Scheduler, reactor.core.Disposable
    public void dispose() {
        this.c = true;
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        return this.c;
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(isDisposed());
        }
        if (attr == Scannable.Attr.NAME) {
            return toString();
        }
        return null;
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedule(Runnable runnable) {
        if (this.c) {
            throw Exceptions.failWithRejected();
        }
        Objects.requireNonNull(runnable, "task");
        ExecutorPlainRunnable executorPlainRunnable = new ExecutorPlainRunnable(Schedulers.onSchedule(runnable));
        try {
            this.a.execute(executorPlainRunnable);
            return executorPlainRunnable;
        } catch (Throwable th) {
            Executor executor = this.a;
            if ((executor instanceof ExecutorService) && ((ExecutorService) executor).isShutdown()) {
                this.c = true;
            }
            Schedulers.l(th);
            throw Exceptions.failWithRejected(th);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("fromExecutor");
        sb.append('(');
        sb.append(this.a);
        if (this.b) {
            sb.append(",trampolining");
        }
        sb.append(')');
        return sb.toString();
    }
}
