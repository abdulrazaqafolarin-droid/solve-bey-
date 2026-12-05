package com.bytedance.adsdk.oq.kq.kq;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi implements ubx, wki, com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq {
    private final com.bytedance.adsdk.oq.dgq bob;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, PointF> csi;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, PointF> fou;
    private final String oq;
    private final com.bytedance.adsdk.oq.bob.oq.oq rhi;
    private boolean syt;
    private final Path kq = new Path();
    private final oq rjo = new oq();

    public rhi(com.bytedance.adsdk.oq.dgq dgqVar, com.bytedance.adsdk.oq.bob.bob.kq kqVar, com.bytedance.adsdk.oq.bob.oq.oq oqVar) {
        this.oq = oqVar.kq();
        this.bob = dgqVar;
        com.bytedance.adsdk.oq.kq.oq.kq<PointF, PointF> kqVarKq = oqVar.bob().kq();
        this.fou = kqVarKq;
        com.bytedance.adsdk.oq.kq.oq.kq<PointF, PointF> kqVarKq2 = oqVar.oq().kq();
        this.csi = kqVarKq2;
        this.rhi = oqVar;
        kqVar.kq(kqVarKq);
        kqVar.kq(kqVarKq2);
        kqVarKq.kq(this);
        kqVarKq2.kq(this);
    }

    private void oq() {
        this.syt = false;
        this.bob.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.wki
    public Path fou() {
        if (this.syt) {
            return this.kq;
        }
        this.kq.reset();
        if (this.rhi.csi()) {
            this.syt = true;
            return this.kq;
        }
        PointF pointFRjo = this.fou.rjo();
        float f = pointFRjo.x / 2.0f;
        float f2 = pointFRjo.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.kq.reset();
        if (this.rhi.fou()) {
            float f5 = -f2;
            this.kq.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.kq.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.kq.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.kq.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.kq.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.kq.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.kq.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.kq.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.kq.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.kq.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointFRjo2 = this.csi.rjo();
        this.kq.offset(pointFRjo2.x, pointFRjo2.y);
        this.kq.close();
        this.rjo.kq(this.kq);
        this.syt = true;
        return this.kq;
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq
    public void kq() {
        oq();
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.bob
    public void kq(List<bob> list, List<bob> list2) {
        for (int i = 0; i < list.size(); i++) {
            bob bobVar = list.get(i);
            if (bobVar instanceof mq) {
                mq mqVar = (mq) bobVar;
                if (mqVar.oq() == com.bytedance.adsdk.oq.bob.oq.gm.kq.SIMULTANEOUSLY) {
                    this.rjo.kq(mqVar);
                    mqVar.kq(this);
                }
            }
        }
    }
}
