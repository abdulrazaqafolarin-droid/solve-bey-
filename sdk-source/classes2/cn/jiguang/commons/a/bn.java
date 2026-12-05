package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class bn implements Runnable {
    final /* synthetic */ bl a;

    public bn(bl blVar) {
        this.a = blVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.a.l != null) {
                if (this.a.m) {
                    this.a.f85h.a(this.a.q);
                } else {
                    this.a.e.obtainMessage(4, new bs("started")).sendToTarget();
                }
            }
            di.a("PeriodicTaskScheduler", "triggering first task immediately");
            bl.a(this.a);
        } catch (Throwable th) {
            di.b("PeriodicTaskScheduler", "err in startTaskInternal", th);
            this.a.f86i.set(false);
        }
    }
}
