package cn.jiguang.api;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class MultiSpHelper {
    private static final String SP_FILE = "cn.jpush.android.user.profile";
    private static final String TAG = "MultiSpHelper";
    private static SharedPreferences sharedPref;

    private MultiSpHelper() {
    }

    public static void commitBoolean(Context context, String str, boolean z) {
        getSp(context).edit().putBoolean(str, z).apply();
    }

    public static void commitInt(Context context, String str, int i2) {
        getSp(context).edit().putInt(str, i2).apply();
    }

    public static void commitLong(Context context, String str, long j2) {
        getSp(context).edit().putLong(str, j2).apply();
    }

    public static void commitString(Context context, String str, String str2) {
        getSp(context).edit().putString(str, str2).apply();
    }

    public static boolean getBoolean(Context context, String str, boolean z) {
        return getSp(context).getBoolean(str, z);
    }

    public static int getInt(Context context, String str, int i2) {
        SharedPreferences sharedPreferencesReload;
        return ((str.equals("jpush_register_code") || str.equals("service_stoped")) && (sharedPreferencesReload = reload(context)) != null) ? sharedPreferencesReload.getInt(str, i2) : getSp(context).getInt(str, i2);
    }

    public static long getLong(Context context, String str, long j2) {
        return getSp(context).getLong(str, j2);
    }

    private static SharedPreferences getSp(Context context) {
        if (sharedPref == null) {
            init(context);
        }
        return sharedPref;
    }

    public static String getString(Context context, String str, String str2) {
        return getSp(context).getString(str, str2);
    }

    private static void init(Context context) {
        sharedPref = context.getSharedPreferences(SP_FILE, 0);
    }

    private static SharedPreferences reload(Context context) {
        if (context == null) {
            return null;
        }
        context.getSharedPreferences(SP_FILE, 4);
        return context.getSharedPreferences(SP_FILE, 0);
    }
}
