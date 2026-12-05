package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class fw implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ fv b;

    public fw(fv fvVar, String str) {
        this.b = fvVar;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fu.a(this.b.a, this.a);
    }
}
