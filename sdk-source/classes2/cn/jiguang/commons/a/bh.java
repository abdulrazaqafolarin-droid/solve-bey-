package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class bh implements bv {
    final /* synthetic */ bl a;
    final /* synthetic */ bg b;

    public bh(bg bgVar, bl blVar) {
        this.b = bgVar;
        this.a = blVar;
    }

    @Override // cn.jiguang.commons.a.bv
    public final void a() {
        if (be.a().d()) {
            return;
        }
        di.a();
        bg.a(this.b);
    }

    @Override // cn.jiguang.commons.a.bv
    public final void b() {
        this.b.b(this.a);
    }

    @Override // cn.jiguang.commons.a.bv
    public final void c() {
        this.b.c(this.a);
    }

    @Override // cn.jiguang.commons.a.bv
    public final void a(String str) {
        di.e("DataCollectionScheduler", "data collection scheduler error:" + str);
    }
}
