package com.bytedance.sdk.openadsdk.component.dgq;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.mxq;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi extends bob {
    kq wki;

    public interface kq {
        void kq(View view, int i);
    }

    public csi(Context context, uml umlVar) {
        super(context);
        kq(context, umlVar);
    }

    private void kq(Context context, uml umlVar) {
        com.bytedance.sdk.openadsdk.core.dgq.csi csiVar = new com.bytedance.sdk.openadsdk.core.dgq.csi(context);
        com.bytedance.sdk.openadsdk.core.dgq.fou.kq().bob(csiVar);
        csiVar.kq(umlVar, new com.bytedance.sdk.openadsdk.core.dgq.csi.oq() { // from class: com.bytedance.sdk.openadsdk.component.dgq.csi.1
            @Override // com.bytedance.sdk.openadsdk.core.dgq.csi.oq
            public void kq(int i, int i2) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.csi.oq
            public View kq() {
                return csi.this;
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.csi.oq
            public void kq(View view, int i) {
                kq kqVar = csi.this.wki;
                if (kqVar != null) {
                    kqVar.kq(view, i);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.csi.oq
            public void oq() {
            }
        }, "open_ad");
        addView(csiVar, new ViewGroup.LayoutParams(-1, -1));
        csiVar.fax();
        int iOq = bss.oq(context, 9.0f);
        int iOq2 = bss.oq(context, 10.0f);
        this.fou = PAGLogoView.createPAGLogoViewByMaterial(context, umlVar);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, bss.oq(context, 14.0f));
        layoutParams.leftMargin = iOq2;
        layoutParams.bottomMargin = iOq2;
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        addView(this.fou, layoutParams);
        com.bytedance.sdk.openadsdk.core.widget.bob bobVar = new com.bytedance.sdk.openadsdk.core.widget.bob(context);
        this.vvw = bobVar;
        bobVar.setPadding(iOq, 0, iOq, 0);
        this.vvw.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(bss.oq(context, 32.0f), bss.oq(context, 14.0f));
        layoutParams2.addRule(12);
        layoutParams2.addRule(11);
        layoutParams2.setMargins(0, 0, iOq2, iOq2);
        addView(this.vvw, layoutParams2);
        View view = this.syt;
        if (view != null) {
            addView(view);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.dgq.bob
    public com.bytedance.sdk.openadsdk.core.rhi.fou getAdIconView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.dgq.bob
    public com.bytedance.sdk.openadsdk.core.rhi.syt getAdTitleTextView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.dgq.bob
    public mxq getScoreBar() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.dgq.bob
    public View getUserInfo() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.wki = null;
    }

    public void setRenderListener(kq kqVar) {
        this.wki = kqVar;
    }
}
