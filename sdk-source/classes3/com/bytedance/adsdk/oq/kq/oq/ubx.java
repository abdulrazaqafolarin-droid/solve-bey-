package com.bytedance.adsdk.oq.kq.oq;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ubx extends rjo<PointF> {
    private final PointF fou;

    public ubx(List<com.bytedance.adsdk.oq.rjo.kq<PointF>> list) {
        super(list);
        this.fou = new PointF();
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq
    /* JADX INFO: renamed from: oq, reason: merged with bridge method [inline-methods] */
    public PointF kq(com.bytedance.adsdk.oq.rjo.kq<PointF> kqVar, float f) {
        return kq(kqVar, f, f, f);
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq
    /* JADX INFO: renamed from: oq, reason: merged with bridge method [inline-methods] */
    public PointF kq(com.bytedance.adsdk.oq.rjo.kq<PointF> kqVar, float f, float f2, float f3) {
        PointF pointF;
        PointF pointF2 = kqVar.kq;
        if (pointF2 == null || (pointF = kqVar.oq) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF3 = pointF2;
        PointF pointF4 = pointF;
        if (this.bob != null) {
            kqVar.rjo.floatValue();
            fou();
            syt();
            throw null;
        }
        PointF pointF5 = this.fou;
        float f4 = pointF3.x;
        float f5 = f4 + (f2 * (pointF4.x - f4));
        float f6 = pointF3.y;
        pointF5.set(f5, f6 + (f3 * (pointF4.y - f6)));
        return this.fou;
    }
}
