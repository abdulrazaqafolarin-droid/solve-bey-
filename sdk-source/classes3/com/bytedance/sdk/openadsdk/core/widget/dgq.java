package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq extends FrameLayout {
    private TextView bob;
    private TextView csi;
    private String dgq;
    private mxq fou;
    private boolean kq;
    private boolean nn;
    private sns oq;
    private PAGLogoView rhi;
    private com.bytedance.sdk.openadsdk.core.rhi.syt rjo;
    private uml syt;
    private com.bytedance.sdk.openadsdk.core.bob.kq ubx;

    public dgq(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.mxq.vho);
    }

    public void setClickListener(com.bytedance.sdk.openadsdk.core.bob.kq kqVar) {
        this.ubx = kqVar;
        TextView textView = this.csi;
        if (textView != null) {
            textView.setOnClickListener(kqVar);
            this.csi.setOnTouchListener(this.ubx);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            kq();
        }
    }

    private void oq() {
        Context context = getContext();
        boolean z2 = this.syt.nvp() == 1;
        setBackgroundColor(-16777216);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar.setGravity(1);
        csiVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = z2 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(bss.oq(context, 327.0f), -2);
        layoutParams.gravity = 17;
        int iOq = bss.oq(context, 24.0f);
        layoutParams.rightMargin = iOq;
        layoutParams.leftMargin = iOq;
        addView(csiVar, layoutParams);
        sns snsVar = new sns(context);
        this.oq = snsVar;
        snsVar.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(bss.oq(context, 80.0f), bss.oq(context, 80.0f));
        layoutParams2.bottomMargin = bss.oq(context, 12.0f);
        csiVar.addView(this.oq, layoutParams2);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.bob = sytVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        sytVar.setEllipsize(truncateAt);
        this.bob.setGravity(17);
        this.bob.setMaxLines(2);
        this.bob.setMaxWidth(bss.oq(context, 180.0f));
        this.bob.setTextColor(-1);
        this.bob.setTextSize(2, 24.0f);
        csiVar.addView(this.bob, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar2 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.rjo = sytVar2;
        sytVar2.setEllipsize(truncateAt);
        this.rjo.setGravity(17);
        this.rjo.setMaxLines(2);
        this.rjo.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.rjo.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = bss.oq(context, 8.0f);
        csiVar.addView(this.rjo, layoutParams3);
        this.fou = new mxq(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, bss.oq(context, 16.0f));
        layoutParams4.topMargin = bss.oq(context, 12.0f);
        this.fou.setVisibility(8);
        csiVar.addView(this.fou, layoutParams4);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar3 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.csi = sytVar3;
        sytVar3.setId(520093707);
        this.csi.setGravity(17);
        this.csi.setText(com.bytedance.sdk.component.utils.uml.kq(context, "tt_video_download_apk"));
        this.csi.setTextColor(-1);
        this.csi.setTextSize(2, 16.0f);
        this.csi.setBackground(com.bytedance.sdk.openadsdk.utils.ubx.kq(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, bss.oq(context, 44.0f));
        layoutParams5.topMargin = bss.oq(context, 54.0f);
        csiVar.addView(this.csi, layoutParams5);
        if (!this.nn && this.syt.mv() && ha.bob(this.syt)) {
            this.csi.setVisibility(8);
        }
        this.rhi = PAGLogoView.createPAGLogoViewByMaterial(context, this.syt);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, bss.oq(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = bss.oq(context, 18.0f);
        if (z2) {
            layoutParams6.bottomMargin = bss.oq(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = bss.oq(context, 24.0f);
        }
        addView(this.rhi, layoutParams6);
    }

    public void kq(uml umlVar, String str, com.bytedance.sdk.openadsdk.core.bob.kq kqVar, boolean z2) {
        this.syt = umlVar;
        this.dgq = str;
        this.nn = z2;
        this.ubx = kqVar;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void kq() {
        if (this.kq) {
            return;
        }
        this.kq = true;
        oq();
        this.csi.setOnClickListener(this.ubx);
        this.csi.setOnTouchListener(this.ubx);
        String strJqv = this.syt.jqv();
        if (!TextUtils.isEmpty(strJqv)) {
            this.csi.setText(strJqv);
        }
        if (this.oq != null && this.syt.qvq() != null && !TextUtils.isEmpty(this.syt.qvq().kq())) {
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.syt.qvq(), this.oq, this.syt);
        }
        mxq mxqVar = this.fou;
        if (mxqVar != null) {
            bss.kq((TextView) null, mxqVar, this.syt);
            if (this.syt.xo() != null) {
                this.fou.setVisibility(0);
            }
        }
        if (this.bob != null) {
            if (this.syt.xo() != null && !TextUtils.isEmpty(this.syt.xo().oq())) {
                this.bob.setText(this.syt.xo().oq());
            } else if (!TextUtils.isEmpty(this.syt.fsp())) {
                this.bob.setText(this.syt.fsp());
            } else {
                this.bob.setVisibility(8);
            }
        }
        if (this.rjo != null) {
            String strGg = this.syt.gg();
            if (!TextUtils.isEmpty(strGg)) {
                this.rjo.setText(strGg);
            } else {
                this.rjo.setVisibility(8);
            }
        }
        this.rhi.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.dgq.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.kq(dgq.this.getContext(), dgq.this.syt, dgq.this.dgq);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
