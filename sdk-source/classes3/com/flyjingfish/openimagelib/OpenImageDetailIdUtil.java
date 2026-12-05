package com.flyjingfish.openimagelib;

import android.os.SystemClock;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class OpenImageDetailIdUtil {
    public static long a = b();

    public static synchronized long a() {
        long j;
        j = a;
        a = 1 + j;
        return j;
    }

    public static long b() {
        return SystemClock.uptimeMillis();
    }
}
