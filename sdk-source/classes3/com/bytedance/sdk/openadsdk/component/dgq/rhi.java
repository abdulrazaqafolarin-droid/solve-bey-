package com.bytedance.sdk.openadsdk.component.dgq;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.mxq;
import com.bytedance.sdk.openadsdk.core.widget.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.ubx;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi extends bob {
    private final mxq suf;
    private final com.bytedance.sdk.openadsdk.core.rhi.csi wki;

    public rhi(Context context, uml umlVar) {
        super(context);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#EDFCFF"), Color.parseColor("#FFF6FD")}));
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        this.wki = csiVar;
        csiVar.setId(520093758);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = bss.oq(context, 24.0f);
        layoutParams.topMargin = bss.oq(context, 56.0f);
        csiVar.setLayoutParams(layoutParams);
        csiVar.setClickable(false);
        csiVar.setGravity(16);
        csiVar.setOrientation(0);
        sns snsVar = new sns(context);
        this.rhi = snsVar;
        snsVar.setId(520093759);
        this.rhi.setLayoutParams(new LinearLayout.LayoutParams(bss.oq(context, 24.0f), bss.oq(context, 24.0f)));
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.rjo = sytVar;
        sytVar.setId(520093761);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = bss.oq(context, 8.0f);
        this.rjo.setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar2 = this.rjo;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        sytVar2.setEllipsize(truncateAt);
        this.rjo.setMaxLines(2);
        this.rjo.setTextColor(Color.parseColor("#161823"));
        this.rjo.setTextSize(12.0f);
        com.bytedance.sdk.openadsdk.core.rhi.rjo rjoVar = new com.bytedance.sdk.openadsdk.core.rhi.rjo(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(bss.oq(context, 327.0f), -2);
        layoutParams3.addRule(13);
        layoutParams3.leftMargin = bss.oq(context, 24.0f);
        layoutParams3.rightMargin = bss.oq(context, 24.0f);
        rjoVar.setLayoutParams(layoutParams3);
        sns snsVar2 = new sns(context);
        this.dgq = snsVar2;
        int i = com.bytedance.sdk.openadsdk.utils.mxq.bu;
        snsVar2.setId(i);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(bss.oq(context, 80.0f), bss.oq(context, 80.0f));
        layoutParams4.addRule(14);
        this.dgq.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar3 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.nn = sytVar3;
        int i2 = com.bytedance.sdk.openadsdk.utils.mxq.bnx;
        sytVar3.setId(i2);
        this.nn.setTextSize(24.0f);
        this.nn.setTextColor(Color.parseColor("#161823"));
        this.nn.setGravity(17);
        this.nn.setMaxLines(1);
        this.nn.setEllipsize(truncateAt);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(3, i);
        layoutParams5.topMargin = bss.oq(context, 12.0f);
        layoutParams5.addRule(14);
        this.nn.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar4 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.ubx = sytVar4;
        int i3 = com.bytedance.sdk.openadsdk.utils.mxq.rf;
        sytVar4.setId(i3);
        this.ubx.setTextSize(16.0f);
        this.ubx.setTextColor(Color.parseColor("#80161823"));
        this.ubx.setGravity(17);
        this.ubx.setMaxLines(2);
        this.ubx.setEllipsize(truncateAt);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(3, i2);
        layoutParams6.topMargin = bss.oq(context, 4.0f);
        layoutParams6.addRule(14);
        this.ubx.setLayoutParams(layoutParams6);
        mxq mxqVar = new mxq(context);
        this.suf = mxqVar;
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(14);
        layoutParams7.topMargin = bss.oq(context, 12.0f);
        mxqVar.setLayoutParams(layoutParams7);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar5 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.csi = sytVar5;
        sytVar5.setId(520093717);
        this.csi.setBackground(ubx.kq(context, "tt_reward_full_video_backup_btn_bg"));
        this.csi.setEllipsize(truncateAt);
        this.csi.setLines(1);
        this.csi.setGravity(17);
        this.csi.setTextColor(-1);
        this.csi.setTextSize(16.0f);
        this.csi.setTag("open_ad_click_button_tag");
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, bss.oq(context, 44.0f));
        layoutParams8.addRule(3, i3);
        layoutParams8.topMargin = bss.oq(context, 54.0f);
        layoutParams8.addRule(14);
        this.csi.setLayoutParams(layoutParams8);
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(context, umlVar);
        this.fou = pAGLogoViewCreatePAGLogoViewByMaterial;
        pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093757);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, bss.oq(context, 14.0f));
        layoutParams9.leftMargin = bss.oq(context, 16.0f);
        layoutParams9.bottomMargin = bss.oq(context, 24.0f);
        layoutParams9.addRule(12);
        this.fou.setLayoutParams(layoutParams9);
        addView(this.syt);
        csiVar.addView(this.rhi);
        csiVar.addView(this.rjo);
        addView(csiVar);
        rjoVar.addView(this.dgq);
        rjoVar.addView(this.nn);
        rjoVar.addView(this.ubx);
        rjoVar.addView(mxqVar);
        rjoVar.addView(this.csi);
        addView(rjoVar);
        addView(this.fou);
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
        return this.suf;
    }

    @Override // com.bytedance.sdk.openadsdk.component.dgq.bob
    public View getUserInfo() {
        return this.wki;
    }
}
