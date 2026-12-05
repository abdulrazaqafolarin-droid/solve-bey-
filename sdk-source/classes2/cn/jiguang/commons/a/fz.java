package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class fz implements Runnable {
    final /* synthetic */ gb a;
    final /* synthetic */ fy b;

    public fz(fy fyVar, gb gbVar) {
        this.b = fyVar;
        this.a = gbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di.d("JLocation", "gps async fallback");
        this.b.a(this.a, (r) null, true);
    }
}
