package com.bytedance.adsdk.oq.kq.kq;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nze implements ubx, wki, com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq {
    private final String bob;
    private final com.bytedance.adsdk.oq.dgq csi;
    private final boolean fou;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, PointF> rhi;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, PointF> rjo;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, Float> syt;
    private boolean ubx;
    private final Path kq = new Path();
    private final RectF oq = new RectF();
    private final oq dgq = new oq();
    private com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> nn = null;

    public nze(com.bytedance.adsdk.oq.dgq dgqVar, com.bytedance.adsdk.oq.bob.bob.kq kqVar, com.bytedance.adsdk.oq.bob.oq.ubx ubxVar) {
        this.bob = ubxVar.kq();
        this.fou = ubxVar.csi();
        this.csi = dgqVar;
        com.bytedance.adsdk.oq.kq.oq.kq<PointF, PointF> kqVarKq = ubxVar.fou().kq();
        this.rhi = kqVarKq;
        com.bytedance.adsdk.oq.kq.oq.kq<PointF, PointF> kqVarKq2 = ubxVar.bob().kq();
        this.rjo = kqVarKq2;
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVarKq3 = ubxVar.oq().kq();
        this.syt = kqVarKq3;
        kqVar.kq(kqVarKq);
        kqVar.kq(kqVarKq2);
        kqVar.kq(kqVarKq3);
        kqVarKq.kq(this);
        kqVarKq2.kq(this);
        kqVarKq3.kq(this);
    }

    private void oq() {
        this.ubx = false;
        this.csi.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.wki
    public Path fou() {
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVar;
        if (this.ubx) {
            return this.kq;
        }
        this.kq.reset();
        if (this.fou) {
            this.ubx = true;
            return this.kq;
        }
        PointF pointFRjo = this.rjo.rjo();
        float f = pointFRjo.x / 2.0f;
        float f2 = pointFRjo.y / 2.0f;
        com.bytedance.adsdk.oq.kq.oq.kq<?, Float> kqVar2 = this.syt;
        float fDgq = kqVar2 == null ? 0.0f : ((com.bytedance.adsdk.oq.kq.oq.fou) kqVar2).dgq();
        if (fDgq == 0.0f && (kqVar = this.nn) != null) {
            fDgq = Math.min(kqVar.rjo().floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fDgq > fMin) {
            fDgq = fMin;
        }
        PointF pointFRjo2 = this.rhi.rjo();
        this.kq.moveTo(pointFRjo2.x + f, (pointFRjo2.y - f2) + fDgq);
        this.kq.lineTo(pointFRjo2.x + f, (pointFRjo2.y + f2) - fDgq);
        if (fDgq > 0.0f) {
            RectF rectF = this.oq;
            float f3 = pointFRjo2.x;
            float f4 = fDgq * 2.0f;
            float f5 = pointFRjo2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.kq.arcTo(this.oq, 0.0f, 90.0f, false);
        }
        this.kq.lineTo((pointFRjo2.x - f) + fDgq, pointFRjo2.y + f2);
        if (fDgq > 0.0f) {
            RectF rectF2 = this.oq;
            float f6 = pointFRjo2.x;
            float f7 = pointFRjo2.y;
            float f8 = fDgq * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.kq.arcTo(this.oq, 90.0f, 90.0f, false);
        }
        this.kq.lineTo(pointFRjo2.x - f, (pointFRjo2.y - f2) + fDgq);
        if (fDgq > 0.0f) {
            RectF rectF3 = this.oq;
            float f9 = pointFRjo2.x;
            float f10 = pointFRjo2.y;
            float f11 = fDgq * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.kq.arcTo(this.oq, 180.0f, 90.0f, false);
        }
        this.kq.lineTo((pointFRjo2.x + f) - fDgq, pointFRjo2.y - f2);
        if (fDgq > 0.0f) {
            RectF rectF4 = this.oq;
            float f12 = pointFRjo2.x;
            float f13 = fDgq * 2.0f;
            float f14 = pointFRjo2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.kq.arcTo(this.oq, 270.0f, 90.0f, false);
        }
        this.kq.close();
        this.dgq.kq(this.kq);
        this.ubx = true;
        return this.kq;
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq
    public void kq() {
        oq();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[SYNTHETIC] */
    @Override // com.bytedance.adsdk.oq.kq.kq.bob
    public void kq(List<bob> list, List<bob> list2) {
        for (int i = 0; i < list.size(); i++) {
            bob bobVar = list.get(i);
            if (bobVar instanceof mq) {
                mq mqVar = (mq) bobVar;
                if (mqVar.oq() == com.bytedance.adsdk.oq.bob.oq.gm.kq.SIMULTANEOUSLY) {
                    this.dgq.kq(mqVar);
                    mqVar.kq(this);
                } else if (bobVar instanceof sns) {
                    this.nn = ((sns) bobVar).oq();
                }
            } else if (bobVar instanceof sns) {
                this.nn = ((sns) bobVar).oq();
            }
        }
    }
}
