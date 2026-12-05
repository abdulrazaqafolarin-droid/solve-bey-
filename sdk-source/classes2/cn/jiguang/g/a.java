package cn.jiguang.g;

import android.content.Context;
import androidx.media3.exoplayer.ExoPlayer;
import cn.jiguang.r.f;
import cn.jiguang.z.c;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private static long a;

    public static void a(Context context, int i2) {
        f.c("JAnalytics", "sendStartAPP:" + i2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - a < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            f.c("JAnalytics", "sendStartAPP return:" + i2);
            return;
        }
        a = jCurrentTimeMillis;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", i2);
        } catch (Throwable unused) {
        }
        a(context, 2021, "Start the APP", jSONObject);
    }

    public static void b(Context context, int i2, String str, JSONObject jSONObject) {
        c cVarA;
        int i3;
        if (context == null) {
            f.l("JAnalytics", "reportPushAnylysis NULL context");
            return;
        }
        try {
            if (cn.jiguang.a.a.a()) {
                cVarA = c.a();
                i3 = 2008;
            } else {
                cVarA = c.a();
                i3 = 2009;
            }
            cVarA.a(context, i3, i2, "");
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, int i2, String str, JSONObject jSONObject) {
        b(context, i2, str, jSONObject);
    }
}
