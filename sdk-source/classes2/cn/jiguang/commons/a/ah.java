package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ah implements Runnable {
    final /* synthetic */ ag a;

    public ah(ag agVar) {
        this.a = agVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ag agVar = this.a;
        af.a(agVar.b, agVar.a);
    }
}
