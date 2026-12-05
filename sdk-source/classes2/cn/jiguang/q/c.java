package cn.jiguang.q;

import android.content.Context;
import cn.jpush.android.api.JPushInterface;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private static boolean a = false;
    private static boolean b = false;
    private static boolean c = false;
    private static boolean d = false;
    private static boolean e = false;
    private static boolean f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f251g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f252h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static AtomicInteger f253i = new AtomicInteger(0);

    public static final class a {
        private static final c a = new c();
    }

    private c() {
        a = f();
        b = g();
        c = h();
        d = i();
        e = j();
        f = k();
        f251g = l();
        f252h = m();
    }

    public static c a() {
        return a.a;
    }

    public static boolean b() {
        return (!a || e || b || c || d || f || f251g || f252h) ? false : true;
    }

    public static boolean c() {
        return (!f252h || e || b || c || d || f || f251g || a) ? false : true;
    }

    private static boolean f() {
        int i2;
        boolean z = false;
        try {
            if ((f253i.intValue() & 1) != 0) {
                cn.jiguang.r.f.c("JClientsHelper", "p jpush init");
                return a;
            }
            int iAddAndGet = f253i.addAndGet(1);
            try {
                String str = JPushInterface.PUSH_MESSAGE_PERMISSION_POSTFIX;
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.r.f.a("JClientsHelper", "isPluginJpushSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.r.f.a("JClientsHelper", "isPluginJpushSDK:" + z + ", mPluginInitState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    private static boolean g() {
        int i2;
        boolean z = false;
        try {
            if ((f253i.intValue() & 2) != 0) {
                cn.jiguang.r.f.c("JClientsHelper", "p jmessage init");
                return b;
            }
            int iAddAndGet = f253i.addAndGet(2);
            try {
                Class.forName("cn.jpush.im.android.api.JMessageClient");
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.r.f.a("JClientsHelper", "isPluginJMessageSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.r.f.a("JClientsHelper", "isPluginJMessageSDK:" + z + ", pluginState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    private static boolean h() {
        int i2;
        boolean z = false;
        try {
            if ((f253i.intValue() & 4) != 0) {
                cn.jiguang.r.f.c("JClientsHelper", "p janalytics init");
                return c;
            }
            int iAddAndGet = f253i.addAndGet(4);
            try {
                Class.forName("cn.jiguang.analytics.android.api.JAnalyticsInterface");
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.r.f.a("JClientsHelper", "isPluginJanalyticsSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.r.f.a("JClientsHelper", "isPluginJanalyticsSDK:" + z + ", pluginState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    private static boolean i() {
        int i2;
        boolean z = false;
        try {
            if ((f253i.intValue() & 8) != 0) {
                cn.jiguang.r.f.c("JClientsHelper", "p jshare init");
                return d;
            }
            int iAddAndGet = f253i.addAndGet(8);
            try {
                Class.forName("cn.jiguang.share.android.api.JShareInterface");
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.r.f.a("JClientsHelper", "isPluginJshareSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.r.f.a("JClientsHelper", "isPluginJshareSDK:" + z + ", pluginState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    private static boolean j() {
        int i2;
        boolean z = false;
        try {
            if ((f253i.intValue() & 64) != 0) {
                cn.jiguang.r.f.c("JClientsHelper", "p jverification init");
                return e;
            }
            int iAddAndGet = f253i.addAndGet(64);
            try {
                Class.forName("cn.jiguang.verifysdk.api.JVerificationInterface");
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.r.f.a("JClientsHelper", "isPluginJVerificationSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.r.f.a("JClientsHelper", "isPluginJVerificationSDK:" + z + ", pluginState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    private static boolean k() {
        int i2;
        boolean z = false;
        try {
            if ((f253i.intValue() & 128) != 0) {
                cn.jiguang.r.f.c("JClientsHelper", "p jmlink init");
                return f;
            }
            int iAddAndGet = f253i.addAndGet(128);
            try {
                Class.forName("cn.jiguang.jmlinksdk.core.JMlinkInterfaceImpl");
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.r.f.a("JClientsHelper", "isPluginJMLinkSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.r.f.a("JClientsHelper", "isPluginJMLinkSDK:" + z + ", pluginState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    private static boolean l() {
        int i2;
        boolean z = false;
        try {
            if ((f253i.intValue() & 256) != 0) {
                cn.jiguang.r.f.c("JClientsHelper", "p junion init");
                return f251g;
            }
            int iAddAndGet = f253i.addAndGet(256);
            try {
                Class.forName("cn.jiguang.junion.JUnionInterface");
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.r.f.a("JClientsHelper", "isPluginJUnionSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.r.f.a("JClientsHelper", "isPluginJUnionSDK:" + z + ", pluginState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    private static boolean m() {
        int i2;
        boolean z = false;
        try {
            if ((f253i.intValue() & 2048) != 0) {
                cn.jiguang.r.f.c("JClientsHelper", "p joperate init");
                return f252h;
            }
            int iAddAndGet = f253i.addAndGet(2048);
            try {
                Class.forName("cn.jiguang.joperate.api.JOperateInterface");
                z = true;
            } catch (ClassNotFoundException e2) {
                i2 = iAddAndGet;
                e = e2;
                cn.jiguang.r.f.a("JClientsHelper", "isPluginJOperateSDK:" + e.getMessage());
                iAddAndGet = i2;
            }
            cn.jiguang.r.f.a("JClientsHelper", "isPluginJOperateSDK:" + z + ", pluginState: " + iAddAndGet);
            return z;
        } catch (ClassNotFoundException e3) {
            e = e3;
            i2 = 0;
        }
    }

    public boolean d() {
        return b;
    }

    public boolean e() {
        return a;
    }

    public boolean a(Context context) {
        boolean z = b || a;
        cn.jiguang.r.f.c("JClientsHelper", "isNeedKeepTcpConnect:" + z);
        return z;
    }
}
