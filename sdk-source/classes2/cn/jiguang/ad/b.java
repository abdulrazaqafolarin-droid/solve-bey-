package cn.jiguang.ad;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import cn.jiguang.r.f;
import cn.jiguang.z.h;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private boolean a;
    private ConcurrentHashMap<Integer, cn.jiguang.ad.a> b;
    private Handler c;
    private HandlerThread d;

    public static final class a {
        private static final b a = new b();
    }

    /* JADX INFO: renamed from: cn.jiguang.ad.b$b, reason: collision with other inner class name */
    public class HandlerC0011b extends Handler {
        public HandlerC0011b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                cn.jiguang.ad.a aVar = (cn.jiguang.ad.a) b.this.b.get(Integer.valueOf(message.what));
                if (aVar != null) {
                    aVar.a(message);
                    int i2 = aVar.c;
                    if (i2 == 1) {
                        if (b.this.b.get(Integer.valueOf(message.what)) == aVar && !hasMessages(message.what)) {
                            sendEmptyMessageDelayed(message.what, h.b().g() * 1000);
                        }
                    } else if (i2 != 3) {
                        b.this.b.remove(Integer.valueOf(message.what));
                    }
                } else {
                    f.i("TaskHandlerManager_xxx", "miss task:" + message.what);
                }
            } catch (Throwable th) {
                f.i("TaskHandlerManager_xxx", "handleMessage,e:" + th);
            }
        }
    }

    private b() {
        this.a = false;
        this.b = new ConcurrentHashMap<>();
    }

    public static b a() {
        return a.a;
    }

    public void b(int i2) {
        if (this.c == null) {
            return;
        }
        this.b.remove(Integer.valueOf(i2));
        this.c.removeMessages(i2);
    }

    public void b(int i2, long j2, cn.jiguang.ad.a aVar) {
        if (this.c == null) {
            return;
        }
        aVar.c = 2;
        this.b.put(Integer.valueOf(i2), aVar);
        if (this.c.hasMessages(i2)) {
            f.c("TaskHandlerManager_xxx", "sendMsg,replace:" + i2);
            this.c.removeMessages(i2);
        } else {
            f.c("TaskHandlerManager_xxx", "sendMsg,action=" + i2);
        }
        this.c.sendEmptyMessageDelayed(i2, j2);
    }

    private void a(int i2, int i3, long j2, cn.jiguang.ad.a aVar) {
        if (this.c == null) {
            return;
        }
        aVar.b = j2;
        aVar.c = i2;
        this.b.put(Integer.valueOf(i3), aVar);
        if (this.c.hasMessages(i3)) {
            f.i("TaskHandlerManager_xxx", "register,same action in handler,will replace " + i3);
            this.c.removeMessages(i3);
        }
        this.c.sendEmptyMessageDelayed(i3, j2);
    }

    public void a(int i2, long j2, cn.jiguang.ad.a aVar) {
        a(1, i2, j2, aVar);
    }

    public synchronized void a(Context context) {
        if (this.a) {
            return;
        }
        if (context == null) {
            f.c("TaskHandlerManager_xxx", "init context is null");
            return;
        }
        f.c("TaskHandlerManager_xxx", "init task manager...");
        try {
            HandlerThread handlerThread = this.d;
            if (handlerThread == null || !handlerThread.isAlive()) {
                HandlerThread handlerThread2 = new HandlerThread("jg_tsk_thread") { // from class: cn.jiguang.ad.b.1
                    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            super.run();
                        } catch (RuntimeException e) {
                            f.l("TaskHandlerManager_xxx", "handler thread run e:" + e + "  t=" + Thread.currentThread().getName() + "_" + Thread.currentThread().getId());
                        }
                    }
                };
                this.d = handlerThread2;
                handlerThread2.start();
            }
            this.c = new HandlerC0011b(this.d.getLooper() == null ? Looper.getMainLooper() : this.d.getLooper());
        } catch (Exception unused) {
            this.c = new HandlerC0011b(Looper.getMainLooper());
        }
        this.a = true;
    }

    public boolean a(int i2) {
        Handler handler = this.c;
        if (handler == null) {
            return false;
        }
        return handler.hasMessages(i2);
    }
}
