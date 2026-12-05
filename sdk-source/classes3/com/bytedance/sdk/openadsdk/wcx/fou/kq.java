package com.bytedance.sdk.openadsdk.wcx.fou;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    public static long kq() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return jCurrentTimeMillis - (jCurrentTimeMillis % 86400000);
    }

    public static boolean kq(long j) {
        return j - (j % 86400000) == kq();
    }
}
