package com.bytedance.sdk.openadsdk.fou.csi.oq;

import com.bytedance.sdk.component.utils.fax;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends bob {
    private int bob;
    private int fou;
    private long kq;
    private long oq;

    public void kq(long j) {
        this.kq = j;
    }

    public void oq(long j) {
        this.oq = j;
    }

    public void kq(int i) {
        this.bob = i;
    }

    public void oq(int i) {
        this.fou = i;
    }

    @Override // com.bytedance.sdk.openadsdk.fou.csi.oq.bob
    public void kq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.kq);
            jSONObject.put("total_duration", this.oq);
            jSONObject.put("vbtt_skip_type", this.bob);
            jSONObject.put("skip_reason", this.fou);
        } catch (Throwable th) {
            fax.bob("EndcardSkipModel", th.getMessage());
        }
    }
}
