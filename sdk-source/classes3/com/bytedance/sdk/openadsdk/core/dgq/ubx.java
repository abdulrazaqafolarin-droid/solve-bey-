package com.bytedance.sdk.openadsdk.core.dgq;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ubx {
    public static void kq(String str, int i, String str2, String str3, String str4, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        if (TextUtils.isEmpty(str2)) {
            str2 = com.bytedance.sdk.openadsdk.core.syt.kq(i);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_source", str);
            com.bytedance.sdk.openadsdk.core.model.uml.kq kqVarZp = umlVar.zp();
            if (kqVarZp != null) {
                jSONObject.put("tpl_id", kqVarZp.fou());
                if ("Web".equals(str)) {
                    if (kqVarZp.vvw()) {
                        jSONObject.put("engine_version", "v3");
                    } else {
                        jSONObject.put("engine_version", "v1");
                    }
                }
            } else if (umlVar.yo() != null) {
                jSONObject.put("tpl_id", umlVar.yo().kq());
                if ("Web".equals(str)) {
                    jSONObject.put("engine_version", "v3");
                }
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.mxq.bob.kq().kq(com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq(kq(str3)).bob(str4).csi(umlVar != null ? umlVar.jp() : "").oq(i).oq(jSONObject.toString()).rhi(str2));
    }

    private static int kq(String str) {
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return 1;
            case "rewarded_video":
                return 7;
            case "open_ad":
                return 3;
            case "fullscreen_interstitial_ad":
                return 8;
            case "interaction":
                return 2;
            default:
                return 5;
        }
    }
}
