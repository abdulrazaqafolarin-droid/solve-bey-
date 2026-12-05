package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public enum syt {
    UNDEFINED(0),
    EXACTLY(1),
    AT_MOST(2);

    private final int fou;

    syt(int i) {
        this.fou = i;
    }

    public static syt kq(int i) {
        if (i == 0) {
            return UNDEFINED;
        }
        if (i == 1) {
            return EXACTLY;
        }
        if (i == 2) {
            return AT_MOST;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i)));
    }
}
