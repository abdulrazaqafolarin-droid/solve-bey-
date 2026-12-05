package cn.jiguang.q;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.ar.u;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.LinkedList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class h {
    private static final String a;
    private static final String b;
    private static AtomicBoolean c;
    private static long d;
    private static Boolean e;
    private static LinkedList<String> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Boolean f254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f256i;

    public static class a extends cn.jiguang.aq.b {
        private Context a;

        public a(Context context) {
            this.a = context;
            this.f60h = "JBannedConfig";
        }

        private int a(Context context) {
            String str;
            try {
                String strA = cn.jiguang.q.a.a(context);
                if (TextUtils.isEmpty(strA)) {
                    cn.jiguang.r.f.i("JSDKBannedHelper", "request bannedConfig failed because can't get appKey");
                    return -1;
                }
                long jF = cn.jiguang.d.a.f(context);
                u.a(context, h.f);
                for (String str2 : h.f) {
                    String string = UUID.randomUUID().toString();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("appkey", strA);
                    jSONObject.put("uid", jF);
                    jSONObject.put("stoken", string);
                    jSONObject.put("ver", 2);
                    jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY);
                    cn.jiguang.r.f.c("JSDKBannedHelper", "request url: " + str2 + ", param json:" + jSONObject.toString());
                    if (TextUtils.isEmpty(str2)) {
                        cn.jiguang.r.f.i("JSDKBannedHelper", "can't get url, give up upload");
                        return -1;
                    }
                    cn.jiguang.t.h hVarA = cn.jiguang.t.c.a(str2, jSONObject.toString(), context, false, 3, 3);
                    int iA = hVarA.a();
                    String strB = hVarA.b();
                    cn.jiguang.r.f.c("JSDKBannedHelper", "code: " + iA + ", responseBody:" + strB);
                    int iA2 = hVarA.a();
                    if (iA2 == -3) {
                        return -2;
                    }
                    if (iA2 != 3006) {
                        if (iA2 == -1) {
                            str = "upload" + jSONObject.toString() + " error:" + hVarA.b();
                        } else {
                            if (iA2 == 0) {
                                if (TextUtils.isEmpty(strB)) {
                                    return 0;
                                }
                                String strOptString = new JSONObject(strB).optString("stoken");
                                if (string.equals(strOptString)) {
                                    h.b(context, new JSONObject(strB));
                                    return 0;
                                }
                                cn.jiguang.r.f.i("JSDKBannedHelper", "banned config uuid not match, reqUuid: " + string + ", resUuid: " + strOptString);
                                return 0;
                            }
                            str = "upload" + jSONObject.toString() + " failed";
                        }
                        cn.jiguang.r.f.c("JSDKBannedHelper", str);
                    } else {
                        Boolean unused = h.e = null;
                    }
                }
                return -1;
            } catch (Throwable unused2) {
            }
        }

        @Override // cn.jiguang.aq.b
        public void a() {
            synchronized (h.class) {
                try {
                    if (cn.jiguang.e.j.a(this.a)) {
                        cn.jiguang.r.f.c("JSDKBannedHelper", "push unregistered, drop banned config request");
                        Boolean unused = h.e = null;
                        return;
                    }
                    cn.jiguang.r.f.c("JSDKBannedHelper", "start request sdk banned config");
                    int iA = a(this.a);
                    if (iA != 0) {
                        cn.jiguang.r.f.i("JSDKBannedHelper", "request banned config failed, code: " + iA);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static {
        String strB = cn.jiguang.ar.k.b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 83, 79, 119, 110, 127, 118, 30, 74, 105, 125, 101, 121, 30, 67, 119, 39, 96, 32, 31, 83, 109, 105, 98, 100, 67});
        a = strB;
        String strB2 = cn.jiguang.ar.k.b(new byte[]{96, 98, 101, 64, 83, 35, 39, 57, 114, 95, 78, 127, 97, 113, 60, 89, 80, 111, 62, 56, 123, 64, 85, 106, 96, 56, 114, 94, 15, 111, 57, 57, 98, 68, 65, 109, 125, 101});
        b = strB2;
        c = new AtomicBoolean(false);
        d = 0L;
        e = null;
        LinkedList<String> linkedList = new LinkedList<>();
        f = linkedList;
        f254g = null;
        f255h = 1;
        f256i = 2;
        linkedList.clear();
        f.add(strB);
        f.add(strB2);
    }

    public static void b(Context context) {
        cn.jiguang.r.f.c("JSDKBannedHelper", "updateImmediately start");
        if (context == null) {
            cn.jiguang.r.f.i("JSDKBannedHelper", "updateImmediately failed: context is null");
            return;
        }
        try {
            boolean z = e != null || System.currentTimeMillis() <= d;
            cn.jiguang.r.f.c("JSDKBannedHelper", "updateImmediately: needReset=" + z + ", gIsConfigRequested=" + e + ", gNextReqTime=" + d);
            if (z) {
                cn.jiguang.r.f.c("JSDKBannedHelper", "Reset request status and continue update");
                e = null;
                d = 0L;
                a(context, c.get(), d);
            }
            a(context);
        } catch (Throwable th) {
            cn.jiguang.r.f.l("JSDKBannedHelper", "updateImmediately failed: " + th.getMessage());
        }
    }

    public static Integer c() {
        return 2;
    }

    private static void a(Context context, int i2) {
        f254g = Boolean.valueOf(i2 == f255h);
    }

    private static void b(Context context, int i2) {
        try {
            cn.jiguang.r.f.c("JSDKBannedHelper", "save sdk regFinger: " + i2);
            context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putInt("sdk_reg_finger", i2).apply();
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JSDKBannedHelper", "[saveSdkRegFinger] error, " + th);
        }
    }

    private static boolean c(Context context) {
        try {
            String string = context.getSharedPreferences("cn.jiguang.prefs", 0).getString("sdk_banned_status", "");
            cn.jiguang.r.f.f("JSDKBannedHelper", "local sdk banned config: " + string);
            if (!TextUtils.isEmpty(string)) {
                String[] strArrSplit = string.split(",");
                boolean z = Boolean.parseBoolean(strArrSplit[0]);
                long j2 = Long.parseLong(strArrSplit[1]);
                cn.jiguang.r.f.c("JSDKBannedHelper", "local banned config, isBanned: " + z + ", nextReqTime: " + j2);
                d = j2;
                c = new AtomicBoolean(z);
                return true;
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JSDKBannedHelper", "read config json from cache failed !! error:" + th);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("values");
            if (jSONObjectOptJSONObject != null) {
                boolean zEquals = "banned".equals(jSONObjectOptJSONObject.optString("status"));
                long jOptLong = jSONObjectOptJSONObject.optLong("nexttime", 43200L);
                cn.jiguang.r.f.c("JSDKBannedHelper", "from server sdk banned status: " + zEquals + ", next request time: " + jOptLong);
                if (jOptLong <= 0) {
                    jOptLong = 0;
                }
                if (jOptLong >= 86400) {
                    jOptLong = 86400;
                }
                a(context, zEquals, System.currentTimeMillis() + (jOptLong * 1000));
            }
            int iOptInt = jSONObject.optInt("reg_finger", f256i);
            b(context, iOptInt);
            a(context, iOptInt);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JSDKBannedHelper", "parse sdk banned config failed, " + th.getMessage());
        }
    }

    private static void a(Context context, boolean z, long j2) {
        b(context, z, j2);
        d = j2;
        if (c.get() != z) {
            cn.jiguang.r.f.c("JSDKBannedHelper", "sdk banned status changed, update status, sdkBanned: " + z);
            if (!z) {
                c = new AtomicBoolean(z);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("sdk_banned", z);
            JCoreManager.onEvent(context, "", 81, null, bundle, new Object[0]);
        }
        if (z) {
            cn.jiguang.r.f.l("JSDKBannedHelper", "[key-step]Your sdk is disabled already. If you want to enable it, please contact us.");
        }
        c = new AtomicBoolean(z);
        cn.jiguang.r.f.f("JSDKBannedHelper", "sdk banned status, banned: " + z + ", nextTime: " + d);
    }

    private static void b(Context context, boolean z, long j2) {
        try {
            String str = z + "," + j2;
            cn.jiguang.r.f.c("JSDKBannedHelper", "save sdk banned status: " + str);
            context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putString("sdk_banned_status", str).apply();
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JSDKBannedHelper", "[saveBannedConfigJson] parse json error, " + th.getMessage());
        }
    }

    public static boolean a() {
        if (f254g == null) {
            Context contextA = cn.jiguang.ar.d.a(null);
            if (contextA == null) {
                return false;
            }
            a(contextA, contextA.getSharedPreferences("cn.jiguang.prefs", 0).getInt("sdk_reg_finger", f256i));
        }
        Boolean bool = f254g;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static boolean b() {
        Context contextA = cn.jiguang.ar.d.a(null);
        if (contextA != null && cn.jiguang.ar.b.a() && cn.jiguang.ah.c.a().a(contextA)) {
            return e == null ? a(contextA) : c.get();
        }
        return false;
    }

    public static synchronized boolean a(Context context) {
        if (!cn.jiguang.ar.b.a()) {
            return c.get();
        }
        if (TextUtils.isEmpty(cn.jiguang.q.a.a(context))) {
            return c.get();
        }
        if (e != null) {
            return c.get();
        }
        if (cn.jiguang.e.j.a(context)) {
            cn.jiguang.r.f.c("JSDKBannedHelper", "push unregistered, skip request banned config, use local cache");
            c(context);
            return c.get();
        }
        e = Boolean.TRUE;
        cn.jiguang.r.f.c("JSDKBannedHelper", "[isSDKBanned] first request banned config");
        c(context);
        if (System.currentTimeMillis() > d) {
            cn.jiguang.aq.d.a("FUTURE_TASK", new a(context), 0L, false);
        } else {
            if (c.get()) {
                cn.jiguang.r.f.l("JSDKBannedHelper", "[key-step]Your sdk is disabled already. If you want to enable it, please contact us.");
            }
            cn.jiguang.r.f.c("JSDKBannedHelper", "request sdk banned config not time up, not request");
        }
        return c.get();
    }
}
