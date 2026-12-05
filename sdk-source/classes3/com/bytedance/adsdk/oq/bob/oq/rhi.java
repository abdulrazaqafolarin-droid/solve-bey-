package com.bytedance.adsdk.oq.bob.oq;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi implements bob {
    private final com.bytedance.adsdk.oq.bob.kq.bob bob;
    private final com.bytedance.adsdk.oq.bob.kq.rhi csi;
    private final wcx.oq dgq;
    private final com.bytedance.adsdk.oq.bob.kq.fou fou;
    private final String kq;
    private final float nn;
    private final rjo oq;
    private final com.bytedance.adsdk.oq.bob.kq.rhi rhi;
    private final com.bytedance.adsdk.oq.bob.kq.oq rjo;
    private final wcx.kq syt;
    private final List<com.bytedance.adsdk.oq.bob.kq.oq> ubx;
    private final com.bytedance.adsdk.oq.bob.kq.oq vvw;
    private final boolean wki;

    public rhi(String str, rjo rjoVar, com.bytedance.adsdk.oq.bob.kq.bob bobVar, com.bytedance.adsdk.oq.bob.kq.fou fouVar, com.bytedance.adsdk.oq.bob.kq.rhi rhiVar, com.bytedance.adsdk.oq.bob.kq.rhi rhiVar2, com.bytedance.adsdk.oq.bob.kq.oq oqVar, wcx.kq kqVar, wcx.oq oqVar2, float f, List<com.bytedance.adsdk.oq.bob.kq.oq> list, com.bytedance.adsdk.oq.bob.kq.oq oqVar3, boolean z2) {
        this.kq = str;
        this.oq = rjoVar;
        this.bob = bobVar;
        this.fou = fouVar;
        this.csi = rhiVar;
        this.rhi = rhiVar2;
        this.rjo = oqVar;
        this.syt = kqVar;
        this.dgq = oqVar2;
        this.nn = f;
        this.ubx = list;
        this.vvw = oqVar3;
        this.wki = z2;
    }

    public com.bytedance.adsdk.oq.bob.kq.bob bob() {
        return this.bob;
    }

    public com.bytedance.adsdk.oq.bob.kq.rhi csi() {
        return this.csi;
    }

    public wcx.oq dgq() {
        return this.dgq;
    }

    public com.bytedance.adsdk.oq.bob.kq.fou fou() {
        return this.fou;
    }

    public String kq() {
        return this.kq;
    }

    public List<com.bytedance.adsdk.oq.bob.kq.oq> nn() {
        return this.ubx;
    }

    public rjo oq() {
        return this.oq;
    }

    public com.bytedance.adsdk.oq.bob.kq.rhi rhi() {
        return this.rhi;
    }

    public com.bytedance.adsdk.oq.bob.kq.oq rjo() {
        return this.rjo;
    }

    public wcx.kq syt() {
        return this.syt;
    }

    public com.bytedance.adsdk.oq.bob.kq.oq ubx() {
        return this.vvw;
    }

    public float vvw() {
        return this.nn;
    }

    public boolean wki() {
        return this.wki;
    }

    @Override // com.bytedance.adsdk.oq.bob.oq.bob
    public com.bytedance.adsdk.oq.kq.kq.bob kq(com.bytedance.adsdk.oq.dgq dgqVar, com.bytedance.adsdk.oq.rjo rjoVar, com.bytedance.adsdk.oq.bob.bob.kq kqVar) {
        return new com.bytedance.adsdk.oq.kq.kq.dgq(dgqVar, kqVar, this);
    }
}
