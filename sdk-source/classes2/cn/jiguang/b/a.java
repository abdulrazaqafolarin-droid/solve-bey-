package cn.jiguang.b;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import androidx.media3.exoplayer.ExoPlayer;
import cn.jiguang.ar.d;
import cn.jiguang.ar.j;
import cn.jiguang.ar.n;
import cn.jiguang.ar.o;
import cn.jiguang.r.f;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a implements Thread.UncaughtExceptionHandler {
    private static int b = 1048576;
    public volatile boolean a;
    private Thread.UncaughtExceptionHandler c;
    private volatile boolean d;
    private volatile Thread e;
    private final Object f;

    /* JADX INFO: renamed from: cn.jiguang.b.a$a, reason: collision with other inner class name */
    public static final class C0017a {
        private static final a a = new a();
    }

    private a() {
        this.c = null;
        this.d = false;
        this.a = false;
        this.f = new Object();
        this.a = f(d.a(null));
    }

    public static a a() {
        return C0017a.a;
    }

    private String b(Throwable th) {
        String string = th.toString();
        try {
            String[] strArrSplit = string.split(":");
            if (strArrSplit.length <= 1) {
                return string;
            }
            for (int length = strArrSplit.length - 1; length >= 0; length--) {
                if (!strArrSplit[length].endsWith("Exception") && !strArrSplit[length].endsWith("Error")) {
                }
                return strArrSplit[length];
            }
            return string;
        } catch (NullPointerException | PatternSyntaxException unused) {
            return string;
        }
    }

    public static JSONArray c(Context context) {
        return j.b("jpush_uncaughtexception_file");
    }

    public static void d(Context context) {
        j.d("jpush_uncaughtexception_file");
    }

    private static boolean f(Context context) {
        try {
            return context.getSharedPreferences("cn.jiguang.crash", 0).getBoolean("KEY_IS_INIT", false);
        } catch (Throwable unused) {
            return false;
        }
    }

    public void e(Context context) {
        if (context == null) {
            f.i("JPushCrashHandler", "Action - reportCrashLog context is null");
            return;
        }
        if (cn.jiguang.d.b.a(context)) {
            if (cn.jiguang.e.j.a(context)) {
                f.c("JPushCrashHandler", "push unregistered, skip report history crash log");
                return;
            }
            try {
                cn.jiguang.aq.d.a("FUTURE_TASK", new b());
            } catch (Throwable th) {
                f.l("JPushCrashHandler", "report crash e:" + th);
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (this.e == Thread.currentThread()) {
            f.m("JPushCrashHandler", "reentrant dispatch, break handler loop");
            return;
        }
        this.e = Thread.currentThread();
        try {
            a(thread, th);
        } finally {
            this.e = null;
        }
    }

    private JSONArray a(Context context, Throwable th) {
        String strE = j.e("jpush_uncaughtexception_file");
        JSONArray jSONArray = null;
        int length = 0;
        if (!TextUtils.isEmpty(strE)) {
            try {
                JSONArray jSONArray2 = new JSONArray(strE);
                try {
                    length = strE.length();
                } catch (JSONException unused) {
                }
                jSONArray = jSONArray2;
            } catch (JSONException unused2) {
            }
        }
        return a(context, jSONArray, length, th);
    }

    private boolean c() {
        String str;
        if (this.a) {
            Context contextA = d.a(null);
            if (contextA == null || !cn.jiguang.e.j.a(contextA)) {
                return true;
            }
            str = "push unregistered, disable crash report";
        } else {
            str = "disable crash report";
        }
        f.a("JPushCrashHandler", str);
        return false;
    }

    public synchronized void b() {
        if (Thread.getDefaultUncaughtExceptionHandler() == this) {
            return;
        }
        if (this.d) {
            return;
        }
        this.c = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.d = true;
    }

    private JSONArray a(Context context, JSONArray jSONArray, int i2, Throwable th) {
        JSONObject jSONObjectOptJSONObject;
        long jCurrentTimeMillis = System.currentTimeMillis() + cn.jiguang.d.b.c(context);
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        int i3 = 0;
        while (true) {
            try {
                if (i3 >= jSONArray.length()) {
                    jSONObjectOptJSONObject = null;
                    break;
                }
                jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null && string.equals(jSONObjectOptJSONObject.getString("stacktrace"))) {
                    jSONObjectOptJSONObject.put("count", jSONObjectOptJSONObject.getInt("count") + 1);
                    jSONObjectOptJSONObject.put("crashtime", jCurrentTimeMillis);
                    break;
                }
                i3++;
            } catch (Throwable unused) {
            }
        }
        if (jSONObjectOptJSONObject == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("crashtime", jCurrentTimeMillis);
            jSONObject.put("stacktrace", string);
            jSONObject.put("message", b(th));
            jSONObject.put("count", 1);
            jSONObject.put("networktype", n.c(context));
            PackageInfo packageInfoA = o.a(context, 1);
            if (packageInfoA != null) {
                String str = packageInfoA.versionName;
                if (str == null) {
                    str = "null";
                }
                String str2 = packageInfoA.versionCode + "";
                jSONObject.put("versionname", str);
                jSONObject.put("versioncode", str2);
            }
            if (i2 + jSONObject.toString().length() < b) {
                jSONArray.put(jSONObject);
            } else {
                long j2 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i5);
                    if (jSONObjectOptJSONObject2 != null) {
                        long jOptLong = jSONObjectOptJSONObject2.optLong("crashtime");
                        if (j2 == -1 || jOptLong < j2) {
                            i4 = i5;
                            j2 = jOptLong;
                        }
                    }
                }
                jSONArray.put(i4, jSONObject);
            }
        }
        return jSONArray;
    }

    public void b(Context context) {
        if (this.a) {
            f.c("JPushCrashHandler", "stop caughtException");
            this.a = false;
            a(d.a(context), this.a);
        }
    }

    public final void a(long j2) {
        synchronized (this.f) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (j2 < 0) {
                    throw new IllegalArgumentException("timeout value is negative");
                }
                if (j2 == 0) {
                    while (cn.jiguang.aq.d.b("FUTURE_TASK")) {
                        this.f.wait(0L);
                    }
                } else {
                    long jCurrentTimeMillis2 = 0;
                    while (cn.jiguang.aq.d.b("FUTURE_TASK")) {
                        long j3 = j2 - jCurrentTimeMillis2;
                        if (j3 <= 0) {
                            break;
                        }
                        this.f.wait(j3);
                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(Context context) {
        if (this.a) {
            return;
        }
        this.a = true;
        f.c("JPushCrashHandler", "init caughtException");
        a(d.a(context), this.a);
    }

    private static void a(Context context, boolean z) {
        try {
            context.getSharedPreferences("cn.jiguang.crash", 0).edit().putBoolean("KEY_IS_INIT", z).apply();
        } catch (Throwable unused) {
        }
    }

    private void a(Thread thread, Throwable th) {
        if (c()) {
            f.a("JPushCrashHandler", "enable crash report");
            a(th);
            try {
                cn.jiguang.aq.d.a("FUTURE_TASK", new b());
                a(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            } catch (Throwable th2) {
                f.l("JPushCrashHandler", "report crash e:" + th2);
            }
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.c;
        if (uncaughtExceptionHandler == this || uncaughtExceptionHandler == null) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    private void a(Throwable th) {
        if (c()) {
            Context contextA = d.a(null);
            if (contextA != null) {
                j.a("jpush_uncaughtexception_file", a(contextA, th));
            } else {
                f.l("JPushCrashHandler", "handleException failed: context is null");
            }
        }
    }
}
