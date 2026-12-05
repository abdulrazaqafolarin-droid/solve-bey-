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
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ubx extends FrameLayout {
    private TextView bob;
    private PAGLogoView csi;
    private com.bytedance.sdk.openadsdk.core.bob.kq dgq;
    private mxq fou;
    private boolean kq;
    private sns oq;
    private com.bytedance.sdk.openadsdk.core.rhi.syt rhi;
    private uml rjo;
    private String syt;

    public ubx(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.mxq.pw);
    }

    public void setClickListener(com.bytedance.sdk.openadsdk.core.bob.kq kqVar) {
        this.dgq = kqVar;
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
        boolean z2 = this.rjo.nvp() == 1;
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
        this.rhi = sytVar2;
        sytVar2.setEllipsize(truncateAt);
        this.rhi.setGravity(17);
        this.rhi.setMaxLines(2);
        this.rhi.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.rhi.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = bss.oq(context, 8.0f);
        csiVar.addView(this.rhi, layoutParams3);
        this.fou = new mxq(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, bss.oq(context, 16.0f));
        layoutParams4.topMargin = bss.oq(context, 12.0f);
        this.fou.setVisibility(8);
        csiVar.addView(this.fou, layoutParams4);
        this.csi = PAGLogoView.createPAGLogoViewByMaterial(context, this.rjo);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, bss.oq(context, 14.0f));
        layoutParams5.gravity = 8388691;
        layoutParams5.leftMargin = bss.oq(context, 18.0f);
        if (z2) {
            layoutParams5.bottomMargin = bss.oq(context, 61.0f);
        } else {
            layoutParams5.bottomMargin = bss.oq(context, 24.0f);
        }
        addView(this.csi, layoutParams5);
    }

    public void kq(uml umlVar, String str, com.bytedance.sdk.openadsdk.core.bob.kq kqVar) {
        this.rjo = umlVar;
        this.syt = str;
        this.dgq = kqVar;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void kq() {
        if (this.kq) {
            return;
        }
        this.kq = true;
        oq();
        if (this.oq != null && this.rjo.qvq() != null && !TextUtils.isEmpty(this.rjo.qvq().kq())) {
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.rjo.qvq(), this.oq, this.rjo);
        }
        mxq mxqVar = this.fou;
        if (mxqVar != null) {
            bss.kq((TextView) null, mxqVar, this.rjo);
            if (this.rjo.xo() != null) {
                this.fou.setVisibility(0);
            }
        }
        if (this.bob != null) {
            if (this.rjo.xo() != null && !TextUtils.isEmpty(this.rjo.xo().oq())) {
                this.bob.setText(this.rjo.xo().oq());
            } else if (!TextUtils.isEmpty(this.rjo.fsp())) {
                this.bob.setText(this.rjo.fsp());
            } else {
                this.bob.setVisibility(8);
            }
        }
        if (this.rhi != null) {
            String strGg = this.rjo.gg();
            if (!TextUtils.isEmpty(strGg)) {
                this.rhi.setText(strGg);
            } else {
                this.rhi.setVisibility(8);
            }
        }
        this.csi.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.ubx.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.kq(ubx.this.getContext(), ubx.this.rjo, ubx.this.syt);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
