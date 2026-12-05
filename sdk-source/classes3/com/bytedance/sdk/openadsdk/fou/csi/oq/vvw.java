package com.bytedance.sdk.openadsdk.fou.csi.oq;

import com.bytedance.sdk.component.utils.fax;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class vvw extends bob {
    private long bob;
    private long fou;
    private String kq;
    private long oq;

    public void bob(long j) {
        this.fou = j;
    }

    public void kq(String str) {
        this.kq = str;
    }

    public void oq(long j) {
        this.bob = j;
    }

    public void kq(long j) {
        this.oq = j;
    }

    @Override // com.bytedance.sdk.openadsdk.fou.csi.oq.bob
    public void kq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.kq);
            jSONObject.put("preload_size", this.oq);
            jSONObject.put("load_time", this.bob);
            jSONObject.put("local_cache", this.fou);
        } catch (Throwable th) {
            fax.bob("LoadVideoSuccessModel", th.getMessage());
        }
    }
}
