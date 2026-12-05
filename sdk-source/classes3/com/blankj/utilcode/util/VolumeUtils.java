package com.blankj.utilcode.util;

import android.media.AudioManager;
import android.os.Build;
import androidx.media3.exoplayer.h2;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class VolumeUtils {
    public static int getMaxVolume(int i) {
        return ((AudioManager) Utils.getApp().getSystemService("audio")).getStreamMaxVolume(i);
    }

    public static int getMinVolume(int i) {
        AudioManager audioManager = (AudioManager) Utils.getApp().getSystemService("audio");
        if (Build.VERSION.SDK_INT >= 28) {
            return h2.a(audioManager, i);
        }
        return 0;
    }

    public static int getVolume(int i) {
        return ((AudioManager) Utils.getApp().getSystemService("audio")).getStreamVolume(i);
    }

    public static void setVolume(int i, int i2, int i3) {
        try {
            ((AudioManager) Utils.getApp().getSystemService("audio")).setStreamVolume(i, i2, i3);
        } catch (SecurityException unused) {
        }
    }
}
