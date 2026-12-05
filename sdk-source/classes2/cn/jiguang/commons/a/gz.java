package cn.jiguang.commons.a;

import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.webkit.ProxyConfig;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.service.PluginFCMMessagingService;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class gz {
    private static final byte[] a = {123, 98, 112, 68, 0, 52, 110, 54};
    private static final byte[] b = {67, 84, 120, 124, 54};
    private static final String c;
    private static final String d;
    private static final String e;
    private static final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f164i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f165j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f166k;
    private static final String l;
    private static final String m;
    private static final String n;
    private static final String o;
    private static final String p;
    private static final String q;
    private static final String r;
    private static final String s;
    private static final String t;
    private static final String u;
    private static Map<String, String> v;
    private static List<String> w;
    private static List<String> x;
    private static SimpleDateFormat y;
    private static long z;

    static {
        String strA = hf.a(new byte[]{54});
        c = strA;
        String strA2 = hf.a(new byte[]{62, 84, 65, 109, 105, 57, 117, 81, 84, 120});
        d = strA2;
        String strA3 = hf.a(new byte[]{31, 83, 96, 123, 98, 116, 93, 15, 124, 124, 117});
        e = strA3;
        String strA4 = hf.a(new byte[]{31, 83, 109, 103, 100, 112, 87, 69, 54, 109, 123, 100, 92, 65, 109, 109, 114});
        f = strA4;
        String strA5 = hf.a(new byte[]{54, 123, 98, 126, 66, 65, 126, 109, 57, 116, 93, 85, 117, 105, 98, 116, 84, 15, 41});
        f162g = strA5;
        String strA6 = hf.a(new byte[]{62, 84, 65, 109, 105, 57, 100, 67, 69, 107});
        f163h = strA6;
        String strA7 = hf.a(new byte[]{62, 93, 78, 109});
        f164i = strA7;
        String strA8 = hf.a(new byte[]{31, 83, 96, 123, 98, 116, 93, 15, 120, 120, 102});
        f165j = strA8;
        String strA9 = hf.a(new byte[]{62, 67, 89, 106, 124, 115, 124, 31, 80, 107, 97, 96, 60, 81, 80, 105});
        f166k = strA9;
        String strA10 = hf.a(new byte[]{31, 83, 96, 123, 98, 116, 93, 15, 123, 97, 120});
        l = strA10;
        String strA11 = hf.a(new byte[]{31, 83, 96, 123, 98, 116, 93, 15, 108, 123, 100});
        m = strA11;
        String strA12 = hf.a(new byte[]{31, 65, 122, 107, 98});
        n = strA12;
        String strA13 = hf.a(new byte[]{62, 84, 69, 111});
        o = strA13;
        String strA14 = hf.a(new byte[]{54, 107, 121, 127, 86, 73, 126});
        p = strA14;
        String strA15 = hf.a(new byte[]{31, 68, 120, 124, 119});
        q = strA15;
        String strA16 = hf.a(new byte[]{39, 102, 99, 95, 68, 108, 107, 98});
        r = strA16;
        String strA17 = hf.a(new byte[]{62, 67, 89, 106});
        s = strA17;
        String strA18 = hf.a(new byte[]{54, 123, 111, 98, 68, 69, 116, 39, 112, 126, 94, 84, 106});
        t = strA18;
        String strA19 = hf.a(new byte[]{31, 83, 96, 123, 98, 116, 93, 15, 127, 122, 119, 124, 85, 87, 118, 122, 125});
        u = strA19;
        v = new HashMap();
        w = new ArrayList();
        x = new ArrayList();
        y = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSSSSS Z");
        z = 31536000000L;
        v.put(strA, "p_root");
        v.put(strA2, "p_data");
        v.put(strA3, "p_etc");
        v.put(strA4, "p_emu");
        v.put(strA5, "p_emu0");
        v.put(strA6, "p_user");
        v.put(strA7, "p_mnt");
        v.put(strA8, "p_app");
        v.put(strA9, "p_papp");
        v.put(strA10, "p_bin");
        v.put(strA11, "p_usr");
        v.put(strA12, "p_acct");
        v.put(strA13, "p_dev");
        v.put(strA14, "p_con");
        v.put(strA15, "p_datas");
        v.put(strA16, "p_pro");
        v.put(strA17, "p_sys");
        v.put(strA18, "p_sfont");
        v.put(strA19, "p_fram");
        w.add(strA2);
        w.add(strA6);
        x.add(":00:00.");
    }

    public static String a() {
        String str = Build.MODEL;
        return str != null ? str : "";
    }

    public static String b() {
        String str = Build.MANUFACTURER;
        return str != null ? str : "";
    }

    public static String c() {
        String str = Build.PRODUCT;
        return str != null ? str : "";
    }

    public static String d() {
        String str = Build.BRAND;
        return str != null ? str : "";
    }

    public static String e() {
        String str = Build.VERSION.RELEASE;
        return str != null ? str : "";
    }

    public static String f() {
        String str = Build.FINGERPRINT;
        return str != null ? str : "";
    }

    public static JSONArray g() {
        JSONArray jSONArray = new JSONArray();
        for (String str : Build.SUPPORTED_ABIS) {
            jSONArray.put(str);
        }
        return jSONArray;
    }

    public static String h() {
        return gy.a().getResources().getDisplayMetrics().widthPixels + ProxyConfig.MATCH_ALL_SCHEMES + gy.a().getResources().getDisplayMetrics().heightPixels;
    }

    public static String i() {
        StringBuilder sb;
        long rawOffset = ((long) TimeZone.getDefault().getRawOffset()) / JConstants.HOUR;
        if (rawOffset > 0) {
            sb = new StringBuilder("+");
        } else {
            sb = rawOffset < 0 ? new StringBuilder("-") : new StringBuilder();
        }
        sb.append(rawOffset);
        return sb.toString().replace("--", "-");
    }

    public static String j() {
        try {
            String radioVersion = Build.getRadioVersion();
            if (!TextUtils.isEmpty(radioVersion)) {
                return radioVersion;
            }
            String strA = id.a("gsm.version.baseband", "");
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
            String[] strArr = {"ro.baseband", "ro.boot.baseband", "ro.radio.version", "ril.version"};
            for (int i2 = 0; i2 < 4; i2++) {
                String strA2 = id.a(strArr[i2], "");
                if (!TextUtils.isEmpty(strA2)) {
                    return strA2;
                }
            }
            List<String> listA = ia.a(new String[]{"getprop", "gsm.version.baseband"}, 1);
            if (listA != null && !listA.isEmpty()) {
                String str = listA.get(0);
                if (!TextUtils.isEmpty(str)) {
                    return str;
                }
            }
            di.d("DeviceUtils", "Failed to get baseband information");
            return "";
        } catch (Throwable th) {
            di.e("DeviceUtils", "Error getting baseband: " + th.getMessage());
            return "";
        }
    }

    public static String k() {
        DisplayMetrics displayMetrics = gy.a().getResources().getDisplayMetrics();
        return String.format(Locale.ENGLISH, "%.1f", Double.valueOf(Math.sqrt(Math.pow(displayMetrics.widthPixels / displayMetrics.xdpi, 2.0d) + Math.pow(displayMetrics.heightPixels / displayMetrics.ydpi, 2.0d))));
    }

    public static String l() {
        return String.valueOf(gy.a().getResources().getConfiguration().fontScale);
    }

    public static String m() {
        Locale locale = gy.a().getResources().getConfiguration().locale;
        return locale != null ? locale.toString() : "";
    }

    public static String n() {
        String strB = b();
        if (TextUtils.isEmpty(strB)) {
            return "";
        }
        String lowerCase = strB.toLowerCase();
        if (lowerCase.contains(PluginFCMMessagingService.ImportanceV.Manufacturer.HUAWEI)) {
            String strA = id.a("hw_sc.build.platform.version", "");
            if (TextUtils.isEmpty(strA)) {
                return id.a("ro.build.version.emui", "");
            }
            return "harmony_os_" + strA;
        }
        if (lowerCase.contains(PluginFCMMessagingService.ImportanceV.Manufacturer.HONOR)) {
            return id.a("ro.build.display.id", "");
        }
        if (lowerCase.contains("xiaomi") || lowerCase.contains(PluginFCMMessagingService.ImportanceV.Manufacturer.BLACKSHARK)) {
            return id.a("ro.miui.ui.version.name", "");
        }
        if (lowerCase.contains(PluginFCMMessagingService.ImportanceV.Manufacturer.MEIZU)) {
            return id.a("ro.build.display.id", "");
        }
        if (lowerCase.contains(PluginFCMMessagingService.ImportanceV.Manufacturer.OPPO) || lowerCase.contains(PluginFCMMessagingService.ImportanceV.Manufacturer.REALME)) {
            String strA2 = id.a("ro.build.version.oplusrom", "");
            return !TextUtils.isEmpty(strA2) ? strA2 : id.a("ro.build.version.opporom", "");
        }
        if (lowerCase.contains("vivo")) {
            return id.a("ro.vivo.os.build.display.id", "");
        }
        if (lowerCase.contains(PluginFCMMessagingService.ImportanceV.Manufacturer.ONEPLUS)) {
            return id.a("ro.rom.version", "");
        }
        return null;
    }
}
