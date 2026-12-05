package com.bytedance.adsdk.oq.kq.kq;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class sns implements gm, com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq {
    private final com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> bob;
    private com.bytedance.adsdk.oq.bob.oq.suf fou;
    private final com.bytedance.adsdk.oq.dgq kq;
    private final String oq;

    public sns(com.bytedance.adsdk.oq.dgq dgqVar, com.bytedance.adsdk.oq.bob.bob.kq kqVar, com.bytedance.adsdk.oq.bob.oq.wki wkiVar) {
        this.kq = dgqVar;
        this.oq = wkiVar.kq();
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVarKq = wkiVar.oq().kq();
        this.bob = kqVarKq;
        kqVar.kq(kqVarKq);
        kqVarKq.kq(this);
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.bob
    public void kq(List<bob> list, List<bob> list2) {
    }

    public com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> oq() {
        return this.bob;
    }

    private com.bytedance.adsdk.oq.bob.oq.suf oq(com.bytedance.adsdk.oq.bob.oq.suf sufVar) {
        List<com.bytedance.adsdk.oq.bob.kq> listBob = sufVar.bob();
        boolean zOq = sufVar.oq();
        int size = listBob.size() - 1;
        int i = 0;
        while (size >= 0) {
            com.bytedance.adsdk.oq.bob.kq kqVar = listBob.get(size);
            com.bytedance.adsdk.oq.bob.kq kqVar2 = listBob.get(kq(size - 1, listBob.size()));
            PointF pointFBob = (size != 0 || zOq) ? kqVar2.bob() : sufVar.kq();
            i = (((size != 0 || zOq) ? kqVar2.oq() : pointFBob).equals(pointFBob) && kqVar.kq().equals(pointFBob) && !(!sufVar.oq() && size == 0 && size == listBob.size() - 1)) ? i + 2 : i + 1;
            size--;
        }
        com.bytedance.adsdk.oq.bob.oq.suf sufVar2 = this.fou;
        if (sufVar2 == null || sufVar2.bob().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new com.bytedance.adsdk.oq.bob.kq());
            }
            this.fou = new com.bytedance.adsdk.oq.bob.oq.suf(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.fou.kq(zOq);
        return this.fou;
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq
    public void kq() {
        this.kq.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    @Override // com.bytedance.adsdk.oq.kq.kq.gm
    public com.bytedance.adsdk.oq.bob.oq.suf kq(com.bytedance.adsdk.oq.bob.oq.suf sufVar) {
        boolean z2;
        List<com.bytedance.adsdk.oq.bob.kq> listBob = sufVar.bob();
        if (listBob.size() <= 2) {
            return sufVar;
        }
        float fFloatValue = this.bob.rjo().floatValue();
        if (fFloatValue == 0.0f) {
            return sufVar;
        }
        com.bytedance.adsdk.oq.bob.oq.suf sufVarOq = oq(sufVar);
        sufVarOq.kq(sufVar.kq().x, sufVar.kq().y);
        List<com.bytedance.adsdk.oq.bob.kq> listBob2 = sufVarOq.bob();
        boolean zOq = sufVar.oq();
        int i = 0;
        int i2 = 0;
        while (i < listBob.size()) {
            com.bytedance.adsdk.oq.bob.kq kqVar = listBob.get(i);
            com.bytedance.adsdk.oq.bob.kq kqVar2 = listBob.get(kq(i - 1, listBob.size()));
            com.bytedance.adsdk.oq.bob.kq kqVar3 = listBob.get(kq(i - 2, listBob.size()));
            PointF pointFBob = (i != 0 || zOq) ? kqVar2.bob() : sufVar.kq();
            PointF pointFOq = (i != 0 || zOq) ? kqVar2.oq() : pointFBob;
            PointF pointFKq = kqVar.kq();
            PointF pointFBob2 = kqVar3.bob();
            PointF pointFBob3 = kqVar.bob();
            if (!sufVar.oq() && i == 0) {
                z2 = i == listBob.size() + (-1);
            }
            if (pointFOq.equals(pointFBob) && pointFKq.equals(pointFBob) && !z2) {
                float f = pointFBob.x;
                float f2 = f - pointFBob2.x;
                float f3 = pointFBob.y;
                float f4 = f3 - pointFBob2.y;
                float f5 = pointFBob3.x - f;
                float f6 = pointFBob3.y - f3;
                float fHypot = (float) Math.hypot(f2, f4);
                float fHypot2 = (float) Math.hypot(f5, f6);
                float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                float f7 = pointFBob.x;
                float f8 = ((pointFBob2.x - f7) * fMin) + f7;
                float f9 = pointFBob.y;
                float f10 = ((pointFBob2.y - f9) * fMin) + f9;
                float f11 = ((pointFBob3.x - f7) * fMin2) + f7;
                float f12 = ((pointFBob3.y - f9) * fMin2) + f9;
                float f13 = f8 - ((f8 - f7) * 0.5519f);
                float f14 = f10 - ((f10 - f9) * 0.5519f);
                float f15 = f11 - ((f11 - f7) * 0.5519f);
                float f16 = f12 - ((f12 - f9) * 0.5519f);
                com.bytedance.adsdk.oq.bob.kq kqVar4 = listBob2.get(kq(i2 - 1, listBob2.size()));
                com.bytedance.adsdk.oq.bob.kq kqVar5 = listBob2.get(i2);
                kqVar4.oq(f8, f10);
                kqVar4.bob(f8, f10);
                if (i == 0) {
                    sufVarOq.kq(f8, f10);
                }
                kqVar5.kq(f13, f14);
                com.bytedance.adsdk.oq.bob.kq kqVar6 = listBob2.get(i2 + 1);
                kqVar5.oq(f15, f16);
                kqVar5.bob(f11, f12);
                kqVar6.kq(f11, f12);
                i2 += 2;
            } else {
                com.bytedance.adsdk.oq.bob.kq kqVar7 = listBob2.get(kq(i2 - 1, listBob2.size()));
                com.bytedance.adsdk.oq.bob.kq kqVar8 = listBob2.get(i2);
                kqVar7.oq(kqVar2.oq().x, kqVar2.oq().y);
                kqVar7.bob(kqVar2.bob().x, kqVar2.bob().y);
                kqVar8.kq(kqVar.kq().x, kqVar.kq().y);
                i2++;
            }
            i++;
            listBob = listBob;
        }
        return sufVarOq;
    }

    private static int oq(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    private static int kq(int i, int i2) {
        return i - (oq(i, i2) * i2);
    }
}
