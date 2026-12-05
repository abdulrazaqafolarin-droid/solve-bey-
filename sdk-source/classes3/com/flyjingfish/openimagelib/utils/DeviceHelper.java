package com.flyjingfish.openimagelib.utils;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.lang.reflect.Method;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class DeviceHelper {
    public static String b;
    public static String c;
    public static final String[] a = {"m9", "M9", "mx", "MX"};
    public static final String d = Build.BRAND.toLowerCase();
    public static boolean e = false;
    public static OnceReadValue<Void, Boolean> f = new OnceReadValue<Void, Boolean>() { // from class: com.flyjingfish.openimagelib.utils.DeviceHelper.1
        @Override // com.flyjingfish.openimagelib.utils.OnceReadValue
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean b(Void r2) {
            DeviceHelper.f();
            return Boolean.valueOf(!TextUtils.isEmpty(DeviceHelper.c) && DeviceHelper.c.contains("flyme"));
        }
    };
    public static OnceReadValue<Void, Boolean> g = new OnceReadValue<Void, Boolean>() { // from class: com.flyjingfish.openimagelib.utils.DeviceHelper.2
        @Override // com.flyjingfish.openimagelib.utils.OnceReadValue
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean b(Void r1) {
            DeviceHelper.f();
            return Boolean.valueOf(DeviceHelper.r(DeviceHelper.a) || DeviceHelper.i());
        }
    };
    public static OnceReadValue<Void, Boolean> h = new OnceReadValue<Void, Boolean>() { // from class: com.flyjingfish.openimagelib.utils.DeviceHelper.3
        @Override // com.flyjingfish.openimagelib.utils.OnceReadValue
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean b(Void r2) {
            return Boolean.valueOf(DeviceHelper.d.contains("essential"));
        }
    };

    public static void f() {
        if (e) {
            return;
        }
        e = true;
        Properties properties = new Properties();
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class);
            b = g(properties, declaredMethod, "ro.miui.ui.version.name");
            c = g(properties, declaredMethod, "ro.build.display.id");
        } catch (Exception unused) {
        }
    }

    @Nullable
    public static String g(Properties properties, Method method, String str) {
        String property = properties.getProperty(str);
        if (property == null) {
            try {
                property = (String) method.invoke(null, str);
            } catch (Exception unused) {
            }
        }
        return property != null ? property.toLowerCase() : property;
    }

    public static boolean h() {
        return h.a(null).booleanValue();
    }

    public static boolean i() {
        return f.a(null).booleanValue();
    }

    public static boolean j(int i) {
        return k(i, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    public static boolean k(int i, int i2, int i3) {
        boolean z2;
        f();
        String str = c;
        if (str == null || str.equals("")) {
            z2 = false;
        } else {
            try {
                Matcher matcher = Pattern.compile("(\\d+\\.){2}\\d").matcher(c);
                if (matcher.find()) {
                    String strGroup = matcher.group();
                    if (strGroup.length() > 0) {
                        String[] strArrSplit = strGroup.split("\\.");
                        z2 = strArrSplit.length >= 1 && Integer.parseInt(strArrSplit[0]) < i;
                        try {
                            if (strArrSplit.length >= 2 && i2 > 0 && Integer.parseInt(strArrSplit[1]) < i) {
                                z2 = true;
                            }
                            if (strArrSplit.length >= 3 && i3 > 0 && Integer.parseInt(strArrSplit[2]) < i) {
                                z2 = true;
                            }
                        } catch (Throwable unused) {
                        }
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
            } catch (Throwable unused2) {
            }
        }
        return q() && z2;
    }

    public static boolean l() {
        f();
        return "v5".equals(b);
    }

    public static boolean m() {
        f();
        return "v6".equals(b);
    }

    public static boolean n() {
        f();
        return "v7".equals(b);
    }

    public static boolean o() {
        f();
        return "v8".equals(b);
    }

    public static boolean p() {
        f();
        return "v9".equals(b);
    }

    public static boolean q() {
        return g.a(null).booleanValue();
    }

    public static boolean r(String[] strArr) {
        f();
        String str = Build.BOARD;
        if (str == null) {
            return false;
        }
        for (String str2 : strArr) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }
}
