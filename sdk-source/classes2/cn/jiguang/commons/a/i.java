package cn.jiguang.commons.a;

import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class i {
    public long a;
    public long b;
    public long c;
    public AtomicBoolean d = new AtomicBoolean(false);
    public int e;
    private Object f;

    public i() {
    }

    public static i a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            i iVar = new i();
            iVar.f = jSONObject.optString("value", "");
            iVar.a = jSONObject.optLong("expiredTime", 0L);
            iVar.b = jSONObject.optLong("cacheTime", 0L);
            return iVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final String b() {
        try {
            JSONObject jSONObject = new JSONObject();
            Object objValueOf = this.f;
            if (objValueOf == null) {
                objValueOf = "";
            } else if (!(objValueOf instanceof String) && !(objValueOf instanceof Number) && !(objValueOf instanceof Boolean)) {
                objValueOf = String.valueOf(objValueOf);
            }
            jSONObject.put("value", objValueOf);
            jSONObject.put("expiredTime", this.a);
            jSONObject.put("cacheTime", this.b);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    public final String c() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", "");
            jSONObject.put("expiredTime", this.a);
            jSONObject.put("cacheTime", this.b);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    public final Object d() {
        return this.f;
    }

    public final String toString() {
        return "CacheValue{value=" + this.f + ", expiredTime=" + this.a + ", cacheTime=" + this.b + '}';
    }

    public i(Object obj, long j2, long j3) {
        this.f = obj;
        this.a = j2;
        this.b = j3;
    }

    public final void a(Object obj, long j2, long j3) {
        this.f = obj;
        this.a = j2;
        this.b = j3;
    }

    public final boolean a() {
        return this.a <= 0 || Math.abs(System.currentTimeMillis() - this.b) < this.a;
    }
}
