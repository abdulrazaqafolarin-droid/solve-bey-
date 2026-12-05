package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.widget.ImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class suf extends rhi {
    public suf(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        ImageView imageView = new ImageView(context);
        this.nze = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        if (com.bytedance.sdk.component.adexpress.fou.oq()) {
            this.syt = Math.max(dynamicRootView.getLogoUnionHeight(), this.syt);
        }
        addView(this.nze, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wf
    public boolean dgq() {
        super.dgq();
        if (com.bytedance.sdk.component.adexpress.fou.oq()) {
            ((ImageView) this.nze).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
        DynamicRootView dynamicRootView = this.suf;
        if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || TextUtils.isEmpty(this.suf.getRenderRequest().ibd())) {
            setVisibility(8);
        } else {
            String strIbd = this.suf.getRenderRequest().ibd();
            if (strIbd.equals("logo")) {
                ((ImageView) this.nze).setImageResource(com.bytedance.sdk.component.utils.uml.fou(getContext(), "tt_ad_logo"));
            } else {
                com.bytedance.sdk.component.csi.nn nnVarCsi = com.bytedance.sdk.component.adexpress.kq.kq.kq.kq().csi().kq(strIbd).kq(this.rjo).oq(this.syt).fou(this.rjo).csi(this.syt);
                String strSuf = this.suf.getRenderRequest().suf();
                if (!TextUtils.isEmpty(strSuf)) {
                    nnVarCsi.oq(strSuf);
                }
                nnVarCsi.kq((ImageView) this.nze);
            }
        }
        ((ImageView) this.nze).setColorFilter(this.vvw.rjo(), PorterDuff.Mode.SRC_IN);
        return true;
    }
}
