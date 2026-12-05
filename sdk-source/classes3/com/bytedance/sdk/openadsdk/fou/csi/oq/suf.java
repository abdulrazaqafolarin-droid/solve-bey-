package com.bytedance.sdk.openadsdk.fou.csi.oq;

import com.bytedance.sdk.component.utils.fax;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class suf extends bob {
    private final int bob;
    private final String csi;
    private final int fou;
    private long kq;
    private long oq;

    public suf(com.bykv.vk.openvk.kq.kq.kq.bob.kq kqVar) {
        this.bob = kqVar.kq();
        this.fou = kqVar.oq();
        this.csi = kqVar.bob();
    }

    public void kq(long j) {
        this.kq = j;
    }

    public void oq(long j) {
        this.oq = j;
    }

    @Override // com.bytedance.sdk.openadsdk.fou.csi.oq.bob
    public void kq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.kq);
            jSONObject.put("total_duration", this.oq);
            jSONObject.put("error_code", this.bob);
            jSONObject.put("extra_error_code", this.fou);
            jSONObject.put("error_message", this.csi);
        } catch (Throwable th) {
            fax.bob("PlayErrorModel", th.getMessage());
        }
    }
}
