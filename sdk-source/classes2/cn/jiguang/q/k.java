package cn.jiguang.q;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.ar.u;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class k {
    public static String a = "reg_finger_helper";
    public static volatile boolean b = false;
    private static long c = 86400000;
    private static Integer d;

    public static int a(Context context) {
        if (d == null) {
            d = (Integer) cn.jiguang.e.l.a(context, cn.jiguang.e.g.Y());
        }
        return d.intValue();
    }

    public static void b(Context context) {
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.Y().a(0)});
        d = 0;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00bf A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:3:0x0003, B:5:0x0035, B:10:0x003d, B:12:0x009a, B:15:0x009f, B:17:0x00a5, B:18:0x00b5, B:20:0x00bb, B:22:0x00bf, B:24:0x00c5, B:28:0x00cb), top: B:32:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c5 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:3:0x0003, B:5:0x0035, B:10:0x003d, B:12:0x009a, B:15:0x009f, B:17:0x00a5, B:18:0x00b5, B:20:0x00bb, B:22:0x00bf, B:24:0x00c5, B:28:0x00cb), top: B:32:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00c9  */
    public static boolean c(Context context) {
        try {
            boolean zA = h.a();
            cn.jiguang.r.f.c("RegFingerHelper", "regFinger is:" + zA);
            cn.jiguang.r.f.c("RegFingerHelper", "regFinger reRegister:" + b);
            if (zA || b) {
                String str = (String) cn.jiguang.e.l.a(context, cn.jiguang.e.g.X());
                String strK = u.k(cn.jiguang.ar.a.a().o(context) + cn.jiguang.ar.a.a().p(context));
                cn.jiguang.r.f.c("RegFingerHelper", "regFinger oldRule:" + str);
                cn.jiguang.r.f.c("RegFingerHelper", "regFinger newRule:" + strK);
                if (!TextUtils.isEmpty(str) || b) {
                    if (!TextUtils.isEmpty(strK)) {
                        if (str.equals(strK)) {
                            if (b) {
                            }
                        }
                        b = false;
                        cn.jiguang.r.f.c("RegFingerHelper", "regFinger is re");
                        cn.jiguang.e.e.a(context, true);
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.Y().a(1)});
                        d = 1;
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.X().a(strK)});
                        cn.jiguang.h.b.a(context);
                        cn.jiguang.ar.a.b();
                        cn.jiguang.ar.j.d("bal.catch");
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.b().a((String) null)});
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.av().a((String) null)});
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aw().a((String) null)});
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aL().a((String) null)});
                        cn.jiguang.ae.a.b(context);
                        return true;
                    }
                    if (b) {
                        if (str.equals(strK)) {
                            if (b) {
                            }
                        }
                        b = false;
                        cn.jiguang.r.f.c("RegFingerHelper", "regFinger is re");
                        cn.jiguang.e.e.a(context, true);
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.Y().a(1)});
                        d = 1;
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.X().a(strK)});
                        cn.jiguang.h.b.a(context);
                        cn.jiguang.ar.a.b();
                        cn.jiguang.ar.j.d("bal.catch");
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.b().a((String) null)});
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.av().a((String) null)});
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aw().a((String) null)});
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aL().a((String) null)});
                        cn.jiguang.ae.a.b(context);
                        return true;
                    }
                } else if (!TextUtils.isEmpty(strK)) {
                    cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.X().a(strK)});
                }
            }
            return false;
        } catch (Throwable th) {
            cn.jiguang.r.f.l("RegFingerHelper", "reg Fail: " + th);
            return false;
        }
    }
}
