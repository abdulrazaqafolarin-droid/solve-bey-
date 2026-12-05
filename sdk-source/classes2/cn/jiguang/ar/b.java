package cn.jiguang.ar;

import android.content.Context;
import android.os.Bundle;
import cn.jpush.android.api.InAppSlotParams;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private static boolean a = true;
    private static Boolean b = null;
    private static volatile boolean c = false;

    public static void a(final Context context) {
        cn.jiguang.r.f.c("AuthUtils", " sync status");
        cn.jiguang.aq.d.a("DELAY_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.ar.b.1
            @Override // cn.jiguang.aq.b
            public void a() {
                try {
                    if (Math.abs(System.currentTimeMillis() - ((Long) cn.jiguang.e.l.a(context, cn.jiguang.e.g.V())).longValue()) < 432000000) {
                        cn.jiguang.r.f.c("AuthUtils", "sync status no need report");
                        return;
                    }
                    cn.jiguang.r.f.c("AuthUtils", "start sync status");
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject2 = new JSONObject();
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(System.currentTimeMillis());
                    jSONArray2.put(System.currentTimeMillis());
                    jSONObject2.put("duration", jSONArray2);
                    jSONObject2.put("c_type", "set_auth");
                    JSONArray jSONArray3 = new JSONArray();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("result", "" + (!b.c ? 1 : 0));
                    jSONObject3.put("s_type", "set_auth");
                    jSONArray3.put(jSONObject3);
                    jSONObject2.put("statistics", jSONArray3);
                    jSONArray.put(jSONObject2);
                    jSONObject.put("slice_index", 1);
                    jSONObject.put("slice_count", 1);
                    jSONObject.put("data", jSONArray);
                    jSONObject.put(InAppSlotParams.SLOT_KEY.SEQ, UUID.randomUUID().toString());
                    cn.jiguang.r.f.c("AuthUtils", "reportJSON=" + jSONObject);
                    cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.V().a(Long.valueOf(System.currentTimeMillis()))});
                    cn.jiguang.v.b.a(context, jSONObject, "collect_statistic");
                } catch (Throwable th) {
                    cn.jiguang.r.f.c("AuthUtils", "sync status  throwable=" + th);
                }
            }
        }, 8000L);
    }

    public static void b(Context context, boolean z) {
        cn.jiguang.r.f.c("AuthUtils", "enableipv6 priority status: " + z);
        f(context, z);
        Bundle bundle = new Bundle();
        bundle.putBoolean("enable_ci_priority", z);
        cn.jiguang.a.a.a(context, "a11", bundle);
    }

    public static void c(Context context, boolean z) {
    }

    public static void d(Context context, boolean z) {
        cn.jiguang.r.f.c("AuthUtils", "enableAutoWakeup config status: " + z);
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.h().a(Boolean.valueOf(z))});
    }

    public static void e(Context context, boolean z) {
        cn.jiguang.r.f.c("AuthUtils", "setDynamicLoad config enable: " + z);
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.j().a(Boolean.valueOf(z))});
    }

    public static void f(Context context, boolean z) {
        cn.jiguang.r.f.c("AuthUtils", "IPV6First config enable: " + z);
        b = Boolean.valueOf(z);
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.i().a(Boolean.valueOf(z))});
    }

    public static void g(Context context, boolean z) {
        cn.jiguang.r.f.c("AuthUtils", "setAppTerminate config enable: " + z);
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.k().a(Boolean.valueOf(z))});
    }

    public static void a(Context context, boolean z) {
        cn.jiguang.r.f.c("AuthUtils", "enableAutoWakeup status: " + z);
        d(context, z);
        cn.jiguang.z.a.a(context);
        Bundle bundle = new Bundle();
        bundle.putBoolean("enable_auto_wakeup", z);
        cn.jiguang.a.a.a(context, "a8", bundle);
    }

    public static boolean b() {
        return c;
    }

    public static boolean d(Context context) {
        try {
            if (b == null) {
                b = (Boolean) cn.jiguang.e.l.a(context, cn.jiguang.e.g.i());
            }
            return b.booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void a(boolean z, boolean z2) {
        c = z2;
        a = z;
    }

    public static boolean b(Context context) {
        try {
            return ((Boolean) cn.jiguang.e.l.a(context, cn.jiguang.e.g.h())).booleanValue();
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean c(Context context) {
        try {
            return ((Boolean) cn.jiguang.e.l.a(context, cn.jiguang.e.g.k())).booleanValue();
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean a() {
        return a;
    }
}
