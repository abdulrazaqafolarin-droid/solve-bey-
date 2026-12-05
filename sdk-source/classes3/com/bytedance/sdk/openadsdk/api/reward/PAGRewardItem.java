package com.bytedance.sdk.openadsdk.api.reward;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class PAGRewardItem {
    private final int kq;
    private final String oq;

    public PAGRewardItem(int i, String str) {
        this.kq = i;
        this.oq = str;
    }

    public int getRewardAmount() {
        return this.kq;
    }

    public String getRewardName() {
        return this.oq;
    }
}
