package com.bytedance.adsdk.oq.kq.kq;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class suf implements ubx, wki, com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq {
    private final com.bytedance.adsdk.oq.dgq bob;
    private final boolean csi;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, Float> dgq;
    private final com.bytedance.adsdk.oq.bob.oq.nn.kq fou;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, Float> nn;
    private boolean nze;
    private final String oq;
    private final boolean rhi;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, Float> rjo;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, PointF> syt;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, Float> ubx;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, Float> vvw;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, Float> wki;
    private final Path kq = new Path();
    private final oq suf = new oq();

    /* JADX INFO: renamed from: com.bytedance.adsdk.oq.kq.kq.suf$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] kq;

        static {
            int[] iArr = new int[com.bytedance.adsdk.oq.bob.oq.nn.kq.values().length];
            kq = iArr;
            try {
                iArr[com.bytedance.adsdk.oq.bob.oq.nn.kq.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                kq[com.bytedance.adsdk.oq.bob.oq.nn.kq.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public suf(com.bytedance.adsdk.oq.dgq dgqVar, com.bytedance.adsdk.oq.bob.bob.kq kqVar, com.bytedance.adsdk.oq.bob.oq.nn nnVar) {
        this.bob = dgqVar;
        this.oq = nnVar.kq();
        com.bytedance.adsdk.oq.bob.oq.nn.kq kqVarOq = nnVar.oq();
        this.fou = kqVarOq;
        this.csi = nnVar.nn();
        this.rhi = nnVar.ubx();
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVarKq = nnVar.bob().kq();
        this.rjo = kqVarKq;
        com.bytedance.adsdk.oq.kq.oq.kq<PointF, PointF> kqVarKq2 = nnVar.fou().kq();
        this.syt = kqVarKq2;
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVarKq3 = nnVar.csi().kq();
        this.dgq = kqVarKq3;
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVarKq4 = nnVar.rjo().kq();
        this.ubx = kqVarKq4;
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVarKq5 = nnVar.dgq().kq();
        this.wki = kqVarKq5;
        com.bytedance.adsdk.oq.bob.oq.nn.kq kqVar2 = com.bytedance.adsdk.oq.bob.oq.nn.kq.STAR;
        if (kqVarOq == kqVar2) {
            this.nn = nnVar.rhi().kq();
            this.vvw = nnVar.syt().kq();
        } else {
            this.nn = null;
            this.vvw = null;
        }
        kqVar.kq(kqVarKq);
        kqVar.kq(kqVarKq2);
        kqVar.kq(kqVarKq3);
        kqVar.kq(kqVarKq4);
        kqVar.kq(kqVarKq5);
        if (kqVarOq == kqVar2) {
            kqVar.kq(this.nn);
            kqVar.kq(this.vvw);
        }
        kqVarKq.kq(this);
        kqVarKq2.kq(this);
        kqVarKq3.kq(this);
        kqVarKq4.kq(this);
        kqVarKq5.kq(this);
        if (kqVarOq == kqVar2) {
            this.nn.kq(this);
            this.vvw.kq(this);
        }
    }

    private void bob() {
        float f;
        float f2;
        double d;
        float fSin;
        float f3;
        float f4;
        float f5;
        float fFloatValue = this.rjo.rjo().floatValue();
        com.bytedance.adsdk.oq.kq.oq.kq<?, Float> kqVar = this.dgq;
        double radians = Math.toRadians((kqVar == null ? 0.0d : kqVar.rjo().floatValue()) - 90.0d);
        double d2 = fFloatValue;
        float f6 = (float) (6.283185307179586d / d2);
        if (this.rhi) {
            f6 *= -1.0f;
        }
        float f7 = f6 / 2.0f;
        float f8 = fFloatValue - ((int) fFloatValue);
        if (f8 != 0.0f) {
            radians += (double) ((1.0f - f8) * f7);
        }
        float fFloatValue2 = this.ubx.rjo().floatValue();
        float fFloatValue3 = this.nn.rjo().floatValue();
        com.bytedance.adsdk.oq.kq.oq.kq<?, Float> kqVar2 = this.vvw;
        float fFloatValue4 = kqVar2 != null ? kqVar2.rjo().floatValue() / 100.0f : 0.0f;
        com.bytedance.adsdk.oq.kq.oq.kq<?, Float> kqVar3 = this.wki;
        float fFloatValue5 = kqVar3 != null ? kqVar3.rjo().floatValue() / 100.0f : 0.0f;
        if (f8 != 0.0f) {
            f3 = ((fFloatValue2 - fFloatValue3) * f8) + fFloatValue3;
            double d3 = f3;
            float fCos = (float) (d3 * Math.cos(radians));
            fSin = (float) (d3 * Math.sin(radians));
            this.kq.moveTo(fCos, fSin);
            d = radians + ((double) ((f6 * f8) / 2.0f));
            f = fCos;
            f2 = f7;
        } else {
            double d4 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d4);
            float fSin2 = (float) (d4 * Math.sin(radians));
            this.kq.moveTo(fCos2, fSin2);
            f = fCos2;
            f2 = f7;
            d = radians + ((double) f2);
            fSin = fSin2;
            f3 = 0.0f;
        }
        double dCeil = Math.ceil(d2) * 2.0d;
        int i = 0;
        float f9 = f2;
        float f10 = f;
        boolean z2 = false;
        while (true) {
            double d5 = i;
            if (d5 >= dCeil) {
                PointF pointFRjo = this.syt.rjo();
                this.kq.offset(pointFRjo.x, pointFRjo.y);
                this.kq.close();
                return;
            }
            float f11 = z2 ? fFloatValue2 : fFloatValue3;
            float f12 = (f3 == 0.0f || d5 != dCeil - 2.0d) ? f9 : (f6 * f8) / 2.0f;
            if (f3 == 0.0f || d5 != dCeil - 1.0d) {
                f3 = f11;
            }
            double d6 = f3;
            double d7 = dCeil;
            float fCos3 = (float) (d6 * Math.cos(d));
            float fSin3 = (float) (d6 * Math.sin(d));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.kq.lineTo(fCos3, fSin3);
                f4 = fFloatValue4;
                f5 = fFloatValue5;
            } else {
                f4 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, f10) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                f5 = fFloatValue5;
                double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin5 = (float) Math.sin(dAtan3);
                float f13 = z2 ? f4 : f5;
                float f14 = z2 ? f5 : f4;
                float f15 = (z2 ? fFloatValue3 : fFloatValue2) * f13 * 0.47829f;
                float f16 = fCos4 * f15;
                float f17 = f15 * fSin4;
                float f18 = (z2 ? fFloatValue2 : fFloatValue3) * f14 * 0.47829f;
                float f19 = fCos5 * f18;
                float f20 = f18 * fSin5;
                if (f8 != 0.0f) {
                    if (i == 0) {
                        f16 *= f8;
                        f17 *= f8;
                    } else if (d5 == d7 - 1.0d) {
                        f19 *= f8;
                        f20 *= f8;
                    }
                }
                this.kq.cubicTo(f10 - f16, fSin - f17, fCos3 + f19, fSin3 + f20, fCos3, fSin3);
            }
            d += (double) f12;
            z2 = !z2;
            i++;
            f10 = fCos3;
            fSin = fSin3;
            fFloatValue5 = f5;
            fFloatValue4 = f4;
            f3 = f3;
            f6 = f6;
            dCeil = d7;
        }
    }

    private void csi() {
        int iFloor = (int) Math.floor(this.rjo.rjo().floatValue());
        com.bytedance.adsdk.oq.kq.oq.kq<?, Float> kqVar = this.dgq;
        double radians = Math.toRadians((kqVar == null ? 0.0d : kqVar.rjo().floatValue()) - 90.0d);
        double d = iFloor;
        float fFloatValue = this.wki.rjo().floatValue() / 100.0f;
        float fFloatValue2 = this.ubx.rjo().floatValue();
        double d2 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d2);
        float fSin = (float) (Math.sin(radians) * d2);
        this.kq.moveTo(fCos, fSin);
        double d3 = (float) (6.283185307179586d / d);
        double d4 = radians + d3;
        double dCeil = Math.ceil(d);
        int i = 0;
        while (i < dCeil) {
            float fCos2 = (float) (Math.cos(d4) * d2);
            double d5 = dCeil;
            float fSin2 = (float) (d2 * Math.sin(d4));
            if (fFloatValue != 0.0f) {
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f = fFloatValue2 * fFloatValue * 0.25f;
                this.kq.cubicTo(fCos - (fCos3 * f), fSin - (fSin3 * f), fCos2 + (((float) Math.cos(dAtan3)) * f), fSin2 + (f * ((float) Math.sin(dAtan3))), fCos2, fSin2);
            } else {
                this.kq.lineTo(fCos2, fSin2);
            }
            d4 += d3;
            i++;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d5;
            d2 = d2;
            d3 = d3;
        }
        PointF pointFRjo = this.syt.rjo();
        this.kq.offset(pointFRjo.x, pointFRjo.y);
        this.kq.close();
    }

    private void oq() {
        this.nze = false;
        this.bob.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.wki
    public Path fou() {
        if (this.nze) {
            return this.kq;
        }
        this.kq.reset();
        if (this.csi) {
            this.nze = true;
            return this.kq;
        }
        int i = AnonymousClass1.kq[this.fou.ordinal()];
        if (i == 1) {
            bob();
        } else if (i == 2) {
            csi();
        }
        this.kq.close();
        this.suf.kq(this.kq);
        this.nze = true;
        return this.kq;
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq
    public void kq() {
        oq();
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.bob
    public void kq(List<bob> list, List<bob> list2) {
        for (int i = 0; i < list.size(); i++) {
            bob bobVar = list.get(i);
            if (bobVar instanceof mq) {
                mq mqVar = (mq) bobVar;
                if (mqVar.oq() == com.bytedance.adsdk.oq.bob.oq.gm.kq.SIMULTANEOUSLY) {
                    this.suf.kq(mqVar);
                    mqVar.kq(this);
                }
            }
        }
    }
}
