package cn.jiguang.ap;

import android.content.Context;
import android.content.SharedPreferences;
import java.security.SecureRandom;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class e {
    private static SharedPreferences a;

    private static long a(long j2) {
        return (j2 + (j2 % 2 == 0 ? 1L : 2L)) % 32767;
    }

    public static synchronized long b(Context context) {
        long jA;
        jA = a(context, -1L);
        if (jA == -1) {
            jA = a(Math.abs(new SecureRandom().nextInt(32767)));
            c(context).edit().putLong("next_rid", jA).apply();
        }
        return jA;
    }

    private static SharedPreferences c(Context context) {
        if (a == null) {
            a(context);
        }
        return a;
    }

    private static long a(Context context, long j2) {
        long j3 = c(context).getLong("next_rid", j2);
        if (j3 == j2) {
            return j3;
        }
        long jA = a(j3);
        c(context).edit().putLong("next_rid", jA).apply();
        return jA;
    }

    public static void a(Context context) {
        a = context.getSharedPreferences("cn.jpush.preferences.support.rid", 0);
    }
}
