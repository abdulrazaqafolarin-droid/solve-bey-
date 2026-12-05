package cn.jiguang.af;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class g {
    private volatile cn.jiguang.ag.i a;
    private final Object b = new Object();

    public static final class a {
        private final cn.jiguang.ag.i a;
        private final cn.jiguang.ag.i b;

        public a(cn.jiguang.ag.i iVar, cn.jiguang.ag.i iVar2) {
            this.b = iVar;
            this.a = iVar2;
        }
    }

    public cn.jiguang.ag.i a() {
        cn.jiguang.ag.i iVarClone;
        synchronized (this.b) {
            try {
                iVarClone = this.a != null ? this.a.clone() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVarClone;
    }

    public a b() {
        a aVar;
        synchronized (this.b) {
            try {
                if (this.a != null) {
                    this.a.i();
                }
                cn.jiguang.ag.i iVar = this.a;
                this.a = new cn.jiguang.ag.i();
                aVar = new a(this.a.clone(), iVar != null ? iVar.clone() : null);
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }
}
