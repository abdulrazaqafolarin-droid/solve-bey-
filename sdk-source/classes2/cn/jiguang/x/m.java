package cn.jiguang.x;

import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class m {
    public String a;
    public int b;
    public g c;
    public long d;
    public long e;
    public long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f285g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f286h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f287i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f288j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f289k;

    public static m a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            try {
                m mVar = new m();
                mVar.a = jSONObject.optString("appkey");
                mVar.b = jSONObject.getInt("type");
                mVar.c = g.a(jSONObject.getString("addr"));
                mVar.e = jSONObject.getLong("rtime");
                mVar.f = jSONObject.getLong("interval");
                mVar.f285g = jSONObject.getInt("net");
                mVar.f289k = jSONObject.getInt(JThirdPlatFormInterface.KEY_CODE);
                mVar.d = jSONObject.optLong("uid");
                mVar.f286h = jSONObject.optDouble("lat");
                mVar.f287i = jSONObject.optDouble("lng");
                mVar.f288j = jSONObject.optLong("ltime");
                return mVar;
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public static LinkedList<m> a(String str) {
        LinkedList<m> linkedList = new LinkedList<>();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    linkedList.add(a(jSONArray.getJSONObject(i2)));
                }
            } catch (JSONException unused) {
            }
        }
        return linkedList;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.a)) {
                jSONObject.put("appkey", this.a);
            }
            jSONObject.put("type", this.b);
            jSONObject.put("addr", this.c.toString());
            jSONObject.put("rtime", this.e);
            jSONObject.put("interval", this.f);
            jSONObject.put("net", this.f285g);
            jSONObject.put(JThirdPlatFormInterface.KEY_CODE, this.f289k);
            long j2 = this.d;
            if (j2 != 0) {
                jSONObject.put("uid", j2);
            }
            if (a(this.f286h, this.f287i)) {
                jSONObject.put("lat", this.f286h);
                jSONObject.put("lng", this.f287i);
                jSONObject.put("ltime", this.f288j);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private static boolean a(double d, double d2) {
        return d > -90.0d && d < 90.0d && d2 > -180.0d && d2 < 180.0d;
    }
}
