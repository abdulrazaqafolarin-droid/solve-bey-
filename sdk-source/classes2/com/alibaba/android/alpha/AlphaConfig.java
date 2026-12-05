package com.alibaba.android.alpha;

import android.content.Context;
import com.adjust.sdk.Constants;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class AlphaConfig {
    public static boolean a = true;
    public static ThreadFactory c;
    public static ExecutorService d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Context f619g;
    public static int b = Runtime.getRuntime().availableProcessors();
    public static int e = Constants.MINIMAL_ERROR_STATUS_CODE;
    public static boolean f = false;

    public static Context a() {
        return f619g;
    }

    public static ExecutorService b() {
        int i2 = b;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i2, i2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), e());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public static ThreadFactory c() {
        return new ThreadFactory() { // from class: com.alibaba.android.alpha.AlphaConfig.1
            public final AtomicInteger a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "Alpha Thread #" + this.a.getAndIncrement());
            }
        };
    }

    public static ExecutorService d() {
        if (d == null) {
            d = b();
        }
        return d;
    }

    public static ThreadFactory e() {
        if (c == null) {
            c = c();
        }
        return c;
    }

    public static int f() {
        return e;
    }

    public static boolean g() {
        return a;
    }

    public static boolean h() {
        return f;
    }

    public static void setCoreThreadNum(int i2) {
        b = i2;
    }

    public static void setExecutorService(ExecutorService executorService) {
        d = executorService;
    }

    public static void setLoggable(boolean z) {
        a = z;
    }

    public static void setShowToastToAlarm(Context context, boolean z) {
        f619g = context;
        f = z;
    }

    public static void setThreadFactory(ThreadFactory threadFactory) {
        c = threadFactory;
    }

    public static void setWarningTime(int i2) {
        e = i2;
    }
}
