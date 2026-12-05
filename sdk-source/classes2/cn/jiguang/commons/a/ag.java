package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ag implements Runnable {
    final /* synthetic */ ai a;
    final /* synthetic */ af b;

    public ag(af afVar, ai aiVar) {
        this.b = afVar;
        this.a = aiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.f72i.get()) {
            this.b.f72i.set(false);
        } else {
            Object obj = this.b.b.get();
            if (obj == null) {
                this.b.d();
                obj = this.b.b.get();
            }
            if (obj != null) {
                this.a.a(obj);
                if (!dq.a(this.b.f71h, this.b.d.get(), this.b.f) || dq.a(this.b.f71h, this.b.d.get(), this.b.f, new ah(this))) {
                    return;
                }
            } else {
                di.a(this.b.f71h, "no cached config, loading from network");
            }
        }
        af.a(this.b, this.a);
    }
}
