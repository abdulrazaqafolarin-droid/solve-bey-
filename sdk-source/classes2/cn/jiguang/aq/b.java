package cn.jiguang.aq;

import cn.jiguang.af.h;
import cn.jiguang.r.f;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class b implements Runnable {
    private Thread.UncaughtExceptionHandler a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected String f60h;

    public b() {
        this.a = new Thread.UncaughtExceptionHandler() { // from class: cn.jiguang.aq.b.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                h.a().a(thread, th);
                StringBuilder sb = new StringBuilder();
                sb.append("name: ");
                sb.append(b.this.f60h);
                sb.append(", thread id:");
                sb.append(thread != null ? thread.getName() : "");
                sb.append("-");
                sb.append(thread != null ? Long.valueOf(thread.getId()) : "");
                sb.append("\n e:");
                sb.append(th);
                f.l("JCoreRunnable", sb.toString());
            }
        };
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public void run() {
        Thread.currentThread().setUncaughtExceptionHandler(this.a);
        a();
        Thread.currentThread().setUncaughtExceptionHandler(null);
    }

    public b(String str) {
        this.f60h = str;
        this.a = new Thread.UncaughtExceptionHandler() { // from class: cn.jiguang.aq.b.2
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                h.a().a(thread, th);
                StringBuilder sb = new StringBuilder();
                sb.append("name: ");
                sb.append(b.this.f60h);
                sb.append(", thread id: ");
                sb.append(thread != null ? thread.getName() : "");
                sb.append("-");
                sb.append(thread != null ? Long.valueOf(thread.getId()) : "");
                sb.append("\n e:");
                sb.append(th);
                f.l("JCoreRunnable", sb.toString());
            }
        };
    }
}
