package cn.jiguang.h;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.Preference;
import cn.jiguang.ar.u;
import cn.jiguang.internal.JConstants;
import cn.jiguang.r.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@SuppressLint({"CommitPrefEdits"})
public class b {
    private static List<Integer> a = new ArrayList();
    private static SharedPreferences b;
    private static HashMap<String, Long> c;

    private static String a(String str, String str2) {
        return str + str2;
    }

    private static long b(String str, String str2) {
        try {
            return c.get(a(str, str2)).longValue();
        } catch (NullPointerException unused) {
            return 0L;
        }
    }

    public static int c(Context context, String str) {
        return j(context).getInt(a(str, "_blc"), 0);
    }

    public static long d(Context context, String str) {
        return j(context).getLong(a(str, "_blt"), 0L);
    }

    public static String e(Context context) {
        return j(context).getString("JNotificationState", "");
    }

    public static void f(Context context, String str) {
        f.f("JCommonConfig", "update " + str + " lastReportTime");
        j(context).edit().putLong(a(str, "_rlt"), System.currentTimeMillis()).apply();
    }

    public static long g(Context context, String str) {
        return j(context).getLong(a(str, "_rlt"), 0L);
    }

    public static long h(Context context, String str) {
        return j(context).getLong(a(str, "_ri"), b(str, "_ri"));
    }

    private static void i(Context context) {
        b = context.getSharedPreferences("cn.jiguang.common", 0);
        a();
    }

    public static int j(Context context, String str) {
        return u.a(str) ? Preference.DEFAULT_ORDER : j(context).getInt(str, 0);
    }

    private static String k(Context context) {
        return j(context).getString("current_time_key", null);
    }

    public static String l(Context context, String str) {
        return j(context).getString(a("JType", str), "-1,-1");
    }

    public static int m(Context context, String str) {
        return j(context).getInt(a("JType", "ktsv_" + str), 0);
    }

    public static void n(Context context, String str) {
        j(context).edit().putString("JNotificationState", str).apply();
    }

    private static void a() {
        HashMap<String, Long> map = new HashMap<>();
        c = map;
        map.put(a("JWakeReport", "_ri"), Long.valueOf(JConstants.HOUR));
    }

    public static void b(Context context) {
        String strK = k(context);
        j(context).edit().putInt(strK, j(context).getInt(strK, 0) + 1).apply();
    }

    public static boolean c(Context context) {
        return j(context).getBoolean(a("user_wake", "_aue"), true);
    }

    public static String d(Context context) {
        return j(context).getString("JWakeLocalState", "");
    }

    public static void e(Context context, String str) {
        j(context).edit().remove(a(str, "_blt")).apply();
    }

    public static boolean f(Context context) {
        return j(context).getBoolean("key_first_w_reported", false);
    }

    public static boolean g(Context context) {
        return j(context).getBoolean("key_cmd_wake_lcc", false);
    }

    public static void h(Context context) {
        j(context).edit().putBoolean("key_cmd_wake_lcc", true).apply();
    }

    public static void i(Context context, String str) {
        if (u.a(str)) {
            return;
        }
        String strK = k(context);
        if (strK != null && !strK.equals(str)) {
            j(context).edit().remove(strK).apply();
        }
        j(context).edit().putString("current_time_key", str).apply();
    }

    private static SharedPreferences j(Context context) {
        if (b == null) {
            i(context);
        }
        return b;
    }

    public static void k(Context context, String str) {
        j(context).edit().putString("JWakeLocalState", str).apply();
    }

    public static void a(Context context) {
        j(context).edit().clear().apply();
    }

    public static void b(Context context, String str) {
        a(context, str, System.currentTimeMillis());
    }

    public static void a(Context context, String str, int i2) {
        j(context).edit().putInt(a(str, "_blc"), i2).apply();
    }

    public static void b(Context context, String str, int i2) {
        j(context).edit().putInt(a("JType", "ktsv_" + str), i2).apply();
    }

    public static void a(Context context, String str, long j2) {
        String strA = a(str, "_blt");
        f.f("JCommonConfig", "update " + str + " lastBusinessTime:" + j2);
        j(context).edit().putLong(strA, j2).apply();
    }

    public static void b(Context context, String str, long j2) {
        if (j2 < 0) {
            return;
        }
        String strA = a(str, "_ri");
        f.f("JCommonConfig", "update " + str + " reportInterval:" + j2);
        j(context).edit().putLong(strA, j2).apply();
    }

    public static void a(Context context, String str, String str2) {
        j(context).edit().putString(a("JType", str), str2).apply();
    }

    public static void b(Context context, boolean z) {
        f.f("JCommonConfig", "setFirstWReported:" + z);
        j(context).edit().putBoolean("key_first_w_reported", z).apply();
    }

    public static void a(Context context, boolean z) {
        j(context).edit().putBoolean(a("user_wake", "_aue"), z).apply();
    }

    public static boolean a(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jG = g(context, str);
        long jH = h(context, str);
        boolean z = jCurrentTimeMillis - jG > jH;
        f.f("JCommonConfig", "is " + str + " reportTime:" + z + ",curTime:" + jCurrentTimeMillis + ",lastReportTime:" + jG + ",reportInterval:" + jH);
        return z;
    }
}
