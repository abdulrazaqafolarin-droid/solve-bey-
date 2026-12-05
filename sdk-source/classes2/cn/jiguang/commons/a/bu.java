package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class bu implements Runnable {
    final /* synthetic */ bl a;
    private long b;

    private bu(bl blVar) {
        this.a = blVar;
        this.b = 0L;
    }

    public final void a(long j2) {
        this.b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            di.a("PeriodicTaskScheduler", "executing async task callback");
            this.a.l.a();
            di.a("PeriodicTaskScheduler", "async task callback completed");
        } catch (Throwable th) {
            di.b("PeriodicTaskScheduler", "err in async callback", th);
            this.a.d.incrementAndGet();
            if (this.a.l != null) {
                this.a.l.a("async callback err: " + th.getMessage());
            }
        }
    }

    public /* synthetic */ bu(bl blVar, byte b) {
        this(blVar);
    }
}
