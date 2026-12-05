package cn.jiguang.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class j {
    private static volatile Boolean a;

    private j() {
    }

    public static void a(boolean z) {
        a = Boolean.valueOf(z);
        cn.jiguang.r.f.c("PushRegisterStateStore", "update in memory, unregistered=" + z);
    }

    private static boolean b(Context context) {
        Context contextD = d(context);
        if (contextD == null) {
            return false;
        }
        try {
            return e(contextD).getBoolean("is_push_unregistered", false);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("PushRegisterStateStore", "read unregistered failed, " + th.getMessage());
            return false;
        }
    }

    private static boolean c(Context context) {
        try {
            return cn.jiguang.q.d.b(context);
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Context d(Context context) {
        if (context == null) {
            return cn.jiguang.ar.d.a();
        }
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    private static SharedPreferences e(Context context) {
        return context.getSharedPreferences("cn.jpush.android.push_register", 0);
    }

    public static boolean a(Context context) {
        boolean zBooleanValue;
        Boolean bool = a;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (j.class) {
            try {
                if (a == null) {
                    a = Boolean.valueOf(b(context));
                }
                zBooleanValue = a.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    private static boolean a(Context context, String str) {
        if (context == null) {
            return false;
        }
        if (c(context)) {
            return true;
        }
        Throwable th = new Throwable();
        cn.jiguang.r.f.m("PushRegisterStateStore", ("push register state write violation, op=" + str + ", cur process is not owner") + "\n" + Log.getStackTraceString(th));
        StringBuilder sb = new StringBuilder();
        sb.append("pushregister_");
        sb.append(str);
        cn.jiguang.u.b.a(context, sb.toString(), th);
        return false;
    }

    public static boolean a(Context context, boolean z) {
        Context contextD = d(context);
        if (!a(contextD, "setUnregistered")) {
            return false;
        }
        try {
            boolean zCommit = e(contextD).edit().putBoolean("is_push_unregistered", z).commit();
            a = Boolean.valueOf(z);
            cn.jiguang.r.f.c("PushRegisterStateStore", "set unregistered=" + z + ", commit=" + zCommit);
            return zCommit;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("PushRegisterStateStore", "set unregistered failed, " + th.getMessage());
            return false;
        }
    }
}
