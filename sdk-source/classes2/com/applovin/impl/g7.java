package com.applovin.impl;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class g7 {
    private final com.applovin.impl.sdk.k a;
    private Timer b;
    private long c;
    private long d;
    private long e;
    private boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f824i = new Object();

    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                g7.this.f822g.run();
                synchronized (g7.this.f824i) {
                    try {
                        if (g7.this.f) {
                            g7.this.c = System.currentTimeMillis();
                            g7 g7Var = g7.this;
                            g7Var.d = g7Var.e;
                        } else {
                            g7.this.b = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    if (g7.this.a != null) {
                        g7.this.a.O();
                        if (com.applovin.impl.sdk.o.a()) {
                            g7.this.a.O().a("Timer", "Encountered error while executing timed task", th2);
                        }
                        g7.this.a.D().a("Timer", "executingTimedTask", th2);
                    }
                    synchronized (g7.this.f824i) {
                        try {
                            if (g7.this.f) {
                                g7.this.c = System.currentTimeMillis();
                                g7 g7Var2 = g7.this;
                                g7Var2.d = g7Var2.e;
                            } else {
                                g7.this.b = null;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    synchronized (g7.this.f824i) {
                        try {
                            if (g7.this.f) {
                                g7.this.c = System.currentTimeMillis();
                                g7 g7Var3 = g7.this;
                                g7Var3.d = g7Var3.e;
                            } else {
                                g7.this.b = null;
                            }
                            throw th4;
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
            }
        }
    }

    private g7(com.applovin.impl.sdk.k kVar, Runnable runnable) {
        this.a = kVar;
        this.f822g = runnable;
    }

    public long c() {
        if (this.b == null) {
            return this.d - this.f823h;
        }
        return this.d - (System.currentTimeMillis() - this.c);
    }

    public void d() {
        synchronized (this.f824i) {
            Timer timer = this.b;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.f823h = Math.max(1L, System.currentTimeMillis() - this.c);
                    this.b = null;
                } catch (Throwable th) {
                    try {
                        com.applovin.impl.sdk.k kVar = this.a;
                        if (kVar != null) {
                            kVar.O();
                            if (com.applovin.impl.sdk.o.a()) {
                                this.a.O();
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.a.O().a("Timer", "Encountered error while pausing timer", th);
                                }
                            }
                        }
                        this.b = null;
                    } catch (Throwable th2) {
                        this.b = null;
                        throw th2;
                    }
                }
            }
        }
    }

    public void e() {
        synchronized (this.f824i) {
            long j2 = this.f823h;
            if (j2 > 0) {
                try {
                    long j3 = this.d - j2;
                    this.d = j3;
                    if (j3 < 0) {
                        this.d = 0L;
                    }
                    this.b = new Timer();
                    a(b(), this.d, this.f, this.e);
                    this.c = System.currentTimeMillis();
                    this.f823h = 0L;
                } catch (Throwable th) {
                    try {
                        com.applovin.impl.sdk.k kVar = this.a;
                        if (kVar != null) {
                            kVar.O();
                            if (com.applovin.impl.sdk.o.a()) {
                                this.a.O();
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.a.O().a("Timer", "Encountered error while resuming timer", th);
                                }
                            }
                        }
                        this.f823h = 0L;
                    } catch (Throwable th2) {
                        this.f823h = 0L;
                        throw th2;
                    }
                }
            }
        }
    }

    private TimerTask b() {
        return new a();
    }

    public static g7 a(long j2, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        return a(j2, false, kVar, runnable);
    }

    public static g7 a(long j2, boolean z, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        if (j2 < 0) {
            throw new IllegalArgumentException("Cannot create a scheduled timer. Invalid fire time passed in: " + j2 + ".");
        }
        if (runnable != null) {
            g7 g7Var = new g7(kVar, runnable);
            g7Var.c = System.currentTimeMillis();
            g7Var.d = j2;
            g7Var.f = z;
            g7Var.e = j2;
            try {
                g7Var.b = new Timer();
                g7Var.a(g7Var.b(), j2, z, g7Var.e);
            } catch (OutOfMemoryError e) {
                kVar.O();
                if (com.applovin.impl.sdk.o.a()) {
                    kVar.O().a("Timer", "Failed to create timer due to OOM error", e);
                }
            }
            return g7Var;
        }
        throw new IllegalArgumentException("Cannot create a scheduled timer. Runnable is null.");
    }

    public void a() {
        synchronized (this.f824i) {
            Timer timer = this.b;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.b = null;
                } catch (Throwable th) {
                    try {
                        com.applovin.impl.sdk.k kVar = this.a;
                        if (kVar != null) {
                            kVar.O();
                            if (com.applovin.impl.sdk.o.a()) {
                                this.a.O();
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.a.O().a("Timer", "Encountered error while cancelling timer", th);
                                }
                            }
                        }
                        this.b = null;
                    } catch (Throwable th2) {
                        this.b = null;
                        this.f823h = 0L;
                        throw th2;
                    }
                }
                this.f823h = 0L;
            }
        }
    }

    private void a(TimerTask timerTask, long j2, boolean z, long j3) {
        if (z) {
            this.b.schedule(timerTask, j2, j3);
        } else {
            this.b.schedule(timerTask, j2);
        }
    }
}
