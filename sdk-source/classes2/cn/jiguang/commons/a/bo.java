package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class bo implements Runnable {
    final /* synthetic */ bl a;

    public bo(bl blVar) {
        this.a = blVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.a.l != null) {
                if (this.a.m) {
                    this.a.f85h.a(this.a.r);
                } else {
                    this.a.e.obtainMessage(4, new bs("stopped")).sendToTarget();
                }
            }
            this.a.f.removeCallbacksAndMessages(null);
        } catch (Throwable th) {
            di.b("PeriodicTaskScheduler", "err in stopTaskInternal", th);
        }
    }
}
