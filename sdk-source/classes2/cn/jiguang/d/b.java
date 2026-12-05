package cn.jiguang.d;

import android.content.Context;
import cn.jiguang.e.e;
import cn.jiguang.e.g;
import cn.jiguang.e.l;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private static volatile Long a;
    private static volatile Long b;

    public static long a(Context context, long j2) {
        return (j2 + c(context)) / 1000;
    }

    public static long b(Context context) {
        return a(context, System.currentTimeMillis());
    }

    public static long c(Context context) {
        if (a != null && b != null) {
            return a.longValue() - b.longValue();
        }
        Long l = (Long) l.a(context, g.T());
        long jLongValue = l.longValue();
        Long l2 = (Long) l.a(context, g.U());
        long jLongValue2 = l2.longValue();
        if (jLongValue == 0 || jLongValue2 == 0) {
            return 0L;
        }
        a = l2;
        b = l;
        return jLongValue2 - jLongValue;
    }

    public static boolean a(Context context) {
        return e.f(context);
    }

    public static void b(Context context, long j2) {
        if (j2 > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            a = Long.valueOf(j2);
            b = Long.valueOf(jCurrentTimeMillis);
            l.a(context, (g<?>[]) new g[]{g.U().a(Long.valueOf(j2)), g.T().a(Long.valueOf(jCurrentTimeMillis))});
        }
    }
}
