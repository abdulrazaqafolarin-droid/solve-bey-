package com.bytedance.adsdk.ugeno.fou.bob;

import com.bytedance.adsdk.ugeno.fou.rhi;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends com.bytedance.adsdk.ugeno.fou.oq.kq {
    public oq(com.bytedance.adsdk.ugeno.oq.bob bobVar, String str, rhi.kq kqVar) {
        super(bobVar, str, kqVar);
    }

    @Override // com.bytedance.adsdk.ugeno.fou.oq.kq
    public void kq() {
        if (this.bob == null) {
            return;
        }
        int iKq = com.bytedance.adsdk.ugeno.rjo.bob.kq(this.rhi.get("position"), 0);
        com.bytedance.adsdk.ugeno.oq.bob bobVar = this.bob;
        com.bytedance.adsdk.ugeno.oq.bob bobVarOq = bobVar.oq(bobVar);
        if (bobVarOq == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.oq.bob bobVarRhi = bobVarOq.rhi("SwiperView");
        if (bobVarRhi instanceof com.bytedance.adsdk.ugeno.oq) {
            ((com.bytedance.adsdk.ugeno.oq) bobVarRhi).kq(iKq);
        }
    }
}
