package com.bytedance.sdk.openadsdk.fou.csi.oq;

import com.bytedance.sdk.component.utils.fax;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wki extends bob {
    public long bob;
    public long kq;
    public int oq;

    public void kq(long j) {
        this.kq = j;
    }

    public void oq(long j) {
        this.bob = j;
    }

    public void kq(int i) {
        this.oq = i;
    }

    @Override // com.bytedance.sdk.openadsdk.fou.csi.oq.bob
    public void kq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.kq);
            jSONObject.put("buffers_count", this.oq);
            jSONObject.put("total_duration", this.bob);
        } catch (Throwable th) {
            fax.bob("PlayBufferModel", th.getMessage());
        }
    }
}
