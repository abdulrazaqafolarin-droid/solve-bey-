package com.flyjingfish.openimagelib;

import android.os.Build;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class PermissionConfig {
    public static String[] a() {
        return b() ? new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    }

    public static boolean b() {
        return Build.VERSION.SDK_INT >= 33;
    }
}
