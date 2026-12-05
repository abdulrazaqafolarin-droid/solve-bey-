package com.bytedance.adsdk.oq.bob.bob;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi extends kq {
    public rhi(com.bytedance.adsdk.oq.dgq dgqVar, csi csiVar) {
        super(dgqVar, csiVar);
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq, com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(RectF rectF, Matrix matrix, boolean z2) {
        super.kq(rectF, matrix, z2);
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq
    public void oq(Canvas canvas, Matrix matrix, int i) {
        super.oq(canvas, matrix, i);
    }
}
