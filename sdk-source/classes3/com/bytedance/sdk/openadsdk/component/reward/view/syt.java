package com.bytedance.sdk.openadsdk.component.reward.view;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt extends com.bytedance.sdk.openadsdk.core.rhi.bob {
    private final com.bytedance.sdk.openadsdk.component.reward.kq.kq kq;

    public syt(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        super(kqVar.bss);
        this.kq = kqVar;
        if (kqVar.aq != null || Build.VERSION.SDK_INT < 35) {
            return;
        }
        setFitsSystemWindows(true);
    }

    public void kq(com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar) {
        RFEndCardBackUpLayout rFEndCardBackUpLayoutRjo;
        oqVar.kq(this);
        if (this.kq.kq != 1 && (rFEndCardBackUpLayoutRjo = oqVar.rjo()) != null) {
            addView(rFEndCardBackUpLayoutRjo, new FrameLayout.LayoutParams(-1, -1));
        }
        kq(oqVar.syt(), this);
        kq(oqVar.dgq(), this);
    }

    private void kq(View view, ViewGroup viewGroup) {
        if (view != null) {
            viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
