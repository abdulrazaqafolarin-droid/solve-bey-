package com.bytedance.sdk.openadsdk.core.dgq;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class mxq extends com.bytedance.sdk.openadsdk.core.wki.oq.rhi implements View.OnClickListener {
    private boolean sns;

    public mxq(@NonNull Context context, @NonNull com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str, com.bytedance.sdk.openadsdk.fou.rjo rjoVar, boolean z2) {
        super(context, umlVar, false, str, false, false, rjoVar);
        this.sns = false;
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
        setNeedSelfManagerVideo(!z2);
    }

    private void gm() {
        rjo();
        RelativeLayout relativeLayout = this.rjo;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 0) {
                return;
            } else {
                com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.kq.job().nn(), this.kq.job().bob(), this.kq.job().oq(), this.syt, this.kq);
            }
        }
        wcx();
    }

    private void wcx() {
        bss.kq((View) this.rjo, 0);
        bss.kq((View) this.syt, 0);
        bss.kq((View) this.nn, 8);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.rhi
    public void bob() {
        if (this.sns) {
            super.bob();
        }
    }

    public void csi() {
        rjo();
        bss.kq((View) this.rjo, 0);
    }

    public void fou() {
        ImageView imageView = this.nn;
        if (imageView != null) {
            bss.kq((View) imageView, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.rhi
    public void kq(boolean z2) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.dgq;
        if (imageView != null && imageView.getVisibility() == 0) {
            bss.csi(this.rjo);
        }
        bob();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.rhi, android.view.View
    public void onWindowFocusChanged(boolean z2) {
        ImageView imageView = this.dgq;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowFocusChanged(z2);
        } else {
            gm();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.rhi, android.view.View
    public void onWindowVisibilityChanged(int i) {
        ImageView imageView = this.dgq;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowVisibilityChanged(i);
        } else {
            gm();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.rhi
    public void oq() {
        if (!this.csi || !nb.oq(this.vvw)) {
            this.fou = false;
        }
        super.oq();
    }

    public void setCanInterruptVideoPlay(boolean z2) {
        this.sns = z2;
    }

    public void setShouldCheckNetChange(boolean z2) {
        com.bytedance.sdk.openadsdk.core.wki.oq.bob bobVar = this.oq;
        if (bobVar != null) {
            bobVar.csi(z2);
        }
    }

    public void setShowAdInteractionView(boolean z2) {
        com.bytedance.sdk.openadsdk.core.wki.oq.csi csiVarVvw;
        com.bytedance.sdk.openadsdk.core.wki.oq.bob bobVar = this.oq;
        if (bobVar == null || (csiVarVvw = bobVar.vvw()) == null) {
            return;
        }
        csiVarVvw.kq(z2);
    }

    public void kq(int i, int i2) {
        com.bytedance.sdk.openadsdk.core.wki.oq.bob bobVar = this.oq;
        if (bobVar != null) {
            bobVar.oq(i, i2);
        }
    }
}
