package cn.jiguang.commons.a;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ef implements Runnable {
    final /* synthetic */ ec a;

    public ef(ec ecVar) {
        this.a = ecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.f129k) {
            ec.a(this.a, (ScheduledFuture) null);
        }
        if (this.a.l.compareAndSet(false, true)) {
            ei.a().a(this.a.p, ep.DEVICE_INFO);
        }
    }
}
