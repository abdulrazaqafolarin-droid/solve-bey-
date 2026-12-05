package com.bytedance.adsdk.oq.kq.oq;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class suf extends kq<PointF, PointF> {
    protected com.bytedance.adsdk.oq.rjo.oq<Float> csi;
    private final kq<Float, Float> dgq;
    protected com.bytedance.adsdk.oq.rjo.oq<Float> fou;
    private final PointF rhi;
    private final PointF rjo;
    private final kq<Float, Float> syt;

    public suf(kq<Float, Float> kqVar, kq<Float, Float> kqVar2) {
        super(Collections.emptyList());
        this.rhi = new PointF();
        this.rjo = new PointF();
        this.syt = kqVar;
        this.dgq = kqVar2;
        kq(syt());
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq
    /* JADX INFO: renamed from: dgq, reason: merged with bridge method [inline-methods] */
    public PointF rjo() {
        return kq(null, 0.0f);
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq
    /* JADX INFO: renamed from: oq, reason: merged with bridge method [inline-methods] */
    public PointF kq(com.bytedance.adsdk.oq.rjo.kq<PointF> kqVar, float f) {
        if (this.fou != null && this.syt.bob() != null) {
            this.syt.csi();
            throw null;
        }
        if (this.csi != null && this.dgq.bob() != null) {
            this.dgq.csi();
            throw null;
        }
        this.rjo.set(this.rhi.x, 0.0f);
        PointF pointF = this.rjo;
        pointF.set(pointF.x, this.rhi.y);
        return this.rjo;
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq
    public void kq(float f) {
        this.syt.kq(f);
        this.dgq.kq(f);
        this.rhi.set(this.syt.rjo().floatValue(), this.dgq.rjo().floatValue());
        for (int i = 0; i < this.kq.size(); i++) {
            this.kq.get(i).kq();
        }
    }
}
