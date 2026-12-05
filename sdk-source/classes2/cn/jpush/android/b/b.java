package cn.jpush.android.b;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b implements Serializable {
    private static final long serialVersionUID = 2310616383854860780L;
    public String a;
    public long b;
    public String c;
    public boolean d;
    public long e;
    public double f = 200.0d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f349g = 200.0d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f353k;
    public int l;
    public int m;
    public int n;
    public long o;
    public String p;
    public int q;
    public String r;
    public int s;
    public cn.jpush.android.d.d t;

    public static b a(Context context, JSONObject jSONObject) {
        try {
            if (jSONObject == null) {
                Logger.w("Geofence", "geofence json is null");
                return null;
            }
            b bVar = new b();
            Logger.d("Geofence", "geofence message:" + jSONObject.toString());
            bVar.f353k = jSONObject.optString("op");
            bVar.a = jSONObject.optString("geofenceid");
            bVar.f352j = jSONObject.optString("name");
            bVar.b = jSONObject.optLong("radius");
            bVar.c = jSONObject.optString("status");
            bVar.d = jSONObject.optBoolean("repeat");
            bVar.l = jSONObject.optInt("repeat_week_num");
            bVar.m = jSONObject.optInt("repeat_day_num");
            bVar.n = jSONObject.optInt("repeat_time");
            bVar.e = jSONObject.optLong("expiration");
            bVar.f351i = jSONObject.optInt("type", 1);
            bVar.f = jSONObject.optDouble("lon", 200.0d);
            bVar.f349g = jSONObject.optDouble("lat", 200.0d);
            bVar.o = jSONObject.optLong("lastTime");
            bVar.p = jSONObject.optString("lastTimeWeek");
            bVar.q = jSONObject.optInt("weekNum");
            bVar.r = jSONObject.optString("lastTimeDay");
            bVar.s = jSONObject.optInt("dayNum");
            bVar.f350h = jSONObject.optString("lastGeoStatus");
            String strOptString = jSONObject.optString("entity");
            if (!TextUtils.isEmpty(strOptString)) {
                bVar.t = cn.jpush.android.d.d.a(strOptString, context.getPackageName(), JCoreHelper.getAppKey(context), 0L);
            }
            return bVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void b(JSONObject jSONObject) {
        try {
            if (jSONObject.has("name")) {
                this.f352j = jSONObject.optString("name");
            }
            long jOptLong = jSONObject.optLong("radius", -1L);
            if (jOptLong > 0) {
                this.b = jOptLong;
            }
            if (jSONObject.has("status")) {
                this.c = jSONObject.optString("status");
            }
            if (jSONObject.has("repeat")) {
                boolean zOptBoolean = jSONObject.optBoolean("repeat");
                this.d = zOptBoolean;
                if (zOptBoolean) {
                    if (jSONObject.has("repeat_week_num")) {
                        this.l = jSONObject.optInt("repeat_week_num");
                    }
                    if (jSONObject.has("repeat_day_num")) {
                        this.m = jSONObject.optInt("repeat_day_num");
                    }
                    if (jSONObject.has("repeat_time")) {
                        this.n = jSONObject.optInt("repeat_time");
                    }
                }
            }
            if (jSONObject.has("expiration")) {
                this.e = jSONObject.optLong("expiration");
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TtmlNode.CENTER);
            if (jSONObjectOptJSONObject != null) {
                double dOptDouble = jSONObjectOptJSONObject.optDouble("lon", 200.0d);
                double dOptDouble2 = jSONObjectOptJSONObject.optDouble("lat", 200.0d);
                if (dOptDouble >= -180.0d && dOptDouble <= 180.0d && dOptDouble2 >= -90.0d && dOptDouble2 <= 90.0d) {
                    this.f = dOptDouble;
                    this.f349g = dOptDouble2;
                    return;
                }
                Logger.w("Geofence", "update center failed because value invalid, [" + dOptDouble2 + "," + dOptDouble + "]");
            }
        } catch (Throwable unused) {
        }
    }

    public static b a(JSONObject jSONObject) {
        try {
            if (jSONObject == null) {
                Logger.w("Geofence", "geofence json is null");
                return null;
            }
            b bVar = new b();
            Logger.d("Geofence", "geofence message:" + jSONObject.toString());
            bVar.f353k = jSONObject.optString("op");
            bVar.a = jSONObject.optString("geofenceid");
            bVar.f352j = jSONObject.optString("name");
            bVar.b = jSONObject.optLong("radius");
            bVar.c = jSONObject.optString("status");
            bVar.d = jSONObject.optBoolean("repeat");
            bVar.l = jSONObject.optInt("repeat_week_num");
            bVar.m = jSONObject.optInt("repeat_day_num");
            bVar.n = jSONObject.optInt("repeat_time");
            bVar.e = jSONObject.optLong("expiration");
            bVar.f351i = jSONObject.optInt("type", 1);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TtmlNode.CENTER);
            if (jSONObjectOptJSONObject != null) {
                bVar.f = jSONObjectOptJSONObject.optDouble("lon", 200.0d);
                bVar.f349g = jSONObjectOptJSONObject.optDouble("lat", 200.0d);
            }
            return bVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("op", this.f353k);
            jSONObject.put("geofenceid", this.a);
            jSONObject.put("name", this.f352j);
            jSONObject.put("radius", this.b);
            jSONObject.put("status", this.c);
            jSONObject.put("repeat", this.d);
            jSONObject.put("repeat_week_num", this.l);
            jSONObject.put("repeat_day_num", this.m);
            jSONObject.put("repeat_time", this.n);
            jSONObject.put("expiration", this.e);
            jSONObject.put("type", this.f351i);
            jSONObject.put("lon", this.f);
            jSONObject.put("lat", this.f349g);
            jSONObject.put("lastTime", this.o);
            jSONObject.put("lastTimeWeek", this.p);
            jSONObject.put("weekNum", this.q);
            jSONObject.put("lastTimeDay", this.r);
            jSONObject.put("dayNum", this.s);
            jSONObject.put("lastGeoStatus", this.f350h);
            cn.jpush.android.d.d dVar = this.t;
            if (dVar != null) {
                jSONObject.put("entity", dVar.f356i);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void a(b bVar) {
        this.f350h = bVar.f350h;
        this.o = bVar.o;
        this.p = bVar.p;
        this.r = bVar.r;
        this.q = bVar.q;
        this.s = bVar.s;
    }
}
