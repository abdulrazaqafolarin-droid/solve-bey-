package com.apm.insight;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.g;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: NpthBus.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class e {
    private static Context a = null;
    private static Application b = null;
    private static long c = 0;
    private static String d = "default";
    private static boolean e = false;

    @SuppressLint({"StaticFieldLeak"})
    private static com.apm.insight.nativecrash.b f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile ConcurrentHashMap<Integer, String> f676i;
    private static volatile String n;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ConfigManager f674g = new ConfigManager();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f675h = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static g f677j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile String f678k = null;
    private static Object l = new Object();
    private static volatile int m = 0;
    private static int o = 0;
    private static boolean p = true;
    private static boolean q = true;
    private static boolean r = false;
    private static boolean s = true;
    private static boolean t = true;
    private static boolean u = true;

    public static com.apm.insight.nativecrash.b a() {
        if (f == null) {
            f = g.a(a);
        }
        return f;
    }

    public static a b() {
        return f675h;
    }

    public static g c() {
        if (f677j == null) {
            synchronized (e.class) {
                f677j = new g();
            }
        }
        return f677j;
    }

    public static void d(boolean z) {
        s = z;
    }

    public static String e() {
        return f() + '_' + Long.toHexString(new Random().nextLong()) + "G";
    }

    public static String f() {
        if (f678k == null) {
            synchronized (l) {
                try {
                    if (f678k == null) {
                        f678k = Long.toHexString(new Random().nextLong()) + "U";
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f678k;
    }

    public static Context g() {
        return a;
    }

    public static Application h() {
        return b;
    }

    public static ConfigManager i() {
        return f674g;
    }

    public static long j() {
        return c;
    }

    public static String k() {
        return d;
    }

    public static void l() {
        o = 1;
    }

    public static int m() {
        return o;
    }

    public static boolean n() {
        return e;
    }

    public static void o() {
        e = true;
    }

    public static ConcurrentHashMap<Integer, String> p() {
        return f676i;
    }

    public static int q() {
        return m;
    }

    public static String r() {
        return n;
    }

    public static boolean s() {
        return p;
    }

    public static boolean t() {
        return q;
    }

    public static boolean u() {
        return r;
    }

    public static boolean v() {
        return s;
    }

    public static boolean w() {
        return u;
    }

    public static boolean x() {
        return t;
    }

    public static void b(int i2, String str) {
        m = i2;
        n = str;
    }

    public static boolean d() {
        if (!f674g.isDebugMode()) {
            return false;
        }
        Object obj = a().a().get("channel");
        return (obj == null ? "unknown" : String.valueOf(obj)).contains("local_test");
    }

    public static void e(boolean z) {
        u = z;
    }

    public static void a(com.apm.insight.nativecrash.b bVar) {
        f = bVar;
    }

    public static void b(boolean z) {
        q = z;
    }

    public static void a(Application application) {
        if (application != null) {
            b = application;
        }
    }

    public static void a(Application application, Context context) {
        if (b == null) {
            c = System.currentTimeMillis();
            a = context;
            b = application;
            f678k = Long.toHexString(new Random().nextLong()) + "G";
        }
    }

    public static void c(boolean z) {
        r = z;
    }

    public static void f(boolean z) {
        t = z;
    }

    public static void a(Application application, Context context, ICommonParams iCommonParams) {
        a(application, context);
        f = new com.apm.insight.nativecrash.b(a, iCommonParams, a());
    }

    public static String a(long j2, CrashType crashType, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append(j2);
        sb.append("_");
        sb.append(crashType.getName());
        sb.append('_');
        sb.append(f());
        sb.append('_');
        sb.append(z ? "oom_" : "normal_");
        sb.append(c);
        sb.append('_');
        sb.append(z2 ? "ignore_" : "normal_");
        sb.append(Long.toHexString(new Random().nextLong()));
        sb.append("G");
        return sb.toString();
    }

    public static void a(String str) {
        d = str;
    }

    public static void a(int i2, String str) {
        if (f676i == null) {
            synchronized (e.class) {
                try {
                    if (f676i == null) {
                        f676i = new ConcurrentHashMap<>();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        f676i.put(Integer.valueOf(i2), str);
    }

    public static void a(boolean z) {
        p = z;
    }
}
