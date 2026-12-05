package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wcx {
    public static void kq(Context context, boolean z2, JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str, int i, WebView webView, com.bytedance.sdk.openadsdk.core.widget.csi csiVar) {
        int iOptInt = jSONObject.optInt("landingStyle");
        String strOptString = jSONObject.optString("url");
        String strOptString2 = jSONObject.optString("fallback_url");
        String strOptString3 = jSONObject.optString("title", "");
        boolean z3 = false;
        boolean z4 = jSONObject.optInt("only_loading", 0) == 1;
        try {
            jSONObject.put("is_activity", z2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, str, 1, jSONObject);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        if (iOptInt == 0) {
            if (webView != null) {
                webView.loadUrl(strOptString);
                com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, str, 2, (JSONObject) null);
            } else {
                com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, str, -1, (JSONObject) null);
            }
        } else if (iOptInt == 1 || iOptInt == 8) {
            com.bytedance.sdk.openadsdk.mxq.kq.oq oqVar = new com.bytedance.sdk.openadsdk.mxq.kq.oq();
            oqVar.kq(com.bytedance.sdk.openadsdk.fou.oq.kq.oq);
            oqVar.kq(umlVar);
            oqVar.oq(str);
            oqVar.kq(-1);
            oqVar.kq(false);
            oqVar.oq(umlVar.wqw());
            com.bytedance.sdk.openadsdk.fou.bob.kq(oqVar);
            com.bytedance.sdk.openadsdk.utils.uml.kq(context, strOptString, umlVar, com.bytedance.sdk.openadsdk.fou.oq.kq.oq, true);
        } else {
            if (iOptInt != 2) {
                if (iOptInt == 3) {
                    gm gmVar = new gm(umlVar);
                    gmVar.kq(strOptString3);
                    gmVar.kq(z4);
                    nz.kq(context, strOptString, umlVar, i, str, false, gmVar);
                }
                if (csiVar == null && z3) {
                    csiVar.kq();
                    return;
                }
            }
            if (!com.bytedance.sdk.openadsdk.utils.uml.kq(context, strOptString, umlVar, str)) {
                com.bytedance.sdk.openadsdk.mxq.kq.oq oqVar2 = new com.bytedance.sdk.openadsdk.mxq.kq.oq();
                oqVar2.kq(com.bytedance.sdk.openadsdk.fou.oq.kq.oq);
                oqVar2.kq(umlVar);
                oqVar2.oq(str);
                oqVar2.kq(-1);
                oqVar2.kq(false);
                oqVar2.oq(umlVar.wqw());
                com.bytedance.sdk.openadsdk.fou.bob.kq(oqVar2);
                HashMap map = new HashMap();
                map.put("deeplink_url", strOptString);
                map.put("fallback_url", strOptString2);
                map.put("jsb_deeplink", 1);
                com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, str, "open_fallback_url", map);
                com.bytedance.sdk.openadsdk.utils.uml.kq(context, strOptString2, umlVar, com.bytedance.sdk.openadsdk.fou.oq.kq.oq, true);
            }
        }
        z3 = true;
        if (csiVar == null) {
        }
    }
}
