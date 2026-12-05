package cn.jiguang.ah;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.af.i;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.r.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {

    /* JADX INFO: renamed from: cn.jiguang.ah.a$a, reason: collision with other inner class name */
    public static class C0013a {
        private static long a;

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized void c(Context context) {
            if (cn.jiguang.ar.a.b(context)) {
                if (a == 0) {
                    a = JCoreManager.getStartId(context);
                    b(context, d(context) + 1);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized int d(Context context) {
            return ((Integer) l.a(context, g.H())).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized void b(Context context, int i2) {
            f.c("ColdStartMonitorManager", "setColdStartCount:" + i2);
            l.a(context, (g<?>[]) new g[]{g.H().a(Integer.valueOf(i2))});
        }
    }

    public static class b {
        private static long a = 0;
        private static long b = 0;
        private static boolean c = false;
        private static long d;

        public static long a() {
            return d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized void d(Context context) {
            if (cn.jiguang.ar.a.b(context)) {
                return;
            }
            if (b == 0) {
                b = JCoreManager.getStartId(context);
                d = System.currentTimeMillis();
                c(context, e(context) + 1);
                c = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized int e(Context context) {
            return ((Integer) l.a(context, g.I())).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized int f(Context context) {
            return ((Integer) l.a(context, g.J())).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized void c(Context context, int i2) {
            f.c("ColdStartMonitorManager", "setSubProcessColdStartCount:" + i2);
            l.a(context, (g<?>[]) new g[]{g.I().a(Integer.valueOf(i2))});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized void d(Context context, int i2) {
            f.c("ColdStartMonitorManager", "setSubProcessColdStartTotalDecrementCount:" + i2);
            l.a(context, (g<?>[]) new g[]{g.J().a(Integer.valueOf(i2))});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized void b(Context context, Bundle bundle) {
            try {
                if (cn.jiguang.ar.a.b(context)) {
                    return;
                }
                d(context);
                long j2 = bundle.getLong("jg_time_start_id", 0L);
                if (j2 <= 0) {
                    return;
                }
                if (a == 0) {
                    a = ((Long) l.a(context, g.K())).longValue();
                }
                if (a != j2) {
                    a = j2;
                    l.a(context, (g<?>[]) new g[]{g.K().a(Long.valueOf(j2))});
                    if (b != 0 && !c) {
                        c = true;
                        d(context, f(context) + 1);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(final Context context, final long j2, final long j3) {
        cn.jiguang.aq.d.a("FUTURE_TASK", new Runnable() { // from class: cn.jiguang.ah.a.1
            private int a() {
                int i2;
                int iD = C0013a.d(context);
                int iE = b.e(context);
                int iF = b.f(context);
                int i3 = (iD + iE) - iF;
                f.c("ColdStartMonitorManager", "coldStartMainCount: " + iD + ", subProcessColdStartCount: " + iE + ", subProcessColdStartTotalDecrementCount: " + iF + ", finalCount: " + i3);
                if (b.a() - j2 >= j3) {
                    i3--;
                    StringBuilder sb = new StringBuilder();
                    sb.append("setCount: ");
                    i2 = 1;
                    sb.append(1);
                    sb.append(", count: ");
                    sb.append(i3);
                    f.c("ColdStartMonitorManager", sb.toString());
                } else {
                    i2 = 0;
                }
                C0013a.b(context, i2);
                b.c(context, i2);
                b.d(context, i2);
                return i3;
            }

            @Override // java.lang.Runnable
            public void run() {
                int iA = a();
                cn.jiguang.aj.a aVar = new cn.jiguang.aj.a(context);
                aVar.a(iA);
                JSONObject jSONObjectB = aVar.b();
                f.c("ColdStartMonitorManager", "Reporting cold boot app monitor: " + jSONObjectB.toString());
                cn.jiguang.v.b.a(context, jSONObjectB, "sdk_moniter");
            }
        });
    }

    public static void a(Context context, Bundle bundle) {
        if (i.a()) {
            C0013a.c(context);
            b.d(context);
            b.b(context, bundle);
        }
    }
}
