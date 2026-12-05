package cn.jiguang.commons.a;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class fq extends a {
    private AtomicReference<String> c = new AtomicReference<>(null);
    private static final String b = hf.a(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 106, 124, 119, 101, 69, 83, 52, 97, 102, 103, 6, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 102, 89, 15, 115, 112, 57, 39, 81, 69, 46, 57, 117});
    public static String a = "";

    public static fq b() {
        return fr.a;
    }

    @Override // cn.jiguang.commons.a.a
    public final String a() {
        return "JDeviceIp";
    }

    @Override // cn.jiguang.commons.a.a
    public final void a(boolean z) {
        try {
            String strB = ay.a().b(2800, z);
            String strB2 = ay.a().b(2801, z);
            di.a("JDeviceIp", "ipv6 server: " + strB + ", method: " + strB2);
            if (TextUtils.isEmpty(strB) && TextUtils.isEmpty(strB2)) {
                di.a("JDeviceIp", "no ip data to report");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (TextUtils.isEmpty(strB)) {
                    strB = "";
                }
                jSONObject.put("ipv6", strB);
                if (!TextUtils.isEmpty(strB2)) {
                    jSONObject.put("ip2", strB2);
                }
                be.a().a(jSONObject, "ip_info");
                di.a("JDeviceIp", "ip info report success");
            } catch (JSONException e) {
                di.d("JDeviceIp", "create report json failed: " + e.getMessage());
            }
            a.a("JDeviceIp");
        } catch (Throwable th) {
            di.d("JDeviceIp", "ip err:" + th.getMessage());
        }
    }
}
