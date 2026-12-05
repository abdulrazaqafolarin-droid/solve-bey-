package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class gm {
    public static int kq = 1;
    public static int oq = 2;
    private int bob = 5;
    private int fou = 30;
    private int csi = 70;
    private int rhi = 1;
    private int rjo = kq;
    private int syt = 0;
    private int dgq = 0;
    private int nn = 3;

    public int bob() {
        return this.syt;
    }

    public int csi() {
        return this.fou;
    }

    public int fou() {
        return this.bob;
    }

    public int kq() {
        return this.nn;
    }

    public int oq() {
        return this.dgq;
    }

    public int rhi() {
        return this.csi;
    }

    public int rjo() {
        return this.rhi;
    }

    public int syt() {
        return this.rjo;
    }

    public void bob(int i) {
        this.syt = i;
    }

    public void csi(int i) {
        this.fou = i;
    }

    public void fou(int i) {
        this.bob = i;
    }

    public void kq(int i) {
        this.nn = i;
    }

    public void oq(int i) {
        this.dgq = i;
    }

    public void rhi(int i) {
        this.csi = i;
    }

    public void rjo(int i) {
        this.rhi = i;
    }

    public void syt(int i) {
        this.rjo = i;
    }

    public boolean kq(boolean z2) {
        if (z2) {
            int i = this.syt;
            return i == 1 || i == 3;
        }
        int i2 = this.syt;
        return i2 == 3 || i2 == 2;
    }

    public JSONObject kq(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("ceiling_time", this.bob);
            jSONObject.put("ceiling_ratio", this.fou);
            jSONObject.put("expand_ratio", this.csi);
            jSONObject.put("back_type", this.rhi);
            jSONObject.put("boc_return_type", this.rjo);
            jSONObject.put("pre_render_status", this.syt);
            jSONObject.put("pre_render_use_gecko", this.dgq);
            jSONObject.put("pre_render_add_type", this.nn);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.bob("InteractionParams", th.getMessage());
        }
        return jSONObject;
    }
}
