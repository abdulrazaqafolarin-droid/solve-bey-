package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class bt implements Runnable {
    final /* synthetic */ bl a;
    private String b;

    private bt(bl blVar) {
        this.a = blVar;
    }

    public final void a(String str) {
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.a.l != null) {
                this.a.l.a(this.b);
            }
        } catch (Throwable th) {
            di.b("PeriodicTaskScheduler", "err in async error callback", th);
        }
    }

    public /* synthetic */ bt(bl blVar, byte b) {
        this(blVar);
    }
}
