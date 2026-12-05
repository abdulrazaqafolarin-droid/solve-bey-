package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rs extends rhi implements com.bytedance.sdk.component.adexpress.dynamic.bob {
    private boolean kq;

    public rs(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        if (dynamicRootView.getRenderRequest() != null) {
            this.kq = dynamicRootView.getRenderRequest().wki();
        }
        this.rjo = this.syt;
        ImageView imageView = new ImageView(context);
        this.nze = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.nze, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().ebt()) {
            return;
        }
        this.nze.setVisibility(8);
        setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wf
    public boolean dgq() {
        Drawable drawableBob;
        super.dgq();
        ((ImageView) this.nze).setScaleType(ImageView.ScaleType.CENTER_CROP);
        Drawable drawableKq = com.bytedance.sdk.component.adexpress.fou.bob.kq(getContext(), this.vvw);
        if (drawableKq != null) {
            ((ImageView) this.nze).setBackground(drawableKq);
        }
        if (this.kq) {
            drawableBob = com.bytedance.sdk.component.utils.uml.bob(getContext(), "tt_close_btn");
        } else {
            drawableBob = com.bytedance.sdk.component.utils.uml.bob(getContext(), "tt_skip_btn");
            if (drawableBob != null) {
                drawableBob.setAutoMirrored(true);
            }
        }
        if (drawableBob != null) {
            ((ImageView) this.nze).setImageDrawable(drawableBob);
        }
        setVisibility(8);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.bob
    public void kq(CharSequence charSequence, boolean z2, int i, boolean z3) {
        int i2 = 0;
        if (!z2 && !z3) {
            i2 = 8;
        }
        setVisibility(i2);
    }
}
