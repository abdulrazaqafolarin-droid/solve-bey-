package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class y implements Runnable {
    private int a;
    private Object b;
    private long c;
    private long d;

    private y() {
    }

    public final synchronized void a(int i2, Object obj, long j2, long j3) {
        this.a = i2;
        this.b = obj;
        this.c = j2;
        this.d = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = aa.a;
        try {
            i iVar = (i) xVar.a.get(Integer.valueOf(this.a));
            if (iVar != null) {
                iVar.a(null, this.c, this.d);
            } else {
                iVar = new i(null, this.c, this.d);
                xVar.a.put(Integer.valueOf(this.a), iVar);
            }
            i iVar2 = iVar;
            int i2 = this.a;
            if (i2 != 1100 && i2 != 1110) {
                try {
                    try {
                        if (he.a(he.a(i2), String.valueOf(this.b))) {
                            ib.a().a(String.valueOf(i2), iVar2.c());
                            di.a("CacheManager", "file saved:" + i2);
                        } else {
                            di.d("CacheManager", "file save failed:" + i2);
                        }
                    } catch (Throwable th) {
                        di.d("CacheManager", "fallback mem update err:" + this.a + ":" + th.getMessage());
                        return;
                    }
                } catch (Throwable th2) {
                    di.d("CacheManager", "file save err:" + i2 + ":" + th2.getMessage());
                }
            }
            ib.a().a(String.valueOf(this.a), iVar2.c());
        } catch (Throwable unused) {
            i iVar3 = (i) xVar.a.get(Integer.valueOf(this.a));
            if (iVar3 != null) {
                iVar3.a(null, this.c, this.d);
            } else {
                xVar.a.put(Integer.valueOf(this.a), new i(null, this.c, this.d));
            }
        }
    }

    public /* synthetic */ y(byte b) {
        this();
    }
}
