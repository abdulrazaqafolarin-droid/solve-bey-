package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ibd extends rhi implements com.bytedance.sdk.component.adexpress.dynamic.bob {
    private int fax;
    private boolean jhe;
    int kq;
    private int mq;
    boolean oq;

    public ibd(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        this.mq = 0;
        setTag(Integer.valueOf(getClickArea()));
        kq();
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().ebt()) {
            return;
        }
        View view = this.nze;
        if (view != null) {
            view.setVisibility(8);
        }
        setVisibility(8);
    }

    private void kq() {
        List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> listUbx = this.wki.ubx();
        if (listUbx == null || listUbx.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar : listUbx) {
            if (TextUtils.equals("skip-with-time-skip-btn", sytVar.nn().oq())) {
                int iKq = (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, sytVar.syt() + (com.bytedance.sdk.component.adexpress.fou.oq() ? sytVar.wki() : 0));
                this.fax = iKq;
                this.kq = this.rjo - iKq;
                break;
            }
        }
        this.mq = this.rjo - this.kq;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wf
    public boolean dgq() {
        if (com.bytedance.sdk.component.adexpress.fou.rhi.oq(this.suf.getRenderRequest().fou())) {
            return true;
        }
        super.dgq();
        setPadding((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.bob()), (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.oq()), (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.fou()), (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.kq()));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.jhe && this.vvw != null) {
            setMeasuredDimension(this.fax + ((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.bob())) + ((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.fou())), this.syt);
        } else if (this.oq) {
            setMeasuredDimension(this.rjo, this.syt);
        } else {
            setMeasuredDimension(this.kq, this.syt);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi
    public void rhi() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.oq) {
            layoutParams.leftMargin = this.dgq;
        } else {
            layoutParams.leftMargin = this.dgq + this.mq;
        }
        if (this.jhe && this.vvw != null) {
            layoutParams.leftMargin = ((this.dgq + this.mq) - ((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.bob()))) - ((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.fou()));
        }
        if (com.bytedance.sdk.component.adexpress.fou.oq()) {
            layoutParams.topMargin = this.nn - ((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(com.bytedance.sdk.component.adexpress.fou.kq(), this.vvw.oq()));
        } else {
            layoutParams.topMargin = this.nn;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.bob
    public void kq(CharSequence charSequence, boolean z2, int i, boolean z3) {
        if (z3 && this.jhe != z3) {
            this.jhe = z3;
            rhi();
            return;
        }
        if (z2 && this.oq != z2) {
            this.oq = z2;
            rhi();
        }
        this.oq = z2;
    }
}
