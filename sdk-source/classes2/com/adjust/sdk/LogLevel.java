package com.adjust.sdk;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public enum LogLevel {
    VERBOSE(2),
    DEBUG(3),
    INFO(4),
    WARN(5),
    ERROR(6),
    ASSERT(7),
    SUPRESS(8);

    public final int androidLogLevel;

    LogLevel(int i2) {
        this.androidLogLevel = i2;
    }

    public int getAndroidLogLevel() {
        return this.androidLogLevel;
    }
}
