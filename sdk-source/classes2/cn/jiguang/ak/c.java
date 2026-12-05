package cn.jiguang.ak;

import android.content.Context;
import cn.jiguang.r.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c extends cn.jiguang.ai.a {
    private String a;

    public c(Context context, String str) {
        super(context, str);
    }

    @Override // cn.jiguang.ai.a
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_type", this.a);
            jSONObject.put("count", 1);
        } catch (Throwable th) {
            f.i("ExceptMonitor", "build getExtraJson data failed, " + th.getMessage());
        }
        return jSONObject;
    }

    @Override // cn.jiguang.ai.a
    public JSONObject b() {
        return super.b();
    }

    @Override // cn.jiguang.ai.a
    public String c() {
        return super.c();
    }

    public void a(String str) {
        this.a = str;
    }
}
