package cn.jiguang.commons.a;

import android.content.SharedPreferences;
import android.text.TextUtils;
import cn.jiguang.internal.Hr;
import cn.jpush.android.local.JPushConstants;
import com.azure.core.util.polling.implementation.PollingConstants;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class dz {
    public static final String a = hf.a(new byte[]{99, 97, 102, 78, 93, 127, 106});
    public static final String b = hf.a(new byte[]{70, 124, 87, 123, 78, 67});
    public static final String c = hf.a(new byte[]{108, 78, 92});
    public static final String d = hf.a(new byte[]{101, 78, 85});
    public static final String e = hf.a(new byte[]{99, 78, 84});
    public static final String f = hf.a(new byte[]{127, 85, 69, 125, 87, 100, 116, 64, 79, 107, 124, 73, 125, 95, 65, 125});

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static AtomicReference<SharedPreferences> f119h = new AtomicReference<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f118g = hf.a(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 81, 86, 120, 100, 121, 127, 30, 74, 105, 125, 101, 121, 30, 67, 119, 39, 114, 120, 67, 84, 54, 98, 99, 101, 89, 76, 106, 37, 102, 100, 82, 76, 112, 107, 56, 118, 74});

    public static dm a(String str, String str2) {
        String str3;
        String str4;
        int i2 = 0;
        while (i2 < 3) {
            dl dlVar = new dl(str);
            dlVar.b(str2);
            dlVar.a(false);
            try {
                be.a();
                String strJ = be.j();
                long jF = be.a().f();
                if (!TextUtils.isEmpty(strJ)) {
                    dlVar.a(dt.a, strJ);
                }
                dlVar.a(dt.b, String.valueOf(jF));
            } catch (Throwable th) {
                di.d("JSM", "s hs error: " + th.getMessage());
            }
            dm dmVarB = dn.b(dlVar);
            int iC = dmVarB.c();
            if (iC != 301 && iC != 302 && iC != 303 && iC != 307 && iC != 308) {
                return dmVarB;
            }
            String str5 = dmVarB.d() != null ? dmVarB.d().get(PollingConstants.LOCATION) : null;
            if (TextUtils.isEmpty(str5)) {
                di.d("JSM", "redirect without location: " + iC);
                str3 = "redirect failed: no location header";
            } else {
                String strB = b(str5, str);
                if (strB == null) {
                    di.d("JSM", "parse redirect url failed");
                    str3 = "redirect failed: invalid location";
                } else {
                    i2++;
                    di.a("JSM", String.format("s r %d: %s -> %s", Integer.valueOf(i2), str, strB));
                    if (iC == 303) {
                        str4 = "GET";
                    } else {
                        str4 = "HEAD";
                        if (str2.equals("HEAD")) {
                        }
                        str = strB;
                    }
                    str2 = str4;
                    str = strB;
                }
            }
            dmVarB.a(str3);
            return dmVarB;
        }
        di.d("JSM", "too many r: 3");
        dm dmVar = new dm(str);
        dmVar.a(-1);
        dmVar.a("too many redirects, max 3 exceeded");
        return dmVar;
    }

    public static String b() {
        return i().getString(b, "");
    }

    public static void c(String str) {
        i().edit().putString(b, str).apply();
    }

    public static void d(String str) {
        i().edit().putString(c, str).apply();
    }

    public static boolean e() {
        return i().getBoolean(f, false);
    }

    public static void f() {
        c(true);
    }

    public static void g() {
        c(false);
    }

    public static String h() {
        try {
            String string = i().getString(c, "");
            if (!TextUtils.isEmpty(string)) {
                String strA = a(string);
                if (!TextUtils.isEmpty(strA)) {
                    return strA;
                }
            }
        } catch (Throwable unused) {
        }
        return f118g;
    }

    private static SharedPreferences i() {
        if (f119h.get() == null) {
            f119h.set(gy.a().getSharedPreferences("cn.jiguang.prefs", 0));
        }
        return f119h.get();
    }

    public static Hr a(String str, String str2, Map<String, String> map, byte[] bArr) {
        dl dlVar = new dl(str2);
        dlVar.b(str);
        if (bArr != null) {
            dlVar.a(bArr);
        }
        if (map != null) {
            dlVar.a(map);
        }
        dm dmVarB = dn.b(dlVar);
        if (dmVarB == null) {
            return null;
        }
        byte[] bArrB = dmVarB.b();
        if (bArrB == null) {
            bArrB = new byte[0];
        }
        Map<String, String> mapD = dmVarB.d();
        if (mapD == null) {
            mapD = new HashMap<>();
        }
        return new Hr(dmVarB.c(), mapD, bArrB);
    }

    private static String b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(JPushConstants.HTTP_PRE) || str.startsWith(JPushConstants.HTTPS_PRE)) {
            return str;
        }
        try {
            return new URL(new URL(str2), str).toString();
        } catch (Throwable th) {
            di.d("JSM", "parse redirect url failed: " + th.getMessage());
            return null;
        }
    }

    private static void c(boolean z) {
        i().edit().putBoolean(f, z).apply();
    }

    public static boolean d() {
        return i().getBoolean(e, false);
    }

    public static String a() {
        return i().getString(a, "");
    }

    public static void b(String str) {
        i().edit().putString(a, str).apply();
    }

    public static boolean c() {
        return i().getBoolean(d, false);
    }

    public static String a(dm dmVar) {
        if (dmVar != null && dmVar.d() != null) {
            Map<String, String> mapD = dmVar.d();
            String[] strArr = {dt.c, dt.d, dt.e, dt.f};
            for (Map.Entry<String, String> entry : mapD.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    for (int i2 = 0; i2 < 4; i2++) {
                        if (key.equalsIgnoreCase(strArr[i2])) {
                            String value = entry.getValue();
                            if (!TextUtils.isEmpty(value)) {
                                di.a("JSM", "m d f h " + key + ": " + value);
                                return value;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static void b(boolean z) {
        i().edit().putBoolean(e, z).apply();
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            charArray[i2] = (char) (charArray[i2] ^ 2000);
        }
        return new String(charArray);
    }

    public static void a(boolean z) {
        i().edit().putBoolean(d, z).apply();
    }
}
