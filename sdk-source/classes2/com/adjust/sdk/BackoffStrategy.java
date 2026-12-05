package com.adjust.sdk;

import cn.jiguang.internal.JConstants;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public enum BackoffStrategy {
    LONG_WAIT(1, 120000, JConstants.DAY, 0.5d, 1.0d),
    SHORT_WAIT(1, 200, JConstants.HOUR, 0.5d, 1.0d),
    TEST_WAIT(1, 200, 1000, 0.5d, 1.0d),
    NO_WAIT(100, 1, 1000, 1.0d, 1.0d);

    public double maxRange;
    public long maxWait;
    public long milliSecondMultiplier;
    public double minRange;
    public int minRetries;

    BackoffStrategy(int i2, long j2, long j3, double d, double d2) {
        this.minRetries = i2;
        this.milliSecondMultiplier = j2;
        this.maxWait = j3;
        this.minRange = d;
        this.maxRange = d2;
    }
}
