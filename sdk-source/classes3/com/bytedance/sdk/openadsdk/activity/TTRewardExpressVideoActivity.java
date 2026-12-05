package com.bytedance.sdk.openadsdk.activity;

import android.os.Bundle;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTRewardExpressVideoActivity extends TTRewardVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean ebt() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public FrameLayout fgm() {
        return this.oq.nb.oq();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void kq(long j, long j2) {
        int iHxh = this.oq.oq.hxh();
        boolean z2 = this.oq.nb.dgq() && iHxh >= 0;
        int i = (int) (j / 1000);
        bob(j, j2);
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar = this.oq.nb;
        if (dgqVar != null && dgqVar.kq() != null) {
            this.oq.nb.kq().setTime(String.valueOf(this.rhi), i, 0, false);
            this.oq.nb.kq().kq(j, j2);
        }
        int i2 = this.rhi;
        if (i2 > 0) {
            if (!z2) {
                this.oq.ktb.kq(String.valueOf(i2), null);
                return;
            }
            if (i < iHxh) {
                this.oq.ktb.kq(String.valueOf(i2), null);
                return;
            }
            if (this.oq.oq.ui() == 5 || this.oq.oq.ui() == 33) {
                this.oq.ktb.kq(String.valueOf(this.rhi), null);
                return;
            }
            this.oq.kq(true);
            this.oq.ktb.kq(String.valueOf(this.rhi), TTAdDislikeToast.getSkipText());
            this.oq.ktb.csi(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ibd();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean ou() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public Map<String, Object> wf() {
        return this.oq.dgq();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void suf() {
    }
}
