package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ha extends rhi implements com.bytedance.sdk.component.adexpress.dynamic.bob {
    private boolean kq;

    public ha(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        this.rjo = this.syt;
        ImageView imageView = new ImageView(context);
        this.nze = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.nze, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null) {
            if (!dynamicRootView.getRenderRequest().ebt()) {
                this.nze.setVisibility(8);
                setVisibility(8);
            }
            this.kq = dynamicRootView.getRenderRequest().wki();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wf
    public boolean dgq() {
        super.dgq();
        View view = this.nze;
        if (view != null) {
            ((ImageView) view).setScaleType(ImageView.ScaleType.CENTER_CROP);
            Drawable drawableKq = com.bytedance.sdk.component.adexpress.fou.bob.kq(getContext(), this.vvw);
            if (drawableKq != null) {
                ((ImageView) this.nze).setBackground(drawableKq);
            }
            Drawable drawableBob = this.kq ? com.bytedance.sdk.component.utils.uml.bob(getContext(), "tt_close_btn") : com.bytedance.sdk.component.utils.uml.bob(getContext(), "tt_skip_btn");
            if (drawableBob != null) {
                drawableBob.setAutoMirrored(true);
                ((ImageView) this.nze).setImageDrawable(drawableBob);
            }
            int iKq = (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.vvw.oq());
            this.nze.setPadding(iKq, iKq, iKq, iKq);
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
