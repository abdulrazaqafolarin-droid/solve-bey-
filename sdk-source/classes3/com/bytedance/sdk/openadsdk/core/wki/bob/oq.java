package com.bytedance.sdk.openadsdk.core.wki.bob;

import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    public static void kq(uml umlVar) {
        if (ha.oq(umlVar)) {
            com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, "playable_preload", "preload_start", (JSONObject) null);
        }
    }

    public static void kq(uml umlVar, long j, long j2) {
        if (umlVar != null) {
            if (ha.bob(umlVar) || ha.oq(umlVar)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("loadzip_success_time", j);
                    jSONObject.put("unzip_success_time", j2);
                } catch (JSONException e) {
                    fax.kq("PlayableEvent", "onSuccess json error", e);
                }
                com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, "playable_preload", "preload_success", jSONObject);
            }
        }
    }

    public static void kq(uml umlVar, int i, String str) {
        if (umlVar != null) {
            if (ha.bob(umlVar) || ha.oq(umlVar)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i);
                    jSONObject.put("error_reason", str);
                } catch (JSONException e) {
                    fax.kq("PlayableEvent", "onFail json error", e);
                }
                com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, "playable_preload", "preload_fail", jSONObject);
            }
        }
    }
}
