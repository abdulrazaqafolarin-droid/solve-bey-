package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wki {
    private int bob;
    private String kq;
    private String oq;

    public int bob() {
        return this.bob;
    }

    @Nullable
    public JSONObject fou() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("u", this.kq);
            jSONObject.put("ft", this.bob);
            jSONObject.put("fu", this.oq);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public String kq() {
        return this.kq;
    }

    public String oq() {
        return this.oq;
    }

    public void kq(String str) {
        this.kq = str;
    }

    public void oq(String str) {
        this.oq = str;
    }

    public void kq(int i) {
        this.bob = i;
    }
}
