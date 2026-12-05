package com.bytedance.sdk.openadsdk.fou.oq;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob implements oq {
    oq kq;

    @Override // com.bytedance.sdk.openadsdk.fou.oq.oq
    public void kq(JSONObject jSONObject, long j) throws JSONException {
        oq oqVar = this.kq;
        if (oqVar != null) {
            oqVar.kq(jSONObject, j);
        }
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        jSONObject.put("event_ts", j);
    }
}
