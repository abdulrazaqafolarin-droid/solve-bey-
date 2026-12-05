package com.bytedance.adsdk.ugeno.bob;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.csi;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    public static String kq(String str, JSONObject jSONObject) {
        kq kqVarBob;
        kq.InterfaceC0013kq interfaceC0013kqKq;
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                return (!str.startsWith("${") || !str.endsWith("}") || (kqVarBob = csi.kq().bob()) == null || (interfaceC0013kqKq = kqVarBob.kq(str.substring(2, str.length() + (-1)))) == null) ? str : (String) interfaceC0013kqKq.kq(jSONObject);
            } catch (Throwable unused) {
            }
        }
        return str;
    }
}
