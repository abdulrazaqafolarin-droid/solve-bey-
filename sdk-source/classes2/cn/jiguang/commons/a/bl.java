package cn.jiguang.commons.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.work.WorkRequest;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class bl {
    private final AtomicLong a;
    private final AtomicLong b;
    private final AtomicLong c;
    private final AtomicLong d;
    private final Handler e;
    private final Handler f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HandlerThread f84g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ei f85h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f86i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicBoolean f87j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile long f88k;
    private volatile bv l;
    private volatile boolean m;
    private final Runnable n;
    private final Runnable o;
    private final Runnable p;
    private final Runnable q;
    private final Runnable r;
    private final bu s;
    private final bt t;

    public bl() {
        this(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, false);
    }

    public final void a() {
        if (this.f87j.compareAndSet(false, true)) {
            this.e.sendEmptyMessage(2);
        }
    }

    public final boolean c() {
        return this.f87j.get();
    }

    public bl(long j2, boolean z) {
        String str;
        this.a = new AtomicLong(0L);
        this.b = new AtomicLong(0L);
        this.c = new AtomicLong(0L);
        this.d = new AtomicLong(0L);
        this.n = new bm(this);
        this.o = new bn(this);
        this.p = new bo(this);
        this.q = new bp(this);
        this.r = new bq(this);
        byte b = 0;
        this.s = new bu(this, b);
        this.t = new bt(this, b);
        long j3 = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        if (j2 >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            j3 = 300000;
            str = j2 > 300000 ? "task interval too large, using maximum: 300000" : "task interval too small, using minimum: 30000";
            this.f88k = j2;
            this.m = false;
            this.f86i = new AtomicBoolean(false);
            this.f87j = new AtomicBoolean(false);
            this.e = new br(this, Looper.getMainLooper());
            HandlerThread handlerThread = new HandlerThread("jg_c_hrt");
            handlerThread.setPriority(5);
            handlerThread.start();
            this.f84g = handlerThread;
            this.f = new Handler(handlerThread.getLooper());
            this.f85h = ei.a();
            di.a("PeriodicTaskScheduler", "periodic task scheduler initialized with interval: " + this.f88k + "ms");
        }
        di.d("PeriodicTaskScheduler", str);
        j2 = j3;
        this.f88k = j2;
        this.m = false;
        this.f86i = new AtomicBoolean(false);
        this.f87j = new AtomicBoolean(false);
        this.e = new br(this, Looper.getMainLooper());
        HandlerThread handlerThread2 = new HandlerThread("jg_c_hrt");
        handlerThread2.setPriority(5);
        handlerThread2.start();
        this.f84g = handlerThread2;
        this.f = new Handler(handlerThread2.getLooper());
        this.f85h = ei.a();
        di.a("PeriodicTaskScheduler", "periodic task scheduler initialized with interval: " + this.f88k + "ms");
    }

    private void e() {
        if (!this.f86i.get() || !this.f84g.isAlive()) {
            di.a("PeriodicTaskScheduler", "task scheduler not running or background thread dead, skipping next task");
            return;
        }
        di.a("PeriodicTaskScheduler", "scheduling next task in " + this.f88k + "ms");
        this.f.postDelayed(this.n, this.f88k);
    }

    public final void a(bh bhVar) {
        this.l = bhVar;
    }

    public final void b() {
        if (this.f87j.compareAndSet(true, false)) {
            this.e.sendEmptyMessage(3);
        }
    }

    public final void d() {
        di.a("PeriodicTaskScheduler", "releasing periodic task scheduler resources");
        b();
        this.f87j.set(false);
        this.f86i.set(false);
        this.a.set(0L);
        this.c.set(0L);
        this.d.set(0L);
        this.b.set(0L);
        Handler handler = this.e;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.f;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.f84g;
        if (handlerThread != null && handlerThread.isAlive()) {
            this.f84g.quitSafely();
        }
        di.a("PeriodicTaskScheduler", "periodic task scheduler resources released");
    }

    public static /* synthetic */ void a(bl blVar) {
        if (!blVar.f86i.get()) {
            di.a("PeriodicTaskScheduler", "task scheduler not running, skipping task");
            return;
        }
        if (!blVar.f84g.isAlive()) {
            di.e("PeriodicTaskScheduler", "background thread is not alive: " + blVar.f84g.getState());
            blVar.d.incrementAndGet();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            blVar.a.incrementAndGet();
            blVar.b.set(jCurrentTimeMillis2);
            di.a("PeriodicTaskScheduler", "task triggered at: " + jCurrentTimeMillis2 + ", task count: " + blVar.a.get());
            if (blVar.l == null) {
                di.a("PeriodicTaskScheduler", "no task callback set");
            } else if (blVar.m) {
                blVar.s.a(jCurrentTimeMillis2);
                blVar.f85h.a(blVar.s);
            } else {
                di.a("PeriodicTaskScheduler", "sending task callback to main thread");
                blVar.e.obtainMessage(4, new bs("task", jCurrentTimeMillis2)).sendToTarget();
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            blVar.c.addAndGet(jCurrentTimeMillis3);
            di.a("PeriodicTaskScheduler", "task execution completed in " + jCurrentTimeMillis3 + "ms");
            blVar.e();
        } catch (Throwable th) {
            try {
                di.b("PeriodicTaskScheduler", "err in task handling", th);
                blVar.d.incrementAndGet();
                if (blVar.l != null) {
                    String str = "Task error: " + th.getMessage();
                    if (blVar.m) {
                        blVar.t.a(str);
                        blVar.f85h.a(blVar.t);
                    } else {
                        blVar.e.obtainMessage(4, new bs("error", str)).sendToTarget();
                    }
                }
            } finally {
                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                blVar.c.addAndGet(jCurrentTimeMillis4);
                di.a("PeriodicTaskScheduler", "task execution completed in " + jCurrentTimeMillis4 + "ms");
                blVar.e();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* synthetic */ void a(bl blVar, Message message) {
        Handler handler;
        Runnable runnable;
        bs bsVar;
        try {
            int i2 = message.what;
            byte b = 0;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4 || blVar.l == null || (bsVar = (bs) message.obj) == null) {
                        return;
                    }
                    try {
                        String str = bsVar.a;
                        switch (str.hashCode()) {
                            case -1897185151:
                                if (!str.equals("started")) {
                                    b = -1;
                                } else {
                                    b = 1;
                                }
                                break;
                            case -1884319283:
                                if (!str.equals("stopped")) {
                                    b = -1;
                                } else {
                                    b = 2;
                                }
                                break;
                            case 3552645:
                                if (!str.equals("task")) {
                                    b = -1;
                                }
                                break;
                            case 96784904:
                                if (!str.equals("error")) {
                                    b = -1;
                                } else {
                                    b = 3;
                                }
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        if (b == 0) {
                            blVar.l.a();
                            return;
                        }
                        if (b == 1) {
                            blVar.l.b();
                            return;
                        } else if (b == 2) {
                            blVar.l.c();
                            return;
                        } else {
                            if (b != 3) {
                                return;
                            }
                            blVar.l.a(bsVar.c);
                            return;
                        }
                    } catch (Throwable th) {
                        di.b("PeriodicTaskScheduler", "err in main thread cb: " + th.getMessage(), th);
                        blVar.d.incrementAndGet();
                        return;
                    }
                }
                if (!blVar.f86i.compareAndSet(true, false)) {
                    return;
                }
                di.a("PeriodicTaskScheduler", "task scheduler stopped");
                handler = blVar.f;
                runnable = blVar.p;
            } else {
                if (!blVar.f86i.compareAndSet(false, true)) {
                    return;
                }
                di.a("PeriodicTaskScheduler", "task scheduler started with interval: " + blVar.f88k + "ms");
                handler = blVar.f;
                runnable = blVar.o;
            }
            handler.post(runnable);
        } catch (Throwable th2) {
            di.b("PeriodicTaskScheduler", "err handling main thread msg: " + th2.getMessage(), th2);
        }
    }
}
