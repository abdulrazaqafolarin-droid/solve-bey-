package com.bytedance.sdk.openadsdk.vvw.kq;

import com.facebook.GraphResponse;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wki extends com.bytedance.sdk.component.kq.fou<JSONObject, JSONObject> {
    private WeakReference<com.bytedance.sdk.component.dgq.rhi> kq;

    public wki(com.bytedance.sdk.component.dgq.rhi rhiVar) {
        this.kq = new WeakReference<>(rhiVar);
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, com.bytedance.sdk.component.dgq.rhi rhiVar) {
        nzeVar.kq("preventTouchEvent", new wki(rhiVar));
    }

    @Override // com.bytedance.sdk.component.kq.fou
    public JSONObject kq(String str, JSONObject jSONObject, com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        try {
            boolean zOptBoolean = jSONObject.optBoolean("isPrevent", false);
            com.bytedance.sdk.component.dgq.rhi rhiVar = this.kq.get();
            if (rhiVar != null) {
                rhiVar.setIsPreventTouchEvent(zOptBoolean);
                jSONObject2.put(GraphResponse.SUCCESS_KEY, true);
            } else {
                jSONObject2.put(GraphResponse.SUCCESS_KEY, false);
            }
        } catch (Throwable unused) {
            jSONObject2.put(GraphResponse.SUCCESS_KEY, false);
        }
        return jSONObject2;
    }
}
