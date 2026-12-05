package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class LanguageUtils {
    public LanguageUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void applyLanguage(@NonNull Locale locale) {
        applyLanguage(locale, false);
    }

    public static void applySystemLanguage() {
        applySystemLanguage(false);
    }

    public static Context attachBaseContext(Context context) {
        Locale localeK;
        String string = UtilsBridge.d0().getString("KEY_LOCALE");
        if (TextUtils.isEmpty(string) || "VALUE_FOLLOW_SYSTEM".equals(string) || (localeK = k(string)) == null) {
            return context;
        }
        Configuration configuration = context.getResources().getConfiguration();
        j(configuration, localeK);
        return context.createConfigurationContext(configuration);
    }

    public static void b(Activity activity) {
        String string = UtilsBridge.d0().getString("KEY_LOCALE");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        Locale localeD = "VALUE_FOLLOW_SYSTEM".equals(string) ? d(Resources.getSystem().getConfiguration()) : k(string);
        if (localeD == null) {
            return;
        }
        m(activity, localeD);
        m(Utils.getApp(), localeD);
    }

    public static void c(Locale locale, final boolean z2) {
        if (locale == null) {
            UtilsBridge.d0().put("KEY_LOCALE", "VALUE_FOLLOW_SYSTEM", true);
        } else {
            UtilsBridge.d0().put("KEY_LOCALE", g(locale), true);
        }
        if (locale == null) {
            locale = d(Resources.getSystem().getConfiguration());
        }
        updateAppContextLanguage(locale, new Utils.Consumer<Boolean>() { // from class: com.blankj.utilcode.util.LanguageUtils.1
            @Override // com.blankj.utilcode.util.Utils.Consumer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    LanguageUtils.i(z2);
                } else {
                    UtilsBridge.P0();
                }
            }
        });
    }

    public static Locale d(Configuration configuration) {
        return configuration.getLocales().get(0);
    }

    public static boolean e(String str) {
        int i = 0;
        for (char c : str.toCharArray()) {
            if (c == '$') {
                if (i >= 1) {
                    return false;
                }
                i++;
            }
        }
        return i == 1;
    }

    public static boolean f(Locale locale, Locale locale2) {
        return UtilsBridge.A(locale2.getLanguage(), locale.getLanguage()) && UtilsBridge.A(locale2.getCountry(), locale.getCountry());
    }

    public static String g(Locale locale) {
        return locale.getLanguage() + "$" + locale.getCountry();
    }

    public static Locale getAppContextLanguage() {
        return getContextLanguage(Utils.getApp());
    }

    public static Locale getAppliedLanguage() {
        String string = UtilsBridge.d0().getString("KEY_LOCALE");
        if (TextUtils.isEmpty(string) || "VALUE_FOLLOW_SYSTEM".equals(string)) {
            return null;
        }
        return k(string);
    }

    public static Locale getContextLanguage(Context context) {
        return d(context.getResources().getConfiguration());
    }

    public static Locale getSystemLanguage() {
        return d(Resources.getSystem().getConfiguration());
    }

    public static void h(final Locale locale, final int i, final Utils.Consumer<Boolean> consumer) {
        Resources resources = Utils.getApp().getResources();
        Configuration configuration = resources.getConfiguration();
        Locale localeD = d(configuration);
        j(configuration, locale);
        Utils.getApp().getResources().updateConfiguration(configuration, resources.getDisplayMetrics());
        if (consumer == null) {
            return;
        }
        if (f(localeD, locale)) {
            consumer.accept(Boolean.TRUE);
        } else if (i < 20) {
            UtilsBridge.V0(new Runnable() { // from class: com.blankj.utilcode.util.LanguageUtils.2
                @Override // java.lang.Runnable
                public void run() {
                    LanguageUtils.h(locale, i + 1, consumer);
                }
            }, 16L);
        } else {
            Log.e("LanguageUtils", "appLocal didn't update.");
            consumer.accept(Boolean.FALSE);
        }
    }

    public static void i(boolean z2) {
        if (z2) {
            UtilsBridge.P0();
            return;
        }
        Iterator<Activity> it = UtilsBridge.J().iterator();
        while (it.hasNext()) {
            it.next().recreate();
        }
    }

    public static boolean isAppliedLanguage() {
        return getAppliedLanguage() != null;
    }

    public static void j(Configuration configuration, Locale locale) {
        configuration.setLocale(locale);
    }

    public static Locale k(String str) {
        Locale localeL = l(str);
        if (localeL == null) {
            Log.e("LanguageUtils", "The string of " + str + " is not in the correct format.");
            UtilsBridge.d0().remove("KEY_LOCALE");
        }
        return localeL;
    }

    public static Locale l(String str) {
        if (!e(str)) {
            return null;
        }
        try {
            int iIndexOf = str.indexOf("$");
            return new Locale(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
        } catch (Exception unused) {
            return null;
        }
    }

    public static void m(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        j(configuration, locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    public static void updateAppContextLanguage(@NonNull Locale locale, @Nullable Utils.Consumer<Boolean> consumer) {
        h(locale, 0, consumer);
    }

    public static void applyLanguage(@NonNull Locale locale, boolean z2) {
        c(locale, z2);
    }

    public static void applySystemLanguage(boolean z2) {
        c(null, z2);
    }

    public static boolean isAppliedLanguage(@NonNull Locale locale) {
        Locale appliedLanguage = getAppliedLanguage();
        if (appliedLanguage == null) {
            return false;
        }
        return f(locale, appliedLanguage);
    }
}
