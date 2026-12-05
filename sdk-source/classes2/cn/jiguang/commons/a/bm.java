package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class bm implements Runnable {
    final /* synthetic */ bl a;

    public bm(bl blVar) {
        this.a = blVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bl.a(this.a);
    }
}
