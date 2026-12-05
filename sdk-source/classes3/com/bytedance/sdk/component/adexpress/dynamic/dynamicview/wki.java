package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wki extends rhi {
    public wki(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        TextView textView = new TextView(context);
        this.nze = textView;
        textView.setTag(Integer.valueOf(getClickArea()));
        addView(this.nze, getWidgetLayoutParams());
    }

    private boolean kq() {
        if (com.bytedance.sdk.component.adexpress.fou.oq()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.vvw.oq) && this.vvw.oq.contains("adx:")) || com.bytedance.sdk.component.adexpress.dynamic.csi.ubx.oq();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0080  */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wf
    public boolean dgq() {
        com.bytedance.sdk.component.adexpress.oq.wki renderRequest;
        super.dgq();
        this.nze.setTextAlignment(this.vvw.syt());
        ((TextView) this.nze).setTextColor(this.vvw.rjo());
        ((TextView) this.nze).setTextSize(this.vvw.csi());
        if (!com.bytedance.sdk.component.adexpress.fou.oq()) {
            if (!kq()) {
                ((TextView) this.nze).setText(com.bytedance.sdk.component.utils.uml.oq(getContext(), "tt_logo_cn"));
                return true;
            }
            if (com.bytedance.sdk.component.adexpress.dynamic.csi.ubx.oq()) {
                ((TextView) this.nze).setText(com.bytedance.sdk.component.adexpress.dynamic.csi.ubx.kq());
                return true;
            }
            ((TextView) this.nze).setText(com.bytedance.sdk.component.adexpress.dynamic.csi.ubx.kq(this.vvw.oq));
            return true;
        }
        int i = 0;
        ((TextView) this.nze).setIncludeFontPadding(false);
        ((TextView) this.nze).setTextSize(Math.min(((com.bytedance.sdk.component.adexpress.fou.rjo.oq(com.bytedance.sdk.component.adexpress.fou.kq(), this.syt) - this.vvw.oq()) - this.vvw.kq()) - 0.5f, this.vvw.csi()));
        DynamicRootView dynamicRootView = this.suf;
        if (dynamicRootView == null || (renderRequest = dynamicRootView.getRenderRequest()) == null) {
            i = 8;
        } else {
            String strRs = renderRequest.rs();
            if (TextUtils.isEmpty(strRs)) {
                i = 8;
            } else {
                ((TextView) this.nze).setText(strRs);
            }
        }
        ((TextView) this.nze).setVisibility(i);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi
    public void rhi() {
        com.bytedance.sdk.component.adexpress.oq.wki renderRequest = this.suf.getRenderRequest();
        if (renderRequest == null || !TextUtils.isEmpty(renderRequest.ibd())) {
            super.rhi();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.rjo, this.syt);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
    }
}
