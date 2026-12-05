package com.blankj.utilcode.util;

import android.os.Vibrator;
import androidx.annotation.RequiresPermission;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class VibrateUtils {
    public static Vibrator a;

    public VibrateUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static Vibrator a() {
        if (a == null) {
            a = (Vibrator) Utils.getApp().getSystemService("vibrator");
        }
        return a;
    }

    @RequiresPermission("android.permission.VIBRATE")
    public static void cancel() {
        Vibrator vibratorA = a();
        if (vibratorA == null) {
            return;
        }
        vibratorA.cancel();
    }

    @RequiresPermission("android.permission.VIBRATE")
    public static void vibrate(long j) {
        Vibrator vibratorA = a();
        if (vibratorA == null) {
            return;
        }
        vibratorA.vibrate(j);
    }

    @RequiresPermission("android.permission.VIBRATE")
    public static void vibrate(long[] jArr, int i) {
        Vibrator vibratorA = a();
        if (vibratorA == null) {
            return;
        }
        vibratorA.vibrate(jArr, i);
    }
}
