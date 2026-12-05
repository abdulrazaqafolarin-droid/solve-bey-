package com.bytedance.sdk.openadsdk.fou;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nn {
    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject oq(uml umlVar, String str, int i, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject2.put("error_msg", str);
            }
            jSONObject2.put("ad_show_order", i + 1);
            jSONObject2.put("interaction_method", umlVar.uaj());
            jSONObject2.put("real_interaction_method", umlVar.ui());
            jSONObject2.put("render_time_out", com.bytedance.sdk.openadsdk.core.sns.fou().xn());
            jSONObject2.put("has_show_endcard", umlVar.mxq());
            jSONObject2.put("video_skip_result", com.bytedance.sdk.openadsdk.core.sns.fou().wki(String.valueOf(umlVar.tt())));
            if (jSONObject != null && jSONObject.length() > 0) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        jSONObject2.put(next, jSONObject.get(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        return jSONObject2;
    }

    public static void kq(uml umlVar, String str, String str2, String str3) {
        kq(umlVar, str, str2, str3, null);
    }

    public static void kq(uml umlVar, String str, String str2, String str3, JSONObject jSONObject) {
        kq(umlVar, str, str2, str3, jSONObject, 0);
    }

    public static void kq(final uml umlVar, String str, String str2, final String str3, final JSONObject jSONObject, final int i) {
        if (umlVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        bob.kq(System.currentTimeMillis(), umlVar, str2, str, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.nn.1
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                return nn.oq(umlVar, str3, i, jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                if (jSONObject == null) {
                    return super.oq();
                }
                long jSns = umlVar.sns();
                if (jSns < 0) {
                    long jDgq = umlVar.dgq();
                    if (jDgq > 0) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - jDgq;
                        if (jElapsedRealtime > 0) {
                            jSns = jElapsedRealtime;
                        }
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("duration", jSns);
                } catch (Exception e) {
                    fax.bob(e.getMessage(), new Object[0]);
                }
                return jSONObject2;
            }
        });
    }

    public static void kq(String str, boolean z2, boolean z3, uml umlVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("has_close_invoke", z2 ? 1 : 2);
            jSONObject.put("has_show_invoke", z3 ? 1 : 2);
            kq(umlVar, str, umlVar != null ? umlVar.csi() : null, null, jSONObject);
        } catch (JSONException unused) {
        }
    }

    public static void kq(uml umlVar, String str, int i) {
        kq(umlVar, "close".equals(str) ? "close_listen_empty" : "show_listen_empty", umlVar != null ? umlVar.csi() : null, null, null, i);
    }
}
