package com.bytedance.sdk.openadsdk.activity;

import android.os.SystemClock;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTBaseLandingPageActivity extends TTBaseActivity {
    private long kq;
    private long oq;

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        long j = this.kq;
        if (j > 0) {
            com.bytedance.sdk.openadsdk.utils.csi.kq(j);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.oq > 0) {
            this.kq += SystemClock.elapsedRealtime() - this.oq;
            this.oq = 0L;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (com.bytedance.sdk.openadsdk.utils.csi.bob()) {
            this.oq = SystemClock.elapsedRealtime();
        }
    }
}
