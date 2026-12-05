package com.bytedance.sdk.openadsdk.core.ubx.rhi;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt {
    public void kq(String str, uml umlVar, String str2, Map<String, String> map) {
        if (map != null) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                String str3 = map.get("label");
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                String strJnr = umlVar.jnr();
                if (!"sendLogExtra".equals(str) || TextUtils.isEmpty(strJnr)) {
                    jSONObject.put("log_extra", strJnr);
                } else {
                    JSONObject jSONObject2 = new JSONObject(strJnr);
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (!"label".equals(entry.getKey())) {
                            jSONObject2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject.put("log_extra", jSONObject2.toString());
                }
                JSONObject jSONObject3 = new JSONObject();
                if ("sendAdExtra".equals(str)) {
                    for (Map.Entry<String, String> entry2 : map.entrySet()) {
                        if (!"label".equals(entry2.getKey())) {
                            jSONObject3.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                }
                jSONObject.put("ad_extra_data", jSONObject3.toString());
                jSONObject.putOpt("ua_policy", Integer.valueOf(umlVar.oz()));
                com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, "app_union", str2, str3, Long.parseLong(umlVar.dra()), 0L, jSONObject, fax.rjo(umlVar));
            } catch (Throwable unused) {
            }
        }
    }
}
