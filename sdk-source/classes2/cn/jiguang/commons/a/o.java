package cn.jiguang.commons.a;

import com.applovin.sdk.AppLovinEventTypes;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class o {
    public int a = -1;
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public boolean f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f182g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f183h = -1;

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, this.a);
            jSONObject.put("scale", this.b);
            jSONObject.put("status", this.c);
            jSONObject.put("voltage", this.e);
            jSONObject.put("temperature", this.d);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final JSONObject b() {
        JSONObject jSONObjectA = a();
        try {
            jSONObjectA.put("plugged", this.f183h);
            jSONObjectA.put("isPlugged", this.f182g);
            jSONObjectA.put("isCharging", this.f);
        } catch (JSONException unused) {
        }
        return jSONObjectA;
    }

    public String toString() {
        return "JBatteryInfo{level=" + this.a + ", scale=" + this.b + ", status=" + this.c + ", temperature=" + this.d + ", voltage=" + this.e + ", isCharging=" + this.f + ", isPlugged=" + this.f182g + ", plugged=" + this.f183h + '}';
    }
}
