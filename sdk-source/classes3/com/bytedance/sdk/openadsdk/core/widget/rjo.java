package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.rs;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo extends com.bytedance.sdk.openadsdk.core.rhi.rjo {
    private syt bob;
    private boolean csi;
    private com.bytedance.sdk.openadsdk.core.rhi.syt fou;
    private sns kq;
    private com.bytedance.sdk.openadsdk.core.rhi.syt oq;
    private boolean rhi;

    public rjo(Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (kq()) {
            oq();
        }
    }

    @Nullable
    public com.bytedance.sdk.openadsdk.core.rhi.syt getDownloadButton() {
        return this.fou;
    }

    @Nullable
    public syt getLoadingProgressBar() {
        return this.bob;
    }

    public boolean kq() {
        return true;
    }

    public void oq() {
        if (this.csi) {
            return;
        }
        this.csi = true;
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        sns snsVar = new sns(context);
        this.kq = snsVar;
        snsVar.setId(520093745);
        int iOq = bss.oq(context, 64.0f);
        this.kq.setLayoutParams(new RelativeLayout.LayoutParams(iOq, iOq));
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.oq = sytVar;
        sytVar.setId(520093746);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(bss.oq(context, 219.0f), -2);
        layoutParams2.topMargin = bss.oq(context, 16.0f);
        this.oq.setLayoutParams(layoutParams2);
        this.oq.setEllipsize(TextUtils.TruncateAt.END);
        this.oq.setGravity(17);
        this.oq.setMaxWidth(bss.oq(context, 150.0f));
        this.oq.setMaxLines(2);
        this.oq.setTextColor(-1);
        this.oq.setTextSize(1, 16.0f);
        syt sytVar2 = new syt(context);
        this.bob = sytVar2;
        sytVar2.setId(520093748);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(bss.oq(context, 219.0f), bss.oq(context, 6.0f));
        layoutParams3.topMargin = bss.oq(context, 24.0f);
        this.bob.setLayoutParams(layoutParams3);
        this.fou = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(bss.oq(context, 138.0f), bss.oq(context, 42.0f));
        layoutParams4.topMargin = bss.oq(context, 48.0f);
        this.fou.setLayoutParams(layoutParams4);
        this.fou.setTextColor(-1);
        this.fou.setTextSize(16.0f);
        this.fou.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(2, -1);
        gradientDrawable.setCornerRadius(layoutParams4.height / 2);
        this.fou.setBackground(gradientDrawable);
        linearLayout.addView(this.kq);
        linearLayout.addView(this.oq);
        linearLayout.addView(this.bob);
        linearLayout.addView(this.fou);
        addView(linearLayout);
    }

    public void setProgress(int i) {
        syt sytVar = this.bob;
        if (sytVar != null) {
            sytVar.setProgress(i);
        }
    }

    public void kq(uml umlVar, int i) {
        if (!this.csi || umlVar == null || this.rhi) {
            return;
        }
        this.rhi = true;
        boolean zAyo = umlVar.ayo();
        if (zAyo || umlVar.qvq() == null || TextUtils.isEmpty(umlVar.qvq().kq())) {
            this.kq.setVisibility(8);
        } else {
            try {
                com.bytedance.sdk.openadsdk.nn.fou.kq(umlVar.qvq()).bob(1).kq(new com.bytedance.sdk.openadsdk.nn.oq(umlVar, umlVar.qvq().kq(), new rs(this.kq)));
            } catch (Throwable unused) {
                this.kq.setVisibility(8);
            }
        }
        if (zAyo) {
            this.oq.setText("Loading");
        } else if (TextUtils.isEmpty(umlVar.gg())) {
            this.oq.setVisibility(8);
        } else {
            this.oq.setText(umlVar.gg());
        }
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = this.fou;
        if (sytVar != null) {
            sytVar.setText(umlVar.jqv());
        }
    }
}
