package com.bytedance.sdk.openadsdk.api.open;

import com.bytedance.sdk.openadsdk.api.PAGRequest;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class PAGAppOpenRequest extends PAGRequest {
    private int kq;

    public int getTimeout() {
        return this.kq;
    }

    public void setTimeout(int i) {
        this.kq = i;
    }
}
