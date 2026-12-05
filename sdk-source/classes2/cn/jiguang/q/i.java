package cn.jiguang.q;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.ar.u;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.applovin.shadow.okio.Utf8;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class i {
    private static final String a;
    private static final String b;
    private static AtomicBoolean c;
    private static long d;
    private static Boolean e;
    private static LinkedList<String> f;

    public static class a extends cn.jiguang.aq.b {
        private Context a;

        public a(Context context) {
            this.a = context;
            this.f60h = "JLimitConfig";
        }

        private int a(Context context) {
            String str;
            try {
                String strA = cn.jiguang.q.a.a(context);
                if (TextUtils.isEmpty(strA)) {
                    cn.jiguang.r.f.i("JSDKDeveloperIdLimitHelper", "request bannedConfig failed because can't get appKey");
                    return -1;
                }
                u.a(context, i.f);
                for (String str2 : i.f) {
                    JSONObject jSONObject = new JSONObject();
                    ActionManager.getInstance();
                    if (!ActionManager.wrapSdkTypeVersionInfo(jSONObject)) {
                        cn.jiguang.r.f.i("JSDKDeveloperIdLimitHelper", "request bannedConfig wrapSdkTypeVersionInfo is false");
                        return -1;
                    }
                    if (jSONObject.length() > 0) {
                        jSONObject.put("appkey", strA);
                        jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "android");
                    }
                    cn.jiguang.r.f.c("JSDKDeveloperIdLimitHelper", "request url: " + str2 + ", param json:" + jSONObject.toString());
                    if (TextUtils.isEmpty(str2)) {
                        cn.jiguang.r.f.i("JSDKDeveloperIdLimitHelper", "can't get url, give up upload");
                        return -1;
                    }
                    cn.jiguang.t.h hVarA = cn.jiguang.t.c.a(str2, jSONObject.toString(), context, false, 3, 3);
                    int iA = hVarA.a();
                    String strB = hVarA.b();
                    cn.jiguang.r.f.c("JSDKDeveloperIdLimitHelper", "code: " + iA + ", responseBody:" + strB);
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
                                i.b(context, new JSONObject(strB));
                                return 0;
                            }
                            str = "upload" + jSONObject.toString() + " failed";
                        }
                        cn.jiguang.r.f.c("JSDKDeveloperIdLimitHelper", str);
                    } else {
                        Boolean unused = i.e = null;
                    }
                }
                return -1;
            } catch (Throwable unused2) {
            }
        }

        @Override // cn.jiguang.aq.b
        public void a() {
            cn.jiguang.r.f.c("JSDKDeveloperIdLimitHelper", "start request sdk limit config");
            int iA = a(this.a);
            if (iA != 0) {
                cn.jiguang.r.f.i("JSDKDeveloperIdLimitHelper", "request limit config failed, code: " + iA);
            }
        }
    }

    static {
        String strB = cn.jiguang.ar.k.b(new byte[]{121, 68, 84, 105, 123, 44, 62, 31, 67, 118, 102, 112, 120, 87, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 103, 1, 15, 111, 109, 100, 98, 89, 79, 119, 37, 117, 121, 85, 67, 114});
        a = strB;
        String strB2 = cn.jiguang.ar.k.b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 83, 79, 119, 110, 127, 118, 29, 73, 105, 126, 32, Utf8.REPLACEMENT_BYTE, 90, 80, 108, 123, 126, Utf8.REPLACEMENT_BYTE, 83, 78, 54, 126, 39, 62, 70, 69, 107, 123, 127, 126, 94, 13, 122, 96, 115, 114, 91});
        b = strB2;
        c = new AtomicBoolean(false);
        d = 0L;
        e = null;
        LinkedList<String> linkedList = new LinkedList<>();
        f = linkedList;
        linkedList.clear();
        f.add(strB);
        f.add(strB2);
    }

    public static int b() {
        return !TextUtils.isEmpty(cn.jiguang.a.a.e) ? 4 : 2;
    }

    public static Integer c() {
        return null;
    }

    public static void b(Context context) {
        if (context == null) {
            cn.jiguang.r.f.i("JSDKDeveloperIdLimitHelper", "updateImmediately failed: context is null");
            return;
        }
        boolean z = e != null || System.currentTimeMillis() <= d;
        cn.jiguang.r.f.c("JSDKDeveloperIdLimitHelper", "updateImmediately: needReset=" + z + ", gIsConfigRequested=" + e + ", gNextReqTime=" + d);
        if (z) {
            cn.jiguang.r.f.c("JSDKDeveloperIdLimitHelper", "Reset request status and continue update");
            e = null;
            d = 0L;
            a(context, c.get(), d);
        }
        a();
    }

    private static boolean c(Context context) {
        try {
            String string = context.getSharedPreferences("cn.jiguang.prefs", 0).getString("sdk_limit_status", "");
            cn.jiguang.r.f.f("JSDKDeveloperIdLimitHelper", "local sdk limit config: " + string);
            if (!TextUtils.isEmpty(string)) {
                String[] strArrSplit = string.split(",");
                boolean z = Boolean.parseBoolean(strArrSplit[0]);
                long j2 = Long.parseLong(strArrSplit[1]);
                cn.jiguang.r.f.c("JSDKDeveloperIdLimitHelper", "local limit config, isLimit: " + z + ", nextReqTime: " + j2);
                d = j2;
                c = new AtomicBoolean(z);
                return true;
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JSDKDeveloperIdLimitHelper", "read config json from cache failed !! error:" + th);
        }
        return false;
    }

    private static void a(Context context, boolean z, long j2) {
        b(context, z, j2);
        d = j2;
        if (c.get() != z) {
            cn.jiguang.r.f.c("JSDKDeveloperIdLimitHelper", "sdk limit status changed, update status, sdkLimit: " + z);
            if (!z) {
                c = new AtomicBoolean(z);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("sdk_banned", z);
            JCoreManager.onEvent(context, "", 81, null, bundle, new Object[0]);
        }
        if (z) {
            cn.jiguang.r.f.d("JSDKDeveloperIdLimitHelper", "[key-step]You use the special sdk type is " + b());
            cn.jiguang.r.f.l("JSDKDeveloperIdLimitHelper", "[key-step]You use the special sdk, but it is limited now. If you want to enable it, please contact us.");
        }
        c = new AtomicBoolean(z);
        cn.jiguang.r.f.f("JSDKDeveloperIdLimitHelper", "sdk limit status, limit: " + z + ", nextTime: " + d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean z = true;
            if (jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE) != 1) {
                z = false;
            }
            long jOptLong = jSONObject.optLong("nexttime", 43200L);
            cn.jiguang.r.f.c("JSDKDeveloperIdLimitHelper", "from server sdk limit status: " + z + ", next request time: " + jOptLong);
            if (jOptLong <= 0) {
                jOptLong = 0;
            }
            if (jOptLong >= 86400) {
                jOptLong = 86400;
            }
            a(context, z, System.currentTimeMillis() + (jOptLong * 1000));
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JSDKDeveloperIdLimitHelper", "parse sdk limit config failed, " + th.getMessage());
        }
    }

    public static boolean a() {
        try {
            Context contextA = cn.jiguang.ar.d.a(null);
            if (contextA != null && cn.jiguang.ar.b.a() && cn.jiguang.ah.c.a().a(contextA)) {
                if (TextUtils.isEmpty(cn.jiguang.q.a.a(contextA))) {
                    return c.get();
                }
                if (cn.jiguang.a.a.d == JConstants.SDK_VERSION_INT && e == null) {
                    if (ActionManager.wrapSdkTypeVersionInfo(new JSONObject())) {
                        return a(contextA);
                    }
                    e = Boolean.TRUE;
                }
                return c.get();
            }
            return false;
        } catch (Throwable th) {
            cn.jiguang.r.f.c("JSDKDeveloperIdLimitHelper", "isSDKLimit error:" + th);
        }
    }

    private static void b(Context context, boolean z, long j2) {
        try {
            String str = z + "," + j2;
            cn.jiguang.r.f.c("JSDKDeveloperIdLimitHelper", "save sdk limit status: " + str);
            context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putString("sdk_limit_status", str).apply();
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JSDKDeveloperIdLimitHelper", "[saveSdkLimitStatus] parse json error, " + th.getMessage());
        }
    }

    public static boolean a(int i2) {
        return i2 == 1 || i2 == 4 || i2 == 5 || i2 == 3;
    }

    public static synchronized boolean a(Context context) {
        if (e != null) {
            return c.get();
        }
        e = Boolean.TRUE;
        c(context);
        if (System.currentTimeMillis() > d) {
            cn.jiguang.aq.d.a("FUTURE_TASK", new a(context), 0L, false);
        } else {
            if (c.get()) {
                cn.jiguang.r.f.d("JSDKDeveloperIdLimitHelper", "[key-step]You use the special sdk type is " + b());
                cn.jiguang.r.f.l("JSDKDeveloperIdLimitHelper", "[key-step]You use the special sdk, but it is limited now. If you want to enable it, please contact us.");
            }
            cn.jiguang.r.f.c("JSDKDeveloperIdLimitHelper", "request sdk limit config not time up, not request");
        }
        return c.get();
    }
}
