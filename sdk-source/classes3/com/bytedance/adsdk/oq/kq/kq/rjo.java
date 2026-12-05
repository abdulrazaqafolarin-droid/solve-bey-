package com.bytedance.adsdk.oq.kq.kq;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.google.android.flexbox.FlexItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo implements csi, ubx, com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq {
    private final Paint bob;
    private final String csi;
    private final com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> dgq;
    private final com.bytedance.adsdk.oq.bob.bob.kq fou;
    float kq;
    private com.bytedance.adsdk.oq.kq.oq.kq<ColorFilter, ColorFilter> nn;
    private final Path oq;
    private final boolean rhi;
    private final List<wki> rjo;
    private final com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> syt;
    private final com.bytedance.adsdk.oq.dgq ubx;
    private com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> vvw;
    private com.bytedance.adsdk.oq.kq.oq.bob wki;

    public rjo(com.bytedance.adsdk.oq.dgq dgqVar, com.bytedance.adsdk.oq.bob.bob.kq kqVar, com.bytedance.adsdk.oq.bob.oq.nze nzeVar) {
        Path path = new Path();
        this.oq = path;
        this.bob = new com.bytedance.adsdk.oq.kq.kq(1);
        this.rjo = new ArrayList();
        this.fou = kqVar;
        this.csi = nzeVar.kq();
        this.rhi = nzeVar.csi();
        this.ubx = dgqVar;
        if (kqVar.nn() != null) {
            com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVarKq = kqVar.nn().kq().kq();
            this.vvw = kqVarKq;
            kqVarKq.kq(this);
            kqVar.kq(this.vvw);
        }
        if (kqVar.ubx() != null) {
            this.wki = new com.bytedance.adsdk.oq.kq.oq.bob(this, kqVar, kqVar.ubx());
        }
        if (nzeVar.oq() == null || nzeVar.bob() == null) {
            this.syt = null;
            this.dgq = null;
            return;
        }
        path.setFillType(nzeVar.fou());
        com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> kqVarKq2 = nzeVar.oq().kq();
        this.syt = kqVarKq2;
        kqVarKq2.kq(this);
        kqVar.kq(kqVarKq2);
        com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> kqVarKq3 = nzeVar.bob().kq();
        this.dgq = kqVarKq3;
        kqVarKq3.kq(this);
        kqVar.kq(kqVarKq3);
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq
    public void kq() {
        this.ubx.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.bob
    public void kq(List<bob> list, List<bob> list2) {
        for (int i = 0; i < list2.size(); i++) {
            bob bobVar = list2.get(i);
            if (bobVar instanceof wki) {
                this.rjo.add((wki) bobVar);
            }
        }
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(Canvas canvas, Matrix matrix, int i) {
        if (this.rhi) {
            return;
        }
        com.bytedance.adsdk.oq.csi.kq("FillContent#draw");
        this.bob.setColor((com.bytedance.adsdk.oq.rhi.csi.kq((int) ((((i / 255.0f) * this.dgq.rjo().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((com.bytedance.adsdk.oq.kq.oq.oq) this.syt).dgq() & FlexItem.MAX_SIZE));
        com.bytedance.adsdk.oq.kq.oq.kq<ColorFilter, ColorFilter> kqVar = this.nn;
        if (kqVar != null) {
            this.bob.setColorFilter(kqVar.rjo());
        }
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVar2 = this.vvw;
        if (kqVar2 != null) {
            float fFloatValue = kqVar2.rjo().floatValue();
            if (fFloatValue == 0.0f) {
                this.bob.setMaskFilter(null);
            } else if (fFloatValue != this.kq) {
                this.bob.setMaskFilter(this.fou.oq(fFloatValue));
            }
            this.kq = fFloatValue;
        }
        com.bytedance.adsdk.oq.kq.oq.bob bobVar = this.wki;
        if (bobVar != null) {
            bobVar.kq(this.bob);
        }
        this.oq.reset();
        for (int i2 = 0; i2 < this.rjo.size(); i2++) {
            this.oq.addPath(this.rjo.get(i2).fou(), matrix);
        }
        canvas.drawPath(this.oq, this.bob);
        com.bytedance.adsdk.oq.csi.oq("FillContent#draw");
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(RectF rectF, Matrix matrix, boolean z2) {
        this.oq.reset();
        for (int i = 0; i < this.rjo.size(); i++) {
            this.oq.addPath(this.rjo.get(i).fou(), matrix);
        }
        this.oq.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }
}
