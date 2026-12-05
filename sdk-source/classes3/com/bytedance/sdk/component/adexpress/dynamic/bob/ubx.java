package com.bytedance.sdk.component.adexpress.dynamic.bob;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.fgm;
import com.bytedance.sdk.component.utils.uml;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ubx implements rjo<ViewGroup> {
    private final com.bytedance.sdk.component.adexpress.rhi.nn kq;
    private final FrameLayout oq;

    public ubx(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi csiVar, com.bytedance.sdk.component.adexpress.dynamic.fou.rjo rjoVar, String str, String str2) {
        com.bytedance.sdk.component.adexpress.rhi.nn nnVar = new com.bytedance.sdk.component.adexpress.rhi.nn(context);
        this.kq = nnVar;
        nnVar.setImageLottieTosPath(str);
        FrameLayout frameLayout = new FrameLayout(context);
        this.oq = frameLayout;
        frameLayout.addView(nnVar, new FrameLayout.LayoutParams(-2, -2));
        double dUaj = rjoVar.uaj();
        dUaj = dUaj == 0.0d ? 1.0d : dUaj;
        double dHlh = rjoVar.hlh();
        double d = dHlh != 0.0d ? dHlh : 1.0d;
        if ("22".equals(str2)) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(context, 250.0f));
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(context, 120.0f);
            frameLayout.setLayoutParams(layoutParams);
            return;
        }
        if (!"20".equals(str2)) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (((double) csiVar.getDynamicWidth()) * 0.32d * dUaj), (int) (((double) csiVar.getDynamicWidth()) * 0.32d * d));
            layoutParams2.gravity = 17;
            frameLayout.setLayoutParams(layoutParams2);
        } else {
            kq(context, frameLayout, rjoVar);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 81;
            layoutParams3.bottomMargin = (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(context, rjoVar.rz() > 0 ? rjoVar.rz() : com.bytedance.sdk.component.adexpress.fou.oq() ? 0 : 120);
            frameLayout.setLayoutParams(layoutParams3);
            frameLayout.setClipChildren(false);
        }
    }

    private void kq(Context context, FrameLayout frameLayout, com.bytedance.sdk.component.adexpress.dynamic.fou.rjo rjoVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, -fgm.kq(context, 5.0f), 0, 0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText(context.getString(uml.oq(context, "tt_splash_brush_mask_title")));
        textView.setTextColor(-1);
        textView.setTextSize(2, 20.0f);
        TextView textView2 = new TextView(context);
        textView2.setId(2097610738);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, fgm.kq(context, 5.0f), 0, 0);
        textView2.setLayoutParams(layoutParams2);
        textView2.setText(context.getString(uml.oq(context, "tt_splash_brush_mask_hint")));
        if (rjoVar != null && !TextUtils.isEmpty(rjoVar.jq())) {
            textView2.setText(rjoVar.jq());
        }
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        frameLayout.addView(linearLayout);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.bob.rjo
    public ViewGroup bob() {
        return this.oq;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.bob.rjo
    public void oq() {
        this.kq.rhi();
        ViewParent parent = this.oq.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.oq);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.bob.rjo
    public void kq() {
        this.kq.syt();
    }
}
