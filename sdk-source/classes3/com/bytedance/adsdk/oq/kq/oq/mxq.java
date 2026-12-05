package com.bytedance.adsdk.oq.kq.oq;

import android.graphics.Matrix;
import android.graphics.PointF;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class mxq {
    private final Matrix bob;
    private final float[] csi;
    private kq<Float, Float> dgq;
    private final Matrix fou;
    private final Matrix kq = new Matrix();
    private kq<Integer, Integer> nn;
    private final Matrix oq;
    private kq<PointF, PointF> rhi;
    private kq<?, PointF> rjo;
    private kq<?, Float> suf;
    private kq<com.bytedance.adsdk.oq.rjo.bob, com.bytedance.adsdk.oq.rjo.bob> syt;
    private fou ubx;
    private fou vvw;
    private kq<?, Float> wki;

    public mxq(com.bytedance.adsdk.oq.bob.kq.vvw vvwVar) {
        this.rhi = vvwVar.kq() == null ? null : vvwVar.kq().kq();
        this.rjo = vvwVar.oq() == null ? null : vvwVar.oq().kq();
        this.syt = vvwVar.bob() == null ? null : vvwVar.bob().kq();
        this.dgq = vvwVar.fou() == null ? null : vvwVar.fou().kq();
        fou fouVar = vvwVar.syt() == null ? null : (fou) vvwVar.syt().kq();
        this.ubx = fouVar;
        if (fouVar != null) {
            this.oq = new Matrix();
            this.bob = new Matrix();
            this.fou = new Matrix();
            this.csi = new float[9];
        } else {
            this.oq = null;
            this.bob = null;
            this.fou = null;
            this.csi = null;
        }
        this.vvw = vvwVar.dgq() == null ? null : (fou) vvwVar.dgq().kq();
        if (vvwVar.csi() != null) {
            this.nn = vvwVar.csi().kq();
        }
        if (vvwVar.rhi() != null) {
            this.wki = vvwVar.rhi().kq();
        } else {
            this.wki = null;
        }
        if (vvwVar.rjo() != null) {
            this.suf = vvwVar.rjo().kq();
        } else {
            this.suf = null;
        }
    }

    private void csi() {
        for (int i = 0; i < 9; i++) {
            this.csi[i] = 0.0f;
        }
    }

    public kq<?, Float> bob() {
        return this.suf;
    }

    public Matrix fou() {
        PointF pointFRjo;
        PointF pointFRjo2;
        this.kq.reset();
        kq<?, PointF> kqVar = this.rjo;
        if (kqVar != null && (pointFRjo2 = kqVar.rjo()) != null) {
            float f = pointFRjo2.x;
            if (f != 0.0f || pointFRjo2.y != 0.0f) {
                this.kq.preTranslate(f, pointFRjo2.y);
            }
        }
        kq<Float, Float> kqVar2 = this.dgq;
        if (kqVar2 != null) {
            float fFloatValue = kqVar2 instanceof sns ? kqVar2.rjo().floatValue() : ((fou) kqVar2).dgq();
            if (fFloatValue != 0.0f) {
                this.kq.preRotate(fFloatValue);
            }
        }
        fou fouVar = this.ubx;
        if (fouVar != null) {
            fou fouVar2 = this.vvw;
            float fCos = fouVar2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-fouVar2.dgq()) + 90.0f));
            fou fouVar3 = this.vvw;
            float fSin = fouVar3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-fouVar3.dgq()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(fouVar.dgq()));
            csi();
            float[] fArr = this.csi;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f2 = -fSin;
            fArr[3] = f2;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.oq.setValues(fArr);
            csi();
            float[] fArr2 = this.csi;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.bob.setValues(fArr2);
            csi();
            float[] fArr3 = this.csi;
            fArr3[0] = fCos;
            fArr3[1] = f2;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.fou.setValues(fArr3);
            this.bob.preConcat(this.oq);
            this.fou.preConcat(this.bob);
            this.kq.preConcat(this.fou);
        }
        kq<com.bytedance.adsdk.oq.rjo.bob, com.bytedance.adsdk.oq.rjo.bob> kqVar3 = this.syt;
        if (kqVar3 != null) {
            com.bytedance.adsdk.oq.rjo.bob bobVarRjo = kqVar3.rjo();
            if (bobVarRjo.kq() != 1.0f || bobVarRjo.oq() != 1.0f) {
                this.kq.preScale(bobVarRjo.kq(), bobVarRjo.oq());
            }
        }
        kq<PointF, PointF> kqVar4 = this.rhi;
        if (kqVar4 != null && (((pointFRjo = kqVar4.rjo()) != null && pointFRjo.x != 0.0f) || pointFRjo.y != 0.0f)) {
            this.kq.preTranslate(-pointFRjo.x, -pointFRjo.y);
        }
        return this.kq;
    }

    public void kq(com.bytedance.adsdk.oq.bob.bob.kq kqVar) {
        kqVar.kq(this.nn);
        kqVar.kq(this.wki);
        kqVar.kq(this.suf);
        kqVar.kq(this.rhi);
        kqVar.kq(this.rjo);
        kqVar.kq(this.syt);
        kqVar.kq(this.dgq);
        kqVar.kq(this.ubx);
        kqVar.kq(this.vvw);
    }

    public kq<?, Float> oq() {
        return this.wki;
    }

    public Matrix oq(float f) {
        kq<?, PointF> kqVar = this.rjo;
        PointF pointFRjo = kqVar == null ? null : kqVar.rjo();
        kq<com.bytedance.adsdk.oq.rjo.bob, com.bytedance.adsdk.oq.rjo.bob> kqVar2 = this.syt;
        com.bytedance.adsdk.oq.rjo.bob bobVarRjo = kqVar2 == null ? null : kqVar2.rjo();
        this.kq.reset();
        if (pointFRjo != null) {
            this.kq.preTranslate(pointFRjo.x * f, pointFRjo.y * f);
        }
        if (bobVarRjo != null) {
            double d = f;
            this.kq.preScale((float) Math.pow(bobVarRjo.kq(), d), (float) Math.pow(bobVarRjo.oq(), d));
        }
        kq<Float, Float> kqVar3 = this.dgq;
        if (kqVar3 != null) {
            float fFloatValue = kqVar3.rjo().floatValue();
            kq<PointF, PointF> kqVar4 = this.rhi;
            PointF pointFRjo2 = kqVar4 != null ? kqVar4.rjo() : null;
            this.kq.preRotate(fFloatValue * f, pointFRjo2 == null ? 0.0f : pointFRjo2.x, pointFRjo2 != null ? pointFRjo2.y : 0.0f);
        }
        return this.kq;
    }

    public void kq(kq.InterfaceC0012kq interfaceC0012kq) {
        kq<Integer, Integer> kqVar = this.nn;
        if (kqVar != null) {
            kqVar.kq(interfaceC0012kq);
        }
        kq<?, Float> kqVar2 = this.wki;
        if (kqVar2 != null) {
            kqVar2.kq(interfaceC0012kq);
        }
        kq<?, Float> kqVar3 = this.suf;
        if (kqVar3 != null) {
            kqVar3.kq(interfaceC0012kq);
        }
        kq<PointF, PointF> kqVar4 = this.rhi;
        if (kqVar4 != null) {
            kqVar4.kq(interfaceC0012kq);
        }
        kq<?, PointF> kqVar5 = this.rjo;
        if (kqVar5 != null) {
            kqVar5.kq(interfaceC0012kq);
        }
        kq<com.bytedance.adsdk.oq.rjo.bob, com.bytedance.adsdk.oq.rjo.bob> kqVar6 = this.syt;
        if (kqVar6 != null) {
            kqVar6.kq(interfaceC0012kq);
        }
        kq<Float, Float> kqVar7 = this.dgq;
        if (kqVar7 != null) {
            kqVar7.kq(interfaceC0012kq);
        }
        fou fouVar = this.ubx;
        if (fouVar != null) {
            fouVar.kq(interfaceC0012kq);
        }
        fou fouVar2 = this.vvw;
        if (fouVar2 != null) {
            fouVar2.kq(interfaceC0012kq);
        }
    }

    public void kq(float f) {
        kq<Integer, Integer> kqVar = this.nn;
        if (kqVar != null) {
            kqVar.kq(f);
        }
        kq<?, Float> kqVar2 = this.wki;
        if (kqVar2 != null) {
            kqVar2.kq(f);
        }
        kq<?, Float> kqVar3 = this.suf;
        if (kqVar3 != null) {
            kqVar3.kq(f);
        }
        kq<PointF, PointF> kqVar4 = this.rhi;
        if (kqVar4 != null) {
            kqVar4.kq(f);
        }
        kq<?, PointF> kqVar5 = this.rjo;
        if (kqVar5 != null) {
            kqVar5.kq(f);
        }
        kq<com.bytedance.adsdk.oq.rjo.bob, com.bytedance.adsdk.oq.rjo.bob> kqVar6 = this.syt;
        if (kqVar6 != null) {
            kqVar6.kq(f);
        }
        kq<Float, Float> kqVar7 = this.dgq;
        if (kqVar7 != null) {
            kqVar7.kq(f);
        }
        fou fouVar = this.ubx;
        if (fouVar != null) {
            fouVar.kq(f);
        }
        fou fouVar2 = this.vvw;
        if (fouVar2 != null) {
            fouVar2.kq(f);
        }
    }

    public kq<?, Integer> kq() {
        return this.nn;
    }
}
