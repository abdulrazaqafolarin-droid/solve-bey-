package cn.jiguang.commons.a;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class fo extends a {
    private fo() {
    }

    public static fo b() {
        return fp.a;
    }

    @Override // cn.jiguang.commons.a.a
    public final String a() {
        return "JDeviceIds";
    }

    public /* synthetic */ fo(byte b) {
        this();
    }

    @Override // cn.jiguang.commons.a.a
    public final void a(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            String strB = ay.a().b(1900, z);
            String strB2 = ay.a().b(1901, z);
            if (TextUtils.isEmpty(strB) && TextUtils.isEmpty(strB2)) {
                di.a("JDeviceIds", "no device ids to report");
                return;
            }
            if (!TextUtils.isEmpty(strB)) {
                jSONObject.put("joad", strB);
            }
            if (!TextUtils.isEmpty(strB2)) {
                jSONObject.put("jgad", strB2);
            }
            String strB3 = ay.a().b(1013, false);
            if (!TextUtils.isEmpty(strB3)) {
                jSONObject.put("model", strB3);
            }
            if (!z) {
                String strA = ha.a(jSONObject.toString());
                if (TextUtils.equals(strA, ib.a().c("JDeviceIds-session", ""))) {
                    di.a("JDeviceIds", "device ids unchanged, skip report");
                    return;
                }
                ib.a().a("JDeviceIds-session", strA);
            }
            String strA2 = hx.a(jSONObject.toString(), f.c);
            if (TextUtils.isEmpty(strA2)) {
                di.d("JDeviceIds", "encrypt device ids failed, skip report");
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", strA2);
            di.a("JDeviceIds", "device ids changed, report success");
            be.a().a(jSONObject2, "sdk_joa");
            if (!TextUtils.isEmpty(strB)) {
                di.b("JDevice", "dev_rpt_state|1900_v1=ok");
            }
            a.a("JDeviceIds");
        } catch (Throwable th) {
            di.d("JDeviceIds", "ids err:" + th.getMessage());
        }
    }
}
