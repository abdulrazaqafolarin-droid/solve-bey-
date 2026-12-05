package com.bytedance.adsdk.oq.kq.kq;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class mxq implements csi, nn, ubx, wki, com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq {
    private final com.bytedance.adsdk.oq.dgq bob;
    private final String csi;
    private final com.bytedance.adsdk.oq.kq.oq.mxq dgq;
    private final com.bytedance.adsdk.oq.bob.bob.kq fou;
    private fou nn;
    private final boolean rhi;
    private final com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> rjo;
    private final com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> syt;
    private final Matrix kq = new Matrix();
    private final Path oq = new Path();

    public mxq(com.bytedance.adsdk.oq.dgq dgqVar, com.bytedance.adsdk.oq.bob.bob.kq kqVar, com.bytedance.adsdk.oq.bob.oq.vvw vvwVar) {
        this.bob = dgqVar;
        this.fou = kqVar;
        this.csi = vvwVar.kq();
        this.rhi = vvwVar.csi();
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVarKq = vvwVar.oq().kq();
        this.rjo = kqVarKq;
        kqVar.kq(kqVarKq);
        kqVarKq.kq(this);
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVarKq2 = vvwVar.bob().kq();
        this.syt = kqVarKq2;
        kqVar.kq(kqVarKq2);
        kqVarKq2.kq(this);
        com.bytedance.adsdk.oq.kq.oq.mxq mxqVarNn = vvwVar.fou().nn();
        this.dgq = mxqVarNn;
        mxqVarNn.kq(kqVar);
        mxqVarNn.kq(this);
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.wki
    public Path fou() {
        Path pathFou = this.nn.fou();
        this.oq.reset();
        float fFloatValue = this.rjo.rjo().floatValue();
        float fFloatValue2 = this.syt.rjo().floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.kq.set(this.dgq.oq(i + fFloatValue2));
            this.oq.addPath(pathFou, this.kq);
        }
        return this.oq;
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.nn
    public void kq(ListIterator<bob> listIterator) {
        if (this.nn != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.nn = new fou(this.bob, this.fou, "Repeater", this.rhi, arrayList, null);
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.bob
    public void kq(List<bob> list, List<bob> list2) {
        this.nn.kq(list, list2);
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.rjo.rjo().floatValue();
        float fFloatValue2 = this.syt.rjo().floatValue();
        float fFloatValue3 = this.dgq.oq().rjo().floatValue() / 100.0f;
        float fFloatValue4 = this.dgq.bob().rjo().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.kq.set(matrix);
            float f = i2;
            this.kq.preConcat(this.dgq.oq(f + fFloatValue2));
            this.nn.kq(canvas, this.kq, (int) (i * com.bytedance.adsdk.oq.rhi.csi.kq(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(RectF rectF, Matrix matrix, boolean z2) {
        this.nn.kq(rectF, matrix, z2);
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq
    public void kq() {
        this.bob.invalidateSelf();
    }
}
