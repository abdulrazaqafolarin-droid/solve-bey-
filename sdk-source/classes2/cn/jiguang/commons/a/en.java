package cn.jiguang.commons.a;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class en implements Thread.UncaughtExceptionHandler {
    final /* synthetic */ em a;

    public en(em emVar) {
        this.a = emVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        di.b("SdkThreadPoolManager", "t uncaught:" + thread.getName(), th);
    }
}
