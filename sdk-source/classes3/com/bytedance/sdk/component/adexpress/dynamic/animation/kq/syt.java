package com.bytedance.sdk.component.adexpress.dynamic.animation.kq;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt extends fou {
    public syt(View view, com.bytedance.sdk.component.adexpress.dynamic.fou.kq kqVar) {
        super(view, kqVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.kq.fou
    @SuppressLint({"ObjectAnimatorBinding"})
    public List<ObjectAnimator> kq() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.bob, "rippleValue", 0.0f, 1.0f).setDuration((int) (this.oq.nn() * 1000.0d));
        ((ViewGroup) this.bob.getParent()).setClipChildren(false);
        ((ViewGroup) this.bob.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) this.bob.getParent().getParent().getParent()).setClipChildren(false);
        this.bob.setTag(2097610712, this.oq.syt());
        ArrayList arrayList = new ArrayList();
        arrayList.add(kq(duration));
        return arrayList;
    }
}
