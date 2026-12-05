package com.bytedance.sdk.openadsdk.component.reward.view;

import android.graphics.Color;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.mxq;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nn extends ubx {
    public nn(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        super(kqVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.ubx
    public boolean kq() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.ubx
    public void kq(int i, int i2) {
        super.kq(i, i2);
        if (uml.csi(this.fou) && this.fou.vho() == 3 && this.fou.vd() == 0) {
            try {
                FrameLayout frameLayout = (FrameLayout) this.bob.nz.findViewById(mxq.vvw);
                frameLayout.setBackgroundColor(Color.parseColor("#000000"));
                if (this.fou.nvp() == 1) {
                    int iOq = bss.oq(sns.kq(), 90.0f);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams.bottomMargin = iOq;
                    frameLayout.setLayoutParams(layoutParams);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
