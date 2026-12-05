package cn.jiguang.ae;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import cn.jiguang.ar.o;
import cn.jiguang.r.f;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private static volatile a t;
    private static final Object u = new Object();
    private static String v;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f23g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f24h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f25i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f26j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f27k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    private transient AtomicBoolean s = new AtomicBoolean(false);

    private a(Context context) {
        c(context);
    }

    public static a a(Context context) {
        if (t == null) {
            synchronized (u) {
                try {
                    if (t == null) {
                        t = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return t;
    }

    public static void b(Context context) {
        synchronized (u) {
            try {
                if (t == null) {
                    return;
                }
                t = null;
                a(context);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void c(Context context) {
        if (this.s.get() || context == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(a(cn.jiguang.ar.a.a().v(context)));
        sb.append(",");
        int i2 = Build.VERSION.SDK_INT;
        sb.append(i2);
        this.b = sb.toString();
        this.c = cn.jiguang.ar.a.a().q(context);
        this.d = cn.jiguang.f.b.a.a(context).c();
        f.c("DeviceInfo", "baseBandVer:" + this.d);
        this.l = cn.jiguang.ar.a.a().t(context);
        this.n = cn.jiguang.ar.a.a().r(context);
        this.f24h = cn.jiguang.f.b.a.a(context).e();
        f.c("DeviceInfo", "resolution:" + this.f24h);
        this.f25i = cn.jiguang.f.b.a.a(context).d();
        f.c("DeviceInfo", "androidId:" + this.f25i);
        this.f26j = " ";
        this.e = a(Build.DEVICE);
        this.f27k = a(cn.jiguang.ar.a.a().m(context));
        this.m = a(cn.jiguang.ar.a.a().n(context));
        this.a = d(context);
        this.f = cn.jiguang.d.a.h(context);
        this.f23g = cn.jiguang.ar.a.d(context) ? 1 : 0;
        this.o = cn.jiguang.ar.a.a().d(context, "");
        this.p = cn.jiguang.ar.a.a().c(context, "");
        this.q = i2 + "";
        this.r = context.getApplicationInfo().targetSdkVersion + "";
        this.s.set(true);
    }

    private static String d(Context context) {
        if (v == null) {
            try {
                PackageInfo packageInfoA = o.a(context, 0);
                if (packageInfoA != null) {
                    String str = packageInfoA.versionName;
                    byte[] bytes = str.getBytes("UTF-8");
                    if (bytes.length > 30) {
                        str = new String(bytes, 0, 30);
                    }
                    v = str;
                } else {
                    f.d("DeviceInfo", "NO versionName defined in manifest.");
                }
            } catch (Throwable unused) {
                f.d("DeviceInfo", "NO versionName defined in manifest.");
            }
        }
        String str2 = v;
        return str2 == null ? "" : str2;
    }

    private String a(String str) {
        if (str != null) {
            return str.trim();
        }
        return null;
    }
}
