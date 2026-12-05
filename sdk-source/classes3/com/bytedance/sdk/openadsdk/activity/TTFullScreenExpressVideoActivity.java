package com.bytedance.sdk.openadsdk.activity;

import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.facebook.appevents.AppEventsConstants;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTFullScreenExpressVideoActivity extends TTFullScreenVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean ebt() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public FrameLayout fgm() {
        return this.oq.nb.oq();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void kq(long j, long j2) {
        int i = (int) (j / 1000);
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar = this.oq.nb;
        if (dgqVar != null && dgqVar.kq() != null) {
            this.oq.nb.kq().setTime(String.valueOf(this.rhi), i, 0, false);
            this.oq.nb.kq().kq(j, j2);
        }
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar2 = this.oq.nb;
        if ((dgqVar2 == null || !dgqVar2.dgq()) && !this.oq.oq.wk()) {
            return;
        }
        bob(i);
        if (this.rhi >= 0) {
            this.oq.ktb.fou(true);
            this.oq.ktb.kq(String.valueOf(this.rhi), null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void ktb() {
        if (uml.csi(this.oq.oq)) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar = this.oq.nb;
        if (dgqVar == null || dgqVar.kq() == null) {
            return;
        }
        this.oq.nb.kq().setTime(AppEventsConstants.EVENT_PARAM_VALUE_NO, 0, 0, false);
        if (this.oq.nb.dgq()) {
            this.oq.ktb.kq(AppEventsConstants.EVENT_PARAM_VALUE_NO, "X");
            this.oq.ktb.csi(true);
            this.oq.ktb.bob();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ibd();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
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
