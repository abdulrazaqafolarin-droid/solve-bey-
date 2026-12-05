package com.bytedance.adsdk.oq.bob.bob;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.adsdk.oq.bob.oq.mxq;
import java.util.Collections;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo extends kq {
    private final com.bytedance.adsdk.oq.kq.kq.fou rjo;
    private final oq syt;

    public rjo(com.bytedance.adsdk.oq.dgq dgqVar, csi csiVar, oq oqVar, com.bytedance.adsdk.oq.rjo rjoVar) {
        super(dgqVar, csiVar);
        this.syt = oqVar;
        com.bytedance.adsdk.oq.kq.kq.fou fouVar = new com.bytedance.adsdk.oq.kq.kq.fou(dgqVar, this, new mxq("__container", csiVar.suf(), false), rjoVar);
        this.rjo = fouVar;
        fouVar.kq(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq, com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(RectF rectF, Matrix matrix, boolean z2) {
        super.kq(rectF, matrix, z2);
        this.rjo.kq(rectF, this.kq, z2);
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq
    public com.bytedance.adsdk.oq.bob.oq.kq nn() {
        com.bytedance.adsdk.oq.bob.oq.kq kqVarNn = super.nn();
        return kqVarNn != null ? kqVarNn : this.syt.nn();
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq
    public void oq(Canvas canvas, Matrix matrix, int i) {
        super.oq(canvas, matrix, i);
        this.rjo.kq(canvas, matrix, i);
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq
    public com.bytedance.adsdk.oq.csi.nn ubx() {
        com.bytedance.adsdk.oq.csi.nn nnVarUbx = super.ubx();
        return nnVarUbx != null ? nnVarUbx : this.syt.ubx();
    }
}
