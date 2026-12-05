package com.flyjingfish.openimagelib;

import android.content.Context;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class PermissionChecker {
    public static boolean a(Context context, String[] strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                if (ContextCompat.checkSelfPermission(context.getApplicationContext(), str) != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    @RequiresApi(api = 33)
    public static boolean b(Context context) {
        return a(context, new String[]{"android.permission.READ_MEDIA_IMAGES"});
    }

    @RequiresApi(api = 33)
    public static boolean c(Context context) {
        return a(context, new String[]{"android.permission.READ_MEDIA_VIDEO"});
    }

    public static boolean d(Context context) {
        return a(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
    }

    public static boolean e(Context context) {
        if (PermissionConfig.b()) {
            return b(context) && c(context);
        }
        return d(context);
    }
}
