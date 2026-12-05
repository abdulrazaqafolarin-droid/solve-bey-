package com.bytedance.adsdk.oq.bob.bob;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends kq {
    private final RectF dgq;
    private final RectF nn;
    private com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> rjo;
    private final List<kq> syt;
    private final Paint ubx;
    private boolean vvw;

    /* JADX INFO: renamed from: com.bytedance.adsdk.oq.bob.bob.oq$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] kq;

        static {
            int[] iArr = new int[csi.oq.values().length];
            kq = iArr;
            try {
                iArr[csi.oq.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                kq[csi.oq.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public oq(com.bytedance.adsdk.oq.dgq dgqVar, csi csiVar, List<csi> list, com.bytedance.adsdk.oq.rjo rjoVar, Context context) {
        int i;
        kq kqVar;
        csi.oq oqVarVvw;
        int i2;
        super(dgqVar, csiVar);
        this.syt = new ArrayList();
        this.dgq = new RectF();
        this.nn = new RectF();
        this.ubx = new Paint();
        this.vvw = true;
        com.bytedance.adsdk.oq.bob.kq.oq oqVarMq = csiVar.mq();
        if (oqVarMq != null) {
            com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVarKq = oqVarMq.kq();
            this.rjo = kqVarKq;
            kq(kqVarKq);
            this.rjo.kq(this);
        } else {
            this.rjo = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(rjoVar.wki().size());
        int size = list.size() - 1;
        kq kqVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            csi csiVar2 = list.get(size);
            kq kqVarKq2 = kq.kq(this, csiVar2, dgqVar, rjoVar, context);
            if (kqVarKq2 != null) {
                longSparseArray.put(kqVarKq2.oq().csi(), kqVarKq2);
                if (kqVar2 != null) {
                    kqVar2.kq(kqVarKq2);
                    kqVar2 = null;
                } else {
                    this.syt.add(0, kqVarKq2);
                    if (csiVar2 != null && (oqVarVvw = csiVar2.vvw()) != null && ((i2 = AnonymousClass1.kq[oqVarVvw.ordinal()]) == 1 || i2 == 2)) {
                        kqVar2 = kqVarKq2;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            kq kqVar3 = (kq) longSparseArray.get(longSparseArray.keyAt(i));
            if (kqVar3 != null && (kqVar = (kq) longSparseArray.get(kqVar3.oq().wki())) != null) {
                kqVar3.oq(kqVar);
            }
        }
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq
    public void kq(boolean z2) {
        super.kq(z2);
        Iterator<kq> it = this.syt.iterator();
        while (it.hasNext()) {
            it.next().kq(z2);
        }
    }

    public void oq(boolean z2) {
        this.vvw = z2;
    }

    public List<kq> vvw() {
        return this.syt;
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq
    public void oq(Canvas canvas, Matrix matrix, int i) {
        super.oq(canvas, matrix, i);
        com.bytedance.adsdk.oq.csi.kq("CompositionLayer#draw");
        this.nn.set(0.0f, 0.0f, this.bob.syt(), this.bob.dgq());
        matrix.mapRect(this.nn);
        boolean z2 = this.oq.dgq() && this.syt.size() > 1 && i != 255;
        if (z2) {
            this.ubx.setAlpha(i);
            com.bytedance.adsdk.oq.rhi.rhi.kq(canvas, this.nn, this.ubx);
        } else {
            canvas.save();
        }
        if (z2) {
            i = 255;
        }
        for (int size = this.syt.size() - 1; size >= 0; size--) {
            if (((this.vvw || !"__container".equals(this.bob.rhi())) && !this.nn.isEmpty()) ? canvas.clipRect(this.nn) : true) {
                this.syt.get(size).kq(canvas, matrix, i);
            }
        }
        canvas.restore();
        com.bytedance.adsdk.oq.csi.oq("CompositionLayer#draw");
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq, com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(RectF rectF, Matrix matrix, boolean z2) {
        super.kq(rectF, matrix, z2);
        for (int size = this.syt.size() - 1; size >= 0; size--) {
            this.dgq.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.syt.get(size).kq(this.dgq, this.kq, true);
            rectF.union(this.dgq);
        }
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq
    public void kq(float f) {
        super.kq(f);
        if (this.rjo != null) {
            f = ((this.rjo.rjo().floatValue() * this.bob.kq().vvw()) - this.bob.kq().rhi()) / (this.oq.ebt().sns() + 0.01f);
        }
        if (this.rjo == null) {
            f -= this.bob.bob();
        }
        if (this.bob.oq() != 0.0f && !"__container".equals(this.bob.rhi())) {
            f /= this.bob.oq();
        }
        for (int size = this.syt.size() - 1; size >= 0; size--) {
            this.syt.get(size).kq(f);
        }
    }
}
