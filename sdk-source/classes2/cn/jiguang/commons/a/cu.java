package cn.jiguang.commons.a;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class cu {
    private static Context a = null;
    private static boolean b = false;
    private static cu c;
    private static ct d;
    private static Object e = new Object();
    private static HandlerThread f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Handler f102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f106k;

    private cu() {
    }

    public static cu a(Context context) {
        if (c == null) {
            synchronized (cu.class) {
                try {
                    if (c == null) {
                        c = new cu();
                        a = context;
                        d = new ct(context);
                        b = "1".equals(id.a("persist.sys.identifierid.supported", "0"));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    private static void d() {
        HandlerThread handlerThread = f;
        if (handlerThread != null && handlerThread.isAlive()) {
            try {
                f.quitSafely();
            } catch (Throwable th) {
                di.d("VivoIdManager", "quit thread err: " + th.getMessage());
            }
        }
        f = null;
        f102g = null;
    }

    public final String a() {
        if (!b) {
            return null;
        }
        String str = f104i;
        if (str != null) {
            return str;
        }
        HandlerThread handlerThread = f;
        if (handlerThread == null || !handlerThread.isAlive()) {
            HandlerThread handlerThread2 = new HandlerThread("jg_c_vivo_db");
            f = handlerThread2;
            handlerThread2.start();
            f102g = new cv(f.getLooper());
        }
        try {
            synchronized (e) {
                Message messageObtainMessage = f102g.obtainMessage();
                messageObtainMessage.what = 11;
                Bundle bundle = new Bundle();
                bundle.putInt("type", 0);
                messageObtainMessage.setData(bundle);
                f102g.sendMessage(messageObtainMessage);
                long jUptimeMillis = SystemClock.uptimeMillis();
                try {
                    e.wait(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                } catch (InterruptedException e2) {
                    di.d("VivoIdManager", "lock wait error: " + e2.getMessage());
                }
                if (SystemClock.uptimeMillis() - jUptimeMillis < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                    f104i = f103h;
                    f103h = null;
                } else {
                    di.a("VivoIdManager", "query timeout");
                }
            }
            d();
            return f104i;
        } catch (Throwable th) {
            d();
            throw th;
        }
    }
}
