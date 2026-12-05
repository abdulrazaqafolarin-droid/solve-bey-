package com.bytedance.sdk.openadsdk.component.reward.oq;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.syt;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.mxq;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends oq {
    public bob(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        super(kqVar);
    }

    private void oq(syt sytVar) {
        if (sytVar == null) {
            return;
        }
        Context context = sytVar.getContext();
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar.setOrientation(1);
        sytVar.addView(csiVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        bobVar.setId(mxq.xn);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 100.0f;
        csiVar.addView(bobVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar2 = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        bobVar2.setId(mxq.vvw);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        bobVar.addView(bobVar2, layoutParams2);
        bobVar2.addView(oq.kq(context));
        if (this.oq.pcj() != 3 && this.oq.pcj() != 5) {
            com.bytedance.sdk.openadsdk.core.rhi.fou fouVar = new com.bytedance.sdk.openadsdk.core.rhi.fou(context);
            fouVar.setId(mxq.lol);
            fouVar.setVisibility(8);
            fouVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.fou.kq());
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(bss.oq(context, 28.0f), bss.oq(context, 28.0f));
            layoutParams3.gravity = 8388693;
            layoutParams3.rightMargin = bss.oq(context, 20.0f);
            layoutParams3.bottomMargin = bss.oq(context, 10.0f);
            bobVar.addView(fouVar, layoutParams3);
        }
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar3 = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        bobVar3.setId(mxq.mq);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 0.0f;
        csiVar.addView(bobVar3, layoutParams4);
        bobVar3.addView(fou.kq(context, this.kq.oq));
        com.bytedance.sdk.openadsdk.component.reward.view.csi.kq(bobVar3, this.oq);
        com.bytedance.sdk.openadsdk.component.reward.view.csi.kq(bobVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public boolean csi() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public boolean fou() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public void kq(FrameLayout frameLayout) {
    }

    public static boolean kq(uml umlVar) {
        fax.bob(umlVar);
        return fax.bob(umlVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public void kq(syt sytVar) {
        oq(sytVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public void rhi() {
    }
}
