package cn.jiguang.commons.a;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class el implements RejectedExecutionHandler {
    final /* synthetic */ ei a;
    private final boolean b;

    public el(ei eiVar, boolean z) {
        this.a = eiVar;
        this.b = z;
    }

    @Override // java.util.concurrent.RejectedExecutionHandler
    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        String simpleName = runnable == null ? "null" : runnable.getClass().getSimpleName();
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            throw new RejectedExecutionException("pool shutdown:" + simpleName);
        }
        if (!this.b) {
            throw new RejectedExecutionException("task rejected:" + simpleName);
        }
        try {
            this.a.c().execute(runnable);
        } catch (RejectedExecutionException e) {
            throw e;
        } catch (Throwable th) {
            throw new RejectedExecutionException("fallback failed:" + simpleName, th);
        }
    }
}
