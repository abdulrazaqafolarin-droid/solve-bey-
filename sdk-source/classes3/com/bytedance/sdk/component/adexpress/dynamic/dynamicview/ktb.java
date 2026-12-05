package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.internal.security.CertificateUtil;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ktb extends rhi implements com.bytedance.sdk.component.adexpress.dynamic.csi {
    boolean fax;
    TextView kq;
    FrameLayout oq;

    public ktb(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        this.fax = false;
        View view = new View(context);
        this.nze = view;
        view.setTag(Integer.valueOf(getClickArea()));
        this.kq = new TextView(context);
        this.oq = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(context, 40.0f), (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(context, 15.0f));
        layoutParams.gravity = 8388693;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.kq.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.kq.setBackground(gradientDrawable);
        this.kq.setTextSize(10.0f);
        this.kq.setGravity(17);
        this.kq.setTextColor(-1);
        this.kq.setVisibility(8);
        if (com.bytedance.sdk.component.adexpress.fou.oq()) {
            addView(this.oq, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(this.kq);
        addView(this.nze, getWidgetLayoutParams());
        if (!com.bytedance.sdk.component.adexpress.fou.oq()) {
            addView(this.oq, getWidgetLayoutParams());
        }
        dynamicRootView.videoView = this.oq;
        dynamicRootView.setVideoListener(this);
    }

    private void bob(View view) {
        if (view == this.kq || view == ((rhi) this).gm) {
            return;
        }
        try {
            if (((Integer) view.getTag(com.bytedance.sdk.component.adexpress.dynamic.kq.rhi)).intValue() == 1) {
                return;
            }
        } catch (Throwable unused) {
        }
        int i = 0;
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            bob(viewGroup.getChildAt(i));
            i++;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi
    public boolean csi() {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wf
    public boolean dgq() {
        super.dgq();
        double dCsi = 0.0d;
        double dFou = 0.0d;
        for (com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVarVvw = this.wki; sytVarVvw != null; sytVarVvw = sytVarVvw.vvw()) {
            double dRhi = dFou + ((double) sytVarVvw.rhi());
            double dRjo = dCsi + ((double) sytVarVvw.rjo());
            dFou = dRhi - ((double) sytVarVvw.fou());
            dCsi = dRjo - ((double) sytVarVvw.csi());
        }
        try {
            float f = (float) dFou;
            int iKq = (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(getContext(), f);
            int iKq2 = (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(getContext(), f + this.csi);
            if (com.bytedance.sdk.component.adexpress.fou.oq.kq(getContext())) {
                int dynamicWidth = ((wcx) this.suf.getChildAt(0)).getDynamicWidth();
                int i = dynamicWidth - iKq2;
                iKq2 = dynamicWidth - iKq;
                iKq = i;
            }
            if ("open_ad".equals(this.suf.getRenderRequest().fou())) {
                this.suf.videoView = this.oq;
            } else {
                float f2 = (float) dCsi;
                ((wcx) this.suf.getChildAt(0)).kq.kq(iKq, (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(getContext(), f2), iKq2, (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(getContext(), f2 + this.rhi));
            }
        } catch (Exception unused) {
        }
        this.suf.updateRenderInfoForVideo(dFou, dCsi, this.csi, this.rhi, this.vvw.nze());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.csi
    public void kq() {
        this.kq.setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.csi
    public void setTimeUpdate(int i) {
        if (!this.wki.nn().csi().aed() || i <= 0 || this.fax) {
            this.fax = true;
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                bob(getChildAt(i2));
            }
            this.kq.setVisibility(8);
            return;
        }
        String str = (i >= 60 ? "" + AppEventsConstants.EVENT_PARAM_VALUE_NO + (i / 60) : "00") + CertificateUtil.DELIMITER;
        int i3 = i % 60;
        this.kq.setText(i3 > 9 ? str + i3 : str + AppEventsConstants.EVENT_PARAM_VALUE_NO + i3);
        this.kq.setVisibility(0);
    }
}
