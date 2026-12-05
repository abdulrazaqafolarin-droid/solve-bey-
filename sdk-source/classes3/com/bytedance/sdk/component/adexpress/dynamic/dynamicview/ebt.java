package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ebt extends rjo implements com.bytedance.sdk.component.adexpress.dynamic.bob {
    private boolean fax;
    private boolean kq;
    private boolean oq;

    public ebt(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(sytVar.nn().oq())) {
            dynamicRootView.setTimedown(this.syt);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rjo, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wf
    public boolean dgq() {
        super.dgq();
        if (com.bytedance.sdk.component.adexpress.fou.rhi.oq(this.suf.getRenderRequest().fou())) {
            setVisibility(8);
        }
        if ("timedown".equals(this.wki.nn().oq())) {
            ((TextView) this.nze).setText(String.valueOf((int) Double.parseDouble(this.vvw.nn())));
            return true;
        }
        ((TextView) this.nze).setText(((int) Double.parseDouble(this.vvw.nn())) + "s");
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.bob
    public void kq(CharSequence charSequence, boolean z2, int i, boolean z3) {
        if (z3 || this.fax) {
            ((TextView) this.nze).setText("");
            setVisibility(8);
            return;
        }
        try {
            if (Integer.parseInt((String) charSequence) <= 0) {
                setVisibility(8);
                return;
            }
        } catch (Exception unused) {
        }
        setVisibility(0);
        if (!z2 && this.suf.getRenderRequest().kq() && com.bytedance.sdk.component.adexpress.fou.rhi.oq(this.suf.getRenderRequest().fou())) {
            if (com.bytedance.sdk.component.adexpress.fou.oq()) {
                ((TextView) this.nze).setText(i + "s");
            } else {
                ((TextView) this.nze).setText(String.format(com.bytedance.sdk.component.utils.uml.kq(com.bytedance.sdk.component.adexpress.fou.kq(), "tt_reward_full_skip"), Integer.valueOf(i)));
            }
            this.kq = true;
            return;
        }
        if (com.bytedance.sdk.component.adexpress.fou.oq() && !"open_ad".equals(this.suf.getRenderRequest().fou()) && this.suf.getRenderRequest().kq()) {
            this.fax = true;
            setVisibility(8);
            return;
        }
        if ("timedown".equals(this.wki.nn().oq())) {
            ((TextView) this.nze).setText(charSequence);
            return;
        }
        ((TextView) this.nze).setText(((Object) charSequence) + "s");
        this.oq = true;
        if (this.kq) {
            CharSequence text = ((TextView) this.nze).getText();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (com.bytedance.sdk.component.adexpress.dynamic.csi.ubx.oq(text != null ? text.toString() : "", this.vvw.csi(), true)[0] + com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.bob() + this.vvw.fou())), this.syt);
            layoutParams.gravity = 8388629;
            this.nze.setLayoutParams(layoutParams);
            this.kq = false;
            requestLayout();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.nze).getText())) {
            setMeasuredDimension(0, this.syt);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi
    public void rhi() {
        if (!TextUtils.equals("skip-with-countdowns-video-countdown", this.wki.nn().oq()) && !TextUtils.equals("skip-with-time-countdown", this.wki.nn().oq())) {
            super.rhi();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.rjo, this.syt);
        layoutParams.gravity = 8388627;
        if (com.bytedance.sdk.component.adexpress.fou.oq()) {
            layoutParams.leftMargin = this.dgq;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }
}
