package com.flyjingfish.openimagelib.utils;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class OpenImageLogUtils {
    public static boolean a;
    public static boolean b;

    public static void init(Context context) {
        if (b) {
            return;
        }
        a = ActivityCompatHelper.isApkInDebug(context);
        b = true;
    }

    public static boolean isApkInDebug() {
        return a;
    }

    public static void logD(String str, String str2) {
        if (a) {
            Log.d("OpenImage", str + "---->" + str2);
        }
    }

    public static void logE(String str, String str2) {
        if (a) {
            Log.e("OpenImage", str + "---->" + str2);
        }
    }

    public static void setApkInDebug(boolean z2) {
        a = z2;
    }
}
