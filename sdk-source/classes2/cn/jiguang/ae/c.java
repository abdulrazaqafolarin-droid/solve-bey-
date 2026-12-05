package cn.jiguang.ae;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.ar.h;
import cn.jiguang.ar.j;
import cn.jiguang.ar.s;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.r.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private String a;
    private int b;
    private String c;
    private String d;
    private String e;
    private long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f28g;

    public c a(int i2) {
        this.b = i2;
        return this;
    }

    public c b(String str) {
        this.c = str;
        return this;
    }

    public c c(String str) {
        this.d = str;
        return this;
    }

    public c d(String str) {
        this.e = str;
        return this;
    }

    public c e(String str) {
        this.f28g = str;
        return this;
    }

    public String toString() {
        return "RegKeyInfo{deviceId='" + this.a + "', deviceIdFromType=" + this.b + ", imei='" + this.c + "', androidId='" + this.d + "', uuid='" + this.e + "', genIdTimeStamp=" + this.f + ", newImei='" + this.f28g + "'}";
    }

    public c a(long j2) {
        this.f = j2;
        return this;
    }

    public void b(Context context) {
        try {
            String str = (String) l.a(context, g.e());
            if (TextUtils.isEmpty(str)) {
                f.c("RegKeyInfo", "no sp cid info");
                return;
            }
            String str2 = cn.jiguang.a.a.f4j;
            String strB = s.b(str, str2);
            a(h.a);
            JSONObject jSONObject = new JSONObject(strB);
            jSONObject.put("deviceIdFromType", this.b);
            jSONObject.put("newImei", this.f28g);
            String strA = s.a(jSONObject.toString(), str2);
            if (!TextUtils.isEmpty(strA)) {
                j.a("r_key_info", strA);
            }
            f.c("RegKeyInfo", "save reg key info: " + jSONObject);
        } catch (Throwable unused) {
        }
    }

    public String c(Context context) {
        String strE = j.e("r_key_info");
        if (TextUtils.isEmpty(strE)) {
            f.c("RegKeyInfo", "no reg info in cache");
            return "";
        }
        String strB = s.b(strE, cn.jiguang.a.a.f4j);
        f.c("RegKeyInfo", "get reg key info: " + strB);
        return !TextUtils.isEmpty(strB) ? strB : "";
    }

    public c a(String str) {
        this.a = str;
        return this;
    }

    public void a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceId", this.a);
            jSONObject.put("imei", this.c);
            jSONObject.put("androidId", this.d);
            jSONObject.put("uuid", this.e);
            jSONObject.put("genIdTimeStamp", this.f);
            l.a(context, (g<?>[]) new g[]{g.e().a(s.a(jSONObject.toString(), cn.jiguang.a.a.f4j))});
        } catch (Throwable unused) {
        }
    }
}
