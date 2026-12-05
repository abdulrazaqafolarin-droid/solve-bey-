package com.bytedance.adsdk.oq.kq.oq;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq extends com.bytedance.adsdk.oq.rjo.kq<PointF> {
    private Path nn;
    private final com.bytedance.adsdk.oq.rjo.kq<PointF> ubx;

    public dgq(com.bytedance.adsdk.oq.rjo rjoVar, com.bytedance.adsdk.oq.rjo.kq<PointF> kqVar) {
        super(rjoVar, kqVar.kq, kqVar.oq, kqVar.bob, kqVar.fou, kqVar.csi, kqVar.rhi, kqVar.rjo);
        this.ubx = kqVar;
        kq();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void kq() {
        T t2;
        T t3;
        T t4 = this.oq;
        boolean z2 = (t4 == 0 || (t3 = this.kq) == 0 || !((PointF) t3).equals(((PointF) t4).x, ((PointF) t4).y)) ? false : true;
        T t5 = this.kq;
        if (t5 == 0 || (t2 = this.oq) == 0 || z2) {
            return;
        }
        com.bytedance.adsdk.oq.rjo.kq<PointF> kqVar = this.ubx;
        this.nn = com.bytedance.adsdk.oq.rhi.rhi.kq((PointF) t5, (PointF) t2, kqVar.syt, kqVar.dgq);
    }

    public Path oq() {
        return this.nn;
    }
}
