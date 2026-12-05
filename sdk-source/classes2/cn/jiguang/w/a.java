package cn.jiguang.w;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.ar.k;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.r.f;
import com.applovin.shadow.okio.Utf8;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f276i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f277j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f278k;
    public static String l;
    public static int m;
    public static String n;
    public static int o;
    private static final LinkedHashMap<String, Integer> p;
    private static final LinkedHashMap<String, Integer> q;
    private static final LinkedHashMap<String, Integer> r;
    private static final LinkedHashMap<String, Integer> s;
    private static String t;
    private static String u;
    private static String v;
    private static String w;

    static {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        p = linkedHashMap;
        String strB = k.b(new byte[]{98, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        a = strB;
        String strB2 = k.b(new byte[]{83, 112, 123, 56, 123, 64, 85, 106, 96, 56, 120, 95});
        b = strB2;
        String strB3 = k.b(new byte[]{85, 65, 106, 113, 98, 126, 93, 69, 106, 123, 119, 118, 85, 14, 122, 103, 123});
        c = strB3;
        String strB4 = k.b(new byte[]{67, 73, 106, 37, 127, 97, 70, 22, 55, 98, 102, 100, 67, 72, 55, 107, 120});
        d = strB4;
        linkedHashMap.put(strB, 19000);
        linkedHashMap.put(strB2, 19000);
        linkedHashMap.put(strB3, 19000);
        linkedHashMap.put(strB4, 19000);
        String strB5 = k.b(new byte[]{39, 32, 5, 14, 40, 58, 38, Utf8.REPLACEMENT_BYTE, 1, 25, 42, 38, 39, 38, 9});
        e = strB5;
        String strB6 = k.b(new byte[]{40, 57, 37, Utf8.REPLACEMENT_BYTE, 4, 21, 55, 60, 38, Utf8.REPLACEMENT_BYTE, 2, 18, 47});
        f = strB6;
        String strB7 = k.b(new byte[]{40, 58, 38, Utf8.REPLACEMENT_BYTE, 4, 22, 55, 57, 32, Utf8.REPLACEMENT_BYTE, 2, 20, 43});
        f274g = strB7;
        String strB8 = k.b(new byte[]{40, 58, 38, Utf8.REPLACEMENT_BYTE, 4, 22, 55, 48, 34, Utf8.REPLACEMENT_BYTE, 1, 16, 33});
        f275h = strB8;
        LinkedHashMap<String, Integer> linkedHashMap2 = new LinkedHashMap<>();
        q = linkedHashMap2;
        try {
            linkedHashMap2.put(strB5, 19000);
            linkedHashMap2.put(strB6, 19000);
            linkedHashMap2.put(strB7, 19000);
            linkedHashMap2.put(strB8, 19000);
        } catch (Throwable unused) {
        }
        f276i = k.b(new byte[]{112, 101, 32, 37, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        f277j = k.b(new byte[]{70, 97, 123, 39, 4, 14, 70, 124, 117, 97, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        f278k = k.b(new byte[]{70, 120, 101, 120, 67, 14, 70, 125, 114, 97, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        r = new LinkedHashMap<>();
        s = new LinkedHashMap<>();
        t = "";
        u = "";
        v = "";
        w = "";
    }

    public static String a(Context context) {
        if (JCoreManager.isTestEnv() && !TextUtils.isEmpty(t)) {
            return t;
        }
        String str = (String) l.b(context, g.aI());
        return !TextUtils.isEmpty(str) ? str : f276i;
    }

    public static String b(Context context) {
        if (JCoreManager.isTestEnv() && !TextUtils.isEmpty(u)) {
            return u;
        }
        String str = (String) l.b(context, g.aJ());
        return !TextUtils.isEmpty(str) ? str : f277j;
    }

    public static String c() {
        return (!JCoreManager.isTestEnv() || TextUtils.isEmpty(v)) ? f278k : v;
    }

    public static String d() {
        return (!JCoreManager.isTestEnv() || TextUtils.isEmpty(w)) ? "" : w;
    }

    public static LinkedHashMap<String, Integer> a() {
        if (JCoreManager.isTestEnv()) {
            LinkedHashMap<String, Integer> linkedHashMap = r;
            if (!linkedHashMap.isEmpty()) {
                return linkedHashMap;
            }
        }
        return p;
    }

    public static LinkedHashMap<String, Integer> b() {
        if (JCoreManager.isTestEnv()) {
            LinkedHashMap<String, Integer> linkedHashMap = s;
            if (!linkedHashMap.isEmpty()) {
                return linkedHashMap;
            }
        }
        return q;
    }

    public static void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            f.i("HostConfig", "conn info was empty");
            return;
        }
        f.c("HostConfig", "get conn info=" + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("srv");
            f.c("HostConfig", "save srvHost:" + strOptString);
            if (!TextUtils.isEmpty(strOptString)) {
                l.a(context, (g<?>[]) new g[]{g.aJ().a(strOptString)});
            }
            String strOptString2 = jSONObject.optString("conn");
            f.c("HostConfig", "save connHost:" + strOptString2);
            if (TextUtils.isEmpty(strOptString2)) {
                return;
            }
            l.a(context, (g<?>[]) new g[]{g.aI().a(strOptString2)});
        } catch (Throwable unused) {
        }
    }
}
