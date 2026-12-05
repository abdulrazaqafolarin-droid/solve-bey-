package cn.jiguang.x;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class p {
    private final int a;
    private final ThreadPoolExecutor b;
    private final Handler c;
    private final cn.jiguang.x.a<Object> e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f295g;
    private final AtomicBoolean d = new AtomicBoolean(true);
    private volatile long f = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CountDownLatch f296h = new CountDownLatch(1);

    public static class a extends Handler {
        private final ExecutorService a;

        public a(ExecutorService executorService) {
            super(p.d());
            this.a = executorService;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                if (this.a.isShutdown()) {
                    cn.jiguang.r.f.i("Step", "executor is shutdown");
                } else {
                    this.a.submit((Callable) message.obj);
                }
            } catch (Throwable th) {
                cn.jiguang.r.f.l("Step", "handleMessage e:" + th);
            }
        }
    }

    public p(int i2, int i3, cn.jiguang.x.a<Object> aVar, String str) {
        this.a = i3;
        this.e = aVar;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i2, i2, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new cn.jiguang.aq.c(str)) { // from class: cn.jiguang.x.p.1
            @Override // java.util.concurrent.ThreadPoolExecutor
            public void afterExecute(Runnable runnable, Throwable th) {
                try {
                    if (getActiveCount() > 1 || !getQueue().isEmpty() || p.this.c.hasMessages(233)) {
                        return;
                    }
                } catch (Throwable unused) {
                }
                try {
                    p.this.d.set(true);
                    p.this.f296h.countDown();
                } catch (Throwable unused2) {
                }
            }
        };
        this.b = threadPoolExecutor;
        this.c = new a(threadPoolExecutor);
    }

    private synchronized long b(long j2) {
        long j3 = this.f + j2;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (j3 < jUptimeMillis) {
            this.f = jUptimeMillis;
            return -1L;
        }
        this.f = j3;
        return j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Looper d() {
        HandlerThread handlerThread = new HandlerThread("jg_step_thread") { // from class: cn.jiguang.x.p.2
            @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    super.run();
                } catch (Throwable unused) {
                }
            }
        };
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        return looper == null ? Looper.getMainLooper() : looper;
    }

    public synchronized Object a(long j2) {
        if (a()) {
            return this.f295g;
        }
        if (this.d.get()) {
            return null;
        }
        try {
            if (j2 != -1) {
                this.f296h.await(j2, TimeUnit.MILLISECONDS);
            } else {
                this.f296h.await();
            }
        } catch (InterruptedException unused) {
        }
        if (this.f296h.getCount() == 0) {
            this.f296h = new CountDownLatch(1);
        }
        return this.f295g;
    }

    public void a(Object obj) {
        if (a() || obj == null) {
            return;
        }
        this.f295g = obj;
        this.f296h.countDown();
        cn.jiguang.x.a<Object> aVar = this.e;
        if (aVar != null) {
            aVar.a(obj);
        }
        a(true);
        cn.jiguang.r.f.c("Step", "done!");
    }

    public void b() {
        try {
            ThreadPoolExecutor threadPoolExecutor = this.b;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.getQueue().clear();
                this.c.removeMessages(233);
            }
        } catch (Throwable th) {
            Log.w("Step", "clean executor e:" + th);
        }
    }

    public void a(Callable<?> callable) {
        try {
            long jB = b(this.a);
            if (jB < 0) {
                this.b.submit(callable);
            } else {
                Message messageObtain = Message.obtain();
                messageObtain.what = 233;
                messageObtain.obj = callable;
                this.c.sendMessageAtTime(messageObtain, jB);
            }
            this.d.set(false);
        } catch (Throwable unused) {
        }
    }

    public void a(boolean z) {
        this.c.removeMessages(233);
        if (!this.b.isShutdown()) {
            if (z) {
                this.b.shutdownNow();
            } else {
                this.b.shutdown();
            }
        }
        try {
            this.c.getLooper().quit();
        } catch (Throwable unused) {
        }
        cn.jiguang.r.f.c("Step", "StepParallelScheduler stop !");
    }

    public boolean a() {
        return this.f295g != null;
    }
}
