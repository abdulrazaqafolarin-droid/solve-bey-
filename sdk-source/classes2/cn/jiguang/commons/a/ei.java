package cn.jiguang.commons.a;

import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ei {
    private volatile ThreadPoolExecutor a;
    private volatile ThreadPoolExecutor b;
    private volatile ThreadPoolExecutor c;
    private volatile ThreadPoolExecutor d;
    private volatile ScheduledThreadPoolExecutor e;
    private volatile ThreadPoolExecutor f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Object f133j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f134k;
    private final Object l;
    private final Object m;

    private ei() {
        this.f130g = new Object();
        this.f131h = new Object();
        this.f132i = new Object();
        this.f133j = new Object();
        this.f134k = new Object();
        this.l = new Object();
        this.m = new Object();
    }

    public static ei a() {
        return eo.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ThreadPoolExecutor c() {
        if (this.f == null || this.f.isShutdown()) {
            synchronized (this.l) {
                try {
                    if (this.f == null || this.f.isShutdown()) {
                        if (this.f != null) {
                            di.d("SdkThreadPoolManager", "bp closed,reinit");
                            this.f = null;
                        }
                        this.f = new ThreadPoolExecutor(1, 2, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(64), new em("jg_c_fb"), new ThreadPoolExecutor.AbortPolicy());
                        this.f.allowCoreThreadTimeOut(true);
                        di.a("SdkThreadPoolManager", "bp init:c=1,m=2,q=64");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f;
    }

    private ThreadPoolExecutor d() {
        if (this.a == null || this.a.isShutdown()) {
            synchronized (this.f130g) {
                try {
                    if (this.a == null || this.a.isShutdown()) {
                        if (this.a != null) {
                            di.d("SdkThreadPoolManager", "lt closed,reinit");
                            this.a = null;
                        }
                        this.a = a(new ek(1, 2, 10, 30L, "jg_c_lt", true));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.a;
    }

    private ThreadPoolExecutor e() {
        if (this.b == null || this.b.isShutdown()) {
            synchronized (this.f131h) {
                try {
                    if (this.b == null || this.b.isShutdown()) {
                        if (this.b != null) {
                            di.d("SdkThreadPoolManager", "ac closed,reinit");
                            this.b = null;
                        }
                        this.b = a(new ek(1, 2, 20, 60L, "jg_c_ac", true));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.b;
    }

    private ThreadPoolExecutor f() {
        if (this.c == null || this.c.isShutdown()) {
            synchronized (this.f132i) {
                try {
                    if (this.c == null || this.c.isShutdown()) {
                        if (this.c != null) {
                            di.d("SdkThreadPoolManager", "net closed,reinit");
                            this.c = null;
                        }
                        this.c = a(new ek(1, 2, 10, 120L, "jg_c_net", true));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.c;
    }

    private ThreadPoolExecutor g() {
        if (this.d == null || this.d.isShutdown()) {
            synchronized (this.f133j) {
                try {
                    if (this.d == null || this.d.isShutdown()) {
                        if (this.d != null) {
                            di.d("SdkThreadPoolManager", "dev closed,reinit");
                            this.d = null;
                        }
                        this.d = a(new ek(2, 3, 80, 45L, "jg_c_dev", true));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.d;
    }

    public final void b() {
        synchronized (this.m) {
            try {
                a(this.a);
                a(this.b);
                a(this.c);
                a(this.d);
                a(this.f);
                if (this.e != null) {
                    for (Runnable runnable : this.e.getQueue()) {
                        if (runnable instanceof Future) {
                            ((Future) runnable).cancel(false);
                        }
                    }
                    this.e.shutdown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ ei(byte b) {
        this();
    }

    public final ScheduledFuture<?> a(Runnable runnable, long j2) {
        return a(runnable, 25000L, TimeUnit.MILLISECONDS);
    }

    public final ScheduledFuture<?> a(Runnable runnable, long j2, TimeUnit timeUnit) {
        if (runnable == null) {
            di.d("SdkThreadPoolManager", "sc null");
            return null;
        }
        synchronized (this.m) {
            if (be.a().d()) {
                return null;
            }
            try {
                if (this.e == null || this.e.isShutdown()) {
                    synchronized (this.f134k) {
                        try {
                            if (this.e == null || this.e.isShutdown()) {
                                if (this.e != null) {
                                    di.d("SdkThreadPoolManager", "sp closed,reinit");
                                    this.e = null;
                                }
                                this.e = new ScheduledThreadPoolExecutor(2, new em("jg_c_scheduled"), new el(this, false));
                                this.e.setKeepAliveTime(30L, TimeUnit.SECONDS);
                                this.e.allowCoreThreadTimeOut(true);
                                this.e.setRemoveOnCancelPolicy(true);
                                this.e.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
                                di.a("SdkThreadPoolManager", "sp init:c=2,ka=30");
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (this.e == null) {
                    di.d("SdkThreadPoolManager", "sp null");
                    return null;
                }
                return this.e.schedule(runnable, j2, timeUnit);
            } catch (Throwable th2) {
                di.b("SdkThreadPoolManager", "sc err:" + runnable.getClass().getSimpleName(), th2);
                return null;
            }
        }
    }

    private ThreadPoolExecutor a(ek ekVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(ekVar.a, ekVar.b, ekVar.d, TimeUnit.SECONDS, new LinkedBlockingQueue(ekVar.c), new em(ekVar.e), new el(this, true));
        if (ekVar.f) {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }
        di.a("SdkThreadPoolManager", "p init:" + ekVar.e + ",c=" + ekVar.a + ",m=" + ekVar.b + ",q=" + ekVar.c);
        return threadPoolExecutor;
    }

    private static void a(ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor != null) {
            threadPoolExecutor.getQueue().clear();
            threadPoolExecutor.shutdown();
        }
    }

    public final boolean a(Runnable runnable) {
        return a(runnable, ep.LIGHT_TASK);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0031 A[Catch: all -> 0x0036, RejectedExecutionException -> 0x007f, TryCatch #3 {RejectedExecutionException -> 0x007f, all -> 0x0036, blocks: (B:14:0x001d, B:25:0x0038, B:29:0x0048, B:32:0x005d, B:26:0x003d, B:27:0x0042, B:22:0x0031), top: B:44:0x001d, outer: #2 }] */
    public final boolean a(Runnable runnable, ep epVar) {
        ThreadPoolExecutor threadPoolExecutorD;
        if (runnable == null) {
            di.d("SdkThreadPoolManager", "ex null");
            return false;
        }
        synchronized (this.m) {
            if (be.a().d()) {
                return false;
            }
            try {
                int i2 = ej.a[epVar.ordinal()];
                if (i2 == 1) {
                    threadPoolExecutorD = d();
                } else if (i2 == 2) {
                    threadPoolExecutorD = e();
                } else if (i2 == 3) {
                    threadPoolExecutorD = f();
                } else if (i2 != 4) {
                    threadPoolExecutorD = d();
                } else {
                    threadPoolExecutorD = g();
                }
                if (threadPoolExecutorD != null) {
                    threadPoolExecutorD.execute(runnable);
                    return true;
                }
                di.d("SdkThreadPoolManager", "p null,t=" + epVar);
                return false;
            } catch (RejectedExecutionException unused) {
                di.d("SdkThreadPoolManager", "ex rj:" + runnable.getClass().getSimpleName());
                return false;
            } catch (Throwable th) {
                di.b("SdkThreadPoolManager", "ex err:" + runnable.getClass().getSimpleName(), th);
                return false;
            }
        }
    }
}
