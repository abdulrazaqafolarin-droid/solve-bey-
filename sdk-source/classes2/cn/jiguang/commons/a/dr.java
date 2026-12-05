package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class dr implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ Runnable b;

    public dr(String str, Runnable runnable) {
        this.a = str;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ei.a().a(new ds(this), ep.NETWORK);
        } finally {
            dq.d.remove(this.a);
        }
    }
}
