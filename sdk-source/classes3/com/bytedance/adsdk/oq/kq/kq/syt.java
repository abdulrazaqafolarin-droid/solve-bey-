package com.bytedance.adsdk.oq.kq.kq;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt implements csi, ubx, com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq {
    private final boolean bob;
    private final RectF dgq;
    private com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> fax;
    private final com.bytedance.adsdk.oq.bob.bob.kq fou;
    private final int gm;
    float kq;
    private com.bytedance.adsdk.oq.kq.oq.bob mq;
    private com.bytedance.adsdk.oq.kq.oq.kq<ColorFilter, ColorFilter> mxq;
    private final List<wki> nn;
    private final com.bytedance.adsdk.oq.kq.oq.kq<PointF, PointF> nze;
    private final String oq;
    private final Path rjo;
    private com.bytedance.adsdk.oq.kq.oq.sns sns;
    private final com.bytedance.adsdk.oq.kq.oq.kq<PointF, PointF> suf;
    private final Paint syt;
    private final com.bytedance.adsdk.oq.bob.oq.rjo ubx;
    private final com.bytedance.adsdk.oq.kq.oq.kq<com.bytedance.adsdk.oq.bob.oq.fou, com.bytedance.adsdk.oq.bob.oq.fou> vvw;
    private final com.bytedance.adsdk.oq.dgq wcx;
    private final com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> wki;
    private final LongSparseArray<LinearGradient> csi = new LongSparseArray<>();
    private final LongSparseArray<RadialGradient> rhi = new LongSparseArray<>();

    public syt(com.bytedance.adsdk.oq.dgq dgqVar, com.bytedance.adsdk.oq.rjo rjoVar, com.bytedance.adsdk.oq.bob.bob.kq kqVar, com.bytedance.adsdk.oq.bob.oq.csi csiVar) {
        Path path = new Path();
        this.rjo = path;
        this.syt = new com.bytedance.adsdk.oq.kq.kq(1);
        this.dgq = new RectF();
        this.nn = new ArrayList();
        this.kq = 0.0f;
        this.fou = kqVar;
        this.oq = csiVar.kq();
        this.bob = csiVar.syt();
        this.wcx = dgqVar;
        this.ubx = csiVar.oq();
        path.setFillType(csiVar.bob());
        this.gm = (int) (rjoVar.csi() / 32.0f);
        com.bytedance.adsdk.oq.kq.oq.kq<com.bytedance.adsdk.oq.bob.oq.fou, com.bytedance.adsdk.oq.bob.oq.fou> kqVarKq = csiVar.fou().kq();
        this.vvw = kqVarKq;
        kqVarKq.kq(this);
        kqVar.kq(kqVarKq);
        com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> kqVarKq2 = csiVar.csi().kq();
        this.wki = kqVarKq2;
        kqVarKq2.kq(this);
        kqVar.kq(kqVarKq2);
        com.bytedance.adsdk.oq.kq.oq.kq<PointF, PointF> kqVarKq3 = csiVar.rhi().kq();
        this.suf = kqVarKq3;
        kqVarKq3.kq(this);
        kqVar.kq(kqVarKq3);
        com.bytedance.adsdk.oq.kq.oq.kq<PointF, PointF> kqVarKq4 = csiVar.rjo().kq();
        this.nze = kqVarKq4;
        kqVarKq4.kq(this);
        kqVar.kq(kqVarKq4);
        if (kqVar.nn() != null) {
            com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVarKq5 = kqVar.nn().kq().kq();
            this.fax = kqVarKq5;
            kqVarKq5.kq(this);
            kqVar.kq(this.fax);
        }
        if (kqVar.ubx() != null) {
            this.mq = new com.bytedance.adsdk.oq.kq.oq.bob(this, kqVar, kqVar.ubx());
        }
    }

    private RadialGradient bob() {
        long jFou = fou();
        RadialGradient radialGradient = this.rhi.get(jFou);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFRjo = this.suf.rjo();
        PointF pointFRjo2 = this.nze.rjo();
        com.bytedance.adsdk.oq.bob.oq.fou fouVarRjo = this.vvw.rjo();
        int[] iArrKq = kq(fouVarRjo.oq());
        float[] fArrKq = fouVarRjo.kq();
        float f = pointFRjo.x;
        float f2 = pointFRjo.y;
        float fHypot = (float) Math.hypot(pointFRjo2.x - f, pointFRjo2.y - f2);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot, iArrKq, fArrKq, Shader.TileMode.CLAMP);
        this.rhi.put(jFou, radialGradient2);
        return radialGradient2;
    }

    private int fou() {
        int iRound = Math.round(this.suf.syt() * this.gm);
        int iRound2 = Math.round(this.nze.syt() * this.gm);
        int iRound3 = Math.round(this.vvw.syt() * this.gm);
        int i = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private LinearGradient oq() {
        long jFou = fou();
        LinearGradient linearGradient = this.csi.get(jFou);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFRjo = this.suf.rjo();
        PointF pointFRjo2 = this.nze.rjo();
        com.bytedance.adsdk.oq.bob.oq.fou fouVarRjo = this.vvw.rjo();
        LinearGradient linearGradient2 = new LinearGradient(pointFRjo.x, pointFRjo.y, pointFRjo2.x, pointFRjo2.y, kq(fouVarRjo.oq()), fouVarRjo.kq(), Shader.TileMode.CLAMP);
        this.csi.put(jFou, linearGradient2);
        return linearGradient2;
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq
    public void kq() {
        this.wcx.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.bob
    public void kq(List<bob> list, List<bob> list2) {
        for (int i = 0; i < list2.size(); i++) {
            bob bobVar = list2.get(i);
            if (bobVar instanceof wki) {
                this.nn.add((wki) bobVar);
            }
        }
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(Canvas canvas, Matrix matrix, int i) {
        Shader shaderBob;
        if (this.bob) {
            return;
        }
        com.bytedance.adsdk.oq.csi.kq("GradientFillContent#draw");
        this.rjo.reset();
        for (int i2 = 0; i2 < this.nn.size(); i2++) {
            this.rjo.addPath(this.nn.get(i2).fou(), matrix);
        }
        this.rjo.computeBounds(this.dgq, false);
        if (this.ubx == com.bytedance.adsdk.oq.bob.oq.rjo.LINEAR) {
            shaderBob = oq();
        } else {
            shaderBob = bob();
        }
        shaderBob.setLocalMatrix(matrix);
        this.syt.setShader(shaderBob);
        com.bytedance.adsdk.oq.kq.oq.kq<ColorFilter, ColorFilter> kqVar = this.mxq;
        if (kqVar != null) {
            this.syt.setColorFilter(kqVar.rjo());
        }
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVar2 = this.fax;
        if (kqVar2 != null) {
            float fFloatValue = kqVar2.rjo().floatValue();
            if (fFloatValue == 0.0f) {
                this.syt.setMaskFilter(null);
            } else if (fFloatValue != this.kq) {
                this.syt.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.kq = fFloatValue;
        }
        com.bytedance.adsdk.oq.kq.oq.bob bobVar = this.mq;
        if (bobVar != null) {
            bobVar.kq(this.syt);
        }
        this.syt.setAlpha(com.bytedance.adsdk.oq.rhi.csi.kq((int) ((((i / 255.0f) * this.wki.rjo().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.rjo, this.syt);
        com.bytedance.adsdk.oq.csi.oq("GradientFillContent#draw");
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(RectF rectF, Matrix matrix, boolean z2) {
        this.rjo.reset();
        for (int i = 0; i < this.nn.size(); i++) {
            this.rjo.addPath(this.nn.get(i).fou(), matrix);
        }
        this.rjo.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    private int[] kq(int[] iArr) {
        if (this.sns == null) {
            return iArr;
        }
        throw null;
    }
}
