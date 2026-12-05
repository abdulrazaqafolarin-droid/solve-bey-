package com.bytedance.sdk.openadsdk.vvw.kq;

import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.wf;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi extends com.bytedance.sdk.component.kq.fou<JSONObject, JSONObject> {
    private final WeakReference<wf> kq;

    public rhi(wf wfVar) {
        this.kq = new WeakReference<>(wfVar);
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, wf wfVar) {
        nzeVar.kq("interactiveFinish", new rhi(wfVar));
    }

    @Override // com.bytedance.sdk.component.kq.fou
    public JSONObject kq(String str, JSONObject jSONObject, com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<wf> weakReference = this.kq;
        if (weakReference != null && weakReference.get() != null) {
            wf wfVar = this.kq.get();
            uml umlVarFou = wfVar.fou();
            try {
                boolean z2 = true;
                int i = 0;
                if (jSONObject.optInt("finish", 1) != 1) {
                    z2 = false;
                }
                int iOptInt = jSONObject.optInt("reduce_duration", -1);
                int iYn = umlVarFou != null ? umlVarFou.yn() : 0;
                if (iOptInt >= 0 && iYn >= 0) {
                    iOptInt = Math.min(iOptInt, iYn);
                } else if (iOptInt < 0) {
                    iOptInt = iYn >= 0 ? iYn : 0;
                }
                if (z2) {
                    wfVar.bob(iOptInt);
                } else {
                    i = -1;
                }
                jSONObject2.put("code", i);
                jSONObject2.put("reduce_duration", iOptInt);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.fax.bob("InteractiveFinishMethod", e.getMessage());
            }
        }
        return jSONObject2;
    }
}
