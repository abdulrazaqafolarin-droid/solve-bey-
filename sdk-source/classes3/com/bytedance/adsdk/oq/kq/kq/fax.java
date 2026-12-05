package com.bytedance.adsdk.oq.kq.kq;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fax extends kq {
    private final String csi;
    private final com.bytedance.adsdk.oq.bob.bob.kq fou;
    private final boolean rhi;
    private final com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> rjo;
    private com.bytedance.adsdk.oq.kq.oq.kq<ColorFilter, ColorFilter> syt;

    public fax(com.bytedance.adsdk.oq.dgq dgqVar, com.bytedance.adsdk.oq.bob.bob.kq kqVar, com.bytedance.adsdk.oq.bob.oq.wcx wcxVar) {
        super(dgqVar, kqVar, wcxVar.rjo().kq(), wcxVar.syt().kq(), wcxVar.dgq(), wcxVar.bob(), wcxVar.fou(), wcxVar.csi(), wcxVar.rhi());
        this.fou = kqVar;
        this.csi = wcxVar.kq();
        this.rhi = wcxVar.nn();
        com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> kqVarKq = wcxVar.oq().kq();
        this.rjo = kqVarKq;
        kqVarKq.kq(this);
        kqVar.kq(kqVarKq);
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.kq, com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(Canvas canvas, Matrix matrix, int i) {
        if (this.rhi) {
            return;
        }
        this.oq.setColor(((com.bytedance.adsdk.oq.kq.oq.oq) this.rjo).dgq());
        com.bytedance.adsdk.oq.kq.oq.kq<ColorFilter, ColorFilter> kqVar = this.syt;
        if (kqVar != null) {
            this.oq.setColorFilter(kqVar.rjo());
        }
        super.kq(canvas, matrix, i);
    }
}
