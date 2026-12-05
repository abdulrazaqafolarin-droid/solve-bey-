package com.bytedance.sdk.openadsdk.core.dgq;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class sns extends kq {
    private FrameLayout kq;
    private fax vvw;
    private FrameLayout wki;

    public sns(@NonNull Context context) {
        super(context);
        this.oq = context;
    }

    private void bob() {
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(this.oq);
        this.kq = bobVar;
        addView(bobVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar2 = new com.bytedance.sdk.openadsdk.core.rhi.bob(this.oq);
        this.wki = bobVar2;
        this.kq.addView(bobVar2, new FrameLayout.LayoutParams(-1, -1));
        this.wki.removeAllViews();
    }

    private void oq() {
        this.rjo = bss.oq(this.oq, this.vvw.getExpectExpressWidth());
        this.syt = bss.oq(this.oq, this.vvw.getExpectExpressWidth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.rjo, this.syt);
        }
        layoutParams.width = this.rjo;
        layoutParams.height = this.syt;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        this.bob.vd();
        bob();
    }

    public View getBackupContainerBackgroundView() {
        return this.kq;
    }

    public FrameLayout getVideoContainer() {
        return this.wki;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, fax faxVar, ViewGroup viewGroup) {
        if (umlVar == null) {
            return;
        }
        setBackgroundColor(-1);
        this.bob = umlVar;
        this.vvw = faxVar;
        if (umlVar.ain() == 7) {
            this.rhi = "rewarded_video";
        } else {
            this.rhi = "fullscreen_interstitial_ad";
        }
        oq();
        if (com.bytedance.sdk.openadsdk.core.model.fax.bob(umlVar)) {
            this.vvw.addView(this, new ViewGroup.LayoutParams(-1, -1));
        } else {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            this.vvw.addView(this, layoutParams);
        }
        int i = com.bytedance.sdk.openadsdk.utils.mxq.vu;
        View viewFindViewById = viewGroup.findViewById(i);
        if (viewFindViewById != null) {
            Object tag = viewFindViewById.getTag(i);
            if (tag instanceof String) {
                String str = (String) tag;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.gm.oq.oq().kq(str, viewFindViewById);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.kq
    public void kq(View view, int i, com.bytedance.sdk.openadsdk.core.model.mxq mxqVar) {
        fax faxVar = this.vvw;
        if (faxVar != null) {
            faxVar.kq(view, i, mxqVar);
        }
    }
}
