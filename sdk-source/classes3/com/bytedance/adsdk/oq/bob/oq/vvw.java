package com.bytedance.adsdk.oq.bob.oq;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class vvw implements bob {
    private final com.bytedance.adsdk.oq.bob.kq.oq bob;
    private final boolean csi;
    private final com.bytedance.adsdk.oq.bob.kq.vvw fou;
    private final String kq;
    private final com.bytedance.adsdk.oq.bob.kq.oq oq;

    public vvw(String str, com.bytedance.adsdk.oq.bob.kq.oq oqVar, com.bytedance.adsdk.oq.bob.kq.oq oqVar2, com.bytedance.adsdk.oq.bob.kq.vvw vvwVar, boolean z2) {
        this.kq = str;
        this.oq = oqVar;
        this.bob = oqVar2;
        this.fou = vvwVar;
        this.csi = z2;
    }

    public com.bytedance.adsdk.oq.bob.kq.oq bob() {
        return this.bob;
    }

    public boolean csi() {
        return this.csi;
    }

    public com.bytedance.adsdk.oq.bob.kq.vvw fou() {
        return this.fou;
    }

    public String kq() {
        return this.kq;
    }

    public com.bytedance.adsdk.oq.bob.kq.oq oq() {
        return this.oq;
    }

    @Override // com.bytedance.adsdk.oq.bob.oq.bob
    public com.bytedance.adsdk.oq.kq.kq.bob kq(com.bytedance.adsdk.oq.dgq dgqVar, com.bytedance.adsdk.oq.rjo rjoVar, com.bytedance.adsdk.oq.bob.bob.kq kqVar) {
        return new com.bytedance.adsdk.oq.kq.kq.mxq(dgqVar, kqVar, this);
    }
}
