package cn.jiguang.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import cn.jiguang.ar.s;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class a {
    public static String a(Context context) {
        Context contextE = e(context);
        if (contextE == null) {
            return "";
        }
        String string = f(contextE).getString("appkey_n", "");
        if (!TextUtils.isEmpty(string)) {
            String strB = s.b(string, cn.jiguang.a.a.f4j);
            return strB == null ? "" : strB;
        }
        String strC = c(contextE);
        if (!TextUtils.isEmpty(strC) && d(contextE)) {
            b(contextE, strC);
        }
        return strC;
    }

    private static void b(Context context) {
        try {
            l.a(context, (g<?>[]) new g[]{g.at().a((String) null), g.au().a((String) null)});
            cn.jiguang.r.f.c("AppKeyStore", "legacy appkey sp cleared after migration");
        } catch (Throwable th) {
            cn.jiguang.r.f.i("AppKeyStore", "clear legacy appkey sp failed, " + th.getMessage());
        }
    }

    private static String c(Context context) {
        try {
            String str = (String) l.a(context, g.at());
            if (!TextUtils.isEmpty(str)) {
                String strB = s.b(str, cn.jiguang.a.a.f4j);
                if (!TextUtils.isEmpty(strB)) {
                    return strB;
                }
            }
            String str2 = (String) l.a(context, g.au());
            return str2 == null ? "" : str2;
        } catch (Throwable th) {
            cn.jiguang.r.f.j("AppKeyStore", "read legacy appkey failed: " + th.getMessage());
            return "";
        }
    }

    private static boolean d(Context context) {
        try {
            return cn.jiguang.q.d.b(context);
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Context e(Context context) {
        if (context == null) {
            return cn.jiguang.ar.d.a();
        }
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    private static SharedPreferences f(Context context) {
        return context.getSharedPreferences("cn.jiguang.cache.appkey_", 0);
    }

    public static boolean a(Context context, String str) {
        Context contextE = e(context);
        if (c(contextE, "set")) {
            return f(contextE).edit().putString("appkey_n", TextUtils.isEmpty(str) ? "" : s.a(str, cn.jiguang.a.a.f4j)).commit();
        }
        return false;
    }

    private static void b(Context context, String str) {
        boolean zA = a(context, str);
        cn.jiguang.r.f.c("AppKeyStore", "migrate legacy appkey, ok=" + zA);
        if (zA) {
            b(context);
        }
    }

    private static boolean c(Context context, String str) {
        if (context == null) {
            return false;
        }
        if (d(context)) {
            return true;
        }
        Throwable th = new Throwable();
        cn.jiguang.r.f.m("AppKeyStore", ("appkey write violation, op=" + str + ", cur process is not owner") + "\n" + Log.getStackTraceString(th));
        StringBuilder sb = new StringBuilder();
        sb.append("appkey_");
        sb.append(str);
        cn.jiguang.u.b.a(context, sb.toString(), th);
        return false;
    }
}
