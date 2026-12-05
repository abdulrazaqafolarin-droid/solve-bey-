package com.blankj.utilcode.util;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.blankj.utilcode.constant.MemoryConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class RomUtils {
    public static final String[] a = {"huawei"};
    public static final String[] b = {"vivo"};
    public static final String[] c = {"xiaomi"};
    public static final String[] d = {"oppo"};
    public static final String[] e = {"leeco", "letv"};
    public static final String[] f = {"360", "qiku"};
    public static final String[] g = {"zte"};
    public static final String[] h = {"oneplus"};
    public static final String[] i = {"nubia"};
    public static final String[] j = {"coolpad", "yulong"};
    public static final String[] k = {"lg", "lge"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f16l = {"google"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f17m = {"samsung"};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f18n = {"meizu"};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f19o = {"lenovo"};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String[] f20p = {"smartisan", "deltainno"};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String[] f21q = {"htc"};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String[] f22r = {"sony"};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String[] f23s = {"gionee", "amigo"};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String[] f24t = {"motorola"};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static RomInfo f25u = null;

    public static class RomInfo {
        public String a;
        public String b;

        public String getName() {
            return this.a;
        }

        public String getVersion() {
            return this.b;
        }

        public String toString() {
            return "RomInfo{name=" + this.a + ", version=" + this.b + "}";
        }
    }

    public RomUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static String a() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    public static String b() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    public static String c(String str) {
        String strD = !TextUtils.isEmpty(str) ? d(str) : "";
        if (TextUtils.isEmpty(strD) || strD.equals("unknown")) {
            try {
                String str2 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str2)) {
                    strD = str2.toLowerCase();
                }
            } catch (Throwable unused) {
            }
        }
        return TextUtils.isEmpty(strD) ? "unknown" : strD;
    }

    public static String d(String str) throws Throwable {
        String strF = f(str);
        if (!TextUtils.isEmpty(strF)) {
            return strF;
        }
        String strG = g(str);
        return (TextUtils.isEmpty(strG) && Build.VERSION.SDK_INT < 28) ? e(str) : strG;
    }

    public static String e(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    public static String f(String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), MemoryConstants.KB);
                try {
                    String line = bufferedReader2.readLine();
                    if (line != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused) {
                        }
                        return line;
                    }
                    bufferedReader2.close();
                    return "";
                } catch (IOException unused2) {
                    bufferedReader = bufferedReader2;
                    if (bufferedReader == null) {
                        return "";
                    }
                    bufferedReader.close();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused4) {
                return "";
            }
        } catch (IOException unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String g(String str) {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    public static RomInfo getRomInfo() {
        RomInfo romInfo = f25u;
        if (romInfo != null) {
            return romInfo;
        }
        f25u = new RomInfo();
        String strA = a();
        String strB = b();
        String[] strArr = a;
        if (h(strA, strB, strArr)) {
            f25u.a = strArr[0];
            String strC = c("ro.build.version.emui");
            String[] strArrSplit = strC.split("_");
            if (strArrSplit.length > 1) {
                f25u.b = strArrSplit[1];
            } else {
                f25u.b = strC;
            }
            return f25u;
        }
        String[] strArr2 = b;
        if (h(strA, strB, strArr2)) {
            f25u.a = strArr2[0];
            f25u.b = c("ro.vivo.os.build.display.id");
            return f25u;
        }
        String[] strArr3 = c;
        if (h(strA, strB, strArr3)) {
            f25u.a = strArr3[0];
            f25u.b = c("ro.build.version.incremental");
            return f25u;
        }
        String[] strArr4 = d;
        if (h(strA, strB, strArr4)) {
            f25u.a = strArr4[0];
            f25u.b = c("ro.build.version.opporom");
            return f25u;
        }
        String[] strArr5 = e;
        if (h(strA, strB, strArr5)) {
            f25u.a = strArr5[0];
            f25u.b = c("ro.letv.release.version");
            return f25u;
        }
        String[] strArr6 = f;
        if (h(strA, strB, strArr6)) {
            f25u.a = strArr6[0];
            f25u.b = c("ro.build.uiversion");
            return f25u;
        }
        String[] strArr7 = g;
        if (h(strA, strB, strArr7)) {
            f25u.a = strArr7[0];
            f25u.b = c("ro.build.MiFavor_version");
            return f25u;
        }
        String[] strArr8 = h;
        if (h(strA, strB, strArr8)) {
            f25u.a = strArr8[0];
            f25u.b = c("ro.rom.version");
            return f25u;
        }
        String[] strArr9 = i;
        if (h(strA, strB, strArr9)) {
            f25u.a = strArr9[0];
            f25u.b = c("ro.build.rom.id");
            return f25u;
        }
        String[] strArr10 = j;
        if (h(strA, strB, strArr10)) {
            f25u.a = strArr10[0];
        } else {
            String[] strArr11 = k;
            if (h(strA, strB, strArr11)) {
                f25u.a = strArr11[0];
            } else {
                String[] strArr12 = f16l;
                if (h(strA, strB, strArr12)) {
                    f25u.a = strArr12[0];
                } else {
                    String[] strArr13 = f17m;
                    if (h(strA, strB, strArr13)) {
                        f25u.a = strArr13[0];
                    } else {
                        String[] strArr14 = f18n;
                        if (h(strA, strB, strArr14)) {
                            f25u.a = strArr14[0];
                        } else {
                            String[] strArr15 = f19o;
                            if (h(strA, strB, strArr15)) {
                                f25u.a = strArr15[0];
                            } else {
                                String[] strArr16 = f20p;
                                if (h(strA, strB, strArr16)) {
                                    f25u.a = strArr16[0];
                                } else {
                                    String[] strArr17 = f21q;
                                    if (h(strA, strB, strArr17)) {
                                        f25u.a = strArr17[0];
                                    } else {
                                        String[] strArr18 = f22r;
                                        if (h(strA, strB, strArr18)) {
                                            f25u.a = strArr18[0];
                                        } else {
                                            String[] strArr19 = f23s;
                                            if (h(strA, strB, strArr19)) {
                                                f25u.a = strArr19[0];
                                            } else {
                                                String[] strArr20 = f24t;
                                                if (h(strA, strB, strArr20)) {
                                                    f25u.a = strArr20[0];
                                                } else {
                                                    f25u.a = strB;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        f25u.b = c("");
        return f25u;
    }

    public static boolean h(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    public static boolean is360() {
        return f[0].equals(getRomInfo().a);
    }

    public static boolean isCoolpad() {
        return j[0].equals(getRomInfo().a);
    }

    public static boolean isGionee() {
        return f23s[0].equals(getRomInfo().a);
    }

    public static boolean isGoogle() {
        return f16l[0].equals(getRomInfo().a);
    }

    public static boolean isHtc() {
        return f21q[0].equals(getRomInfo().a);
    }

    public static boolean isHuawei() {
        return a[0].equals(getRomInfo().a);
    }

    public static boolean isLeeco() {
        return e[0].equals(getRomInfo().a);
    }

    public static boolean isLenovo() {
        return f19o[0].equals(getRomInfo().a);
    }

    public static boolean isLg() {
        return k[0].equals(getRomInfo().a);
    }

    public static boolean isMeizu() {
        return f18n[0].equals(getRomInfo().a);
    }

    public static boolean isMotorola() {
        return f24t[0].equals(getRomInfo().a);
    }

    public static boolean isNubia() {
        return i[0].equals(getRomInfo().a);
    }

    public static boolean isOneplus() {
        return h[0].equals(getRomInfo().a);
    }

    public static boolean isOppo() {
        return d[0].equals(getRomInfo().a);
    }

    public static boolean isSamsung() {
        return f17m[0].equals(getRomInfo().a);
    }

    public static boolean isSmartisan() {
        return f20p[0].equals(getRomInfo().a);
    }

    public static boolean isSony() {
        return f22r[0].equals(getRomInfo().a);
    }

    public static boolean isVivo() {
        return b[0].equals(getRomInfo().a);
    }

    public static boolean isXiaomi() {
        return c[0].equals(getRomInfo().a);
    }

    public static boolean isZte() {
        return g[0].equals(getRomInfo().a);
    }
}
