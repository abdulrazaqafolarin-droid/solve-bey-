package reactor.core.scheduler;

import java.util.ArrayList;
import java.util.Deque;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.stream.Stream;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ElasticScheduler implements Scheduler, Scannable {
    public static final AtomicLong g = new AtomicLong();
    public static final ThreadFactory h = new ThreadFactory() { // from class: reactor.core.scheduler.h
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return ElasticScheduler.K(runnable);
        }
    };
    public static final CachedService i = new CachedService(null);
    public final ThreadFactory a;
    public final int b;
    public final Deque<ScheduledExecutorServiceExpiry> c;
    public final Queue<CachedService> d;
    public ScheduledExecutorService e;
    public volatile boolean f;

    public static final class CachedService implements Disposable, Scannable {
        public final ElasticScheduler a;
        public final ScheduledExecutorService b;

        public CachedService(@Nullable ElasticScheduler elasticScheduler) {
            this.a = elasticScheduler;
            if (elasticScheduler != null) {
                this.b = Schedulers.decorateExecutorService(elasticScheduler, elasticScheduler.H());
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
            this.b = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.shutdownNow();
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            if (this.b == null || this == ElasticScheduler.i || this.a.f) {
                return;
            }
            ScheduledExecutorServiceExpiry scheduledExecutorServiceExpiry = new ScheduledExecutorServiceExpiry(this, System.currentTimeMillis() + (((long) this.a.b) * 1000));
            this.a.c.offerLast(scheduledExecutorServiceExpiry);
            if (this.a.f && this.a.c.remove(scheduledExecutorServiceExpiry)) {
                this.b.shutdownNow();
            }
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            Integer num;
            if (attr == Scannable.Attr.NAME) {
                return this.a.scanUnsafe(attr);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.a;
            }
            if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(isDisposed());
            }
            if (attr == Scannable.Attr.CAPACITY && ((num = (Integer) Schedulers.s(this.b, attr)) == null || num.intValue() == -1)) {
                return 1;
            }
            return Schedulers.s(this.b, attr);
        }
    }

    public static final class ElasticWorker extends AtomicBoolean implements Scheduler.Worker, Scannable {
        final CachedService cached;
        final Disposable.Composite tasks = Disposables.composite();

        public ElasticWorker(CachedService cachedService) {
            this.cached = cachedService;
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.tasks.dispose();
                this.cached.dispose();
            }
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return this.tasks.isDisposed();
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(isDisposed());
            }
            if (attr != Scannable.Attr.NAME) {
                return attr == Scannable.Attr.PARENT ? this.cached.a : this.cached.scanUnsafe(attr);
            }
            return this.cached.scanUnsafe(attr) + ".worker";
        }

        @Override // reactor.core.scheduler.Scheduler.Worker
        public Disposable schedule(Runnable runnable) {
            return Schedulers.t(this.cached.b, this.tasks, runnable, 0L, TimeUnit.MILLISECONDS);
        }

        @Override // reactor.core.scheduler.Scheduler.Worker
        public Disposable schedulePeriodically(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            return Schedulers.u(this.cached.b, this.tasks, runnable, j, j2, timeUnit);
        }

        @Override // reactor.core.scheduler.Scheduler.Worker
        public Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            return Schedulers.t(this.cached.b, this.tasks, runnable, j, timeUnit);
        }
    }

    public static final class ScheduledExecutorServiceExpiry {
        public final CachedService a;
        public final long b;

        public ScheduledExecutorServiceExpiry(CachedService cachedService, long j) {
            this.a = cachedService;
            this.b = j;
        }
    }

    public ElasticScheduler(ThreadFactory threadFactory, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("ttlSeconds must be positive, was: " + i2);
        }
        this.b = i2;
        this.a = threadFactory;
        this.c = new ConcurrentLinkedDeque();
        this.d = new ConcurrentLinkedQueue();
        this.f = true;
    }

    public static /* synthetic */ Thread K(Runnable runnable) {
        Thread thread = new Thread(runnable, "elastic-evictor-" + g.incrementAndGet());
        thread.setDaemon(true);
        return thread;
    }

    public ScheduledExecutorService H() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, this.a);
        scheduledThreadPoolExecutor.setMaximumPoolSize(1);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        return scheduledThreadPoolExecutor;
    }

    public void I() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (ScheduledExecutorServiceExpiry scheduledExecutorServiceExpiry : new ArrayList(this.c)) {
            if (scheduledExecutorServiceExpiry.b < jCurrentTimeMillis && this.c.remove(scheduledExecutorServiceExpiry)) {
                scheduledExecutorServiceExpiry.a.b.shutdownNow();
                this.d.remove(scheduledExecutorServiceExpiry.a);
            }
        }
    }

    public CachedService L() {
        if (this.f) {
            return i;
        }
        ScheduledExecutorServiceExpiry scheduledExecutorServiceExpiryPollLast = this.c.pollLast();
        if (scheduledExecutorServiceExpiryPollLast != null) {
            return scheduledExecutorServiceExpiryPollLast.a;
        }
        CachedService cachedService = new CachedService(this);
        this.d.offer(cachedService);
        if (!this.f) {
            return cachedService;
        }
        this.d.remove(cachedService);
        return i;
    }

    @Override // reactor.core.scheduler.Scheduler
    public Scheduler.Worker createWorker() {
        return new ElasticWorker(L());
    }

    @Override // reactor.core.scheduler.Scheduler, reactor.core.Disposable
    public void dispose() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.e.shutdownNow();
        this.c.clear();
        while (true) {
            CachedService cachedServicePoll = this.d.poll();
            if (cachedServicePoll == null) {
                return;
            } else {
                cachedServicePoll.b.shutdownNow();
            }
        }
    }

    @Override // reactor.core.scheduler.Scheduler
    public void init() {
        if (this.e != null && isDisposed()) {
            throw new IllegalStateException("Initializing a disposed scheduler is not permitted");
        }
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(h);
        this.e = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        f fVar = new f(this);
        int i2 = this.b;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(fVar, i2, i2, TimeUnit.SECONDS);
        this.f = false;
    }

    @Override // reactor.core.Scannable
    public Stream<? extends Scannable> inners() {
        return this.c.stream().map(new Function() { // from class: reactor.core.scheduler.g
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ElasticScheduler.ScheduledExecutorServiceExpiry) obj).a;
            }
        });
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        return this.f;
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(isDisposed());
        }
        if (attr == Scannable.Attr.CAPACITY) {
            return Integer.MAX_VALUE;
        }
        if (attr == Scannable.Attr.BUFFERED) {
            return Integer.valueOf(this.c.size());
        }
        if (attr == Scannable.Attr.NAME) {
            return toString();
        }
        return null;
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedule(Runnable runnable) {
        CachedService cachedServiceL = L();
        return Schedulers.j(cachedServiceL.b, runnable, cachedServiceL, 0L, TimeUnit.MILLISECONDS);
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedulePeriodically(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        CachedService cachedServiceL = L();
        return Disposables.composite(Schedulers.k(cachedServiceL.b, runnable, j, j2, timeUnit), cachedServiceL);
    }

    @Override // reactor.core.scheduler.Scheduler
    public void start() {
        if (this.f) {
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(h);
            this.e = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
            f fVar = new f(this);
            int i2 = this.b;
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(fVar, i2, i2, TimeUnit.SECONDS);
            this.f = false;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("elastic");
        sb.append('(');
        if (this.a instanceof ReactorThreadFactory) {
            sb.append('\"');
            sb.append(((ReactorThreadFactory) this.a).get());
            sb.append('\"');
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // reactor.core.scheduler.Scheduler
    public Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        CachedService cachedServiceL = L();
        return Schedulers.j(cachedServiceL.b, runnable, cachedServiceL, j, timeUnit);
    }
}
