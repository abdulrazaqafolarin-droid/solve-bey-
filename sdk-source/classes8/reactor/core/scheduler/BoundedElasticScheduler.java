package reactor.core.scheduler;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import kotlin.reflect.json.internal.AbstractJsonLexerKt;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.core.publisher.Mono;
import reactor.util.Logger;
import reactor.util.Loggers;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class BoundedElasticScheduler implements Scheduler, SchedulerState.DisposeAwaiter<BoundedServices>, Scannable {
    public static final Logger g = Loggers.getLogger((Class<?>) BoundedElasticScheduler.class);
    public static final AtomicReferenceFieldUpdater<BoundedElasticScheduler, SchedulerState> h = AtomicReferenceFieldUpdater.newUpdater(BoundedElasticScheduler.class, SchedulerState.class, "f");
    public static final SchedulerState<BoundedServices> i = SchedulerState.b(BoundedServices.e);
    public final int a;
    public final int b;
    public final Clock c;
    public final ThreadFactory d;
    public final long e;
    public volatile SchedulerState<BoundedServices> f;

    public static class BoundedState implements Disposable, Scannable {
        public static final AtomicIntegerFieldUpdater<BoundedState> e = AtomicIntegerFieldUpdater.newUpdater(BoundedState.class, "d");
        public final BoundedServices a;
        public final ScheduledExecutorService b;
        public long c = -1;
        public volatile int d;

        public BoundedState(BoundedServices boundedServices, ScheduledExecutorService scheduledExecutorService) {
            this.a = boundedServices;
            this.b = scheduledExecutorService;
        }

        public void H(boolean z) {
            this.c = -1L;
            e.set(this, -1);
            if (z) {
                this.b.shutdownNow();
            } else {
                this.b.shutdown();
            }
        }

        public boolean I(long j, long j2) {
            long j3 = this.c;
            if (j3 < 0 || j - j3 < j2 || !e.compareAndSet(this, 0, -1)) {
                return false;
            }
            this.b.shutdownNow();
            return true;
        }

        public boolean b() {
            AtomicIntegerFieldUpdater<BoundedState> atomicIntegerFieldUpdater;
            int i;
            do {
                atomicIntegerFieldUpdater = e;
                i = atomicIntegerFieldUpdater.get(this);
                if (i == -1) {
                    return false;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1));
            return true;
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            u();
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return e.get(this) <= 0;
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return Schedulers.s(this.b, attr);
        }

        public String toString() {
            return "BoundedState@" + System.identityHashCode(this) + "{ backing=" + e.get(this) + ", idleSince=" + this.c + ", executor=" + this.b + AbstractJsonLexerKt.END_OBJ;
        }

        public void u() {
            int iDecrementAndGet = e.decrementAndGet(this);
            if (iDecrementAndGet < 0) {
                return;
            }
            if (iDecrementAndGet != 0) {
                this.c = -1L;
            } else {
                this.c = this.a.clock.millis();
                this.a.l(this);
            }
        }
    }

    public BoundedElasticScheduler(int i2, int i3, ThreadFactory threadFactory, long j, Clock clock) {
        if (j <= 0) {
            throw new IllegalArgumentException("TTL must be strictly positive, was " + j + "ms");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("maxThreads must be strictly positive, was " + i2);
        }
        if (i3 <= 0) {
            throw new IllegalArgumentException("maxTaskQueuedPerThread must be strictly positive, was " + i3);
        }
        this.a = i2;
        this.b = i3;
        this.d = threadFactory;
        Objects.requireNonNull(clock, "A Clock must be provided");
        this.c = clock;
        this.e = j;
        h.lazySet(this, i);
    }

    public static /* synthetic */ boolean M(BoundedState boundedState) {
        return (boundedState == null || boundedState == BoundedServices.g) ? false : true;
    }

    @Override // reactor.core.scheduler.SchedulerState.DisposeAwaiter
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public boolean b(BoundedServices boundedServices, long j, TimeUnit timeUnit) throws InterruptedException {
        if (!boundedServices.evictor.awaitTermination(j, timeUnit)) {
            return false;
        }
        for (BoundedState boundedState : boundedServices.busyStates.a) {
            if (!boundedState.b.awaitTermination(j, timeUnit)) {
                return false;
            }
        }
        return true;
    }

    public BoundedScheduledExecutorService J() {
        return new BoundedScheduledExecutorService(this.b, this.d);
    }

    public int K() {
        return this.f.b.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Mono L() {
        SchedulerState<BoundedServices> schedulerState = this.f;
        BoundedServices boundedServices = schedulerState.b;
        BoundedServices boundedServices2 = BoundedServices.e;
        if (boundedServices == boundedServices2) {
            return schedulerState.c;
        }
        BoundedState[] boundedStateArrG = boundedServices.g();
        SchedulerState schedulerStateD = SchedulerState.d(schedulerState.b, boundedServices2, this);
        androidx.concurrent.futures.a.a(h, this, schedulerState, schedulerStateD);
        ((BoundedServices) schedulerStateD.a).evictor.shutdown();
        for (BoundedState boundedState : boundedStateArrG) {
            boundedState.H(false);
        }
        return schedulerStateD.c;
    }

    @Override // reactor.core.scheduler.Scheduler
    public Scheduler.Worker createWorker() {
        BoundedState boundedStateJ = this.f.b.j();
        ExecutorServiceWorker executorServiceWorker = new ExecutorServiceWorker(boundedStateJ.b);
        executorServiceWorker.b.add(boundedStateJ);
        return executorServiceWorker;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // reactor.core.scheduler.Scheduler, reactor.core.Disposable
    public void dispose() {
        SchedulerState<BoundedServices> schedulerState = this.f;
        BoundedServices boundedServices = schedulerState.b;
        BoundedServices boundedServices2 = BoundedServices.e;
        int i2 = 0;
        if (boundedServices != boundedServices2) {
            BoundedState[] boundedStateArrG = boundedServices.g();
            SchedulerState schedulerStateD = SchedulerState.d(schedulerState.b, boundedServices2, this);
            androidx.concurrent.futures.a.a(h, this, schedulerState, schedulerStateD);
            ((BoundedServices) schedulerStateD.a).evictor.shutdownNow();
            int length = boundedStateArrG.length;
            while (i2 < length) {
                boundedStateArrG[i2].H(true);
                i2++;
            }
            return;
        }
        BoundedServices boundedServices3 = schedulerState.a;
        if (boundedServices3 != null) {
            boundedServices3.evictor.shutdownNow();
            BoundedState[] boundedStateArr = schedulerState.a.busyStates.a;
            int length2 = boundedStateArr.length;
            while (i2 < length2) {
                boundedStateArr[i2].H(true);
                i2++;
            }
        }
    }

    @Override // reactor.core.scheduler.Scheduler
    public Mono<Void> disposeGracefully() {
        return Mono.defer(new Supplier() { // from class: reactor.core.scheduler.b
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.L();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // reactor.core.scheduler.Scheduler
    public void init() {
        SchedulerState<BoundedServices> schedulerState = this.f;
        SchedulerState<BoundedServices> schedulerState2 = i;
        if (schedulerState != schedulerState2) {
            if (schedulerState.b == BoundedServices.e) {
                throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
            }
            return;
        }
        SchedulerState schedulerStateB = SchedulerState.b(new BoundedServices(this));
        if (!androidx.concurrent.futures.a.a(h, this, schedulerState2, schedulerStateB)) {
            ((BoundedServices) schedulerStateB.b).evictor.shutdownNow();
            if (isDisposed()) {
                throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
            }
            return;
        }
        try {
            T t = schedulerStateB.b;
            ScheduledExecutorService scheduledExecutorService = ((BoundedServices) t).evictor;
            BoundedServices boundedServices = (BoundedServices) t;
            boundedServices.getClass();
            c cVar = new c(boundedServices);
            long j = this.e;
            scheduledExecutorService.scheduleAtFixedRate(cVar, j, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException unused) {
            throw new IllegalStateException("Scheduler disposed during initialization");
        }
    }

    @Override // reactor.core.Scannable
    public Stream<? extends Scannable> inners() {
        BoundedServices boundedServices = this.f.b;
        return Stream.concat(Stream.of((Object[]) boundedServices.busyStates.a), boundedServices.idleQueue.stream()).filter(new Predicate() { // from class: reactor.core.scheduler.a
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return BoundedElasticScheduler.M((BoundedElasticScheduler.BoundedState) obj);
            }
        });
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        return this.f.b == BoundedServices.e;
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(isDisposed());
        }
        if (attr == Scannable.Attr.BUFFERED) {
            return Integer.valueOf(K());
        }
        if (attr == Scannable.Attr.CAPACITY) {
            return Integer.valueOf(this.a);
        }
        if (attr == Scannable.Attr.NAME) {
            return toString();
        }
        return null;
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedule(Runnable runnable) {
        BoundedState boundedStateJ = this.f.b.j();
        try {
            return Schedulers.j(boundedStateJ.b, runnable, boundedStateJ, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            boundedStateJ.dispose();
            throw e;
        }
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedulePeriodically(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        BoundedState boundedStateJ = this.f.b.j();
        try {
            return Disposables.composite(Schedulers.k(boundedStateJ.b, runnable, j, j2, timeUnit), boundedStateJ);
        } catch (RejectedExecutionException e) {
            boundedStateJ.dispose();
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // reactor.core.scheduler.Scheduler
    public void start() {
        SchedulerState<BoundedServices> schedulerState = this.f;
        if (schedulerState.b != BoundedServices.e) {
            return;
        }
        SchedulerState schedulerStateB = SchedulerState.b(new BoundedServices(this));
        if (androidx.concurrent.futures.a.a(h, this, schedulerState, schedulerStateB)) {
            try {
                T t = schedulerStateB.b;
                ScheduledExecutorService scheduledExecutorService = ((BoundedServices) t).evictor;
                BoundedServices boundedServices = (BoundedServices) t;
                boundedServices.getClass();
                c cVar = new c(boundedServices);
                long j = this.e;
                scheduledExecutorService.scheduleAtFixedRate(cVar, j, j, TimeUnit.MILLISECONDS);
                return;
            } catch (RejectedExecutionException unused) {
            }
        }
        ((BoundedServices) schedulerStateB.b).evictor.shutdownNow();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("boundedElastic");
        sb.append('(');
        if (this.d instanceof ReactorThreadFactory) {
            sb.append('\"');
            sb.append(((ReactorThreadFactory) this.d).get());
            sb.append("\",");
        }
        sb.append("maxThreads=");
        sb.append(this.a);
        sb.append(",maxTaskQueuedPerThread=");
        int i2 = this.b;
        sb.append(i2 == Integer.MAX_VALUE ? "unbounded" : Integer.valueOf(i2));
        sb.append(",ttl=");
        long j = this.e;
        if (j < 1000) {
            sb.append(j);
            sb.append("ms)");
        } else {
            sb.append(j / 1000);
            sb.append("s)");
        }
        return sb.toString();
    }

    public static final class BoundedScheduledExecutorService extends ScheduledThreadPoolExecutor implements Scannable {
        public final int a;

        public BoundedScheduledExecutorService(int i, ThreadFactory threadFactory) {
            super(1, threadFactory);
            setMaximumPoolSize(1);
            setRemoveOnCancelPolicy(true);
            if (i < 1) {
                throw new IllegalArgumentException("was expecting a non-zero positive queue capacity");
            }
            this.a = i;
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
            return super.awaitTermination(j, timeUnit);
        }

        public void b(int i) {
            int size;
            if (this.a != Integer.MAX_VALUE && (size = super.getQueue().size() + i) > this.a) {
                throw Exceptions.failWithRejected("Task capacity of bounded elastic scheduler reached while scheduling " + i + " tasks (" + size + "/" + this.a + ")");
            }
        }

        @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public synchronized void execute(Runnable runnable) {
            b(1);
            super.submit(runnable);
        }

        @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
        public synchronized <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
            b(collection.size());
            return super.invokeAll(collection);
        }

        @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
        public synchronized <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
            b(collection.size());
            return (T) super.invokeAny(collection);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            return super.isShutdown();
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            return super.isTerminated();
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (Scannable.Attr.TERMINATED == attr) {
                return Boolean.valueOf(isTerminated());
            }
            if (Scannable.Attr.BUFFERED == attr) {
                return Integer.valueOf(getQueue().size());
            }
            if (Scannable.Attr.CAPACITY == attr) {
                return Integer.valueOf(this.a);
            }
            return null;
        }

        @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
        public synchronized ScheduledFuture<?> schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            b(1);
            return super.schedule(runnable, j, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
        public synchronized ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            b(1);
            return super.scheduleAtFixedRate(runnable, j, j2, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
        public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            b(1);
            return super.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
        public void shutdown() {
            super.shutdown();
        }

        @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
        public List<Runnable> shutdownNow() {
            return super.shutdownNow();
        }

        @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
        public synchronized <T> Future<T> submit(Callable<T> callable) {
            b(1);
            return super.submit(callable);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public String toString() {
            int size = getQueue().size();
            long completedTaskCount = getCompletedTaskCount();
            String str = getActiveCount() > 0 ? "ACTIVE" : "IDLE";
            if (this.a == Integer.MAX_VALUE) {
                return "BoundedScheduledExecutorService{" + str + ", queued=" + size + "/unbounded, completed=" + completedTaskCount + AbstractJsonLexerKt.END_OBJ;
            }
            return "BoundedScheduledExecutorService{" + str + ", queued=" + size + "/" + this.a + ", completed=" + completedTaskCount + AbstractJsonLexerKt.END_OBJ;
        }

        @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
        public synchronized <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws InterruptedException {
            b(collection.size());
            return super.invokeAll(collection, j, timeUnit);
        }

        @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
        public synchronized <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            b(collection.size());
            return (T) super.invokeAny(collection, j, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
        public synchronized <V> ScheduledFuture<V> schedule(Callable<V> callable, long j, TimeUnit timeUnit) {
            b(1);
            return super.schedule(callable, j, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
        public synchronized <T> Future<T> submit(Runnable runnable, T t) {
            b(1);
            return super.submit(runnable, t);
        }

        @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
        public synchronized Future<?> submit(Runnable runnable) {
            b(1);
            return super.submit(runnable);
        }
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        BoundedState boundedStateJ = this.f.b.j();
        try {
            return Schedulers.j(boundedStateJ.b, runnable, boundedStateJ, j, timeUnit);
        } catch (RejectedExecutionException e) {
            boundedStateJ.dispose();
            throw e;
        }
    }

    public static final class BoundedServices extends AtomicInteger {
        public static final ZoneId a = ZoneId.of("UTC");
        public static final BusyStates b = new BusyStates(new BoundedState[0], false);
        public static final BusyStates c = new BusyStates(new BoundedState[0], true);
        public static final ScheduledExecutorService d;
        public static final BoundedServices e;
        public static final BoundedServices f;
        public static final BoundedState g;
        public static final AtomicLong h;
        public static final ThreadFactory i;
        public static final AtomicReferenceFieldUpdater<BoundedServices, BusyStates> j;
        volatile BusyStates busyStates;
        final Clock clock;
        final ScheduledExecutorService evictor;
        final Deque<BoundedState> idleQueue;
        final BoundedElasticScheduler parent;

        public static final class BusyStates {
            public final BoundedState[] a;
            public final boolean b;

            public BusyStates(BoundedState[] boundedStateArr, boolean z) {
                this.a = boundedStateArr;
                this.b = z;
            }
        }

        static {
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
            d = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdownNow();
            BoundedServices boundedServices = new BoundedServices();
            e = boundedServices;
            BoundedServices boundedServices2 = new BoundedServices();
            f = boundedServices2;
            boundedServices.g();
            boundedServices2.g();
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor2 = Executors.newSingleThreadScheduledExecutor();
            scheduledExecutorServiceNewSingleThreadScheduledExecutor2.shutdownNow();
            BoundedState boundedState = new BoundedState(boundedServices, scheduledExecutorServiceNewSingleThreadScheduledExecutor2) { // from class: reactor.core.scheduler.BoundedElasticScheduler.BoundedServices.1
                @Override // reactor.core.scheduler.BoundedElasticScheduler.BoundedState
                public String toString() {
                    return "CREATING BoundedState";
                }
            };
            g = boundedState;
            boundedState.d = -1;
            boundedState.c = -1L;
            h = new AtomicLong();
            i = new ThreadFactory() { // from class: reactor.core.scheduler.d
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return BoundedElasticScheduler.BoundedServices.i(runnable);
                }
            };
            j = AtomicReferenceFieldUpdater.newUpdater(BoundedServices.class, BusyStates.class, "busyStates");
        }

        private BoundedServices() {
            this.parent = null;
            this.clock = Clock.fixed(Instant.EPOCH, a);
            this.idleQueue = new ConcurrentLinkedDeque();
            this.busyStates = c;
            this.evictor = d;
        }

        public static /* synthetic */ Thread i(Runnable runnable) {
            Thread thread = new Thread(runnable, "boundedElastic-evictor-" + h.incrementAndGet());
            thread.setDaemon(true);
            return thread;
        }

        @Nullable
        public final BoundedState d() {
            BoundedState[] boundedStateArr = this.busyStates.a;
            int length = boundedStateArr.length;
            if (length == 0) {
                return null;
            }
            if (length == 1) {
                return boundedStateArr[0];
            }
            BoundedState boundedState = boundedStateArr[0];
            int i2 = Integer.MAX_VALUE;
            for (BoundedState boundedState2 : boundedStateArr) {
                int i3 = boundedState2.d;
                if (i3 < i2) {
                    boundedState = boundedState2;
                    i2 = i3;
                }
            }
            return boundedState;
        }

        public BoundedState[] g() {
            BusyStates busyStates;
            do {
                busyStates = this.busyStates;
                if (busyStates.b) {
                    return busyStates.a;
                }
            } while (!androidx.concurrent.futures.a.a(j, this, busyStates, new BusyStates(busyStates.a, true)));
            BoundedState[] boundedStateArr = busyStates.a;
            ArrayList arrayList = new ArrayList(this.idleQueue.size() + boundedStateArr.length);
            while (true) {
                BoundedState boundedStatePollLast = this.idleQueue.pollLast();
                if (boundedStatePollLast == null) {
                    Collections.addAll(arrayList, boundedStateArr);
                    return (BoundedState[]) arrayList.toArray(new BoundedState[0]);
                }
                arrayList.add(boundedStatePollLast);
            }
        }

        public void h() {
            long jMillis = this.parent.c.millis();
            for (BoundedState boundedState : new ArrayList(this.idleQueue)) {
                if (boundedState.I(jMillis, this.parent.e)) {
                    this.idleQueue.remove(boundedState);
                    decrementAndGet();
                }
            }
        }

        public BoundedState j() {
            while (this.busyStates != c) {
                int i2 = get();
                if (!this.idleQueue.isEmpty()) {
                    BoundedState boundedStatePollLast = this.idleQueue.pollLast();
                    if (boundedStatePollLast != null && boundedStatePollLast.b()) {
                        if (k(boundedStatePollLast)) {
                            return boundedStatePollLast;
                        }
                        boundedStatePollLast.H(true);
                        return g;
                    }
                } else if (i2 >= this.parent.a) {
                    BoundedState boundedStateD = d();
                    if (boundedStateD != null && boundedStateD.b()) {
                        return boundedStateD;
                    }
                } else if (compareAndSet(i2, i2 + 1)) {
                    BoundedElasticScheduler boundedElasticScheduler = this.parent;
                    BoundedState boundedState = new BoundedState(this, Schedulers.decorateExecutorService(boundedElasticScheduler, boundedElasticScheduler.J()));
                    if (boundedState.b()) {
                        if (k(boundedState)) {
                            return boundedState;
                        }
                        boundedState.H(true);
                        return g;
                    }
                } else {
                    continue;
                }
            }
            return g;
        }

        public boolean k(BoundedState boundedState) {
            BusyStates busyStates;
            BoundedState[] boundedStateArr;
            do {
                busyStates = this.busyStates;
                if (busyStates.b) {
                    return false;
                }
                BoundedState[] boundedStateArr2 = busyStates.a;
                int length = boundedStateArr2.length;
                boundedStateArr = new BoundedState[length + 1];
                System.arraycopy(boundedStateArr2, 0, boundedStateArr, 0, length);
                boundedStateArr[length] = boundedState;
            } while (!androidx.concurrent.futures.a.a(j, this, busyStates, new BusyStates(boundedStateArr, false)));
            return true;
        }

        public void l(BoundedState boundedState) {
            BusyStates busyStates;
            BusyStates busyStates2;
            do {
                busyStates = this.busyStates;
                BoundedState[] boundedStateArr = this.busyStates.a;
                int length = boundedStateArr.length;
                if (length == 0 || busyStates.b) {
                    return;
                }
                if (length != 1) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            busyStates2 = null;
                            break;
                        } else {
                            if (boundedStateArr[i2] == boundedState) {
                                BusyStates busyStates3 = new BusyStates(new BoundedState[length - 1], false);
                                System.arraycopy(boundedStateArr, 0, busyStates3.a, 0, i2);
                                System.arraycopy(boundedStateArr, i2 + 1, busyStates3.a, i2, (length - i2) - 1);
                                busyStates2 = busyStates3;
                                break;
                            }
                            i2++;
                        }
                    }
                } else {
                    if (boundedStateArr[0] != boundedState) {
                        busyStates2 = null;
                        break;
                    }
                    busyStates2 = b;
                }
                if (busyStates2 == null) {
                    return;
                }
            } while (!androidx.concurrent.futures.a.a(j, this, busyStates, busyStates2));
            this.idleQueue.add(boundedState);
            if (!this.busyStates.b) {
                return;
            }
            boundedState.H(true);
            while (true) {
                BoundedState boundedStatePollLast = this.idleQueue.pollLast();
                if (boundedStatePollLast == null) {
                    return;
                } else {
                    boundedStatePollLast.H(true);
                }
            }
        }

        public BoundedServices(BoundedElasticScheduler boundedElasticScheduler) {
            this.parent = boundedElasticScheduler;
            this.clock = boundedElasticScheduler.c;
            this.idleQueue = new ConcurrentLinkedDeque();
            this.busyStates = b;
            this.evictor = Executors.newSingleThreadScheduledExecutor(i);
        }
    }

    public BoundedElasticScheduler(int i2, int i3, ThreadFactory threadFactory, int i4) {
        this(i2, i3, threadFactory, ((long) i4) * 1000, Clock.tickSeconds(BoundedServices.a));
    }
}
