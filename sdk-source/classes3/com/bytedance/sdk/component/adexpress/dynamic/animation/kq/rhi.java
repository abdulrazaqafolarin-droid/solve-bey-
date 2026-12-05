package com.bytedance.sdk.component.adexpress.dynamic.animation.kq;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi extends fou {
    public rhi(View view, com.bytedance.sdk.component.adexpress.dynamic.fou.kq kqVar) {
        super(view, kqVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.kq.fou
    public List<ObjectAnimator> kq() {
        float f = this.bob.getLayoutParams().width;
        this.bob.setTranslationX(f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.bob, "translationX", f, 0.0f).setDuration((int) (this.oq.nn() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.bob, "alpha", 0.0f, 1.0f).setDuration((int) (this.oq.nn() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(kq(duration));
        arrayList.add(kq(duration2));
        return arrayList;
    }
}
