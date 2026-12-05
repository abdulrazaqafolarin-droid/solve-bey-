package cn.jiguang.commons.a;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import cn.jpush.android.local.JPushConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class be {
    private AtomicBoolean a;
    private AtomicBoolean b;
    private AtomicBoolean c;
    private volatile Boolean d;
    private AtomicBoolean e;
    private AtomicReference<Byte> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicLong f79g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f80h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f81i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicBoolean f82j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicBoolean f83k;
    private final AtomicBoolean l;
    private final AtomicBoolean m;
    private final AtomicBoolean n;
    private final AtomicBoolean o;
    private final AtomicBoolean p;
    private volatile long q;
    private volatile long r;
    private volatile String s;

    private be() {
        this.a = new AtomicBoolean();
        this.b = new AtomicBoolean();
        this.c = new AtomicBoolean(true);
        this.e = new AtomicBoolean(false);
        this.f = new AtomicReference<>();
        this.f79g = new AtomicLong(0L);
        this.f80h = new Object();
        this.f81i = new AtomicBoolean(false);
        this.f82j = new AtomicBoolean(false);
        this.f83k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        this.o = new AtomicBoolean(false);
        this.p = new AtomicBoolean(false);
    }

    public static be a() {
        return bf.a;
    }

    private long b(long j2) {
        return (j2 + o()) / 1000;
    }

    public static String g() {
        return ib.a().c("jversion_name", "");
    }

    public static String h() {
        return ib.a().c("regId", "");
    }

    public static String i() {
        return ib.a().c("password", "");
    }

    public static String j() {
        return ib.a().c("appKey", "");
    }

    public static long k() {
        return ib.a().b("rtime", 0L);
    }

    private long n() {
        synchronized (this.f80h) {
            try {
                long j2 = this.f79g.get();
                if (j2 > 0) {
                    return j2;
                }
                a(this.f81i, 3124);
                try {
                    String string = gy.a().getSharedPreferences("cn.jiguang.sdk.user.profile", 0).getString("key_uid_e", "");
                    if (TextUtils.isEmpty(string)) {
                        a(this.f82j, 3125);
                        return 0L;
                    }
                    String strB = hx.b(string, "DFA84B10B7ACDD25");
                    if (TextUtils.isEmpty(strB)) {
                        a(this.f83k, 3126);
                        return 0L;
                    }
                    long j3 = Long.parseLong(strB);
                    if (j3 <= 0) {
                        a(this.l, 3127);
                        return 0L;
                    }
                    this.f79g.set(j3);
                    a(this.m, 3128);
                    try {
                        ib ibVarA = ib.a();
                        ibVarA.a("uid", j3);
                        if (ibVarA.b("uid", 0L) != j3) {
                            a(this.o, 3130);
                        }
                    } catch (Throwable unused) {
                        a(this.o, 3130);
                    }
                    return j3;
                } catch (Throwable unused2) {
                    a(this.n, 3129);
                    return 0L;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private long o() {
        if (this.q != 0 && this.r != 0) {
            return this.q - this.r;
        }
        ib ibVarA = ib.a();
        long jB = ibVarA.b("serverTime", 0L);
        long jB2 = ibVarA.b("loginTime", 0L);
        if (jB2 == 0 || jB == 0) {
            return 0L;
        }
        this.q = jB;
        this.r = jB2;
        return jB - jB2;
    }

    public final boolean c() {
        return this.c.get();
    }

    public final boolean d() {
        boolean zBooleanValue;
        Boolean bool = this.d;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (gy.a() == null) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.d == null) {
                    this.d = Boolean.valueOf(ib.a().b("push_state", false));
                }
                zBooleanValue = this.d.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public final boolean e() {
        return this.e.get();
    }

    public final long f() {
        long j2 = this.f79g.get();
        if (j2 > 0) {
            return j2;
        }
        try {
            long jB = ib.a().b("uid", 0L);
            if (jB > 0) {
                this.f79g.compareAndSet(0L, jB);
                return this.f79g.get();
            }
        } catch (Throwable unused) {
            a(this.p, 3131);
        }
        return n();
    }

    public final long l() {
        return b(System.currentTimeMillis());
    }

    public final String m() {
        if (!TextUtils.isEmpty(this.s)) {
            return this.s;
        }
        try {
            if (!an.a().b()) {
                return "";
            }
            int i2 = JPushConstants.SDK_VERSION_CODE;
            String str = (String) JPushConstants.class.getField("SDK_VERSION_NAME").get(null);
            if (str == null) {
                str = "";
            }
            this.s = str;
            return this.s;
        } catch (Throwable unused) {
            this.s = "";
            return "";
        }
    }

    public /* synthetic */ be(byte b) {
        this();
    }

    public static String a(long j2) {
        try {
            return Base64.encodeToString(String.valueOf(j2).getBytes("UTF-8"), 2);
        } catch (Throwable unused) {
            return "";
        }
    }

    public final boolean b() {
        return this.a.get();
    }

    public final void a(Bundle bundle) {
        ec ecVarB;
        int i2;
        if (bundle == null) {
            return;
        }
        if (bundle.containsKey("push_state")) {
            try {
                a(!bundle.getBoolean("push_state"));
            } catch (Throwable th) {
                di.d("SDKStateManager", "read push state err: " + th.getMessage());
            }
        }
        if (bundle.containsKey("uid")) {
            try {
                long j2 = bundle.getLong("uid");
                if (j2 > 0) {
                    try {
                        synchronized (this.f80h) {
                            try {
                                ib ibVarA = ib.a();
                                ibVarA.a("uid", j2);
                                if (ibVarA.b("uid", 0L) == j2) {
                                    this.f79g.set(j2);
                                    ecVarB = ec.b();
                                    i2 = 3098;
                                } else {
                                    ecVarB = ec.b();
                                    i2 = 3117;
                                }
                                ecVarB.k(i2);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        ec.b().k(3116);
                        di.d("SDKStateManager", "save uid err: " + th3.getMessage());
                    }
                } else {
                    ec.b().k(3099);
                }
            } catch (Throwable th4) {
                ec.b().k(3115);
                di.d("SDKStateManager", "read uid from bundle err: " + th4.getMessage());
            }
        }
        if (bundle.containsKey("regId")) {
            try {
                ib.a().a("regId", bundle.getString("regId"));
            } catch (Throwable unused) {
            }
        }
        if (bundle.containsKey("KEY_PLATFORM_TYPE")) {
            try {
                this.f.set(Byte.valueOf(bundle.getByte("KEY_PLATFORM_TYPE")));
            } catch (Throwable unused2) {
            }
        }
        if (bundle.containsKey("KEY_PLATFORM_REGID")) {
            try {
                ib.a().a("KEY_PLATFORM_REGID", bundle.getString("KEY_PLATFORM_REGID"));
            } catch (Throwable unused3) {
            }
        }
        if (bundle.containsKey("serverTime")) {
            try {
                this.e.set(true);
                ib.a().a("serverTime", bundle.getLong("serverTime"));
                ib.a().a("loginTime", System.currentTimeMillis());
            } catch (Throwable unused4) {
            }
        }
        if (bundle.containsKey("password")) {
            try {
                ib.a().a("password", bundle.getString("password"));
            } catch (Throwable unused5) {
            }
        }
        if (bundle.containsKey("appKey")) {
            try {
                ib.a().a("appKey", bundle.getString("appKey"));
            } catch (Throwable unused6) {
            }
        }
        if (bundle.containsKey("jversion")) {
            try {
                ib.a().a("jversion", bundle.getInt("jversion"));
            } catch (Throwable unused7) {
            }
        }
        if (bundle.containsKey("jversion_name")) {
            try {
                ib.a().a("jversion_name", bundle.getString("jversion_name"));
            } catch (Throwable unused8) {
            }
        }
        if (bundle.containsKey("jpush_version")) {
            try {
                ib.a().a("jpush_version", bundle.getString("jpush_version"));
            } catch (Throwable unused9) {
            }
        }
        if (bundle.containsKey("isForeground")) {
            try {
                this.a.set(bundle.getBoolean("isForeground"));
            } catch (Throwable unused10) {
            }
        }
        if (bundle.containsKey("connected")) {
            try {
                this.b.set(bundle.getBoolean("connected"));
            } catch (Throwable unused11) {
            }
        }
        if (bundle.containsKey("KEY_CHANNEL")) {
            try {
                ib.a().a("KEY_CHANNEL", bundle.getString("KEY_CHANNEL"));
            } catch (Throwable unused12) {
            }
        }
        if (bundle.containsKey("auth")) {
            try {
                this.c.set(bundle.getBoolean("auth"));
            } catch (Throwable unused13) {
            }
        }
        if (bundle.containsKey("init_state")) {
            try {
                ib.a().a("init_state", bundle.getInt("init_state", -1));
            } catch (Throwable unused14) {
            }
        }
    }

    public static void a(Bundle bundle, String str) {
        Bundle bundle2 = new Bundle();
        bundle2.putString("action", str);
        cn.jiguang.commons.j.m.b(bundle2);
    }

    private static void a(AtomicBoolean atomicBoolean, int i2) {
        if (atomicBoolean.compareAndSet(false, true)) {
            ec.b().k(Integer.valueOf(i2));
        }
    }

    public final void a(JSONObject jSONObject, String str) {
        String str2;
        long jCurrentTimeMillis;
        if (jSONObject == null || d()) {
            return;
        }
        try {
            jSONObject.put("type", str);
            if (TextUtils.equals(str, "app_list")) {
                str2 = "it";
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                str2 = "itime";
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            jSONObject.put(str2, b(jCurrentTimeMillis));
            di.a("SDKStateManager", "report:" + str + ",keys=" + jSONObject.length());
            cn.jiguang.commons.j.m.e(jSONObject);
        } catch (Throwable unused) {
        }
    }

    private synchronized void a(boolean z) {
        if (d() != z) {
            this.d = Boolean.valueOf(z);
            ib.a().a("push_state", z);
        }
    }

    public static boolean a(String str, long j2, String str2, long j3) {
        return j2 == j3 && !TextUtils.isEmpty(str) && str.equals(str2);
    }
}
