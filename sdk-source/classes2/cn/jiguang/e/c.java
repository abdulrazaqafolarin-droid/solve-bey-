package cn.jiguang.e;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.work.WorkRequest;
import cn.jiguang.ar.s;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class c {
    private static volatile long a = 5000;
    private static volatile h d;
    private static volatile i<b> e;
    private static final long[] b = {DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, 120000};
    private static final Object c = new Object();
    private static volatile boolean f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ThreadLocal<String[]> f201g = new ThreadLocal<>();

    public static final class a {
        boolean a;
        b b;
        String c;
        String d;
        long e = -1;
    }

    public static final class b {
        public final int a;
        public final long b;
        public final String c;
        public final String d;
        public final long e;
        public final String f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f202g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f203h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f204i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f205j;

        public b(int i2, long j2, String str, String str2, long j3, String str3, long j4, String str4, long j5, long j6) {
            this.a = i2;
            this.b = j2;
            this.c = str;
            this.d = str2;
            this.e = j3;
            this.f = str3;
            this.f202g = j4;
            this.f203h = str4;
            this.f204i = j5;
            this.f205j = j6;
        }

        public static b a() {
            return new b(1, 0L, "", "", 0L, "", 0L, "", 0L, 0L);
        }
    }

    private c() {
    }

    private static long a(String str, long j2) {
        try {
            return TextUtils.isEmpty(str) ? j2 : Long.parseLong(str);
        } catch (Throwable unused) {
            return j2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static b b(byte[] bArr) {
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr, "UTF-8"));
            long j2 = jSONObject.getLong("g");
            if (j2 <= 0) {
                cn.jiguang.r.f.i("IdentityFileProbe", "decode reject, bad gen=" + j2);
                a(bArr, "gen=" + j2);
                return null;
            }
            int i2 = jSONObject.getInt(CmcdConfiguration.KEY_STREAM_TYPE);
            if (i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
                cn.jiguang.r.f.i("IdentityFileProbe", "decode reject, bad state=" + i2);
                a(bArr, "state=" + i2);
                return null;
            }
            long jA = a(b(jSONObject.optString("uid", "")), 0L);
            String strB = b(jSONObject.optString("pwd", ""));
            String strB2 = b(jSONObject.optString("rid", ""));
            long jOptLong = jSONObject.optLong("rt", 0L);
            String strB3 = b(jSONObject.optString("did", ""));
            if (i2 != 3 || (jA > 0 && !TextUtils.isEmpty(strB) && !TextUtils.isEmpty(strB2))) {
                return new b(i2, jA, strB, strB2, jOptLong, strB3, j2, jSONObject.optString("event_id", ""), jSONObject.optLong("event_time_ms", 0L), jSONObject.optLong("sp_ver", 0L));
            }
            cn.jiguang.r.f.i("IdentityFileProbe", "decode reject, READY without valid credential");
            a(bArr, "cred");
            return null;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityFileProbe", "decode failed, " + th.getMessage());
            a(bArr, th.toString());
            return null;
        }
    }

    private static b c() {
        b bVarA = e == null ? null : e.a();
        return bVarA != null ? bVarA : b.a();
    }

    private static Context d(Context context) {
        if (context == null) {
            return cn.jiguang.ar.d.a();
        }
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    private static boolean e(Context context) {
        try {
            return cn.jiguang.q.d.b(context);
        } catch (Throwable unused) {
            return false;
        }
    }

    private static long f(Context context) {
        try {
            return g(context).d();
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h g(Context context) {
        i(context);
        return d;
    }

    private static i<b> h(Context context) {
        i(context);
        return e;
    }

    private static void i(Context context) {
        if (e != null) {
            return;
        }
        synchronized (c.class) {
            try {
                if (e != null) {
                    return;
                }
                final Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                }
                h hVar = new h(h.a(context, "jcore_sp_diag_v1"), "identity_file_v1", new h.a() { // from class: cn.jiguang.e.c.2
                    @Override // cn.jiguang.e.h.a
                    public void a(String str, String str2, long j2, String str3) {
                        c.b(applicationContext, "identity_file_v1", str, str2, j2, str3);
                    }
                });
                d = hVar;
                e = new i<>(hVar, new i.a<b>() { // from class: cn.jiguang.e.c.3
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static a a(Context context) {
        a aVar = new a();
        aVar.a = true;
        String[] strArr = new String[2];
        ThreadLocal<String[]> threadLocal = f201g;
        threadLocal.set(strArr);
        try {
            h hVarG = g(d(context));
            boolean zC = hVarG.c();
            aVar.a = zC;
            if (!zC) {
                threadLocal.remove();
                return aVar;
            }
            aVar.e = hVarG.d();
            byte[] bArrB = hVarG.b();
            b bVarB = bArrB != null ? b(bArrB) : null;
            aVar.b = bVarB;
            if (bVarB == null) {
                String str = strArr[0];
                if (str == null) {
                    str = bArrB == null ? "frame" : "decode";
                }
                aVar.c = str;
                aVar.d = strArr[1];
            }
            threadLocal.remove();
        } catch (Throwable th) {
            try {
                aVar.c = "thrown";
                aVar.d = th.toString();
            } finally {
                f201g.remove();
            }
        }
        return aVar;
    }

    private static void c(Context context) {
        if (f) {
            return;
        }
        if (e == null || e.a() == null) {
            try {
                byte[] bArrB = g(context).b();
                b bVarB = bArrB != null ? b(bArrB) : null;
                if (bVarB != null) {
                    b(context, bVarB);
                    f = true;
                } else if (g(context).c()) {
                    cn.jiguang.r.f.j("IdentityFileProbe", "owner load: file exists but unreadable, identity will be rebuilt");
                    b(context, "identity_file_v1", "load", "rebuild", g(context).d(), bArrB == null ? "frame" : "decode");
                }
            } catch (Throwable th) {
                cn.jiguang.r.f.i("IdentityFileProbe", "owner load failed, " + th.getMessage());
            }
        }
    }

    private static b a(b bVar) {
        return bVar.a != 3 ? bVar : new b(2, bVar.b, bVar.c, bVar.d, bVar.e, bVar.f, bVar.f202g, bVar.f203h, bVar.f204i, bVar.f205j);
    }

    private static void c(Context context, final b bVar, final int i2) {
        if (i2 >= 3) {
            cn.jiguang.r.f.i("IdentityFileProbe", "identity persist retry exhausted, gen=" + bVar.f202g);
            b(context, "identity_file_v1", "publish", "retry", f(context), "gen=" + bVar.f202g + ", max=3");
            return;
        }
        final Context contextD = d(context);
        long[] jArr = b;
        long j2 = jArr[Math.min(i2, jArr.length - 1)];
        cn.jiguang.r.f.i("IdentityFileProbe", "identity persist failed, retry in " + j2 + "ms");
        cn.jiguang.aq.d.a("DELAY_TASK", new Runnable() { // from class: cn.jiguang.e.c.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.c) {
                    b bVarB = null;
                    b bVar2 = c.e == null ? null : (b) c.e.a();
                    if (bVar2 != null) {
                        long j3 = bVar2.f202g;
                        b bVar3 = bVar;
                        if (j3 > bVar3.f202g) {
                            d.a(contextD, bVar3, i2 + 1, false, "superseded", "cache gen=" + bVar2.f202g);
                            return;
                        }
                    }
                    try {
                        byte[] bArrB = c.g(contextD).b();
                        if (bArrB != null) {
                            bVarB = c.b(bArrB);
                        }
                    } catch (Throwable unused) {
                    }
                    if (bVarB != null) {
                        long j4 = bVarB.f202g;
                        b bVar4 = bVar;
                        long j5 = bVar4.f202g;
                        if (j4 >= j5) {
                            if (j4 > j5) {
                                d.a(contextD, bVar4, i2 + 1, false, "superseded", "disk gen=" + bVarB.f202g);
                            } else {
                                String str = bVar4.f203h;
                                if (str == null || !str.equals(bVarB.f203h)) {
                                    d.a(contextD, bVar, i2 + 1, false, "conflict", "same gen, disk eid=" + bVarB.f203h);
                                } else {
                                    d.a(contextD, bVar, i2 + 1, true, null, "landed");
                                }
                            }
                            return;
                        }
                    }
                    c.b(contextD, bVar, i2 + 1);
                }
            }
        }, j2);
    }

    private static String b(String str) {
        String strB;
        return (TextUtils.isEmpty(str) || (strB = s.b(str, cn.jiguang.a.a.f4j)) == null) ? "" : strB;
    }

    private static void b(Context context, b bVar) {
        i<b> iVarH = h(context);
        b bVarA = iVarH.a();
        if (bVarA == null || bVarA.f202g <= bVar.f202g) {
            iVarH.a(bVar);
            return;
        }
        cn.jiguang.r.f.i("IdentityFileProbe", "install skip, stale gen=" + bVar.f202g + " < cur=" + bVarA.f202g);
    }

    private static String a(String str) {
        String strA;
        return (TextUtils.isEmpty(str) || (strA = s.a(str, cn.jiguang.a.a.f4j)) == null) ? "" : strA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, String str, String str2, String str3, long j2, String str4) {
        cn.jiguang.r.f.i("IdentityFileProbe", "file error, op=" + str2 + ", kind=" + str3 + ", size=" + j2);
        String[] strArr = f201g.get();
        if (strArr == null || strArr[0] != null) {
            return;
        }
        strArr[0] = str3;
        strArr[1] = str4;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000c  */
    private static void a(Context context, b bVar, int i2, boolean z, String str, boolean z2, long j2) {
        String str2;
        try {
            String[] strArr = f201g.get();
            String str3 = null;
            if (z) {
                str2 = null;
            } else if (str != null) {
                str2 = str;
            } else if (strArr != null) {
                str2 = strArr[0];
            } else {
                str2 = null;
            }
            if (strArr != null) {
                if (str == null || strArr[0] == null) {
                    str3 = strArr[1];
                } else {
                    str3 = strArr[0] + ", " + strArr[1];
                }
            }
            d.a(context, bVar, i2, z, str2, str3, z2, SystemClock.elapsedRealtime() - j2, f(context));
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityFileProbe", "notify result failed, " + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Context context, b bVar, int i2) {
        f201g.set(new String[2]);
        try {
            return a(context, bVar, i2, SystemClock.elapsedRealtime());
        } finally {
            f201g.remove();
        }
    }

    private static byte[] b(b bVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("g", bVar.f202g);
            jSONObject.put("event_id", bVar.f203h);
            jSONObject.put("event_time_ms", bVar.f204i);
            jSONObject.put("sp_ver", bVar.f205j);
            jSONObject.put(CmcdConfiguration.KEY_STREAM_TYPE, bVar.a);
            jSONObject.put("uid", a(String.valueOf(bVar.b)));
            jSONObject.put("pwd", a(bVar.c));
            jSONObject.put("rid", a(bVar.d));
            jSONObject.put("rt", bVar.e);
            jSONObject.put("did", a(bVar.f));
            return jSONObject.toString().getBytes("UTF-8");
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityFileProbe", "encode failed, " + th.getMessage());
            return null;
        }
    }

    private static void a(byte[] bArr, String str) {
        try {
            Context contextA = cn.jiguang.ar.d.a();
            b(contextA, "identity_file_v1", "read", "decode", contextA == null ? -1L : g(contextA).d(), str);
        } catch (Throwable unused) {
        }
    }

    private static boolean a(Context context, int i2, long j2, String str, long j3) {
        try {
            g(context);
            return true;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityFileProbe", "file unavailable, skip event, " + th.getMessage());
            d.a(context, new b(i2, 0L, "", "", 0L, "", 0L, str, j3, j2), 0, false, "thrown", th.toString(), true, 0L, -1L);
            return false;
        }
    }

    public static boolean a(Context context, long j2, String str, String str2, String str3, long j3, long j4, String str4, long j5) {
        Context contextD = d(context);
        if (!a(contextD, "commitRegister")) {
            return false;
        }
        if (j2 <= 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            cn.jiguang.r.f.i("IdentityFileProbe", "commitRegister reject, incomplete credential");
            return false;
        }
        synchronized (c) {
            try {
                if (!a(contextD, 3, j4, str4, j5)) {
                    return false;
                }
                c(contextD);
                b bVarC = c();
                return a(contextD, new b(3, j2, str, str2, j3, TextUtils.isEmpty(str3) ? bVarC.f : str3, bVarC.f202g + 1, str4, j5, j4));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean a(Context context, b bVar) {
        return b(context, bVar, 0);
    }

    private static boolean a(Context context, b bVar, int i2, long j2) {
        boolean zB;
        String str;
        byte[] bArrB = b(bVar);
        if (bArrB == null) {
            str = "encode";
        } else if (b(bArrB) == null) {
            cn.jiguang.r.f.m("IdentityFileProbe", "publish reject, encode round-trip fail, state=" + bVar.a);
            b(context, "identity_file_v1", "publish", "encode", f(context), "state=" + bVar.a + ", gen=" + bVar.f202g);
            str = null;
        } else {
            try {
                zB = g(context).b(bArrB);
            } catch (Throwable th) {
                cn.jiguang.r.f.i("IdentityFileProbe", "publish error, " + th.getMessage());
                b(context, "identity_file_v1", "publish", "thrown", f(context), "gen=" + bVar.f202g + ", " + th);
                zB = false;
            }
            if (zB) {
                b(context, bVar);
                cn.jiguang.r.f.c("IdentityFileProbe", "identity durable, state=" + bVar.a + ", gen=" + bVar.f202g);
            } else {
                try {
                    try {
                        b(context, a(bVar));
                    } catch (Throwable th2) {
                        th = th2;
                        cn.jiguang.r.f.i("IdentityFileProbe", "install pending failed, " + th.getMessage());
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                c(context, bVar, i2);
            }
            boolean z = !zB && i2 >= 3;
            a(context, bVar, i2, zB, z ? "retry" : null, zB || z, j2);
            return zB;
        }
        a(context, bVar, i2, false, str, true, j2);
        return false;
    }

    private static boolean a(Context context, String str) {
        if (context == null) {
            return false;
        }
        if (e(context)) {
            return true;
        }
        cn.jiguang.r.f.m("IdentityFileProbe", ("identity write violation, op=" + str + ", cur process is not owner") + "\n" + Log.getStackTraceString(new Throwable()));
        return false;
    }

    public static boolean a(Context context, boolean z, long j2, String str, long j3) {
        Context contextD = d(context);
        if (!a(contextD, "commitClear")) {
            return false;
        }
        synchronized (c) {
            try {
                if (!a(contextD, 4, j2, str, j3)) {
                    return false;
                }
                c(contextD);
                b bVarC = c();
                return a(contextD, new b(4, 0L, "", "", 0L, z ? "" : bVarC.f, bVarC.f202g + 1, str, j3, j2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
