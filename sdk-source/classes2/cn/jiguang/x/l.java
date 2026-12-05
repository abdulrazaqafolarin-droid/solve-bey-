package cn.jiguang.x;

import android.text.TextUtils;
import java.util.LinkedHashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class l {
    LinkedHashSet<g> a;
    LinkedHashSet<g> b;
    LinkedHashSet<g> c;
    LinkedHashSet<g> d;
    LinkedHashSet<g> e;
    JSONObject f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    transient g f280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f281h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f282i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f283j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f284k;

    public l(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            this.a = a(jSONObject, "ips");
            this.b = a(jSONObject, "ssl_ips");
            this.c = a(jSONObject, "http_report");
            this.d = a(jSONObject, "https_report");
            this.e = a(jSONObject, "sis_ips");
            this.f281h = jSONObject.optBoolean("data_report");
            this.f = jSONObject.optJSONObject("tcp_report");
            this.f282i = jSONObject.optInt("cert_ver", 0);
            this.f283j = jSONObject.optInt("r_cert_ver", 0);
            this.f284k = jSONObject.optInt("c_cert_ver", 0);
            cn.jiguang.r.f.c("sis", "get sis=" + jSONObject.toString(2));
        } catch (Throwable unused) {
        }
    }

    private LinkedHashSet<g> a(JSONObject jSONObject, String str) {
        LinkedHashSet<g> linkedHashSet = new LinkedHashSet<>();
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            if (jSONArrayOptJSONArray != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    g gVarA = g.a(jSONArrayOptJSONArray.optString(i2, null));
                    if (gVarA != null && gVarA.a()) {
                        linkedHashSet.add(gVarA);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return linkedHashSet;
    }

    public boolean a() {
        LinkedHashSet<g> linkedHashSet;
        LinkedHashSet<g> linkedHashSet2 = this.a;
        return (linkedHashSet2 == null || linkedHashSet2.isEmpty()) && ((linkedHashSet = this.b) == null || linkedHashSet.isEmpty());
    }
}
