package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nb extends rhi {
    private int kq;

    public nb(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        this.kq = 0;
        com.bytedance.sdk.component.adexpress.rhi.nb nbVar = new com.bytedance.sdk.component.adexpress.rhi.nb(context, null);
        this.nze = nbVar;
        nbVar.setTag(Integer.valueOf(getClickArea()));
        addView(this.nze, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wf
    public boolean dgq() {
        DynamicRootView dynamicRootView;
        super.dgq();
        double dWki = this.vvw.wki();
        if (com.bytedance.sdk.component.adexpress.fou.oq() && (dWki < 0.0d || dWki > 5.0d || ((dynamicRootView = this.suf) != null && dynamicRootView.getRenderRequest() != null && this.suf.getRenderRequest().nn() != 4))) {
            this.nze.setVisibility(8);
            return true;
        }
        double d = (dWki < 0.0d || dWki > 5.0d) ? 5.0d : dWki;
        this.nze.setVisibility(0);
        ((com.bytedance.sdk.component.adexpress.rhi.nb) this.nze).kq(d, this.vvw.rjo(), (int) this.vvw.csi(), ((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.vvw.oq())) + ((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.vvw.kq())) + ((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.vvw.csi())));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        int iKq = (int) ((com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.csi()) * 5.0f) + com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.bob() + com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.fou())));
        if (this.rjo > iKq && 4 == this.vvw.syt()) {
            this.kq = (this.rjo - iKq) / 2;
        }
        this.rjo = iKq;
        return new FrameLayout.LayoutParams(this.rjo, this.syt);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi
    public void rhi() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.rjo, this.syt);
        layoutParams.topMargin = this.nn;
        int i = this.dgq + this.kq;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }
}
