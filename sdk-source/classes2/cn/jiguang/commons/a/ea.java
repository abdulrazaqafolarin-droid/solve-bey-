package cn.jiguang.commons.a;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import cn.jiguang.internal.JNAction;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ea {
    public static String a = "k8RsLDsfrhra3ptacv/mSokLviweNEGDkpOAXYkRtDwirZh3S9d9O7PPm8ZRSUw6NOijX7m6ddbnrt0nYIdh/1bSGTfaZxEUFVJuAk/NSlzRFn0fYjc/iZBi2TJF6ZO1cqcNysD1BUk8pD1RrUBOxCLriDAmBCpJb8YudPaWgH31unO9y7tNCEAtzyZVYqLqflwQxCBt2ZYo3psERm5yOy+vXxLaq6HmXCl/lE8ZOAOFNkPXUA";
    private static final AtomicBoolean b = new AtomicBoolean(false);
    private static final AtomicLong c = new AtomicLong(Long.MIN_VALUE);
    private static final Object d = new Object();
    private static volatile boolean e = false;
    private static volatile Method f = null;

    public static void a() {
        b(false);
    }

    public static void b() {
        b(true);
    }

    public static void c() {
        int i2;
        ec ecVarB = ec.b();
        AtomicBoolean atomicBoolean = b;
        if (atomicBoolean.get()) {
            long jF = be.a().f();
            if (jF > 0) {
                AtomicLong atomicLong = c;
                if (jF == atomicLong.get()) {
                    return;
                }
                synchronized (d) {
                    try {
                        long jF2 = be.a().f();
                        if (atomicBoolean.get() && jF2 > 0 && jF2 != atomicLong.get()) {
                            long j2 = atomicLong.get();
                            if (j2 == Long.MIN_VALUE) {
                                i2 = 3110;
                            } else {
                                i2 = j2 <= 0 ? 3111 : 3112;
                            }
                            ecVarB.k(i2);
                            ecVarB.k(Integer.valueOf(h() ? 3113 : 3114));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public static String d() {
        try {
            return !b.get() ? "" : JNAction.v();
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean e() {
        try {
            return JNAction.class.getField("isNativeLibraryLoaded").getBoolean(null);
        } catch (NoSuchFieldException unused) {
            di.a("JSM", "l f nf");
            return false;
        } catch (Throwable th) {
            di.e("JSM", "g ls e: " + th.getMessage());
            return false;
        }
    }

    private static void f() {
        Context contextA = gy.a();
        if (contextA == null) {
            di.d("JSM", "mi ctx n");
            return;
        }
        try {
            JNAction.class.getMethod("mi", Integer.TYPE, Object.class).invoke(null, 0, contextA);
            di.a("JSM", "mi ok");
        } catch (Throwable th) {
            di.e("JSM", "mi f: " + th.getMessage());
        }
    }

    private static boolean g() {
        boolean zH;
        synchronized (d) {
            zH = h();
        }
        return zH;
    }

    private static boolean h() {
        int i2;
        ec ecVarB = ec.b();
        try {
            be.a();
            String strJ = be.j();
            int i3 = an.a().b() ? 2 : 1;
            if (!b.get()) {
                di.a("JSM", "no load");
                ecVarB.k(3061);
                return false;
            }
            try {
                long jF = be.a().f();
                boolean zB = ib.a().b("uid");
                AtomicLong atomicLong = c;
                if (jF == atomicLong.get()) {
                    di.a("JSM", "i uid same");
                    return true;
                }
                if (jF > 0) {
                    i2 = 3103;
                } else {
                    i2 = !zB ? 3101 : 3102;
                }
                ecVarB.k(i2);
                try {
                    JNAction.i(strJ, jF, i3);
                    atomicLong.set(jF);
                    ecVarB.k(3060);
                    return true;
                } catch (Throwable th) {
                    ecVarB.k(3123);
                    ecVarB.k(3062);
                    di.e("JSM", "i n e: " + th.getMessage());
                    return false;
                }
            } catch (Throwable th2) {
                ecVarB.k(3122);
                ecVarB.k(3062);
                di.e("JSM", "i uid e: " + th2.getMessage());
                return false;
            }
        } catch (Throwable th3) {
            ecVarB.k(3062);
            di.e("JSM", "i e: " + th3.getMessage());
            return false;
        }
    }

    public static void a(String str, long j2, int i2, String str2) {
        if (dz.c() || i2 == 168) {
            try {
                if (b.get()) {
                    di.a("JSM", "code=" + i2 + " config=" + str2);
                    JNAction.s(str, j2, i2, str2);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static void b(boolean z) {
        try {
            ec.b().k(3052);
            boolean zD = dz.d();
            StringBuilder sb = new StringBuilder("l req,t=");
            sb.append(z ? "m" : CmcdData.Factory.STREAMING_FORMAT_SS);
            sb.append(",m=");
            sb.append(zD ? "dy" : CmcdConfiguration.KEY_STREAM_TYPE);
            di.a("JSM", sb.toString());
            if (zD) {
                di.a("JSM", "dy l");
                dy.a.a(dt.f117g, z);
            } else {
                di.a("JSM", "st l");
                a(z);
            }
        } catch (Throwable th) {
            ec.b().k(3063);
            di.e("JSM", "l so e: " + th.getMessage());
        }
    }

    private static void a(boolean z, String str, int i2, int i3) {
        ec ecVarB = ec.b();
        if (!z) {
            i2 = i3;
        }
        ecVarB.k(Integer.valueOf(i2));
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" l ");
        sb.append(z ? "ok" : "f");
        di.a("JSM", sb.toString());
    }

    private static boolean a(String str, Throwable th) {
        ec.b().k(3059);
        di.e("JSM", str + " l e: " + th.getMessage());
        return b.get();
    }

    public static boolean a(String str, boolean z) {
        try {
            boolean zA = a("loadPath", (Class<?>[]) new Class[]{String.class}, new Object[]{str}, "loadPath");
            a(zA, "dy", 3053, 3054);
            return a(zA, z);
        } catch (Throwable th) {
            return a("dy", th);
        }
    }

    private static boolean a(String str, Class<?>[] clsArr, Object[] objArr, String str2) {
        StringBuilder sb;
        String str3;
        try {
            Object objInvoke = JNAction.class.getMethod(str, clsArr).invoke(null, objArr);
            return (objInvoke == null || !(objInvoke instanceof Boolean)) ? e() : ((Boolean) objInvoke).booleanValue();
        } catch (NoSuchMethodException e2) {
            e = e2;
            sb = new StringBuilder();
            sb.append(str2);
            str3 = " m nf: ";
            sb.append(str3);
            sb.append(e.getMessage());
            di.e("JSM", sb.toString());
            return false;
        } catch (UnsatisfiedLinkError e3) {
            e = e3;
            sb = new StringBuilder();
            sb.append(str2);
            str3 = " so e: ";
            sb.append(str3);
            sb.append(e.getMessage());
            di.e("JSM", sb.toString());
            return false;
        } catch (Throwable th) {
            e = th;
            sb = new StringBuilder();
            sb.append(str2);
            str3 = " e: ";
            sb.append(str3);
            sb.append(e.getMessage());
            di.e("JSM", sb.toString());
            return false;
        }
    }

    public static boolean a(boolean z) {
        try {
            boolean zA = a("load", (Class<?>[]) new Class[0], new Object[0], "load");
            a(zA, CmcdConfiguration.KEY_STREAM_TYPE, 3057, 3058);
            return a(zA, z);
        } catch (Throwable th) {
            return a(CmcdConfiguration.KEY_STREAM_TYPE, th);
        }
    }

    private static boolean a(boolean z, boolean z2) {
        if (z) {
            b.set(true);
        }
        if (!b.get()) {
            return false;
        }
        if (z2) {
            f();
        } else {
            g();
        }
        return true;
    }
}
