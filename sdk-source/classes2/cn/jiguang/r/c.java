package cn.jiguang.r;

import android.content.Context;
import android.util.Log;
import cn.jiguang.internal.JConstants;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private static String a;

    public static String a(String str) {
        if (a == null) {
            Context appContext = JConstants.getAppContext();
            a = "-" + a(cn.jiguang.ar.a.a(appContext), appContext != null ? appContext.getPackageName() : null);
        }
        return str + a;
    }

    private static String a(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        int iIndexOf = str.indexOf(58);
        if (iIndexOf < 0 || iIndexOf >= str.length() - 1) {
            return (str2 == null || !str2.equals(str)) ? str : "main";
        }
        return str.substring(iIndexOf + 1);
    }

    public static void a(String str, String str2, boolean z, int i2, String str3, Throwable th) {
        boolean z2;
        String str4;
        StringBuilder sb;
        try {
            String strA = a(str2);
            if (cn.jiguang.a.a.f2h) {
                if (i2 == 2) {
                    str4 = "T";
                    sb = new StringBuilder();
                    sb.append("JIGUANG-");
                    sb.append(str);
                } else if (i2 == 3) {
                    str4 = "D";
                    sb = new StringBuilder();
                    sb.append("JIGUANG-");
                    sb.append(str);
                } else if (i2 == 4) {
                    str4 = "I";
                    sb = new StringBuilder();
                    sb.append("JIGUANG-");
                    sb.append(str);
                } else if (i2 == 5) {
                    str4 = "W";
                    sb = new StringBuilder();
                    sb.append("JIGUANG-");
                    sb.append(str);
                } else if (i2 == 6) {
                    str4 = "E";
                    sb = new StringBuilder();
                    sb.append("JIGUANG-");
                    sb.append(str);
                }
                e.a(str4, sb.toString(), strA, str3, null);
            }
            try {
                z2 = JConstants.CMD_TO_PRINT_ALL_LOG;
            } catch (Throwable unused) {
                z2 = false;
            }
            if (!z2) {
                if (!JConstants.DEBUG_MODE && i2 < 5) {
                    return;
                }
                if ((z && i2 < 6) || !a(i2)) {
                    return;
                }
            }
            if (i2 == 2) {
                Log.v("JIGUANG-" + str, "[" + strA + "] " + str3);
                return;
            }
            if (i2 == 3) {
                Log.d("JIGUANG-" + str, "[" + strA + "] " + str3);
                return;
            }
            if (i2 == 4) {
                Log.i("JIGUANG-" + str, "[" + strA + "] " + str3);
                return;
            }
            if (i2 == 5) {
                Log.w("JIGUANG-" + str, "[" + strA + "] " + str3);
                return;
            }
            if (i2 != 6) {
                return;
            }
            Log.e("JIGUANG-" + str, "[" + strA + "] " + str3);
        } catch (Throwable unused2) {
        }
    }

    private static boolean a(int i2) {
        return i2 >= 2;
    }
}
