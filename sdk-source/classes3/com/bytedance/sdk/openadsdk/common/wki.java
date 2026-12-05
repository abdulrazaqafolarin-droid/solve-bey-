package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.uml;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wki {
    private final Context bob;
    private ImageView csi;
    private com.bytedance.sdk.component.dgq.rhi fou;
    private final uml kq;
    private RelativeLayout oq;
    private final String rhi;
    private mq rjo;
    private boolean syt;

    public wki(Context context, uml umlVar, String str, boolean z2) {
        this.bob = context;
        this.kq = umlVar;
        this.rhi = str;
        this.syt = z2;
        csi();
    }

    private void csi() {
        RelativeLayout relativeLayoutKq = kq(this.bob, this.syt);
        this.oq = relativeLayoutKq;
        this.fou = (com.bytedance.sdk.component.dgq.rhi) relativeLayoutKq.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.rz);
        mq mqVar = new mq(this.bob, (RelativeLayout) this.oq.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.qdf), this.kq, this.fou, this.rhi, this.syt);
        this.rjo = mqVar;
        this.csi = mqVar.bob();
    }

    private static RelativeLayout kq(Context context, boolean z2) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.addView(new dgq(context));
        com.bytedance.sdk.component.dgq.rhi.bob bobVar = com.bytedance.sdk.component.dgq.rhi.bob.LANDING_PAGE;
        new com.bytedance.sdk.component.dgq.rhi(context, bobVar);
        com.bytedance.sdk.component.dgq.rhi rhiVar = z2 ? new com.bytedance.sdk.component.dgq.rhi(context, com.bytedance.sdk.component.dgq.rhi.bob.PRIVACY) : new com.bytedance.sdk.component.dgq.rhi(context, bobVar);
        rhiVar.setId(com.bytedance.sdk.openadsdk.utils.mxq.rz);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12);
        layoutParams.addRule(3, com.bytedance.sdk.openadsdk.utils.mxq.qdf);
        if (z2) {
            relativeLayout.addView(rhiVar, layoutParams);
        }
        return relativeLayout;
    }

    public com.bytedance.sdk.component.dgq.rhi bob() {
        return this.fou;
    }

    public View fou() {
        return this.oq;
    }

    public void oq() {
        mq mqVar = this.rjo;
        if (mqVar != null) {
            mqVar.oq();
        }
    }

    public void oq(String str) {
        this.rjo.oq(str);
    }

    public void kq() {
        mq mqVar = this.rjo;
        if (mqVar != null) {
            mqVar.kq();
        }
    }

    public void kq(WebView webView, com.bytedance.sdk.openadsdk.core.widget.kq.rhi.kq kqVar) {
        mq mqVar = this.rjo;
        if (mqVar != null) {
            mqVar.kq(webView, kqVar);
        }
    }

    public void kq(String str) {
        this.rjo.kq(str);
    }

    public void kq(boolean z2) {
        this.rjo.kq(z2);
    }
}
