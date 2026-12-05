package cn.jiguang.v;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.media3.exoplayer.offline.DownloadService;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.ar.d;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.internal.JConstants;
import cn.jiguang.r.f;
import cn.jiguang.t.e;
import cn.jiguang.z.h;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    public static int a;
    public static AtomicBoolean b = new AtomicBoolean();
    private static final AtomicBoolean c = new AtomicBoolean(false);
    private static final AtomicLong d = new AtomicLong(0);
    private static volatile long e = 0;
    private static volatile long f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicBoolean f273g = new AtomicBoolean(true);

    public static long a() {
        return f;
    }

    public static Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(DownloadService.KEY_FOREGROUND, b.get());
        bundle.putInt("user_type", a);
        bundle.putBoolean("foreground_state_valid", c.get());
        bundle.putLong("foreground_sequence", d.get());
        bundle.putLong("foreground_update_time", e);
        bundle.putLong("foreground_elapsed_time", f);
        return bundle;
    }

    public static void c(Context context) {
        try {
            Context contextA = d.a(context);
            if (((Boolean) l.a(contextA, g.ar())).booleanValue()) {
                return;
            }
            if (!f273g.get() && !b.get()) {
                h.b().b(contextA);
            } else {
                h hVarB = h.b();
                hVarB.c(contextA);
            }
        } catch (Throwable th) {
            f.i("JCoreManagerInternal", "applyKeepTcpInBackgroundPolicy: " + th.getMessage());
        }
    }

    public static void d(Runnable runnable) {
        cn.jiguang.aq.d.a("FUTURE_TASK", runnable);
    }

    public static long a(boolean z, int i2) {
        b.set(z);
        c.set(true);
        e = System.currentTimeMillis();
        f = SystemClock.elapsedRealtime();
        long jIncrementAndGet = d.incrementAndGet();
        a = i2;
        if (i2 == -1) {
            a = z ? 1 : 0;
        }
        return jIncrementAndGet;
    }

    public static void b(Context context) {
        e.a(context);
    }

    public static void c(Runnable runnable) {
        cn.jiguang.aq.d.a("NORMAL_TASK", runnable);
    }

    public static void a(Context context) {
        cn.jiguang.e.e.a(context, false);
    }

    public static void b(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Context contextA = d.a(context);
        f273g.set(bundle.getBoolean("keep_tcp_in_bg", true));
        c(contextA);
    }

    public static void a(Context context, int i2) {
        l.a(context, (g<?>[]) new g[]{g.S().a(Integer.valueOf(i2))});
    }

    public static void b(Context context, JSONObject jSONObject, String str) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 14, null, null, cn.jiguang.d.a.a(context, jSONObject, str));
    }

    public static void a(Context context, long j2) {
        if (j2 > 0) {
            cn.jiguang.d.b.b(context, j2);
        }
    }

    public static void b(Runnable runnable) {
        cn.jiguang.aq.d.a("MAJOR_TASK", runnable);
    }

    public static void a(Context context, Bundle bundle) {
        if (bundle != null) {
            try {
                long jA = a(bundle.getBoolean(DownloadService.KEY_FOREGROUND), bundle.getInt("user_type"));
                boolean z = JConstants.isCallInit.get();
                f.c("JCoreManagerInternal", "changeForeGroundStat:" + b.get() + ", userActiveType:" + a + ", seq:" + jA + ", elapsedTime:" + f + " isCallInit=" + z);
                if (b.get()) {
                    if (!z) {
                        return;
                    }
                    if (h.b().g() >= 120) {
                        h.b().j();
                    }
                }
                cn.jiguang.i.a.a(context, "foreground_state_change", bundle);
                cn.jiguang.f.b.a(b.get());
            } finally {
                c(context);
            }
        }
    }

    public static void a(Context context, Object obj) {
        cn.jiguang.t.g.a(context, obj);
    }

    public static void a(Context context, String str) {
        cn.jiguang.ar.h.a(context, str);
    }

    public static void a(Context context, JSONArray jSONArray) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 14, null, null, jSONArray);
    }

    public static void a(Context context, JSONObject jSONObject) {
        cn.jiguang.t.g.a(context, jSONObject);
    }

    public static void a(Context context, JSONObject jSONObject, String str) {
        cn.jiguang.t.g.a(context, cn.jiguang.d.a.a(context, jSONObject, str));
    }

    public static void a(Runnable runnable) {
        cn.jiguang.aq.d.a("SCHEDULE_TASK", runnable);
    }

    public static void a(Runnable runnable, long j2) {
        cn.jiguang.aq.d.a("DELAY_TASK", runnable, j2);
    }

    public static boolean a(Context context, long j2, String str, String str2, String str3) {
        a(context, str3);
        return cn.jiguang.e.e.a(context, j2, str, str2, str3);
    }
}
