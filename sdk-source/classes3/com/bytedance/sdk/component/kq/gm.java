package com.bytedance.sdk.component.kq;

import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class gm {
    private static boolean kq;

    public static String kq(Throwable th) {
        StringBuilder sb = new StringBuilder("{\"code\":");
        sb.append(th instanceof mxq ? ((mxq) th).kq : 0);
        sb.append("}");
        return sb.toString();
    }

    public static String kq(String str, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        String strSubstring = (!kq || z2) ? "" : str.substring(1, str.length() - 1);
        String strConcat = "{\"code\":1,\"__data\":".concat(String.valueOf(str));
        if (strSubstring.isEmpty()) {
            return strConcat + "}";
        }
        return strConcat + "," + strSubstring + "}";
    }

    public static String kq() {
        return "";
    }

    public static void kq(boolean z2) {
        kq = z2;
    }
}
