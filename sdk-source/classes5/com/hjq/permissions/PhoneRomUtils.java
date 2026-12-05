package com.hjq.permissions;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.Properties;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class PhoneRomUtils {
    public static final String[] a = {"huawei"};
    public static final String[] b = {"vivo"};
    public static final String[] c = {"xiaomi"};
    public static final String[] d = {"oppo"};
    public static final String[] e = {"leeco", "letv"};
    public static final String[] f = {"360", "qiku"};
    public static final String[] g = {"zte"};
    public static final String[] h = {"oneplus"};
    public static final String[] i = {"nubia"};
    public static final String[] j = {"samsung"};
    public static final String[] k = {"honor"};
    public static final String[] l = {"ro.build.version.opporom", "ro.build.version.oplusrom.display"};
    public static final String[] m = {"msc.config.magic.version", "ro.build.version.magic"};

    public static String a() {
        return Build.BRAND.toLowerCase();
    }

    public static String b() {
        return Build.MANUFACTURER.toLowerCase();
    }

    public static String c(String str) {
        return !TextUtils.isEmpty(str) ? e(str) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    }

    @Nullable
    public static String d() {
        String strA = a();
        String strB = b();
        if (q(strA, strB, a)) {
            String strC = c("ro.build.version.emui");
            String[] strArrSplit = strC.split("_");
            if (strArrSplit.length > 1) {
                return strArrSplit[1];
            }
            return strC.contains("EmotionUI") ? strC.replaceFirst("EmotionUI\\s*", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING) : strC;
        }
        if (q(strA, strB, b)) {
            return c("ro.vivo.os.build.display.id");
        }
        if (q(strA, strB, c)) {
            return c("ro.build.version.incremental");
        }
        int i2 = 0;
        if (q(strA, strB, d)) {
            String[] strArr = l;
            int length = strArr.length;
            while (i2 < length) {
                String str = strArr[i2];
                String strC2 = c(str);
                if (!TextUtils.isEmpty(str)) {
                    return strC2;
                }
                i2++;
            }
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (q(strA, strB, e)) {
            return c("ro.letv.release.version");
        }
        if (q(strA, strB, f)) {
            return c("ro.build.uiversion");
        }
        if (q(strA, strB, g)) {
            return c("ro.build.MiFavor_version");
        }
        if (q(strA, strB, h)) {
            return c("ro.rom.version");
        }
        if (q(strA, strB, i)) {
            return c("ro.build.rom.id");
        }
        if (!q(strA, strB, k)) {
            return c(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        }
        String[] strArr2 = m;
        int length2 = strArr2.length;
        while (i2 < length2) {
            String str2 = strArr2[i2];
            String strC3 = c(str2);
            if (!TextUtils.isEmpty(str2)) {
                return strC3;
            }
            i2++;
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    }

    public static String e(String str) throws Throwable {
        String strG = g(str);
        if (!TextUtils.isEmpty(strG)) {
            return strG;
        }
        String strH = h(str);
        return (TextUtils.isEmpty(strH) && Build.VERSION.SDK_INT < 28) ? f(str) : strH;
    }

    @SuppressLint({"PrivateApi"})
    public static String f(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        } catch (NoSuchMethodException e4) {
            e4.printStackTrace();
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        } catch (InvocationTargetException e5) {
            e5.printStackTrace();
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
    }

    public static String g(String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), UserMetadata.MAX_ATTRIBUTE_SIZE);
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            bufferedReader2.close();
                            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                        }
                        try {
                            bufferedReader2.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        return line;
                    } catch (IOException e3) {
                        e = e3;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader == null) {
                            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                        }
                        bufferedReader.close();
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e6) {
            e6.printStackTrace();
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
    }

    public static String h(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        } catch (IOException e3) {
            e3.printStackTrace();
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
    }

    public static boolean i() {
        for (String str : l) {
            if (!TextUtils.isEmpty(c(str))) {
                return true;
            }
        }
        return false;
    }

    public static boolean j() {
        return !TextUtils.isEmpty(c("ro.build.version.emui"));
    }

    public static boolean k() {
        if (!AndroidVersion.c()) {
            return false;
        }
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return "Harmony".equalsIgnoreCase(String.valueOf(cls.getMethod("getOsBrand", null).invoke(cls, null)));
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static boolean l() {
        return q(a(), b(), k);
    }

    public static boolean m() {
        return !TextUtils.isEmpty(c("ro.miui.ui.version.name"));
    }

    @SuppressLint({"PrivateApi"})
    public static boolean n() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return Boolean.parseBoolean(String.valueOf(cls.getMethod("getBoolean", String.class, Boolean.TYPE).invoke(cls, "persist.sys.miui_optimization", Boolean.valueOf(!"1".equals(String.valueOf(cls.getMethod("get", String.class, String.class).invoke(cls, "ro.miui.cts", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING)))))));
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return true;
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
            return true;
        } catch (NoSuchMethodException e4) {
            e4.printStackTrace();
            return true;
        } catch (InvocationTargetException e5) {
            e5.printStackTrace();
            return true;
        }
    }

    @SuppressLint({"PrivateApi"})
    public static boolean o() {
        return q(a(), b(), j);
    }

    public static boolean p() {
        return !TextUtils.isEmpty(c("ro.vivo.os.build.display.id"));
    }

    public static boolean q(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }
}
