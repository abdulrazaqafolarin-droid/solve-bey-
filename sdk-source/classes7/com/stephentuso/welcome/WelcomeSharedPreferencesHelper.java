package com.stephentuso.welcome;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class WelcomeSharedPreferencesHelper {
    public static boolean a(SharedPreferences sharedPreferences, String str) {
        return sharedPreferences.getBoolean(b(str), false);
    }

    public static String b(String str) {
        return "welcome_screen_has_run" + str;
    }

    public static SharedPreferences c(Context context) {
        return context.getSharedPreferences(BuildConfig.APPLICATION_ID, 0);
    }

    public static void removeWelcomeCompleted(Context context, String str) {
        c(context).edit().remove(b(str)).commit();
    }

    public static void storeWelcomeCompleted(Context context, String str) {
        c(context).edit().putBoolean(b(str), true).commit();
    }

    public static boolean welcomeScreenCompleted(Context context, String str) {
        return a(c(context), str);
    }
}
