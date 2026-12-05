package com.applovin.impl;

import androidx.media3.exoplayer.ExoPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d6 {
    private static final ExecutorService r = Executors.newFixedThreadPool(4);
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.o b;
    private final ScheduledThreadPoolExecutor c;
    private final ScheduledThreadPoolExecutor d;
    private final ScheduledThreadPoolExecutor e;
    private final ScheduledThreadPoolExecutor f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f768g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f769h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ScheduledThreadPoolExecutor f770i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ExecutorService f772k;
    private ExecutorService l;
    private boolean o;
    private boolean p;
    private final boolean q;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f771j = new HashMap();
    private final List m = new ArrayList(5);
    private final Object n = new Object();

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.CORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.CACHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.MEDIATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.TIMEOUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum b {
        CORE,
        CACHING,
        MEDIATION,
        TIMEOUT,
        OTHER
    }

    public static class c extends e {
        private final long f;

        public c(com.applovin.impl.sdk.k kVar, i5 i5Var, b bVar, long j2) {
            super(kVar, i5Var, bVar);
            this.f = j2;
        }
    }

    public class d implements ThreadFactory {
        private final String a;

        public class a implements Thread.UncaughtExceptionHandler {
            public a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                com.applovin.impl.sdk.o unused = d6.this.b;
                if (com.applovin.impl.sdk.o.a()) {
                    d6.this.b.a("TaskManager", "Caught unhandled exception", th);
                }
            }
        }

        public d(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:" + this.a);
            thread.setDaemon(true);
            thread.setPriority(((Integer) d6.this.a.a(x4.Q)).intValue());
            thread.setUncaughtExceptionHandler(new a());
            return thread;
        }
    }

    public static class e implements Runnable {
        private final com.applovin.impl.sdk.k a;
        private final String b;
        private final com.applovin.impl.sdk.o c;
        protected final i5 d;
        protected final b e;

        public e(com.applovin.impl.sdk.k kVar, i5 i5Var, b bVar) {
            this.a = kVar;
            this.c = kVar.O();
            this.b = i5Var.c();
            this.d = i5Var;
            this.e = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                o0.a();
                if (!this.a.E0() || this.d.d()) {
                    ScheduledFuture scheduledFutureB = this.d.b(Thread.currentThread(), ((Long) this.a.a(x4.v)).longValue());
                    this.d.run();
                    if (scheduledFutureB != null) {
                        scheduledFutureB.cancel(false);
                    }
                } else {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.d(this.b, "Task re-scheduled...");
                    }
                    this.a.q0().a(this.d, this.e, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                }
                if (com.applovin.impl.sdk.o.a()) {
                    this.c.d(this.b, this.e + " queue finished task " + this.d.c());
                }
            } catch (Throwable th) {
                try {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.a(this.b, "Task failed execution", th);
                    }
                    this.d.a(th);
                } finally {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.d(this.b, this.e + " queue finished task " + this.d.c());
                    }
                }
            }
        }
    }

    public d6(com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.b = kVar.O();
        this.p = ((Boolean) kVar.a(x4.T)).booleanValue();
        this.q = ((Boolean) kVar.a(x4.S6)).booleanValue();
        this.c = b("auxiliary_operations", ((Integer) kVar.a(x4.O)).intValue());
        this.d = b("shared_thread_pool", ((Integer) kVar.a(x4.N)).intValue());
        this.e = b("core", ((Integer) kVar.a(x4.U)).intValue());
        this.f768g = b("caching", ((Integer) kVar.a(x4.V)).intValue());
        this.f769h = b("mediation", ((Integer) kVar.a(x4.W)).intValue());
        this.f = b("timeout", ((Integer) kVar.a(x4.X)).intValue());
        this.f770i = b("other", ((Integer) kVar.a(x4.Y)).intValue());
        if (((Boolean) kVar.a(x4.I0)).booleanValue() && ((Boolean) kVar.a(x4.J0)).booleanValue()) {
            this.f772k = Executors.newFixedThreadPool(((Integer) kVar.a(x4.K0)).intValue(), new d("com.applovin.sdk.caching.shared"));
            this.l = Executors.newFixedThreadPool(((Integer) kVar.a(x4.L0)).intValue(), new d("com.applovin.sdk.caching.html.shared"));
        }
    }

    public Executor c() {
        return this.p ? this.e : this.d;
    }

    public ExecutorService d() {
        return this.l;
    }

    public boolean e() {
        return (a() == null || d() == null) ? false : true;
    }

    public boolean f() {
        return this.o;
    }

    public void g() {
        synchronized (this.n) {
            try {
                this.o = true;
                for (e eVar : this.m) {
                    if (this.q) {
                        c cVar = (c) eVar;
                        a(cVar.d, cVar.e, cVar.f);
                    } else {
                        a(eVar.d, eVar.e);
                    }
                }
                this.m.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h() {
        synchronized (this.n) {
            this.o = false;
        }
    }

    public ExecutorService a() {
        return this.f772k;
    }

    public ScheduledFuture b(i5 i5Var, b bVar, long j2) {
        if (this.p) {
            return a(new e(this.a, i5Var, bVar)).schedule(i5Var, j2, TimeUnit.MILLISECONDS);
        }
        return this.c.schedule(i5Var, j2, TimeUnit.MILLISECONDS);
    }

    public void a(i5 i5Var, b bVar) {
        a(i5Var, bVar, 0L);
    }

    public void a(i5 i5Var, b bVar, long j2) {
        a(i5Var, bVar, j2, false);
    }

    public void a(i5 i5Var, b bVar, long j2, boolean z) {
        e eVar;
        if (i5Var == null) {
            throw new IllegalArgumentException("No task specified");
        }
        if (j2 >= 0) {
            if (this.q) {
                eVar = new c(this.a, i5Var, bVar, j2);
            } else {
                eVar = new e(this.a, i5Var, bVar);
            }
            if (!b(eVar)) {
                a(eVar, j2, z);
                return;
            } else {
                if (com.applovin.impl.sdk.o.a()) {
                    this.b.d(i5Var.c(), "Task execution delayed until after init");
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException("Invalid delay (millis) specified: " + j2);
    }

    public ExecutorService b() {
        return this.p ? this.f768g : r;
    }

    private boolean b(e eVar) {
        if (eVar.d.d()) {
            return false;
        }
        synchronized (this.n) {
            try {
                if (this.o) {
                    return false;
                }
                this.m.add(eVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(Runnable runnable, b bVar) {
        if (this.p) {
            com.applovin.impl.sdk.k kVar = this.a;
            e eVar = new e(kVar, new r6(kVar, "auxiliaryOperation", runnable), bVar);
            a(eVar).submit(eVar);
            return;
        }
        this.c.submit(runnable);
    }

    private ScheduledThreadPoolExecutor b(String str, int i2) {
        return new ScheduledThreadPoolExecutor(i2, new d(str));
    }

    public Executor a(final String str) {
        return new Executor() { // from class: com.applovin.impl.p9
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.a.a(str, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Runnable runnable) {
        a(new r6(this.a, str, runnable));
    }

    public void a(i5 i5Var) {
        if (i5Var != null) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.p ? this.e : this.d;
            try {
                if (n7.i()) {
                    scheduledThreadPoolExecutor.submit(new e(this.a, i5Var, b.CORE));
                    return;
                }
                ScheduledFuture scheduledFutureB = i5Var.b(Thread.currentThread(), ((Long) this.a.a(x4.v)).longValue());
                i5Var.run();
                if (scheduledFutureB != null) {
                    scheduledFutureB.cancel(false);
                    return;
                }
                return;
            } catch (Throwable th) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.b.a(i5Var.c(), "Task failed execution", th);
                }
                i5Var.a(th);
                return;
            }
        }
        throw new IllegalArgumentException("No task specified");
    }

    public void a(i5 i5Var, k3 k3Var) {
        String strB = k3Var.b();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = (ScheduledThreadPoolExecutor) this.f771j.get(strB);
        if (scheduledThreadPoolExecutorB == null) {
            scheduledThreadPoolExecutorB = b(strB, 1);
            this.f771j.put(strB, scheduledThreadPoolExecutorB);
        }
        scheduledThreadPoolExecutorB.submit(new e(this.a, i5Var, b.MEDIATION));
    }

    private void a(final e eVar, long j2, boolean z) {
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutorA = this.p ? a(eVar) : this.d;
        if (j2 <= 0) {
            scheduledThreadPoolExecutorA.submit(eVar);
        } else if (z) {
            g0.a(j2, this.a, new Runnable() { // from class: com.applovin.impl.o9
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledThreadPoolExecutorA.execute(eVar);
                }
            });
        } else {
            scheduledThreadPoolExecutorA.schedule(eVar, j2, TimeUnit.MILLISECONDS);
        }
    }

    private ScheduledThreadPoolExecutor a(e eVar) {
        int i2 = a.a[eVar.e.ordinal()];
        if (i2 == 1) {
            return this.e;
        }
        if (i2 == 2) {
            return this.f768g;
        }
        if (i2 == 3) {
            return this.f769h;
        }
        if (i2 != 4) {
            return this.f770i;
        }
        return this.f;
    }

    public ExecutorService a(String str, int i2) {
        return Executors.newFixedThreadPool(i2, new d(str));
    }

    public List a(List list, ExecutorService executorService) {
        try {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.a("TaskManager", "Awaiting " + list.size() + " tasks...");
            }
            return executorService.invokeAll(list);
        } catch (Throwable th) {
            if (!com.applovin.impl.sdk.o.a()) {
                return null;
            }
            this.b.a("TaskManager", "Awaiting tasks were interrupted", th);
            return null;
        }
    }
}
