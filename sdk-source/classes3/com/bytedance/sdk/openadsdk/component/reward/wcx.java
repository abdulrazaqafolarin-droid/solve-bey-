package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class wcx implements TTClientBidding {
    private final syt kq;

    public wcx(Context context, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        this.kq = new syt(context, kqVar);
    }

    public syt kq() {
        return this.kq;
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double d, String str, String str2) {
        this.kq.loss(d, str, str2);
    }

    public void oq() {
        this.kq.kq();
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double d) {
        this.kq.win(d);
    }
}
