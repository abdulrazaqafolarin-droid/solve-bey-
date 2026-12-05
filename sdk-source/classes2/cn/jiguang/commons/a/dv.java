package cn.jiguang.commons.a;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class dv {
    private final Context a;
    private final du b;

    private dv() {
        Context contextA = gy.a();
        this.a = contextA;
        this.b = new du(contextA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("report_type", 2);
            jSONObject.put("local_v", ea.d());
            be.a().a(jSONObject, "xstats");
        } catch (Throwable unused) {
        }
    }

    public /* synthetic */ dv(byte b) {
        this();
    }

    public static void a() {
        di.a("JSM", "force d...");
        dv dvVar = dy.a;
        Context contextA = gy.a();
        String str = dt.f117g;
        dvVar.a(str, dt.a(contextA, str), false, false);
    }

    public static /* synthetic */ void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("report_type", 1);
            jSONObject.put("local_v", ea.d());
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("download_v", new JSONObject(str).optString("v"));
            }
            be.a().a(jSONObject, "xstats");
        } catch (Throwable unused) {
        }
    }

    private void a(String str, String str2, boolean z, boolean z2) {
        ei.a().a(new dw(this, ec.b(), z, z2, str, str2), ep.NETWORK);
    }

    public final void a(String str, boolean z) {
        boolean zEquals;
        ec ecVarB = ec.b();
        String strA = dt.a(this.a, str);
        if (!he.d(strA)) {
            ecVarB.k(3064);
            a(str, strA, true, z);
            return;
        }
        ecVarB.k(3065);
        ec ecVarB2 = ec.b();
        String strB = dz.b();
        StringBuilder sb = new StringBuilder("c m: ");
        sb.append(strB != null ? strB : "null");
        di.a("JSM", sb.toString());
        if (TextUtils.isEmpty(strB)) {
            ecVarB2.k(3068);
            di.a("JSM", "no c m, no verify");
            zEquals = false;
        } else {
            String strE = he.e(strA);
            StringBuilder sb2 = new StringBuilder("a m: ");
            sb2.append(strE != null ? strE : "null");
            di.a("JSM", sb2.toString());
            zEquals = TextUtils.equals(strB, strE);
        }
        if (!zEquals) {
            ecVarB.k(3066);
            a(str, strA, true, z);
            return;
        }
        ecVarB.k(3067);
        di.a("JSM", "local ok, load");
        ea.a(strA, z);
        if (dz.e()) {
            b();
            dz.g();
        }
    }
}
