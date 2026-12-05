package com.bytedance.adsdk.oq.kq.kq;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq extends kq {
    private final boolean csi;
    private final com.bytedance.adsdk.oq.bob.oq.rjo dgq;
    private final String fou;
    private final int nn;
    private final LongSparseArray<LinearGradient> rhi;
    private final LongSparseArray<RadialGradient> rjo;
    private com.bytedance.adsdk.oq.kq.oq.sns suf;
    private final RectF syt;
    private final com.bytedance.adsdk.oq.kq.oq.kq<com.bytedance.adsdk.oq.bob.oq.fou, com.bytedance.adsdk.oq.bob.oq.fou> ubx;
    private final com.bytedance.adsdk.oq.kq.oq.kq<PointF, PointF> vvw;
    private final com.bytedance.adsdk.oq.kq.oq.kq<PointF, PointF> wki;

    public dgq(com.bytedance.adsdk.oq.dgq dgqVar, com.bytedance.adsdk.oq.bob.bob.kq kqVar, com.bytedance.adsdk.oq.bob.oq.rhi rhiVar) {
        super(dgqVar, kqVar, rhiVar.syt().kq(), rhiVar.dgq().kq(), rhiVar.vvw(), rhiVar.fou(), rhiVar.rjo(), rhiVar.nn(), rhiVar.ubx());
        this.rhi = new LongSparseArray<>();
        this.rjo = new LongSparseArray<>();
        this.syt = new RectF();
        this.fou = rhiVar.kq();
        this.dgq = rhiVar.oq();
        this.csi = rhiVar.wki();
        this.nn = (int) (dgqVar.ebt().csi() / 32.0f);
        com.bytedance.adsdk.oq.kq.oq.kq<com.bytedance.adsdk.oq.bob.oq.fou, com.bytedance.adsdk.oq.bob.oq.fou> kqVarKq = rhiVar.bob().kq();
        this.ubx = kqVarKq;
        kqVarKq.kq(this);
        kqVar.kq(kqVarKq);
        com.bytedance.adsdk.oq.kq.oq.kq<PointF, PointF> kqVarKq2 = rhiVar.csi().kq();
        this.vvw = kqVarKq2;
        kqVarKq2.kq(this);
        kqVar.kq(kqVarKq2);
        com.bytedance.adsdk.oq.kq.oq.kq<PointF, PointF> kqVarKq3 = rhiVar.rhi().kq();
        this.wki = kqVarKq3;
        kqVarKq3.kq(this);
        kqVar.kq(kqVarKq3);
    }

    private RadialGradient bob() {
        long jFou = fou();
        RadialGradient radialGradient = this.rjo.get(jFou);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFRjo = this.vvw.rjo();
        PointF pointFRjo2 = this.wki.rjo();
        com.bytedance.adsdk.oq.bob.oq.fou fouVarRjo = this.ubx.rjo();
        int[] iArrKq = kq(fouVarRjo.oq());
        float[] fArrKq = fouVarRjo.kq();
        float f = pointFRjo.x;
        float f2 = pointFRjo.y;
        RadialGradient radialGradient2 = new RadialGradient(f, f2, (float) Math.hypot(pointFRjo2.x - f, pointFRjo2.y - f2), iArrKq, fArrKq, Shader.TileMode.CLAMP);
        this.rjo.put(jFou, radialGradient2);
        return radialGradient2;
    }

    private int fou() {
        int iRound = Math.round(this.vvw.syt() * this.nn);
        int iRound2 = Math.round(this.wki.syt() * this.nn);
        int iRound3 = Math.round(this.ubx.syt() * this.nn);
        int i = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private LinearGradient oq() {
        long jFou = fou();
        LinearGradient linearGradient = this.rhi.get(jFou);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFRjo = this.vvw.rjo();
        PointF pointFRjo2 = this.wki.rjo();
        com.bytedance.adsdk.oq.bob.oq.fou fouVarRjo = this.ubx.rjo();
        LinearGradient linearGradient2 = new LinearGradient(pointFRjo.x, pointFRjo.y, pointFRjo2.x, pointFRjo2.y, kq(fouVarRjo.oq()), fouVarRjo.kq(), Shader.TileMode.CLAMP);
        this.rhi.put(jFou, linearGradient2);
        return linearGradient2;
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.kq, com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(Canvas canvas, Matrix matrix, int i) {
        if (this.csi) {
            return;
        }
        kq(this.syt, matrix, false);
        Shader shaderOq = this.dgq == com.bytedance.adsdk.oq.bob.oq.rjo.LINEAR ? oq() : bob();
        shaderOq.setLocalMatrix(matrix);
        this.oq.setShader(shaderOq);
        super.kq(canvas, matrix, i);
    }

    private int[] kq(int[] iArr) {
        if (this.suf == null) {
            return iArr;
        }
        throw null;
    }
}
