package cn.jiguang.ai;

import android.content.Context;
import cn.jiguang.d.b;
import cn.jiguang.r.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class a {
    private static String b = UUID.randomUUID().toString();
    private String a;
    private String c = UUID.randomUUID().toString();
    private long d;

    public a(Context context, String str) {
        this.a = str;
        this.d = context == null ? System.currentTimeMillis() / 1000 : b.b(context);
    }

    public abstract JSONObject a();

    public JSONObject b() {
        JSONObject jSONObjectA = a();
        if (jSONObjectA == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("moniter_type", this.a);
            jSONObject.put("uuid", b);
            jSONObject.put("moniter_id", this.c);
            jSONObject.put("timestamp", this.d);
            jSONObject.put(JThirdPlatFormInterface.KEY_EXTRA, jSONObjectA);
            return jSONObject;
        } catch (JSONException e) {
            f.c("BaseMoniter", "build baseMoniter data error" + e.getMessage());
            return null;
        }
    }

    public String c() {
        return this.c;
    }
}
