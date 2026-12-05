package com.bytedance.sdk.component.adexpress.dynamic.csi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nn {
    public static float kq(float f) {
        return (float) Math.ceil((f * 16.0f) / 16.0f);
    }

    public static List<oq.kq> kq(float f, List<oq.kq> list) {
        ArrayList<oq.kq> arrayList = new ArrayList();
        Iterator<oq.kq> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((oq.kq) it.next().clone());
        }
        boolean z2 = true;
        int i = 0;
        int i2 = 0;
        for (oq.kq kqVar : arrayList) {
            if (kqVar.oq) {
                i = (int) (i + kqVar.kq);
            } else {
                i2 = (int) (i2 + kqVar.kq);
                z2 = false;
            }
        }
        if (z2 && f > i) {
            return arrayList;
        }
        float f2 = i;
        float f3 = f < f2 ? f / f2 : 1.0f;
        float f4 = f > f2 ? (f - f2) / i2 : 0.0f;
        if (f4 > 1.0f) {
            ArrayList arrayList2 = new ArrayList();
            boolean z3 = false;
            for (oq.kq kqVar2 : arrayList) {
                if (!kqVar2.oq) {
                    float f5 = kqVar2.bob;
                    if (f5 != 0.0f && kqVar2.kq * f4 > f5) {
                        kqVar2.kq = f5;
                        kqVar2.oq = true;
                        z3 = true;
                    }
                }
                arrayList2.add(kqVar2);
            }
            if (z3) {
                return kq(f, arrayList2);
            }
        }
        int i3 = 0;
        for (oq.kq kqVar3 : arrayList) {
            if (kqVar3.oq) {
                kqVar3.kq = kq(kqVar3.kq * f3);
            } else {
                kqVar3.kq = kq(kqVar3.kq * f4);
            }
            i3 = (int) (i3 + kqVar3.kq);
        }
        float f6 = i3;
        if (f6 < f) {
            float f7 = f - f6;
            for (int size = 0; size < arrayList.size() && f7 > 0.0f; size = (size + 1) % arrayList.size()) {
                oq.kq kqVar4 = (oq.kq) arrayList.get(size);
                if ((f < f2 && kqVar4.oq) || (f > f2 && !kqVar4.oq)) {
                    kqVar4.kq += 0.0625f;
                    f7 -= 0.0625f;
                }
            }
        }
        return arrayList;
    }
}
