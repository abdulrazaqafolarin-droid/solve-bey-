package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class go implements Runnable {
    private go() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ec.b().a((Object) 1047);
            gl.a().b();
        } catch (Throwable th) {
            ec.b().a((Object) 1039);
            di.d("JUaidManager", "run err:" + th.getMessage());
        }
    }

    public /* synthetic */ go(byte b) {
        this();
    }
}
