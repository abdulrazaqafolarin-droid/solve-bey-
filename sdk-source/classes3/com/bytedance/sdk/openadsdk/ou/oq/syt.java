package com.bytedance.sdk.openadsdk.ou.oq;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.facebook.ads.AdError;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt extends oq {
    private int fou;

    public syt(Integer num, View view, uml umlVar, csi.kq kqVar) {
        super(num, view, umlVar, AdError.SERVER_ERROR_CODE, kqVar);
        this.fou = 0;
    }

    @Override // com.bytedance.sdk.openadsdk.ou.oq.oq
    public boolean bob() {
        return rhi.kq(this.kq.get(), this.oq.uc()) && this.fou == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.ou.oq.oq
    public void fou() {
        super.fou();
    }

    @Override // com.bytedance.sdk.openadsdk.ou.oq.oq
    public void kq() {
        if (this.fou != 1) {
            return;
        }
        super.kq();
    }

    @Override // com.bytedance.sdk.openadsdk.ou.oq.oq
    public void oq(int i) {
        if (dgq()) {
            return;
        }
        if (i == 6 || i == 5) {
            this.fou = 0;
            syt();
        }
        if (i == 3 || i == 2) {
            this.fou = 2;
            syt();
        }
        if (this.fou == 1 || i != 0) {
            return;
        }
        this.fou = 1;
        kq();
    }

    @Override // com.bytedance.sdk.openadsdk.ou.oq.oq
    public int rhi() {
        return 200;
    }

    @Override // com.bytedance.sdk.openadsdk.ou.oq.oq
    public boolean vvw() {
        int i = this.fou;
        boolean z2 = i == 2 || i == 0;
        if (z2) {
            this.bob.set(false);
        }
        return !z2 || super.vvw();
    }
}
