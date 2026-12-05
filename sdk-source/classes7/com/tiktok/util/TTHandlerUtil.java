package com.tiktok.util;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TTHandlerUtil {
    public static final TTHandlerUtil b = new TTHandlerUtil();
    public Handler a;

    public TTHandlerUtil() {
        this.a = null;
        try {
            HandlerThread handlerThread = new HandlerThread("tiktok");
            handlerThread.start();
            this.a = new Handler(handlerThread.getLooper());
        } catch (Throwable unused) {
        }
    }

    public static TTHandlerUtil getInstance() {
        return b;
    }

    public void post(Runnable runnable) {
        if (runnable != null) {
            try {
                Handler handler = this.a;
                if (handler == null) {
                    return;
                }
                handler.post(runnable);
            } catch (Throwable unused) {
            }
        }
    }

    public void postDelayed(Runnable runnable, long j) {
        if (runnable != null) {
            try {
                Handler handler = this.a;
                if (handler == null) {
                    return;
                }
                handler.postDelayed(runnable, j);
            } catch (Throwable unused) {
            }
        }
    }

    public void removeCallbacks(Runnable runnable) {
        if (runnable != null) {
            try {
                Handler handler = this.a;
                if (handler == null) {
                    return;
                }
                handler.removeCallbacks(runnable);
            } catch (Throwable unused) {
            }
        }
    }
}
