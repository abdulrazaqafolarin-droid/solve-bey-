package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class c implements Runnable {
    final /* synthetic */ Runnable a;
    final /* synthetic */ ep b;
    final /* synthetic */ a c;

    public c(a aVar, Runnable runnable, ep epVar) {
        this.c = aVar;
        this.a = runnable;
        this.b = epVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ei.a().a(this.a, this.b);
    }
}
