package com.bytedance.sdk.component.syt.oq;

import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    public int bob;
    public int fou;
    public int kq;
    public int oq;

    public kq(int i, int i2, int i3, int i4) {
        this.kq = i;
        this.oq = i2;
        this.bob = i3;
        this.fou = i4;
    }

    public JSONObject kq() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_thread_num", this.kq);
            jSONObject.put("sdk_max_thread_num", this.oq);
            jSONObject.put("app_thread_num", this.bob);
            jSONObject.put("app_max_thread_num", this.fou);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
