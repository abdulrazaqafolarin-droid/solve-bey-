package com.azure.core.implementation.logging;

import com.azure.core.util.CoreUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class LoggingUtils {
    public static boolean doesArgsHaveThrowable(Object... objArr) {
        if (objArr.length == 0) {
            return false;
        }
        return objArr[objArr.length - 1] instanceof Throwable;
    }

    public static String removeNewLinesFromLogMessage(String str) {
        if (CoreUtils.isNullOrEmpty(str)) {
            return str;
        }
        StringBuilder sb = null;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (str.charAt(i3) == '\r' || str.charAt(i3) == '\n') {
                if (sb == null) {
                    sb = new StringBuilder(str.length());
                }
                if (i2 != i3) {
                    sb.append((CharSequence) str, i2, i3);
                }
                i2 = i3 + 1;
            }
        }
        if (sb == null) {
            return str;
        }
        sb.append((CharSequence) str, i2, str.length());
        return sb.toString();
    }

    public static Object[] removeThrowable(Object... objArr) {
        return Arrays.copyOf(objArr, objArr.length - 1);
    }
}
