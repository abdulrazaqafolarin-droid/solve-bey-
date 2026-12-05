package cn.jiguang.z;

import android.content.Context;
import android.util.Base64;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jiguang.ar.s;
import cn.jiguang.ar.u;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class b {
    private static String a(String str) {
        if (str == null) {
            str = "";
        }
        try {
            byte[] bArrA = u.a(str.getBytes("UTF-8"));
            return bArrA == null ? "" : u.b(bArrA).toLowerCase(Locale.US);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static JSONObject a(String str, int i2, String str2, byte[] bArr, long j2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sc", str);
        jSONObject.put(CmcdConfiguration.KEY_STREAM_TYPE, i2);
        jSONObject.put("u", j2);
        jSONObject.put(TtmlNode.TAG_P, a(str3));
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("k", str2);
        jSONObject.put("sk", bArr != null ? Base64.encodeToString(bArr, 2) : "");
        return jSONObject;
    }

    public static void a(Context context, cn.jiguang.ab.b.a aVar, String str) {
        if (context == null || aVar == null) {
            return;
        }
        try {
            cn.jiguang.v.b.a(context, a(str, aVar.b, aVar.c, aVar.a, aVar.d, aVar.e), "backend_decrypt");
        } catch (Throwable th) {
            cn.jiguang.r.f.b("BackendDecryptReporter", "report(AesKeyResult) failed", th);
        }
    }

    public static void a(Context context, cn.jiguang.t.g.a aVar) {
        byte[] bArrA;
        if (context == null || aVar == null) {
            return;
        }
        try {
            s.a aVarF = aVar.f();
            int iD = aVarF != null ? aVarF.d() : -1;
            String str = "";
            if (aVarF != null) {
                byte[] bArrB = aVarF.b();
                str = bArrB != null ? new String(bArrB) : "";
                bArrA = a(aVarF);
            } else {
                bArrA = null;
            }
            cn.jiguang.v.b.a(context, a("t", iD, str, bArrA, aVar.a(), aVar.b()), "backend_decrypt");
        } catch (Throwable th) {
            cn.jiguang.r.f.b("BackendDecryptReporter", "report(ReportData) failed", th);
        }
    }

    private static byte[] a(s.a aVar) {
        if (aVar == null) {
            return null;
        }
        try {
            int iD = aVar.d();
            byte[] bArrA = aVar.a();
            if (3 == iD) {
                iD = 4;
            }
            cn.jiguang.ae.b bVar = new cn.jiguang.ae.b();
            bVar.a(iD);
            bVar.b(bArrA);
            return bVar.b();
        } catch (Throwable unused) {
            return null;
        }
    }
}
