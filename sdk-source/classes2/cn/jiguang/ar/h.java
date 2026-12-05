package cn.jiguang.ar;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class h {
    public static int a = 1;

    public static String a(Context context) {
        int i2;
        String strB = b(context);
        if (u.i(strB)) {
            i2 = 3;
        } else {
            strB = b(context, strB);
            if (u.i(strB)) {
                i2 = 1;
            } else {
                strB = e(context);
                if (!u.i(strB)) {
                    String strK = a.a().k(context);
                    String string = UUID.randomUUID().toString();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strD = u.d("" + strK + string + jCurrentTimeMillis);
                    if (TextUtils.isEmpty(strD)) {
                        strD = string;
                    }
                    a = 0;
                    new cn.jiguang.ae.c().b("").c(strK).d(string).a(jCurrentTimeMillis).a(strD).a(context);
                    c(context, strD);
                    return strD;
                }
                i2 = 2;
            }
        }
        a = i2;
        c(context, strB);
        return strB;
    }

    public static String b(Context context) {
        String strE = cn.jiguang.e.e.e(context);
        return !TextUtils.isEmpty(strE) ? strE : c(context);
    }

    public static String c(Context context) {
        String str = (String) cn.jiguang.e.l.a(context, cn.jiguang.e.g.b());
        if (!TextUtils.isEmpty(str)) {
            return s.b(str, cn.jiguang.a.a.f4j);
        }
        String str2 = (String) cn.jiguang.e.l.a(context, cn.jiguang.e.g.a());
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        return str2;
    }

    private static String d(Context context, String str) {
        return null;
    }

    private static String e(Context context) {
        JConstants.isAndroidQ(context, true, "do not get deviceId from SD");
        return null;
    }

    public static void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(context, str, true);
    }

    private static String b(Context context, String str) {
        return null;
    }

    private static void c(Context context, String str) {
        a(context, str, false);
    }

    private static void d(Context context) {
        JConstants.isAndroidQ(context, true, "not write deviceId to SD");
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.a().a((String) null)});
    }

    private static String e(Context context, String str) {
        if (JConstants.isAndroidQ(context, true, "not write deviceId to SD")) {
            return str;
        }
        return null;
    }

    private static void a(Context context, String str, boolean z) {
        int i2;
        int i3;
        String strA = s.a(str, cn.jiguang.a.a.f4j);
        if (z || (i3 = a) == 1 || i3 == 0) {
            d(context, strA);
        }
        if (z || (i2 = a) == 2 || i2 == 0) {
            e(context, strA);
        }
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.b().a(strA)});
        d(context);
    }
}
