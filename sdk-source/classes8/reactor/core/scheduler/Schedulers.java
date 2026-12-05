package reactor.core.scheduler;

import com.azure.core.util.b1;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import reactor.core.Disposable;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.Logger;
import reactor.util.Loggers;
import reactor.util.Metrics;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public abstract class Schedulers {
    public static final Factory i;
    public static final Map<String, BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService>> j;
    public static volatile Factory k;
    public static final LinkedHashMap<String, BiConsumer<Thread, Throwable>> l;

    @Nullable
    public static BiConsumer<Thread, ? super Throwable> m;
    public static final LinkedHashMap<String, Function<Runnable, Runnable>> n;

    @Nullable
    public static Function<Runnable, Runnable> o;
    public static final Logger p;
    public static final int DEFAULT_POOL_SIZE = ((Integer) Optional.ofNullable(System.getProperty("reactor.schedulers.defaultPoolSize")).map(new b1()).orElseGet(new Supplier() { // from class: reactor.core.scheduler.b0
        @Override // java.util.function.Supplier
        public final Object get() {
            return Schedulers.m();
        }
    })).intValue();
    public static final int DEFAULT_BOUNDED_ELASTIC_SIZE = ((Integer) Optional.ofNullable(System.getProperty("reactor.schedulers.defaultBoundedElasticSize")).map(new b1()).orElseGet(new Supplier() { // from class: reactor.core.scheduler.c0
        @Override // java.util.function.Supplier
        public final Object get() {
            return Schedulers.n();
        }
    })).intValue();
    public static final int DEFAULT_BOUNDED_ELASTIC_QUEUESIZE = ((Integer) Optional.ofNullable(System.getProperty("reactor.schedulers.defaultBoundedElasticQueueSize")).map(new b1()).orElse(100000)).intValue();
    public static AtomicReference<CachedScheduler> a = new AtomicReference<>();
    public static AtomicReference<CachedScheduler> b = new AtomicReference<>();
    public static AtomicReference<CachedScheduler> c = new AtomicReference<>();
    public static AtomicReference<CachedScheduler> d = new AtomicReference<>();
    public static final Supplier<Scheduler> e = new Supplier() { // from class: reactor.core.scheduler.d0
        @Override // java.util.function.Supplier
        public final Object get() {
            return Schedulers.o();
        }
    };
    public static final Supplier<Scheduler> f = new Supplier() { // from class: reactor.core.scheduler.e0
        @Override // java.util.function.Supplier
        public final Object get() {
            return Schedulers.p();
        }
    };
    public static final Supplier<Scheduler> g = new Supplier() { // from class: reactor.core.scheduler.f0
        @Override // java.util.function.Supplier
        public final Object get() {
            return Schedulers.q();
        }
    };
    public static final Supplier<Scheduler> h = new Supplier() { // from class: reactor.core.scheduler.g0
        @Override // java.util.function.Supplier
        public final Object get() {
            return Schedulers.r();
        }
    };

    public static class CachedScheduler implements Scheduler, Supplier<Scheduler>, Scannable {
        public final Scheduler a;
        public final String b;

        public CachedScheduler(String str, Scheduler scheduler) {
            this.a = scheduler;
            this.b = "Schedulers." + str + "()";
        }

        public void b() {
            this.a.dispose();
        }

        @Override // reactor.core.scheduler.Scheduler
        public Scheduler.Worker createWorker() {
            return this.a.createWorker();
        }

        @Override // reactor.core.scheduler.Scheduler
        public void init() {
            this.a.init();
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return this.a.isDisposed();
        }

        @Override // reactor.core.scheduler.Scheduler
        public long now(TimeUnit timeUnit) {
            return this.a.now(timeUnit);
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return Scannable.Attr.NAME == attr ? this.b : Scannable.from(this.a).scanUnsafe(attr);
        }

        @Override // reactor.core.scheduler.Scheduler
        public Disposable schedule(Runnable runnable) {
            return this.a.schedule(runnable);
        }

        @Override // reactor.core.scheduler.Scheduler
        public Disposable schedulePeriodically(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            return this.a.schedulePeriodically(runnable, j, j2, timeUnit);
        }

        @Override // reactor.core.scheduler.Scheduler
        public void start() {
            this.a.start();
        }

        public String toString() {
            return this.b;
        }

        @Override // java.util.function.Supplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Scheduler get() {
            return this.a;
        }

        @Override // reactor.core.scheduler.Scheduler
        public Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.a.schedule(runnable, j, timeUnit);
        }

        @Override // reactor.core.scheduler.Scheduler, reactor.core.Disposable
        public void dispose() {
        }
    }

    public interface Factory {
        default Scheduler newBoundedElastic(int i, int i2, ThreadFactory threadFactory, int i3) {
            return new BoundedElasticScheduler(i, i2, threadFactory, i3);
        }

        @Deprecated
        default Scheduler newElastic(int i, ThreadFactory threadFactory) {
            return new ElasticScheduler(threadFactory, i);
        }

        default Scheduler newParallel(int i, ThreadFactory threadFactory) {
            return new ParallelScheduler(i, threadFactory);
        }

        default Scheduler newSingle(ThreadFactory threadFactory) {
            return new SingleScheduler(threadFactory);
        }
    }

    public static final class Snapshot implements Disposable {

        @Nullable
        public final CachedScheduler a;

        @Nullable
        public final CachedScheduler b;

        @Nullable
        public final CachedScheduler c;

        @Nullable
        public final CachedScheduler d;
        public final Factory e;

        @Override // reactor.core.Disposable
        public void dispose() {
            CachedScheduler cachedScheduler = this.a;
            if (cachedScheduler != null) {
                cachedScheduler.b();
            }
            CachedScheduler cachedScheduler2 = this.b;
            if (cachedScheduler2 != null) {
                cachedScheduler2.b();
            }
            CachedScheduler cachedScheduler3 = this.c;
            if (cachedScheduler3 != null) {
                cachedScheduler3.b();
            }
            CachedScheduler cachedScheduler4 = this.d;
            if (cachedScheduler4 != null) {
                cachedScheduler4.b();
            }
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            CachedScheduler cachedScheduler;
            CachedScheduler cachedScheduler2;
            CachedScheduler cachedScheduler3;
            CachedScheduler cachedScheduler4 = this.a;
            return (cachedScheduler4 == null || cachedScheduler4.isDisposed()) && ((cachedScheduler = this.b) == null || cachedScheduler.isDisposed()) && (((cachedScheduler2 = this.c) == null || cachedScheduler2.isDisposed()) && ((cachedScheduler3 = this.d) == null || cachedScheduler3.isDisposed()));
        }

        public Snapshot(@Nullable CachedScheduler cachedScheduler, @Nullable CachedScheduler cachedScheduler2, @Nullable CachedScheduler cachedScheduler3, @Nullable CachedScheduler cachedScheduler4, Factory factory) {
            this.a = cachedScheduler;
            this.b = cachedScheduler2;
            this.c = cachedScheduler3;
            this.d = cachedScheduler4;
            this.e = factory;
        }
    }

    static {
        Factory factory = new Factory() { // from class: reactor.core.scheduler.Schedulers.1
        };
        i = factory;
        j = new LinkedHashMap();
        k = factory;
        l = new LinkedHashMap<>(1);
        n = new LinkedHashMap<>(1);
        p = Loggers.getLogger((Class<?>) Schedulers.class);
    }

    public static boolean addExecutorServiceDecorator(String str, BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService> biFunction) {
        boolean z;
        Map<String, BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService>> map = j;
        synchronized (map) {
            z = map.putIfAbsent(str, biFunction) == null;
        }
        return z;
    }

    public static Scheduler boundedElastic() {
        return g(b, "boundedElastic", f);
    }

    public static ScheduledExecutorService decorateExecutorService(Scheduler scheduler, ScheduledExecutorService scheduledExecutorService) {
        Map<String, BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService>> map = j;
        synchronized (map) {
            try {
                Iterator<BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService>> it = map.values().iterator();
                while (it.hasNext()) {
                    scheduledExecutorService = it.next().apply(scheduler, scheduledExecutorService);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return scheduledExecutorService;
    }

    public static void disableMetrics() {
        removeExecutorServiceDecorator("reactor.metrics.decorator");
    }

    @Deprecated
    public static Scheduler elastic() {
        return g(a, "elastic", e);
    }

    public static void enableMetrics() {
        if (Metrics.isInstrumentationAvailable()) {
            addExecutorServiceDecorator("reactor.metrics.decorator", new SchedulerMetricDecorator());
        }
    }

    public static Scheduler fromExecutor(Executor executor) {
        return fromExecutor(executor, false);
    }

    public static Scheduler fromExecutorService(ExecutorService executorService) {
        return fromExecutorService(executorService, "anonymousExecutor@" + Integer.toHexString(System.identityHashCode(executorService)));
    }

    public static CachedScheduler g(AtomicReference<CachedScheduler> atomicReference, String str, Supplier<Scheduler> supplier) {
        CachedScheduler cachedScheduler = atomicReference.get();
        if (cachedScheduler != null) {
            return cachedScheduler;
        }
        CachedScheduler cachedScheduler2 = new CachedScheduler(str, supplier.get());
        if (androidx.camera.view.q.a(atomicReference, (Object) null, cachedScheduler2)) {
            return cachedScheduler2;
        }
        cachedScheduler2.b();
        return atomicReference.get();
    }

    @Nullable
    public static BiConsumer<Thread, ? super Throwable> h(Collection<BiConsumer<Thread, Throwable>> collection) {
        BiConsumer<Thread, Throwable> biConsumerAndThen = null;
        for (BiConsumer<Thread, Throwable> biConsumer : collection) {
            biConsumerAndThen = biConsumerAndThen != null ? biConsumerAndThen.andThen(biConsumer) : biConsumer;
        }
        return biConsumerAndThen;
    }

    public static final void i(Thread thread, Throwable th) {
        p.error("Scheduler worker in group " + thread.getThreadGroup().getName() + " failed with an uncaught exception", th);
    }

    public static Scheduler immediate() {
        return ImmediateScheduler.b();
    }

    public static boolean isInNonBlockingThread() {
        return Thread.currentThread() instanceof NonBlocking;
    }

    public static boolean isNonBlockingThread(Thread thread) {
        return thread instanceof NonBlocking;
    }

    public static Disposable j(ScheduledExecutorService scheduledExecutorService, Runnable runnable, @Nullable Disposable disposable, long j2, TimeUnit timeUnit) {
        SchedulerTask schedulerTask = new SchedulerTask(onSchedule(runnable), disposable);
        schedulerTask.f(j2 <= 0 ? scheduledExecutorService.submit((Callable) schedulerTask) : scheduledExecutorService.schedule((Callable) schedulerTask, j2, timeUnit));
        return schedulerTask;
    }

    public static Disposable k(ScheduledExecutorService scheduledExecutorService, Runnable runnable, long j2, long j3, TimeUnit timeUnit) {
        Runnable runnableOnSchedule = onSchedule(runnable);
        if (j3 <= 0) {
            InstantPeriodicWorkerTask instantPeriodicWorkerTask = new InstantPeriodicWorkerTask(runnableOnSchedule, scheduledExecutorService);
            instantPeriodicWorkerTask.d(j2 <= 0 ? scheduledExecutorService.submit(instantPeriodicWorkerTask) : scheduledExecutorService.schedule(instantPeriodicWorkerTask, j2, timeUnit));
            return instantPeriodicWorkerTask;
        }
        PeriodicSchedulerTask periodicSchedulerTask = new PeriodicSchedulerTask(runnableOnSchedule);
        periodicSchedulerTask.d(scheduledExecutorService.scheduleAtFixedRate(periodicSchedulerTask, j2, j3, timeUnit));
        return periodicSchedulerTask;
    }

    public static void l(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        Throwable thUnwrap = Exceptions.unwrap(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadCurrentThread.getUncaughtExceptionHandler();
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(threadCurrentThread, thUnwrap);
        } else {
            p.error("Scheduler worker failed with an uncaught exception", thUnwrap);
        }
        BiConsumer<Thread, ? super Throwable> biConsumer = m;
        if (biConsumer != null) {
            biConsumer.accept(threadCurrentThread, thUnwrap);
        }
    }

    public static /* synthetic */ Integer m() {
        return Integer.valueOf(Runtime.getRuntime().availableProcessors());
    }

    public static /* synthetic */ Integer n() {
        return Integer.valueOf(Runtime.getRuntime().availableProcessors() * 10);
    }

    public static Scheduler newBoundedElastic(int i2, int i3, String str) {
        return newBoundedElastic(i2, i3, str, 60, false);
    }

    @Deprecated
    public static Scheduler newElastic(String str) {
        return newElastic(str, 60);
    }

    public static Scheduler newParallel(String str) {
        return newParallel(str, DEFAULT_POOL_SIZE);
    }

    public static Scheduler newSingle(String str) {
        return newSingle(str, false);
    }

    public static /* synthetic */ Scheduler o() {
        return newElastic("elastic", 60, true);
    }

    public static void onHandleError(BiConsumer<Thread, ? super Throwable> biConsumer) {
        Objects.requireNonNull(biConsumer, "onHandleError");
        Logger logger = p;
        if (logger.isDebugEnabled()) {
            logger.debug("Hooking onHandleError anonymous part");
        }
        synchronized (logger) {
            LinkedHashMap<String, BiConsumer<Thread, Throwable>> linkedHashMap = l;
            linkedHashMap.put(Schedulers.class.getName() + ".ON_HANDLE_ERROR_ANONYMOUS_PART", biConsumer);
            m = h(linkedHashMap.values());
        }
    }

    public static Runnable onSchedule(Runnable runnable) {
        Function<Runnable, Runnable> function = o;
        return function != null ? function.apply(runnable) : runnable;
    }

    public static void onScheduleHook(String str, Function<Runnable, Runnable> function) {
        LinkedHashMap<String, Function<Runnable, Runnable>> linkedHashMap = n;
        synchronized (linkedHashMap) {
            try {
                linkedHashMap.put(str, function);
                Function<Runnable, Runnable> functionAndThen = null;
                for (Function<Runnable, Runnable> function2 : linkedHashMap.values()) {
                    functionAndThen = functionAndThen == null ? function2 : functionAndThen.andThen(function2);
                }
                o = functionAndThen;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ Scheduler p() {
        return newBoundedElastic(DEFAULT_BOUNDED_ELASTIC_SIZE, DEFAULT_BOUNDED_ELASTIC_QUEUESIZE, "boundedElastic", 60, true);
    }

    public static Scheduler parallel() {
        return g(c, "parallel", g);
    }

    public static /* synthetic */ Scheduler q() {
        return newParallel("parallel", DEFAULT_POOL_SIZE, true);
    }

    public static /* synthetic */ Scheduler r() {
        return newSingle("single", true);
    }

    public static BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService> removeExecutorServiceDecorator(String str) {
        BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService> biFunctionRemove;
        Map<String, BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService>> map = j;
        synchronized (map) {
            biFunctionRemove = map.remove(str);
        }
        if (biFunctionRemove instanceof Disposable) {
            ((Disposable) biFunctionRemove).dispose();
        }
        return biFunctionRemove;
    }

    public static void resetFactory() {
        setFactory(i);
    }

    public static void resetFrom(@Nullable Snapshot snapshot) {
        if (snapshot == null) {
            resetFactory();
            return;
        }
        CachedScheduler andSet = a.getAndSet(snapshot.a);
        CachedScheduler andSet2 = b.getAndSet(snapshot.b);
        CachedScheduler andSet3 = c.getAndSet(snapshot.c);
        CachedScheduler andSet4 = d.getAndSet(snapshot.d);
        k = snapshot.e;
        if (andSet != null) {
            andSet.b();
        }
        if (andSet2 != null) {
            andSet2.b();
        }
        if (andSet3 != null) {
            andSet3.b();
        }
        if (andSet4 != null) {
            andSet4.b();
        }
    }

    public static void resetOnHandleError() {
        Logger logger = p;
        if (logger.isDebugEnabled()) {
            logger.debug("Reset to factory defaults: onHandleError");
        }
        synchronized (logger) {
            l.clear();
            m = null;
        }
    }

    public static void resetOnScheduleHook(String str) {
        LinkedHashMap<String, Function<Runnable, Runnable>> linkedHashMap = n;
        synchronized (linkedHashMap) {
            try {
                linkedHashMap.remove(str);
                if (linkedHashMap.isEmpty()) {
                    o = Function.identity();
                } else {
                    Function<Runnable, Runnable> functionAndThen = null;
                    for (Function<Runnable, Runnable> function : linkedHashMap.values()) {
                        functionAndThen = functionAndThen == null ? function : functionAndThen.andThen(function);
                    }
                    o = functionAndThen;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void resetOnScheduleHooks() {
        LinkedHashMap<String, Function<Runnable, Runnable>> linkedHashMap = n;
        synchronized (linkedHashMap) {
            linkedHashMap.clear();
            o = null;
        }
    }

    @Nullable
    public static final Object s(Executor executor, Scannable.Attr attr) {
        if (executor instanceof DelegateServiceScheduler.UnsupportedScheduledExecutorService) {
            executor = ((DelegateServiceScheduler.UnsupportedScheduledExecutorService) executor).get();
        }
        if (executor instanceof Scannable) {
            return ((Scannable) executor).scanUnsafe(attr);
        }
        if (executor instanceof ExecutorService) {
            ExecutorService executorService = (ExecutorService) executor;
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(executorService.isTerminated());
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(executorService.isShutdown());
            }
        }
        if (!(executor instanceof ThreadPoolExecutor)) {
            return null;
        }
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executor;
        if (attr == Scannable.Attr.CAPACITY) {
            return Integer.valueOf(threadPoolExecutor.getMaximumPoolSize());
        }
        if (attr == Scannable.Attr.BUFFERED) {
            return Integer.valueOf(Long.valueOf(threadPoolExecutor.getTaskCount() - threadPoolExecutor.getCompletedTaskCount()).intValue());
        }
        if (attr == Scannable.Attr.LARGE_BUFFERED) {
            return Long.valueOf(threadPoolExecutor.getTaskCount() - threadPoolExecutor.getCompletedTaskCount());
        }
        return null;
    }

    public static void setExecutorServiceDecorator(String str, BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService> biFunction) {
        Map<String, BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService>> map = j;
        synchronized (map) {
            map.put(str, biFunction);
        }
    }

    public static void setFactory(Factory factory) {
        Objects.requireNonNull(factory, "factoryInstance");
        shutdownNow();
        k = factory;
    }

    public static Snapshot setFactoryWithSnapshot(Factory factory) {
        Snapshot snapshot = new Snapshot(a.getAndSet(null), b.getAndSet(null), c.getAndSet(null), d.getAndSet(null), k);
        setFactory(factory);
        return snapshot;
    }

    public static void shutdownNow() {
        CachedScheduler andSet = a.getAndSet(null);
        CachedScheduler andSet2 = b.getAndSet(null);
        CachedScheduler andSet3 = c.getAndSet(null);
        CachedScheduler andSet4 = d.getAndSet(null);
        if (andSet != null) {
            andSet.b();
        }
        if (andSet2 != null) {
            andSet2.b();
        }
        if (andSet3 != null) {
            andSet3.b();
        }
        if (andSet4 != null) {
            andSet4.b();
        }
    }

    public static Scheduler single() {
        return g(d, "single", h);
    }

    public static Disposable t(ScheduledExecutorService scheduledExecutorService, Disposable.Composite composite, Runnable runnable, long j2, TimeUnit timeUnit) {
        WorkerTask workerTask = new WorkerTask(onSchedule(runnable), composite);
        if (!composite.add(workerTask)) {
            throw Exceptions.failWithRejected();
        }
        try {
            workerTask.h(j2 <= 0 ? scheduledExecutorService.submit((Callable) workerTask) : scheduledExecutorService.schedule((Callable) workerTask, j2, timeUnit));
            return workerTask;
        } catch (RejectedExecutionException e3) {
            workerTask.dispose();
            throw e3;
        }
    }

    public static Disposable u(ScheduledExecutorService scheduledExecutorService, Disposable.Composite composite, Runnable runnable, long j2, long j3, TimeUnit timeUnit) {
        Runnable runnableOnSchedule = onSchedule(runnable);
        if (j3 <= 0) {
            InstantPeriodicWorkerTask instantPeriodicWorkerTask = new InstantPeriodicWorkerTask(runnableOnSchedule, scheduledExecutorService, composite);
            if (!composite.add(instantPeriodicWorkerTask)) {
                throw Exceptions.failWithRejected();
            }
            try {
                instantPeriodicWorkerTask.d(j2 <= 0 ? scheduledExecutorService.submit(instantPeriodicWorkerTask) : scheduledExecutorService.schedule(instantPeriodicWorkerTask, j2, timeUnit));
                return instantPeriodicWorkerTask;
            } catch (IllegalArgumentException e3) {
                e = e3;
                instantPeriodicWorkerTask.dispose();
                throw new RejectedExecutionException(e);
            } catch (NullPointerException e4) {
                e = e4;
                instantPeriodicWorkerTask.dispose();
                throw new RejectedExecutionException(e);
            } catch (RejectedExecutionException e5) {
                instantPeriodicWorkerTask.dispose();
                throw e5;
            }
        }
        PeriodicWorkerTask periodicWorkerTask = new PeriodicWorkerTask(runnableOnSchedule, composite);
        if (!composite.add(periodicWorkerTask)) {
            throw Exceptions.failWithRejected();
        }
        try {
            periodicWorkerTask.d(scheduledExecutorService.scheduleAtFixedRate(periodicWorkerTask, j2, j3, timeUnit));
            return periodicWorkerTask;
        } catch (IllegalArgumentException e6) {
            e = e6;
            periodicWorkerTask.dispose();
            throw new RejectedExecutionException(e);
        } catch (NullPointerException e7) {
            e = e7;
            periodicWorkerTask.dispose();
            throw new RejectedExecutionException(e);
        } catch (RejectedExecutionException e8) {
            periodicWorkerTask.dispose();
            throw e8;
        }
    }

    public static Scheduler fromExecutor(Executor executor, boolean z) {
        if (!z && (executor instanceof ExecutorService)) {
            return fromExecutorService((ExecutorService) executor);
        }
        ExecutorScheduler executorScheduler = new ExecutorScheduler(executor, z);
        executorScheduler.init();
        return executorScheduler;
    }

    public static Scheduler newBoundedElastic(int i2, int i3, String str, int i4) {
        return newBoundedElastic(i2, i3, str, i4, false);
    }

    @Deprecated
    public static Scheduler newElastic(String str, int i2) {
        return newElastic(str, i2, false);
    }

    public static Scheduler newParallel(String str, int i2) {
        return newParallel(str, i2, false);
    }

    public static Scheduler newSingle(String str, boolean z) {
        return newSingle(new ReactorThreadFactory(str, SingleScheduler.c, z, true, new a0()));
    }

    public static Scheduler single(Scheduler scheduler) {
        return new SingleWorkerScheduler(scheduler);
    }

    public static Scheduler fromExecutorService(ExecutorService executorService, String str) {
        DelegateServiceScheduler delegateServiceScheduler = new DelegateServiceScheduler(str, executorService);
        delegateServiceScheduler.init();
        return delegateServiceScheduler;
    }

    public static Scheduler newBoundedElastic(int i2, int i3, String str, int i4, boolean z) {
        return newBoundedElastic(i2, i3, new ReactorThreadFactory(str, ElasticScheduler.g, z, false, new a0()), i4);
    }

    @Deprecated
    public static Scheduler newElastic(String str, int i2, boolean z) {
        return newElastic(i2, new ReactorThreadFactory(str, ElasticScheduler.g, z, false, new a0()));
    }

    public static Scheduler newParallel(String str, int i2, boolean z) {
        return newParallel(i2, new ReactorThreadFactory(str, ParallelScheduler.g, z, true, new a0()));
    }

    public static Scheduler newSingle(ThreadFactory threadFactory) {
        Scheduler schedulerNewSingle = k.newSingle(threadFactory);
        schedulerNewSingle.init();
        return schedulerNewSingle;
    }

    public static Scheduler newBoundedElastic(int i2, int i3, ThreadFactory threadFactory, int i4) {
        Scheduler schedulerNewBoundedElastic = k.newBoundedElastic(i2, i3, threadFactory, i4);
        schedulerNewBoundedElastic.init();
        return schedulerNewBoundedElastic;
    }

    @Deprecated
    public static Scheduler newElastic(int i2, ThreadFactory threadFactory) {
        Scheduler schedulerNewElastic = k.newElastic(i2, threadFactory);
        schedulerNewElastic.init();
        return schedulerNewElastic;
    }

    public static Scheduler newParallel(int i2, ThreadFactory threadFactory) {
        Scheduler schedulerNewParallel = k.newParallel(i2, threadFactory);
        schedulerNewParallel.init();
        return schedulerNewParallel;
    }

    public static void resetOnHandleError(String str) {
        Logger logger = p;
        if (logger.isDebugEnabled()) {
            logger.debug("Remove onHandleError sub-hook {}", str);
        }
        synchronized (logger) {
            try {
                LinkedHashMap<String, BiConsumer<Thread, Throwable>> linkedHashMap = l;
                if (linkedHashMap.remove(str) != null) {
                    m = h(linkedHashMap.values());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onHandleError(String str, BiConsumer<Thread, ? super Throwable> biConsumer) {
        Objects.requireNonNull(str, "key");
        Objects.requireNonNull(biConsumer, "onHandleError");
        Logger logger = p;
        if (logger.isDebugEnabled()) {
            logger.debug("Hooking onHandleError part with key {}", str);
        }
        synchronized (logger) {
            LinkedHashMap<String, BiConsumer<Thread, Throwable>> linkedHashMap = l;
            linkedHashMap.put(str, biConsumer);
            m = h(linkedHashMap.values());
        }
    }
}
