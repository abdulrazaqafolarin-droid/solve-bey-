package cn.jiguang.commons.a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ck {
    private static Context a = null;
    private static boolean b = false;
    private static ck c;
    private static cj d;
    private static Object e = new Object();
    private static HandlerThread f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Handler f97g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f98h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f99i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f101k;

    private ck() {
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020 A[Catch: all -> 0x0024, TryCatch #3 {all -> 0x0024, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0020, B:46:0x00da, B:13:0x0027, B:15:0x0036, B:17:0x003c, B:28:0x007c, B:29:0x0090, B:37:0x00a5, B:45:0x00d9, B:44:0x00c2, B:47:0x00ef, B:41:0x00bd, B:34:0x00a0, B:32:0x0095, B:25:0x0077), top: B:60:0x0007, inners: #0, #1, #5, #6 }] */
    public static ck a(Context context) {
        Cursor cursorQuery;
        String str;
        String str2;
        if (c == null) {
            synchronized (ck.class) {
                try {
                    if (c == null) {
                        c = new ck();
                        a = context;
                        d = new cj(context);
                        Context context2 = a;
                        if (context2 == null) {
                            b = false;
                        } else {
                            PackageManager packageManager = context2.getPackageManager();
                            String str3 = f.c;
                            String strB = hx.b("rIjLIWp9yd1+l2BByOWYjPjGCBlvF2tDounrABnhodw=", str3);
                            if (packageManager == null || packageManager.resolveContentProvider(strB, 0) == null) {
                                b = false;
                            } else {
                                try {
                                    cursorQuery = context2.getContentResolver().query(Uri.parse(hx.b("SyfFpc71r1BITMlIo0m1Vt2cR3sdiPGnMd0WMSsF4yU8+J95KN/jHVtZShu2ONYO", str3)), null, null, new String[]{"supported"}, null);
                                    if (cursorQuery != null) {
                                        try {
                                            cursorQuery.moveToFirst();
                                            int columnIndex = cursorQuery.getColumnIndex("value");
                                            if (columnIndex >= 0) {
                                                b = "0".equals(cursorQuery.getString(columnIndex));
                                            } else {
                                                b = false;
                                            }
                                        } catch (Throwable unused) {
                                            try {
                                                di.a("MeizuIdManager", "mz not support");
                                                b = false;
                                                if (cursorQuery != null) {
                                                    try {
                                                        cursorQuery.close();
                                                    } catch (Throwable th) {
                                                        str = "MeizuIdManager";
                                                        str2 = "close cursor error: " + th.getMessage();
                                                        di.a(str, str2);
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                if (cursorQuery != null) {
                                                    try {
                                                        cursorQuery.close();
                                                    } catch (Throwable th3) {
                                                        di.a("MeizuIdManager", "close cursor error: " + th3.getMessage());
                                                    }
                                                }
                                                throw th2;
                                            }
                                        }
                                    }
                                    if (cursorQuery != null) {
                                        try {
                                            cursorQuery.close();
                                        } catch (Throwable th4) {
                                            str = "MeizuIdManager";
                                            str2 = "close cursor error: " + th4.getMessage();
                                            di.a(str, str2);
                                        }
                                    }
                                } catch (Throwable unused2) {
                                    cursorQuery = null;
                                }
                            }
                        }
                        di.a("MeizuIdManager", "check meizu supported:" + b);
                    }
                } catch (Throwable th5) {
                    throw th5;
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
                di.d("MeizuIdManager", "quit thread err: " + th.getMessage());
            }
        }
        f = null;
        f97g = null;
    }

    public final String a() {
        String str;
        String str2;
        if (!b) {
            return null;
        }
        String str3 = f99i;
        if (str3 != null) {
            return str3;
        }
        HandlerThread handlerThread = f;
        if (handlerThread == null || !handlerThread.isAlive()) {
            HandlerThread handlerThread2 = new HandlerThread("jg_c_meizu_db");
            f = handlerThread2;
            handlerThread2.start();
            f97g = new cl(f.getLooper());
        }
        try {
            synchronized (e) {
                Message messageObtainMessage = f97g.obtainMessage();
                messageObtainMessage.what = 11;
                Bundle bundle = new Bundle();
                bundle.putString("type", hx.b("ggTIEepvzybHoO4C7/s5eQ==", f.c));
                messageObtainMessage.setData(bundle);
                f97g.sendMessage(messageObtainMessage);
                long jUptimeMillis = SystemClock.uptimeMillis();
                try {
                    e.wait(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                } catch (InterruptedException e2) {
                    di.d("MeizuIdManager", "lock wait err: " + e2.getMessage());
                }
                if (SystemClock.uptimeMillis() - jUptimeMillis < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                    f99i = f98h;
                    f98h = null;
                    str = "MeizuIdManager";
                    str2 = "query aaid: " + f99i;
                } else {
                    str = "MeizuIdManager";
                    str2 = "query timeout";
                }
                di.a(str, str2);
            }
            d();
            return f99i;
        } catch (Throwable th) {
            d();
            throw th;
        }
    }
}
