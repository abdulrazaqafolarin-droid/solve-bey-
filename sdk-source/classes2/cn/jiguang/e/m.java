package cn.jiguang.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class m {
    private static SharedPreferences a;

    public static void a(Context context, int i2) {
        f(context).edit().putInt("log_ref_count", i2).apply();
    }

    public static long b(Context context) {
        return f(context).getLong("log_last_timestamp", 0L);
    }

    public static int c(Context context) {
        return f(context).getInt("log_ref_count", 0);
    }

    public static boolean d(Context context) {
        return f(context).getBoolean("local_upload_enable", false);
    }

    public static int e(Context context) {
        return f(context).getInt("server_upload_state", 2);
    }

    private static synchronized SharedPreferences f(Context context) {
        SharedPreferences sharedPreferences;
        try {
            try {
                String strA = cn.jiguang.ar.a.a(context);
                if (!TextUtils.isEmpty(strA) && !TextUtils.equals(strA, context.getPackageName())) {
                    String str = strA.split(":")[1];
                    if (a == null) {
                        sharedPreferences = context.getSharedPreferences("cn.jiguang.sdk.log_config_" + str, 0);
                        a = sharedPreferences;
                    }
                } else if (a == null) {
                    sharedPreferences = context.getSharedPreferences("cn.jiguang.sdk.log_config", 0);
                    a = sharedPreferences;
                }
            } catch (Throwable th) {
                cn.jiguang.r.f.i("SpConfig", "getSharedPreferences failed, e: " + th.getMessage());
                if (a == null) {
                    a = context.getSharedPreferences("cn.jiguang.sdk.log_config", 0);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return a;
    }

    public static void a(Context context, long j2) {
        f(context).edit().putLong("log_last_timestamp", j2).apply();
    }

    public static void b(Context context, int i2) {
        f(context).edit().putInt("server_upload_state", i2).apply();
    }

    public static void a(Context context, boolean z) {
        f(context).edit().putBoolean("external_log_enabled", z).apply();
    }

    public static void b(Context context, boolean z) {
        f(context).edit().putBoolean("local_upload_enable", z).apply();
    }

    public static boolean a(Context context) {
        return f(context).getBoolean("external_log_enabled", false);
    }
}
