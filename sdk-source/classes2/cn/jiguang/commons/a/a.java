package cn.jiguang.commons.a;

import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class a {
    private b a(String str, boolean z, JSONObject jSONObject) {
        return new b(this, str, jSONObject, z);
    }

    public static long b(String str) {
        try {
            return ib.a().b(str + "_blt", 0L);
        } catch (Throwable th) {
            di.e("JCommon", "get last biz time failed: " + th.getMessage());
            return 0L;
        }
    }

    public static void c(String str) {
        try {
            ib.a().a(str + "_rlt", System.currentTimeMillis());
        } catch (Throwable th) {
            di.e("JCommon", "set last report time failed: " + th.getMessage());
        }
    }

    public static long d(String str) {
        try {
            return ib.a().b(str + "_rlt", 0L);
        } catch (Throwable th) {
            di.e("JCommon", "get last report time failed: " + th.getMessage());
            return 0L;
        }
    }

    public abstract String a();

    public abstract void a(boolean z);

    public final void a(ep epVar) {
        a(epVar, false, (JSONObject) null);
    }

    public final void b(ep epVar) {
        a(epVar, true, (JSONObject) null);
    }

    public final void a(ep epVar, JSONObject jSONObject) {
        a(epVar, true, jSONObject);
    }

    private void a(ep epVar, boolean z, JSONObject jSONObject) {
        try {
            String strA = a();
            a(strA, epVar, a(strA, z, jSONObject));
        } catch (Throwable th) {
            di.e("JCommon", "schedule collect failed, err:" + th.getMessage());
        }
    }

    public static void a(String str) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ib.a().a(str + "_blt", jCurrentTimeMillis);
        } catch (Throwable th) {
            di.e("JCommon", "record biz time failed: " + th.getMessage());
        }
    }

    private void a(String str, ep epVar, Runnable runnable) {
        try {
            au.a();
            int iA = au.a(str);
            au.a();
            long jA = au.a().a(str, iA, au.b(str));
            if (jA <= 0) {
                ei.a().a(runnable, epVar);
            } else {
                ei.a().a(new c(this, runnable, epVar), jA, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            di.e("JCommon", "schedule task failed, tag:" + str + ", err:" + th.getMessage());
        }
    }

    public void a(boolean z, JSONObject jSONObject) {
    }
}
