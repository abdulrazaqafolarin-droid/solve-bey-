package com.bytedance.sdk.openadsdk.multipro.oq;

import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    public boolean bob;
    public long csi;
    public boolean fou;
    public boolean kq;
    public boolean oq;
    public long rhi;
    public long rjo;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.oq.kq$kq, reason: collision with other inner class name */
    public interface InterfaceC0100kq {
        kq rhi();
    }

    public kq bob(boolean z2) {
        this.oq = z2;
        return this;
    }

    public kq fou(boolean z2) {
        this.bob = z2;
        return this;
    }

    public kq kq(boolean z2) {
        this.fou = z2;
        return this;
    }

    public kq oq(boolean z2) {
        this.kq = z2;
        return this;
    }

    public kq bob(long j) {
        this.rjo = j;
        return this;
    }

    public kq kq(long j) {
        this.csi = j;
        return this;
    }

    public kq oq(long j) {
        this.rhi = j;
        return this;
    }

    public JSONObject kq() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.kq);
            jSONObject.put("isFromVideoDetailPage", this.oq);
            jSONObject.put("isFromDetailPage", this.bob);
            jSONObject.put("duration", this.csi);
            jSONObject.put("totalPlayDuration", this.rhi);
            jSONObject.put("currentPlayPosition", this.rjo);
            jSONObject.put("isAutoPlay", this.fou);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static kq kq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        kq kqVar = new kq();
        kqVar.oq(jSONObject.optBoolean("isCompleted"));
        kqVar.bob(jSONObject.optBoolean("isFromVideoDetailPage"));
        kqVar.fou(jSONObject.optBoolean("isFromDetailPage"));
        kqVar.kq(jSONObject.optLong("duration"));
        kqVar.oq(jSONObject.optLong("totalPlayDuration"));
        kqVar.bob(jSONObject.optLong("currentPlayPosition"));
        kqVar.kq(jSONObject.optBoolean("isAutoPlay"));
        return kqVar;
    }
}
