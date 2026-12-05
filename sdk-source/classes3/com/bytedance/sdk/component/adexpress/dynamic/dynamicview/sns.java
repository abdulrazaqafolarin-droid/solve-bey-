package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class sns extends rhi {
    private TextView fax;
    private TextView jhe;
    private TextView kq;
    private TextView mq;
    private TextView oq;
    private LinearLayout uml;

    public sns(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        this.kq = new TextView(this.ubx);
        this.oq = new TextView(this.ubx);
        this.fax = new TextView(this.ubx);
        this.uml = new LinearLayout(this.ubx);
        this.mq = new TextView(this.ubx);
        this.jhe = new TextView(this.ubx);
        this.kq.setTag(9);
        this.oq.setTag(10);
        this.fax.setTag(12);
        this.uml.addView(this.fax);
        this.uml.addView(this.jhe);
        this.uml.addView(this.oq);
        this.uml.addView(this.mq);
        this.uml.addView(this.kq);
        addView(this.uml, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wf
    public boolean dgq() {
        this.fax.setText("Function");
        this.oq.setText("Permission list");
        this.mq.setText(" | ");
        this.jhe.setText(" | ");
        this.kq.setText("Privacy policy");
        com.bytedance.sdk.component.adexpress.dynamic.fou.rjo rjoVar = this.vvw;
        if (rjoVar != null) {
            this.fax.setTextColor(rjoVar.rjo());
            this.fax.setTextSize(this.vvw.csi());
            this.oq.setTextColor(this.vvw.rjo());
            this.oq.setTextSize(this.vvw.csi());
            this.mq.setTextColor(this.vvw.rjo());
            this.jhe.setTextColor(this.vvw.rjo());
            this.kq.setTextColor(this.vvw.rjo());
            this.kq.setTextSize(this.vvw.csi());
            return false;
        }
        this.fax.setTextColor(-1);
        this.fax.setTextSize(12.0f);
        this.oq.setTextColor(-1);
        this.oq.setTextSize(12.0f);
        this.mq.setTextColor(-1);
        this.jhe.setTextColor(-1);
        this.kq.setTextColor(-1);
        this.kq.setTextSize(12.0f);
        return false;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi
    public boolean fou() {
        this.kq.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.kq.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.oq.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.oq.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.fax.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.fax.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.rjo, this.syt);
    }
}
