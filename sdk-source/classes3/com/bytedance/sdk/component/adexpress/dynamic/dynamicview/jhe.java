package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class jhe extends rhi implements com.bytedance.sdk.component.adexpress.dynamic.bob {
    private int fax;
    private int kq;
    private int oq;

    public jhe(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        setTag(Integer.valueOf(getClickArea()));
        dynamicRootView.setTimeOutListener(this);
        kq();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wf
    public boolean dgq() {
        setBackground(getBackgroundDrawable());
        setPadding((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.bob()), (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.oq()), (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.fou()), (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.kq()));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.bob
    public void kq(CharSequence charSequence, boolean z2, int i, boolean z3) {
        this.fax = i;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.fax == 0) {
            setMeasuredDimension(this.oq, this.syt);
        } else {
            setMeasuredDimension(this.kq, this.syt);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi
    public void rhi() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i = this.dgq;
        layoutParams.leftMargin = i;
        layoutParams.topMargin = this.nn;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    private void kq() {
        List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> listUbx = this.wki.ubx();
        if (listUbx == null || listUbx.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar : listUbx) {
            if (sytVar.nn().kq() == 21) {
                this.kq = (int) (this.rjo - com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, sytVar.syt()));
            }
            if (sytVar.nn().kq() == 20) {
                this.oq = (int) (this.rjo - com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, sytVar.syt()));
            }
        }
    }
}
