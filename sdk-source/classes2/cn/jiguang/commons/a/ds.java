package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ds implements Runnable {
    final /* synthetic */ dr a;

    public ds(dr drVar) {
        this.a = drVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di.a(this.a.a, "delay time is over,ready to request");
        this.a.b.run();
    }
}
