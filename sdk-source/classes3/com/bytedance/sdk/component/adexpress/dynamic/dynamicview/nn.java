package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nn extends rhi {
    public nn(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        if (com.bytedance.sdk.component.adexpress.fou.oq()) {
            ImageView imageView = new ImageView(context);
            this.nze = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.rjo = this.syt;
        } else {
            this.nze = new TextView(context);
        }
        this.nze.setTag(3);
        addView(this.nze, getWidgetLayoutParams());
        if (dynamicRootView.getRenderRequest() != null) {
            if (dynamicRootView.getRenderRequest().syt() && dynamicRootView.getRenderRequest().ebt()) {
                return;
            }
            this.nze.setVisibility(8);
            setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wf
    public boolean dgq() {
        super.dgq();
        if (com.bytedance.sdk.component.adexpress.fou.oq()) {
            Drawable drawableKq = com.bytedance.sdk.component.adexpress.fou.bob.kq(getContext(), this.vvw);
            if (drawableKq != null) {
                ((ImageView) this.nze).setBackground(drawableKq);
            }
            ((ImageView) this.nze).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int iFou = com.bytedance.sdk.component.utils.uml.fou(getContext(), "tt_reward_full_feedback");
            if (iFou > 0) {
                ((ImageView) this.nze).setImageResource(iFou);
            }
        }
        return true;
    }
}
