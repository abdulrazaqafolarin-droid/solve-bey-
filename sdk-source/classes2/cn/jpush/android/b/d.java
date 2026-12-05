package cn.jpush.android.b;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.ad.n;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.n.e;
import cn.jpush.android.n.f;
import com.applovin.sdk.AppLovinEventTypes;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    private c a;
    private f b;

    public static final class a {
        private static final d a = new d();
    }

    private d() {
        f();
    }

    public static d a() {
        return a.a;
    }

    private void f() {
        Context contextA = n.a();
        e.a().a(contextA);
        this.a = new cn.jpush.android.b.a(contextA);
        this.b = new f(contextA);
    }

    public void b() {
        this.a.b();
    }

    public void c() {
        this.a.a();
    }

    public void d() {
        this.b.a();
    }

    public void e() {
        this.b.b();
    }

    public void a(int i2) {
        e.a().a(i2);
    }

    public void a(long j2) {
        this.a.a(j2);
    }

    public void a(long j2, int i2, cn.jpush.android.n.d dVar) {
        this.b.a(j2, i2, dVar);
    }

    public void a(b bVar) {
        Logger.dd("GeofenceManager", "recv geofence...");
        e.a().b(bVar);
    }

    public void a(cn.jpush.android.n.b bVar) {
        this.b.a(bVar);
    }

    public void a(String str) {
        e.a().a(str);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    public void a(JSONObject jSONObject) {
        byte b;
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
            if (jSONObject2 == null || jSONObject2.length() <= 0) {
                return;
            }
            String strOptString = jSONObject2.optString("op");
            String strOptString2 = jSONObject2.optString("geofenceid");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                int iHashCode = strOptString.hashCode();
                if (iHashCode != 96417) {
                    if (iHashCode != 99339) {
                        if (iHashCode == 116009 && strOptString.equals("upd")) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                    } else if (strOptString.equals("del")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                } else if (strOptString.equals("add")) {
                    b = 0;
                } else {
                    b = -1;
                }
                if (b == 0) {
                    e.a().b(b.a(jSONObject2));
                    return;
                }
                if (b == 1) {
                    e.a().a(strOptString2, jSONObject2, true);
                    return;
                }
                if (b == 2) {
                    e.a().a(strOptString2);
                    return;
                }
                Logger.w("GeofenceManager", "operation " + strOptString + " not supported");
                return;
            }
            Logger.w("GeofenceManager", "json error: required key not found");
        } catch (Throwable th) {
            Logger.w("GeofenceManager", "json error:" + th);
        }
    }
}
