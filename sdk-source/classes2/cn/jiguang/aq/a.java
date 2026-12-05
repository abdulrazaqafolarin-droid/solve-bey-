package cn.jiguang.aq;

import cn.jiguang.r.f;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a implements RejectedExecutionHandler {
    private int a;
    private String b;
    private ThreadPoolExecutor c;
    private LinkedBlockingQueue<Runnable> d;

    public a(String str, int i2) {
        this.b = str;
        if (i2 <= 0) {
            this.a = 3;
        }
        this.a = i2;
    }

    @Override // java.util.concurrent.RejectedExecutionHandler
    public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        f.c("JRejectedExecutionHandler", "poolName: " + this.b + ", Exceeded ThreadPoolExecutor pool size");
        if (this.c == null) {
            synchronized (this) {
                try {
                    if (this.c == null) {
                        this.d = new LinkedBlockingQueue<>();
                        int i2 = this.a;
                        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(i2, i2, 3L, TimeUnit.SECONDS, this.d, new c(this.b + "_rjt"));
                        this.c = threadPoolExecutor2;
                        threadPoolExecutor2.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.c.execute(runnable);
    }
}
