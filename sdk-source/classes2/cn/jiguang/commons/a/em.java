package cn.jiguang.commons.a;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class em implements ThreadFactory {
    private final String a;
    private final AtomicInteger b = new AtomicInteger(1);

    public em(String str) {
        this.a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.a + "_" + this.b.getAndIncrement());
        thread.setDaemon(true);
        thread.setUncaughtExceptionHandler(new en(this));
        return thread;
    }
}
