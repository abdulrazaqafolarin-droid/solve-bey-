package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class vvw {
    private final Activity bob;
    private boolean csi = false;
    private final kq fou;
    com.bytedance.sdk.openadsdk.component.reward.top.bob kq;
    com.bytedance.sdk.component.adexpress.dynamic.fou oq;
    private boolean rhi;

    public vvw(kq kqVar) {
        this.bob = kqVar.yyl;
        this.fou = kqVar;
    }

    public void bob(boolean z2) {
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar;
        if (this.rhi || (bobVar = this.kq) == null) {
            return;
        }
        bobVar.setShowSound(z2);
    }

    public void csi(boolean z2) {
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar;
        if (this.rhi || (bobVar = this.kq) == null) {
            return;
        }
        bobVar.setSkipEnable(z2);
    }

    public void fou(boolean z2) {
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar;
        if (this.rhi || (bobVar = this.kq) == null) {
            return;
        }
        bobVar.setShowSkip(z2);
    }

    public void kq() {
        if (this.csi) {
            return;
        }
        this.csi = true;
        kq kqVar = this.fou;
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar = kqVar.hn;
        if (bobVar != null) {
            this.kq = bobVar;
            this.rhi = true;
        } else {
            this.kq = (com.bytedance.sdk.openadsdk.component.reward.top.bob) kqVar.nz.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.pcj);
        }
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar2 = this.kq;
        if (bobVar2 != null) {
            bobVar2.kq(this.fou.oq);
            if (this.fou.oq.bns()) {
                kq(false);
            } else {
                kq(this.fou.oq.bnx());
            }
        }
    }

    public void oq(boolean z2) {
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar = this.kq;
        if (bobVar != null) {
            bobVar.setSoundMute(z2);
        }
        com.bytedance.sdk.component.adexpress.dynamic.fou fouVar = this.oq;
        if (fouVar != null) {
            fouVar.setSoundMute(z2);
        }
    }

    public void bob() {
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar;
        if (this.rhi || (bobVar = this.kq) == null) {
            return;
        }
        bobVar.showSkipButton();
    }

    public void csi() {
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar;
        if (this.rhi || (bobVar = this.kq) == null) {
            return;
        }
        bobVar.setSkipInvisiable();
    }

    public void fou() {
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar = this.kq;
        if (bobVar != null) {
            bobVar.clickSkip();
        }
    }

    public void oq() {
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar;
        if (this.rhi || (bobVar = this.kq) == null) {
            return;
        }
        bobVar.showCountDownText();
    }

    public void kq(boolean z2) {
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar;
        if (this.rhi || (bobVar = this.kq) == null) {
            return;
        }
        bobVar.setShowDislike(z2);
    }

    public void kq(String str, CharSequence charSequence) {
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar;
        if (this.rhi || (bobVar = this.kq) == null) {
            return;
        }
        bobVar.setTime(String.valueOf(str), charSequence);
    }

    public void kq(CharSequence charSequence) {
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar;
        if (this.rhi || (bobVar = this.kq) == null) {
            return;
        }
        bobVar.setSkipText(charSequence);
    }

    public void kq(String str) {
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar = this.kq;
        if (bobVar != null) {
            bobVar.clickSound(str);
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.component.reward.top.oq oqVar) {
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar = this.kq;
        if (bobVar != null) {
            bobVar.setListener(oqVar);
        }
    }

    public void kq(com.bytedance.sdk.component.adexpress.dynamic.fou fouVar) {
        this.oq = fouVar;
    }

    public void kq(int i) {
        View viewFindViewById;
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar = this.kq;
        if (bobVar == null || bobVar.getITopLayout() == null || i == 0 || (viewFindViewById = this.kq.getITopLayout().findViewById(520093713)) == null || !(viewFindViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || viewFindViewById.getWidth() <= 0 || viewFindViewById.getVisibility() != 0) {
            return;
        }
        int[] iArr = new int[2];
        viewFindViewById.getLocationOnScreen(iArr);
        int width = i - (iArr[0] + viewFindViewById.getWidth());
        if (width < bss.oq(this.bob, 16.0f)) {
            ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).rightMargin += bss.oq(this.bob, 16.0f) - width;
            viewFindViewById.requestLayout();
        }
    }
}
