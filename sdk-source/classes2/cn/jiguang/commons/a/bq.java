package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class bq implements Runnable {
    final /* synthetic */ bl a;

    public bq(bl blVar) {
        this.a = blVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.a.l != null) {
                this.a.l.c();
            }
        } catch (Throwable th) {
            di.b("PeriodicTaskScheduler", "err in stopped callback", th);
        }
    }
}
