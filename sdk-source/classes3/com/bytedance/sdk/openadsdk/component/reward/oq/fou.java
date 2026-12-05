package com.bytedance.sdk.openadsdk.component.reward.oq;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.uml;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.syt;
import com.bytedance.sdk.openadsdk.component.reward.view.ubx;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.mxq;
import com.bytedance.sdk.openadsdk.utils.suf;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends oq {
    public fou(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        super(kqVar);
    }

    private static ImageView bob(Context context) {
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar = new com.bytedance.sdk.openadsdk.core.rhi.fou(context);
        fouVar.setScaleType(ImageView.ScaleType.FIT_XY);
        fouVar.setImageResource(uml.fou(context, "tt_up_slide"));
        fouVar.setId(mxq.nb);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(bss.oq(context, 18.0f), bss.oq(context, 16.0f));
        layoutParams.gravity = 17;
        layoutParams.topMargin = bss.oq(context, 45.0f);
        fouVar.setLayoutParams(layoutParams);
        return fouVar;
    }

    public static boolean kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        return fax.oq(umlVar) || fax.fou(umlVar) || fax.rjo(umlVar);
    }

    private static LinearLayout oq(Context context) {
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar.setId(mxq.uml);
        csiVar.setOrientation(1);
        csiVar.setVisibility(8);
        csiVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return csiVar;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public boolean csi() {
        if (fax.oq(this.kq.oq)) {
            return true;
        }
        return (fax.fou(this.kq.oq) || fax.rjo(this.kq.oq)) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public boolean fou() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public RFEndCardBackUpLayout rjo() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public void ubx() {
        ubx ubxVar;
        fax faxVar;
        if (fax.oq(this.kq.oq) && (ubxVar = this.kq.xn) != null && (faxVar = ubxVar.nze) != null) {
            if (faxVar.fou()) {
                this.kq.xn.oq(0);
                this.kq.wki.set(true);
            } else {
                this.kq.suf.set(true);
                kq(true, false, true, 80);
            }
        }
        if (fax.fou(this.kq.oq) || fax.rjo(this.kq.oq)) {
            kq(true, false, true, 70);
        }
    }

    public static void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        if (fax.oq(umlVar)) {
            kq(frameLayout, umlVar);
        } else if (fax.fou(umlVar) || fax.rjo(umlVar)) {
            oq(frameLayout, umlVar);
        } else {
            oq.kq(frameLayout, kqVar);
        }
    }

    public static void oq(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        bobVar.setId(mxq.mq);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = bss.oq(sns.kq(), 58.0f);
        frameLayout.addView(bobVar, layoutParams);
        bobVar.addView(kq(context, umlVar));
        LinearLayout linearLayoutOq = oq(context);
        linearLayoutOq.setBackgroundColor(Color.parseColor("#99161823"));
        bobVar.addView(linearLayoutOq);
        linearLayoutOq.addView(bob(context));
        com.bytedance.sdk.openadsdk.component.reward.view.csi.kq(bobVar, umlVar);
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar2 = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        bobVar2.setId(mxq.xn);
        frameLayout.addView(bobVar2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar3 = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        bobVar3.setId(mxq.vvw);
        bobVar2.addView(bobVar3, new FrameLayout.LayoutParams(-1, -1));
        bobVar3.addView(oq.kq(context));
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar4 = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        bobVar4.setId(mxq.gm);
        bobVar4.setVisibility(8);
        bobVar4.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        bobVar3.addView(bobVar4, layoutParams2);
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar = new com.bytedance.sdk.openadsdk.core.rhi.fou(context);
        fouVar.setId(mxq.fax);
        fouVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        bobVar4.addView(fouVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.csi.kq(bobVar2);
    }

    public static void kq(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar.setOrientation(1);
        frameLayout.addView(csiVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        bobVar.setId(mxq.xn);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        csiVar.addView(bobVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar2 = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        bobVar2.setId(mxq.vvw);
        bobVar.addView(bobVar2, new FrameLayout.LayoutParams(-1, -1));
        bobVar2.addView(oq.kq(context));
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar3 = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        bobVar3.setId(mxq.gm);
        bobVar3.setVisibility(8);
        bobVar3.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        bobVar2.addView(bobVar3, layoutParams2);
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar = new com.bytedance.sdk.openadsdk.core.rhi.fou(context);
        fouVar.setId(mxq.fax);
        fouVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        bobVar3.addView(fouVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.csi.kq(bobVar);
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar4 = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        bobVar4.setId(mxq.mq);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 0.0f;
        csiVar.addView(bobVar4, layoutParams3);
        bobVar4.addView(kq(context, umlVar));
        LinearLayout linearLayoutOq = oq(context);
        linearLayoutOq.setBackgroundColor(Color.parseColor("#70161823"));
        bobVar4.addView(linearLayoutOq);
        linearLayoutOq.addView(bob(context));
        com.bytedance.sdk.openadsdk.component.reward.view.csi.kq(bobVar4, umlVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public void rhi() {
    }

    public static com.bytedance.sdk.component.dgq.rhi kq(Context context, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        com.bytedance.sdk.component.dgq.rhi rhiVarOq = com.bytedance.sdk.openadsdk.suf.kq.kq().oq(umlVar);
        if (rhiVarOq != null) {
            rhiVarOq.setLpPreRender(true);
            ViewGroup viewGroup = (ViewGroup) rhiVarOq.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(rhiVarOq);
            }
        } else {
            rhiVarOq = new com.bytedance.sdk.component.dgq.rhi(context, true, com.bytedance.sdk.component.dgq.rhi.bob.LANDING_PAGE_LOADING);
            rhiVarOq.setLayerType(2, null);
        }
        bss.kq((View) rhiVarOq, 0);
        rhiVarOq.setId(mxq.jhe);
        rhiVarOq.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return rhiVarOq;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public void kq(syt sytVar) {
        kq(this.oq, sytVar, this.kq);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public void kq(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar;
        suf sufVar;
        if (!fax.fou(this.kq.oq) || this.kq.oq.ls() || (sufVar = (kqVar = this.kq).uaj) == null) {
            return;
        }
        sufVar.kq(kqVar.oq.nb().oq() * 1000);
    }
}
