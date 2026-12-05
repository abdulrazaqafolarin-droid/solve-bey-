package cn.jiguang.commons.a;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class bg {
    private final AtomicReference<bk> a;
    private volatile long b;
    private volatile bl c;

    private bg() {
        this.a = new AtomicReference<>(bk.STOPPED);
        this.b = 285000L;
        this.c = f();
        a(this.c);
        di.a("DataCollectionScheduler", "datacollectionscheduler initialized:285000ms");
    }

    public static bg a() {
        return bj.a;
    }

    private bl f() {
        return new bl(this.b, false);
    }

    public final synchronized void b() {
        try {
            if (be.a().d()) {
                return;
            }
            if (this.c == null) {
                this.c = f();
                a(this.c);
            }
            bk bkVar = this.a.get();
            bk bkVar2 = bk.RUNNING;
            if (bkVar == bkVar2) {
                di.a("DataCollectionScheduler", "data collection scheduler already running");
            } else if (!androidx.camera.view.q.a(this.a, bkVar, bkVar2)) {
                di.a("DataCollectionScheduler", "failed to start scheduler, state changed");
            } else {
                di.a("DataCollectionScheduler", "starting data collection scheduler");
                this.c.a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        if (this.c == null) {
            this.a.set(bk.STOPPED);
            return;
        }
        bk bkVar = this.a.get();
        bk bkVar2 = bk.STOPPED;
        if (bkVar == bkVar2) {
            di.a("DataCollectionScheduler", "data collection scheduler already stopped");
        } else if (!androidx.camera.view.q.a(this.a, bkVar, bkVar2)) {
            di.a("DataCollectionScheduler", "failed to stop scheduler, state changed");
        } else {
            di.a("DataCollectionScheduler", "stopping data collection scheduler");
            this.c.b();
        }
    }

    public final synchronized void d() {
        bl blVar = this.c;
        this.c = null;
        this.a.set(bk.STOPPED);
        if (blVar != null) {
            blVar.d();
        }
    }

    public final boolean e() {
        return this.a.get() == bk.RUNNING;
    }

    public /* synthetic */ bg(byte b) {
        this();
    }

    public static /* synthetic */ void a(bg bgVar) {
        di.a("DataCollectionScheduler", "performing scheduled task");
        try {
            ap.e().a((ai) new bi(bgVar, new AtomicBoolean(false)));
        } catch (Throwable th) {
            di.b("DataCollectionScheduler", "error in scheduled task:" + th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void c(bl blVar) {
        if (this.c == blVar && !blVar.c()) {
            di.a("DataCollectionScheduler", "data collection scheduler stopped");
            a(bk.STOPPED);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(bl blVar) {
        if (this.c == blVar && !be.a().d() && blVar.c()) {
            di.a("DataCollectionScheduler", "data collection scheduler started");
            a(bk.RUNNING);
        }
    }

    private void a(bk bkVar) {
        bk andSet = this.a.getAndSet(bkVar);
        if (andSet != bkVar) {
            di.a("DataCollectionScheduler", "scheduler state changed:" + andSet + " to " + bkVar);
        }
    }

    private void a(bl blVar) {
        blVar.a(new bh(this, blVar));
    }
}
