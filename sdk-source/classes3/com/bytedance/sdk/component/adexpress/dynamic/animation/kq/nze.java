package com.bytedance.sdk.component.adexpress.dynamic.animation.kq;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nze extends fou {
    public nze(View view, com.bytedance.sdk.component.adexpress.dynamic.fou.kq kqVar) {
        super(view, kqVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.kq.fou
    public List<ObjectAnimator> kq() {
        float f;
        float fKq = com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.oq.rhi());
        float fKq2 = com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.oq.rjo());
        float f2 = 0.0f;
        if ("reverse".equals(this.oq.mxq())) {
            f = fKq2;
            fKq2 = 0.0f;
            f2 = fKq;
            fKq = 0.0f;
        } else {
            f = 0.0f;
        }
        if (com.bytedance.sdk.component.adexpress.fou.oq.kq(this.bob.getContext())) {
            fKq = -fKq;
            f2 = -f2;
        }
        this.bob.setTranslationX(fKq);
        this.bob.setTranslationY(fKq2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.bob, "translationX", fKq, f2).setDuration((int) (this.oq.nn() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.bob, "translationY", fKq2, f).setDuration((int) (this.oq.nn() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(kq(duration));
        arrayList.add(kq(duration2));
        return arrayList;
    }
}
