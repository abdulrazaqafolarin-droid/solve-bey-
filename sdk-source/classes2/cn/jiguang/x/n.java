package cn.jiguang.x;

import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class n {
    public int a;
    public String b;
    public String c;
    public long d;
    public String e;
    public double f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f292i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f293j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f294k = 0;

    public n(int i2, String str, String str2, long j2, String str3, double d, double d2, long j3) {
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = str3;
        this.f = d;
        this.f290g = d2;
        this.f291h = j3;
    }

    public n a(int i2) {
        this.f294k = i2;
        return this;
    }

    public JSONObject a(Set<String> set) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.a);
            jSONObject.put("appkey", this.b);
            jSONObject.put("sdkver", this.c);
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, 0);
            long j2 = this.d;
            if (j2 != 0) {
                jSONObject.put("uid", j2);
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("opera", str);
            }
            if (a(this.f, this.f290g)) {
                jSONObject.put("lat", this.f);
                jSONObject.put("lng", this.f290g);
                jSONObject.put("time", this.f291h);
            }
            if (set != null && !set.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("fail_ips", jSONArray);
            }
            int i2 = this.f292i;
            if (i2 != 0) {
                jSONObject.put("ips_flag", i2);
            }
            int i3 = this.f293j;
            if (i3 != 0) {
                jSONObject.put("report_flag", i3);
            }
            int i4 = this.f294k;
            if (i4 >= 0) {
                if (i4 == 0) {
                    i4 = 1;
                }
                jSONObject.put("cert_ver", i4);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private static boolean a(double d, double d2) {
        return d > -90.0d && d < 90.0d && d2 > -180.0d && d2 < 180.0d;
    }
}
