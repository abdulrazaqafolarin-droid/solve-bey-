package com.google.android.datatransport.runtime.logging;

import android.util.Log;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class Logging {
    public static String a(String str) {
        return "TRuntime." + str;
    }

    public static void d(String str, String str2) {
        String strA = a(str);
        if (Log.isLoggable(strA, 3)) {
            Log.d(strA, str2);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        String strA = a(str);
        if (Log.isLoggable(strA, 6)) {
            Log.e(strA, str2, th);
        }
    }

    public static void i(String str, String str2, Object obj) {
        String strA = a(str);
        if (Log.isLoggable(strA, 4)) {
            Log.i(strA, String.format(str2, obj));
        }
    }

    public static void w(String str, String str2, Object obj) {
        String strA = a(str);
        if (Log.isLoggable(strA, 5)) {
            Log.w(strA, String.format(str2, obj));
        }
    }

    public static void d(String str, String str2, Object obj) {
        String strA = a(str);
        if (Log.isLoggable(strA, 3)) {
            Log.d(strA, String.format(str2, obj));
        }
    }

    public static void d(String str, String str2, Object obj, Object obj2) {
        String strA = a(str);
        if (Log.isLoggable(strA, 3)) {
            Log.d(strA, String.format(str2, obj, obj2));
        }
    }

    public static void d(String str, String str2, Object... objArr) {
        String strA = a(str);
        if (Log.isLoggable(strA, 3)) {
            Log.d(strA, String.format(str2, objArr));
        }
    }
}
