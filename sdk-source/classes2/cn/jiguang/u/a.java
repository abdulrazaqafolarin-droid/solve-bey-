package cn.jiguang.u;

import android.content.Context;
import cn.jiguang.aq.d;
import cn.jiguang.r.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class a {
    public static void a(final Context context, final String str, final JSONObject jSONObject) {
        if (context == null || str == null) {
            return;
        }
        try {
            if (str.length() == 0) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            d.a("NORMAL_TASK", new Runnable() { // from class: cn.jiguang.u.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("sub_type", str);
                        JSONObject jSONObject3 = jSONObject;
                        if (jSONObject3 == null) {
                            jSONObject3 = new JSONObject();
                        }
                        jSONObject2.put("data", jSONObject3);
                        f.c("BusinessExceptionReporter", "business_exception -> " + jSONObject2);
                        cn.jiguang.v.b.b(context, jSONObject2, "business_exception");
                    } catch (Throwable th) {
                        f.i("BusinessExceptionReporter", "report failed, " + th.getMessage());
                    }
                }
            });
        } catch (Throwable th) {
            f.i("BusinessExceptionReporter", "report failed, " + th.getMessage());
        }
    }
}
