package com.bytedance.sdk.openadsdk.vvw.kq;

import com.bytedance.sdk.openadsdk.core.wf;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends com.bytedance.sdk.component.kq.fou<JSONObject, JSONObject> {
    private final wf kq;

    public fou(wf wfVar) {
        this.kq = wfVar;
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, wf wfVar) {
        nzeVar.kq("expressAdViewStartZoom", new fou(wfVar));
    }

    @Override // com.bytedance.sdk.component.kq.fou
    public JSONObject kq(String str, JSONObject jSONObject, com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        this.kq.fou(jSONObject);
        return null;
    }
}
