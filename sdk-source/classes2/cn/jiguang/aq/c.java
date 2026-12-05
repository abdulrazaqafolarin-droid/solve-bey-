package cn.jiguang.aq;

import android.text.TextUtils;
import cn.jiguang.r.f;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c implements ThreadFactory {
    private final ThreadGroup a;
    private final AtomicInteger b = new AtomicInteger(1);
    private final String c;

    public c(String str) {
        SecurityManager securityManager = System.getSecurityManager();
        this.a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        this.c = "jg_" + (TextUtils.isEmpty(str) ? "default" : str.toLowerCase()) + "_pool_thread";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread;
        Throwable th;
        try {
            thread = new Thread(this.a, runnable, this.c + this.b.getAndIncrement(), 0L);
            try {
                if (thread.isDaemon()) {
                    thread.setDaemon(false);
                }
                if (thread.getPriority() == 5) {
                    return thread;
                }
                thread.setPriority(5);
                return thread;
            } catch (Throwable th2) {
                th = th2;
                f.l("JThreadFactory", "JThreadFactory new Thread error, " + th.getMessage());
                try {
                    Thread thread2 = new Thread(this.a, runnable, this.c + this.b.getAndIncrement(), 0L);
                    try {
                        if (thread2.isDaemon()) {
                            thread2.setDaemon(false);
                        }
                        if (thread2.getPriority() != 5) {
                            thread2.setPriority(5);
                        }
                        return thread2;
                    } catch (Throwable th3) {
                        th = th3;
                        thread = thread2;
                        f.l("JThreadFactory", "JThreadFactory new Thread again error, " + th.getMessage());
                        return thread;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            thread = null;
            th = th5;
        }
    }
}
