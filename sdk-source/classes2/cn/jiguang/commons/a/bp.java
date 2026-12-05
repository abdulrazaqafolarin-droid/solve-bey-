package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class bp implements Runnable {
    final /* synthetic */ bl a;

    public bp(bl blVar) {
        this.a = blVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.a.l != null) {
                this.a.l.b();
            }
        } catch (Throwable th) {
            di.b("PeriodicTaskScheduler", "err in started callback", th);
        }
    }
}
