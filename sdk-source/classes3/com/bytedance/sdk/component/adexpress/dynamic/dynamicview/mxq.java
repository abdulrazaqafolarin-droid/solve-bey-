package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class mxq extends rhi implements com.bytedance.sdk.component.adexpress.dynamic.oq {
    public mxq(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        ImageView imageView = new ImageView(context);
        this.nze = imageView;
        imageView.setTag(5);
        addView(this.nze, getWidgetLayoutParams());
        dynamicRootView.setMuteListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().ebt()) {
            return;
        }
        this.nze.setVisibility(8);
        setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi
    public boolean csi() {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wf
    public boolean dgq() {
        super.dgq();
        if (com.bytedance.sdk.component.adexpress.fou.oq()) {
            ((ImageView) this.nze).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView) this.nze).setScaleType(ImageView.ScaleType.CENTER);
        }
        setSoundMute(this.suf.mIsMute);
        if (!com.bytedance.sdk.component.adexpress.fou.oq()) {
            ((ImageView) this.nze).setBackgroundDrawable(com.bytedance.sdk.component.adexpress.fou.syt.kq(0, Integer.valueOf(this.vvw.rs()), new int[]{this.syt / 2}, null, null, null));
            return true;
        }
        Drawable drawableKq = com.bytedance.sdk.component.adexpress.fou.bob.kq(getContext(), this.vvw);
        if (drawableKq == null) {
            return true;
        }
        ((ImageView) this.nze).setBackground(drawableKq);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.oq
    public void setSoundMute(boolean z2) {
        ((ImageView) this.nze).setImageResource(z2 ? com.bytedance.sdk.component.utils.uml.fou(getContext(), "tt_reward_full_mute") : com.bytedance.sdk.component.utils.uml.fou(getContext(), "tt_reward_full_unmute"));
        if (((ImageView) this.nze).getDrawable() != null) {
            ((ImageView) this.nze).getDrawable().setAutoMirrored(true);
        }
    }
}
