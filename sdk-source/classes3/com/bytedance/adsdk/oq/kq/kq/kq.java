package com.bytedance.adsdk.oq.kq.kq;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class kq implements csi, ubx, com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq {
    float bob;
    protected final com.bytedance.adsdk.oq.bob.bob.kq kq;
    private com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> mxq;
    private final float[] nn;
    private com.bytedance.adsdk.oq.kq.oq.kq<ColorFilter, ColorFilter> nze;
    final Paint oq;
    private com.bytedance.adsdk.oq.kq.oq.bob sns;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, Float> suf;
    private final com.bytedance.adsdk.oq.dgq syt;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, Float> ubx;
    private final com.bytedance.adsdk.oq.kq.oq.kq<?, Integer> vvw;
    private final List<com.bytedance.adsdk.oq.kq.oq.kq<?, Float>> wki;
    private final PathMeasure fou = new PathMeasure();
    private final Path csi = new Path();
    private final Path rhi = new Path();
    private final RectF rjo = new RectF();
    private final List<C0011kq> dgq = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.adsdk.oq.kq.kq.kq$kq, reason: collision with other inner class name */
    public static final class C0011kq {
        private final List<wki> kq;
        private final mq oq;

        private C0011kq(mq mqVar) {
            this.kq = new ArrayList();
            this.oq = mqVar;
        }
    }

    public kq(com.bytedance.adsdk.oq.dgq dgqVar, com.bytedance.adsdk.oq.bob.bob.kq kqVar, Paint.Cap cap, Paint.Join join, float f, com.bytedance.adsdk.oq.bob.kq.fou fouVar, com.bytedance.adsdk.oq.bob.kq.oq oqVar, List<com.bytedance.adsdk.oq.bob.kq.oq> list, com.bytedance.adsdk.oq.bob.kq.oq oqVar2) {
        com.bytedance.adsdk.oq.kq.kq kqVar2 = new com.bytedance.adsdk.oq.kq.kq(1);
        this.oq = kqVar2;
        this.bob = 0.0f;
        this.syt = dgqVar;
        this.kq = kqVar;
        kqVar2.setStyle(Paint.Style.STROKE);
        kqVar2.setStrokeCap(cap);
        kqVar2.setStrokeJoin(join);
        kqVar2.setStrokeMiter(f);
        this.vvw = fouVar.kq();
        this.ubx = oqVar.kq();
        if (oqVar2 == null) {
            this.suf = null;
        } else {
            this.suf = oqVar2.kq();
        }
        this.wki = new ArrayList(list.size());
        this.nn = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.wki.add(list.get(i).kq());
        }
        kqVar.kq(this.vvw);
        kqVar.kq(this.ubx);
        for (int i2 = 0; i2 < this.wki.size(); i2++) {
            kqVar.kq(this.wki.get(i2));
        }
        com.bytedance.adsdk.oq.kq.oq.kq<?, Float> kqVar3 = this.suf;
        if (kqVar3 != null) {
            kqVar.kq(kqVar3);
        }
        this.vvw.kq(this);
        this.ubx.kq(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.wki.get(i3).kq(this);
        }
        com.bytedance.adsdk.oq.kq.oq.kq<?, Float> kqVar4 = this.suf;
        if (kqVar4 != null) {
            kqVar4.kq(this);
        }
        if (kqVar.nn() != null) {
            com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVarKq = kqVar.nn().kq().kq();
            this.mxq = kqVarKq;
            kqVarKq.kq(this);
            kqVar.kq(this.mxq);
        }
        if (kqVar.ubx() != null) {
            this.sns = new com.bytedance.adsdk.oq.kq.oq.bob(this, kqVar, kqVar.ubx());
        }
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq
    public void kq() {
        this.syt.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // com.bytedance.adsdk.oq.kq.kq.bob
    public void kq(List<bob> list, List<bob> list2) {
        mq mqVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            bob bobVar = list.get(size);
            if (bobVar instanceof mq) {
                mq mqVar2 = (mq) bobVar;
                if (mqVar2.oq() == com.bytedance.adsdk.oq.bob.oq.gm.kq.INDIVIDUALLY) {
                    mqVar = mqVar2;
                }
            }
        }
        if (mqVar != null) {
            mqVar.kq(this);
        }
        C0011kq c0011kq = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            bob bobVar2 = list2.get(size2);
            if (bobVar2 instanceof mq) {
                mq mqVar3 = (mq) bobVar2;
                if (mqVar3.oq() == com.bytedance.adsdk.oq.bob.oq.gm.kq.INDIVIDUALLY) {
                    if (c0011kq != null) {
                        this.dgq.add(c0011kq);
                    }
                    c0011kq = new C0011kq(mqVar3);
                    mqVar3.kq(this);
                } else if (!(bobVar2 instanceof wki)) {
                    if (c0011kq == null) {
                        c0011kq = new C0011kq(mqVar);
                    }
                    c0011kq.kq.add((wki) bobVar2);
                }
            } else if (!(bobVar2 instanceof wki)) {
                if (c0011kq == null) {
                    c0011kq = new C0011kq(mqVar);
                }
                c0011kq.kq.add((wki) bobVar2);
            }
        }
        if (c0011kq != null) {
            this.dgq.add(c0011kq);
        }
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(Canvas canvas, Matrix matrix, int i) {
        com.bytedance.adsdk.oq.csi.kq("StrokeContent#draw");
        if (com.bytedance.adsdk.oq.rhi.rhi.oq(matrix)) {
            com.bytedance.adsdk.oq.csi.oq("StrokeContent#draw");
            return;
        }
        this.oq.setAlpha(com.bytedance.adsdk.oq.rhi.csi.kq((int) ((((i / 255.0f) * ((com.bytedance.adsdk.oq.kq.oq.rhi) this.vvw).dgq()) / 100.0f) * 255.0f), 0, 255));
        this.oq.setStrokeWidth(((com.bytedance.adsdk.oq.kq.oq.fou) this.ubx).dgq() * com.bytedance.adsdk.oq.rhi.rhi.kq(matrix));
        if (this.oq.getStrokeWidth() <= 0.0f) {
            com.bytedance.adsdk.oq.csi.oq("StrokeContent#draw");
            return;
        }
        kq(matrix);
        com.bytedance.adsdk.oq.kq.oq.kq<ColorFilter, ColorFilter> kqVar = this.nze;
        if (kqVar != null) {
            this.oq.setColorFilter(kqVar.rjo());
        }
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVar2 = this.mxq;
        if (kqVar2 != null) {
            float fFloatValue = kqVar2.rjo().floatValue();
            if (fFloatValue == 0.0f) {
                this.oq.setMaskFilter(null);
            } else if (fFloatValue != this.bob) {
                this.oq.setMaskFilter(this.kq.oq(fFloatValue));
            }
            this.bob = fFloatValue;
        }
        com.bytedance.adsdk.oq.kq.oq.bob bobVar = this.sns;
        if (bobVar != null) {
            bobVar.kq(this.oq);
        }
        for (int i2 = 0; i2 < this.dgq.size(); i2++) {
            C0011kq c0011kq = this.dgq.get(i2);
            if (c0011kq.oq != null) {
                kq(canvas, c0011kq, matrix);
            } else {
                com.bytedance.adsdk.oq.csi.kq("StrokeContent#buildPath");
                this.csi.reset();
                for (int size = c0011kq.kq.size() - 1; size >= 0; size--) {
                    this.csi.addPath(((wki) c0011kq.kq.get(size)).fou(), matrix);
                }
                com.bytedance.adsdk.oq.csi.oq("StrokeContent#buildPath");
                com.bytedance.adsdk.oq.csi.kq("StrokeContent#drawPath");
                canvas.drawPath(this.csi, this.oq);
                com.bytedance.adsdk.oq.csi.oq("StrokeContent#drawPath");
            }
        }
        com.bytedance.adsdk.oq.csi.oq("StrokeContent#draw");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0110  */
    private void kq(Canvas canvas, C0011kq c0011kq, Matrix matrix) {
        float f;
        float f2;
        float fMin;
        com.bytedance.adsdk.oq.csi.kq("StrokeContent#applyTrimPath");
        if (c0011kq.oq == null) {
            com.bytedance.adsdk.oq.csi.oq("StrokeContent#applyTrimPath");
            return;
        }
        this.csi.reset();
        for (int size = c0011kq.kq.size() - 1; size >= 0; size--) {
            this.csi.addPath(((wki) c0011kq.kq.get(size)).fou(), matrix);
        }
        float fFloatValue = c0011kq.oq.bob().rjo().floatValue() / 100.0f;
        float fFloatValue2 = c0011kq.oq.fou().rjo().floatValue() / 100.0f;
        float fFloatValue3 = c0011kq.oq.csi().rjo().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.csi, this.oq);
            com.bytedance.adsdk.oq.csi.oq("StrokeContent#applyTrimPath");
            return;
        }
        this.fou.setPath(this.csi, false);
        float length = this.fou.getLength();
        while (this.fou.nextContour()) {
            length += this.fou.getLength();
        }
        float f3 = fFloatValue3 * length;
        float f4 = (fFloatValue * length) + f3;
        float fMin2 = Math.min((fFloatValue2 * length) + f3, (f4 + length) - 1.0f);
        float f5 = 0.0f;
        for (int size2 = c0011kq.kq.size() - 1; size2 >= 0; size2--) {
            this.rhi.set(((wki) c0011kq.kq.get(size2)).fou());
            this.rhi.transform(matrix);
            this.fou.setPath(this.rhi, false);
            float length2 = this.fou.getLength();
            if (fMin2 > length) {
                float f6 = fMin2 - length;
                if (f6 >= f5 + length2 || f5 >= f6) {
                    f = f5 + length2;
                    if (f < f4 && f5 <= fMin2) {
                        if (f > fMin2 || f4 >= f5) {
                            f2 = f4 < f5 ? 0.0f : (f4 - f5) / length2;
                            fMin = fMin2 > f ? 1.0f : (fMin2 - f5) / length2;
                        } else {
                            canvas.drawPath(this.rhi, this.oq);
                        }
                    }
                } else {
                    f2 = f4 > length ? (f4 - length) / length2 : 0.0f;
                    fMin = Math.min(f6 / length2, 1.0f);
                }
                com.bytedance.adsdk.oq.rhi.rhi.kq(this.rhi, f2, fMin, 0.0f);
                canvas.drawPath(this.rhi, this.oq);
            } else {
                f = f5 + length2;
                if (f < f4) {
                }
            }
            f5 += length2;
        }
        com.bytedance.adsdk.oq.csi.oq("StrokeContent#applyTrimPath");
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(RectF rectF, Matrix matrix, boolean z2) {
        com.bytedance.adsdk.oq.csi.kq("StrokeContent#getBounds");
        this.csi.reset();
        for (int i = 0; i < this.dgq.size(); i++) {
            C0011kq c0011kq = this.dgq.get(i);
            for (int i2 = 0; i2 < c0011kq.kq.size(); i2++) {
                this.csi.addPath(((wki) c0011kq.kq.get(i2)).fou(), matrix);
            }
        }
        this.csi.computeBounds(this.rjo, false);
        float fDgq = ((com.bytedance.adsdk.oq.kq.oq.fou) this.ubx).dgq();
        RectF rectF2 = this.rjo;
        float f = fDgq / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.rjo);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        com.bytedance.adsdk.oq.csi.oq("StrokeContent#getBounds");
    }

    private void kq(Matrix matrix) {
        com.bytedance.adsdk.oq.csi.kq("StrokeContent#applyDashPattern");
        if (this.wki.isEmpty()) {
            com.bytedance.adsdk.oq.csi.oq("StrokeContent#applyDashPattern");
            return;
        }
        float fKq = com.bytedance.adsdk.oq.rhi.rhi.kq(matrix);
        for (int i = 0; i < this.wki.size(); i++) {
            this.nn[i] = this.wki.get(i).rjo().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.nn;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.nn;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.nn;
            fArr3[i] = fArr3[i] * fKq;
        }
        com.bytedance.adsdk.oq.kq.oq.kq<?, Float> kqVar = this.suf;
        this.oq.setPathEffect(new DashPathEffect(this.nn, kqVar == null ? 0.0f : fKq * kqVar.rjo().floatValue()));
        com.bytedance.adsdk.oq.csi.oq("StrokeContent#applyDashPattern");
    }
}
