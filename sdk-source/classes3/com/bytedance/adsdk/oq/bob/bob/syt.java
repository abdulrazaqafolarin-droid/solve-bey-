package com.bytedance.adsdk.oq.bob.bob;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt extends kq {
    private final float[] dgq;
    private final Path nn;
    private final RectF rjo;
    private final Paint syt;
    private final csi ubx;
    private com.bytedance.adsdk.oq.kq.oq.kq<ColorFilter, ColorFilter> vvw;

    public syt(com.bytedance.adsdk.oq.dgq dgqVar, csi csiVar) {
        super(dgqVar, csiVar);
        this.rjo = new RectF();
        com.bytedance.adsdk.oq.kq.kq kqVar = new com.bytedance.adsdk.oq.kq.kq();
        this.syt = kqVar;
        this.dgq = new float[8];
        this.nn = new Path();
        this.ubx = csiVar;
        kqVar.setAlpha(0);
        kqVar.setStyle(Paint.Style.FILL);
        kqVar.setColor(csiVar.mxq());
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq, com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(RectF rectF, Matrix matrix, boolean z2) {
        super.kq(rectF, matrix, z2);
        this.rjo.set(0.0f, 0.0f, this.ubx.wcx(), this.ubx.sns());
        this.kq.mapRect(this.rjo);
        rectF.set(this.rjo);
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq
    public void oq(Canvas canvas, Matrix matrix, int i) {
        super.oq(canvas, matrix, i);
        int iAlpha = Color.alpha(this.ubx.mxq());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i / 255.0f) * (((iAlpha / 255.0f) * (this.fou.kq() == null ? 100 : this.fou.kq().rjo().intValue())) / 100.0f) * 255.0f);
        this.syt.setAlpha(iIntValue);
        com.bytedance.adsdk.oq.kq.oq.kq<ColorFilter, ColorFilter> kqVar = this.vvw;
        if (kqVar != null) {
            this.syt.setColorFilter(kqVar.rjo());
        }
        if (iIntValue > 0) {
            float[] fArr = this.dgq;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.ubx.wcx();
            float[] fArr2 = this.dgq;
            fArr2[3] = 0.0f;
            fArr2[4] = this.ubx.wcx();
            this.dgq[5] = this.ubx.sns();
            float[] fArr3 = this.dgq;
            fArr3[6] = 0.0f;
            fArr3[7] = this.ubx.sns();
            matrix.mapPoints(this.dgq);
            this.nn.reset();
            Path path = this.nn;
            float[] fArr4 = this.dgq;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.nn;
            float[] fArr5 = this.dgq;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.nn;
            float[] fArr6 = this.dgq;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.nn;
            float[] fArr7 = this.dgq;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.nn;
            float[] fArr8 = this.dgq;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.nn.close();
            canvas.drawPath(this.nn, this.syt);
        }
    }
}
