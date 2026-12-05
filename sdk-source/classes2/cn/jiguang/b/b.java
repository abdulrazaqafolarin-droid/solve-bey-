package cn.jiguang.b;

import android.content.Context;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.ar.d;
import cn.jiguang.ar.n;
import cn.jiguang.q.g;
import cn.jiguang.r.f;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b extends cn.jiguang.aq.b implements ReportCallBack {
    public b() {
        this.f60h = "ReportCrashLogDirect";
    }

    private JSONObject a(Context context) {
        JSONArray jSONArrayC = a.c(context);
        if (jSONArrayC == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("crashlogs", jSONArrayC);
            jSONObject.put("network_type", n.c(context));
            cn.jiguang.d.a.a(context, jSONObject, "crash_log");
            Object objA = g.a().a(68);
            JSONObject jSONObject2 = objA instanceof JSONObject ? (JSONObject) objA : null;
            if (jSONObject2 != null && jSONObject2.length() > 0) {
                jSONObject.put("device_info", jSONObject2);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // cn.jiguang.api.ReportCallBack
    public void onFinish(int i2) {
        f.i("ReportCrashLogDirect", "ReportDirect finish : " + i2);
        if (i2 == 0) {
            a.d(d.a(null));
        }
    }

    @Override // cn.jiguang.aq.b
    public void a() {
        try {
            Context contextA = d.a(null);
            if (contextA == null) {
                f.i("ReportCrashLogDirect", "ReportDirect context is null");
                return;
            }
            JSONObject jSONObjectA = a(contextA);
            if (jSONObjectA != null) {
                cn.jiguang.t.g.a(contextA, jSONObjectA, this);
            }
        } catch (Throwable th) {
            f.l("ReportCrashLogDirect", "run report crash e:" + th);
        }
    }
}
