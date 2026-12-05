package com.bytedance.adsdk.oq.kq.oq;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi extends rjo<Integer> {
    public rhi(List<com.bytedance.adsdk.oq.rjo.kq<Integer>> list) {
        super(list);
    }

    public int bob(com.bytedance.adsdk.oq.rjo.kq<Integer> kqVar, float f) {
        if (kqVar.kq == null || kqVar.oq == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        if (this.bob == null) {
            return com.bytedance.adsdk.oq.rhi.csi.kq(kqVar.syt(), kqVar.dgq(), f);
        }
        kqVar.rjo.floatValue();
        fou();
        syt();
        throw null;
    }

    public int dgq() {
        return bob(bob(), csi());
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq
    /* JADX INFO: renamed from: oq, reason: merged with bridge method [inline-methods] */
    public Integer kq(com.bytedance.adsdk.oq.rjo.kq<Integer> kqVar, float f) {
        return Integer.valueOf(bob(kqVar, f));
    }
}
