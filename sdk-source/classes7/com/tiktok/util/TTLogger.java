package com.tiktok.util;

import android.util.Log;
import com.tiktok.TikTokBusinessSdk;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TTLogger {
    public final String a;
    public final TikTokBusinessSdk.LogLevel logLevel;

    public TTLogger(String str, TikTokBusinessSdk.LogLevel logLevel) {
        this.a = str;
        this.logLevel = logLevel;
    }

    public final String a(String str, Object... objArr) {
        if (str == null) {
            return "null";
        }
        return objArr.length == 0 ? str : String.format(str, objArr);
    }

    public final boolean b(TikTokBusinessSdk.LogLevel logLevel) {
        return this.logLevel.ordinal() >= logLevel.ordinal();
    }

    public void debug(String str, Object... objArr) {
        if (b(TikTokBusinessSdk.LogLevel.DEBUG)) {
            String strA = a(str, objArr);
            if (strA.length() <= 1000) {
                Log.d(this.a, strA);
            } else {
                Log.d(this.a, strA.substring(0, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT));
                debug(strA.substring(UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT), new Object[0]);
            }
        }
    }

    public void error(Throwable th, String str, Object... objArr) {
        if (b(TikTokBusinessSdk.LogLevel.INFO)) {
            Log.e(this.a, a(str, objArr), th);
        }
    }

    public void info(String str, Object... objArr) {
        if (b(TikTokBusinessSdk.LogLevel.INFO)) {
            String strA = a(str, objArr);
            if (strA.length() <= 1000) {
                Log.i(this.a, strA);
            } else {
                Log.i(this.a, strA.substring(0, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT));
                info(strA.substring(UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT), new Object[0]);
            }
        }
    }

    public void warn(String str, Object... objArr) {
        if (b(TikTokBusinessSdk.LogLevel.WARN)) {
            Log.w(this.a, a(str, objArr));
        }
    }
}
