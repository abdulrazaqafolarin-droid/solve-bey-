package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.component.reward.kq.nze;
import com.bytedance.sdk.openadsdk.component.reward.kq.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.mxq;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo {
    private boolean bob;
    private boolean csi;
    private sns fou;
    private final com.bytedance.sdk.openadsdk.component.reward.kq.kq kq;

    @Nullable
    private RFEndCardBackUpLayout oq;

    public rjo(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        this.kq = kqVar;
    }

    public void bob() {
        sns snsVar = this.fou;
        if (snsVar != null) {
            snsVar.kq();
        }
    }

    public boolean csi() {
        return this.csi;
    }

    public void fou() {
        sns snsVar = this.fou;
        if (snsVar != null) {
            snsVar.oq();
        }
    }

    public void kq() {
        if (this.bob) {
            return;
        }
        this.bob = true;
        RFEndCardBackUpLayout rFEndCardBackUpLayout = (RFEndCardBackUpLayout) this.kq.nz.findViewById(mxq.vho);
        this.oq = rFEndCardBackUpLayout;
        if (rFEndCardBackUpLayout != null) {
            rFEndCardBackUpLayout.init(this.kq);
        }
        if (this.kq.oq.bns()) {
            this.fou = new sns(this.kq);
        }
    }

    public void oq() {
        this.csi = true;
        bss.kq((View) this.oq, 0);
    }

    public void kq(com.bytedance.sdk.openadsdk.core.bob.csi csiVar) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.oq;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        bss.kq(rFEndCardBackUpLayout, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.rjo.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "TTBaseVideoActivity#mFLEndCardBackupContainer");
        sns snsVar = this.fou;
        if (snsVar != null) {
            snsVar.kq(csiVar);
        }
    }

    public boolean kq(nze nzeVar) {
        this.csi = true;
        sns snsVar = this.fou;
        if (snsVar == null || !snsVar.kq(nzeVar)) {
            return false;
        }
        bss.kq((View) this.oq, 0);
        return true;
    }

    public void kq(int i) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.oq;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        rFEndCardBackUpLayout.setShownAdCount(i);
    }
}
