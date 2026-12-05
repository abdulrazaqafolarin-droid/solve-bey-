package cn.jiguang.d;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.analytics.page.ActivityLifecycle;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.ar.h;
import cn.jiguang.ar.s;
import cn.jiguang.e.e;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.e.m;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.r.d;
import cn.jiguang.r.f;
import cn.jiguang.z.c;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.local.JPushConstants;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private static ActivityLifecycle a = new ActivityLifecycle();

    public static ActivityLifecycle a() {
        return a;
    }

    public static Object b() {
        return ActionManager.getActionMap();
    }

    public static int c() {
        try {
            Map<Integer, Bundle> mapD = c.a().d();
            f.c("JBridgeHelper", "map is " + mapD.toString());
            if (!mapD.containsKey(2)) {
                return 0;
            }
            String string = mapD.get(2).getString(JThirdPlatFormInterface.KEY_CODE);
            if (TextUtils.isDigitsOnly(string)) {
                return Integer.parseInt(string);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static String d(Context context) {
        return (String) l.a(context, g.ab());
    }

    public static String e(Context context) {
        return cn.jiguang.q.a.a(context);
    }

    public static long f(Context context) {
        return e.a(context);
    }

    public static long g(Context context) {
        return e.d(context);
    }

    public static String h(Context context) {
        return cn.jiguang.q.a.c(context);
    }

    public static String i(Context context) {
        return h.b(context);
    }

    public static String j(Context context) {
        return e.c(context);
    }

    public static int k(Context context) {
        return ((Integer) l.a(context, g.S())).intValue();
    }

    public static boolean l(Context context) {
        f.c("JBridgeHelper", "canShowLbsPermissionDialog");
        Boolean bool = (Boolean) l.a(context, g.aq());
        if (bool != null && !bool.booleanValue()) {
            f.d("JBridgeHelper", "lbs disable");
            return false;
        }
        long jLongValue = ((Long) l.a(context, g.ap())).longValue();
        long jLongValue2 = ((Long) l.a(context, g.an())).longValue();
        f.c("JBridgeHelper", "lbs permission dialog shield, firstInit=" + jLongValue2 + ", delay=" + jLongValue);
        if (jLongValue2 > 0) {
            return jLongValue <= 0 || System.currentTimeMillis() > jLongValue2 + jLongValue;
        }
        l.a(context, (g<?>[]) new g[]{g.an().a(Long.valueOf(System.currentTimeMillis()))});
        return jLongValue <= 0;
    }

    public static Integer m(Context context) {
        Object objA = c.a().a(context, JPushConstants.SDK_TYPE, 30006);
        if (objA instanceof Integer) {
            return (Integer) objA;
        }
        return null;
    }

    public static JSONObject a(Context context, JSONObject jSONObject, String str) {
        String str2;
        long jB;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (TextUtils.equals(str, "app_list")) {
                str2 = "it";
                jB = b.b(context);
            } else {
                str2 = "itime";
                jB = b.b(context);
            }
            jSONObject.put(str2, jB);
            jSONObject.put("type", str);
            String str3 = (String) l.a(context, g.ab());
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("account_id", str3);
            }
        } catch (JSONException e) {
            f.i("JBridgeHelper", "fillBase exception:" + e);
        }
        return jSONObject;
    }

    public static String b(Context context) {
        return e.b(context);
    }

    public static String c(Context context) {
        return (String) l.b(context, g.aa());
    }

    public static void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        a.addActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    public static String b(String str) {
        return s.a(str, cn.jiguang.h.c.a.f221j);
    }

    public static String c(String str) {
        return s.b(str, cn.jiguang.h.c.a.f221j);
    }

    public static synchronized void a(Context context) {
        a(context, true);
    }

    public static void b(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        a.removeActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    public static void a(Context context, Object obj) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 14, null, null, obj);
    }

    public static void a(Context context, JSONObject jSONObject) {
        a(context, jSONObject, false);
    }

    public static void a(Context context, JSONObject jSONObject, boolean z) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
            if (jSONObjectOptJSONObject != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt("log_enable");
                int iOptInt2 = jSONObjectOptJSONObject.optInt("log_print");
                int iOptInt3 = jSONObjectOptJSONObject.optInt("upload_enable");
                if (z) {
                    int iOptInt4 = jSONObjectOptJSONObject.optInt("server_upload_state", 1);
                    m.b(context, iOptInt4);
                    f.c("JBridgeHelper", "server_upload_state: " + iOptInt4 + ", sp state: " + m.e(context));
                }
                l.a(context, (g<?>[]) new g[]{g.aM().a(Integer.valueOf(iOptInt))});
                JConstants.CMD_TO_PRINT_ALL_LOG = iOptInt2 == 1;
                l.a(context, (g<?>[]) new g[]{g.aN().a(Integer.valueOf(iOptInt2))});
                int iOptInt5 = jSONObjectOptJSONObject.optInt("expire");
                if (iOptInt5 <= 0) {
                    iOptInt5 = 7;
                }
                l.a(context, (g<?>[]) new g[]{g.aO().a(Long.valueOf(cn.jiguang.ar.f.a(iOptInt5)))});
                f.c("JBridgeHelper", "dealCommandInternalDebug: content: " + jSONObjectOptJSONObject + ", fromCmd: " + z);
                if (iOptInt == 1) {
                    cn.jiguang.a.a.f2h = true;
                    l.a(context, (g<?>[]) new g[]{g.aP().a(Integer.valueOf(Math.max(jSONObjectOptJSONObject.optInt("delay_upload"), 10)))});
                    if (iOptInt3 == 1) {
                        cn.jiguang.r.b.a(context);
                    }
                    if (!z || m.e(context) != 1) {
                        return;
                    } else {
                        f.c("JBridgeHelper", "dealCommandInternalDebug: server cmd upload log to server");
                    }
                } else {
                    cn.jiguang.a.a.f2h = false;
                    if (!d.c(context)) {
                        return;
                    }
                    if (!m.d(context)) {
                        cn.jiguang.aq.d.a("FUTURE_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.d.a.1
                            @Override // cn.jiguang.aq.b
                            public void a() {
                                cn.jiguang.r.e.a();
                            }
                        });
                        return;
                    }
                }
                cn.jiguang.r.b.b(context);
            }
        } catch (Throwable th) {
            f.l("JBridgeHelper", "dealCommandInternalDebug failed: " + th.getMessage());
        }
    }

    public static synchronized void a(Context context, boolean z) {
        String str;
        String str2;
        try {
            if (JConstants.isInstrumentationHookFailed) {
                Context applicationContext = context.getApplicationContext();
                String packageName = applicationContext.getPackageName();
                String strA = z ? cn.jiguang.ar.a.a(applicationContext) : packageName;
                if (TextUtils.isEmpty(strA) || !TextUtils.equals(packageName, strA)) {
                    str = "JBridgeHelper";
                    str2 = "need not registerActivityLifecycleCallbacks in other process :" + strA;
                } else {
                    try {
                        JConstants.isInstrumentationHookFailed = false;
                        ((Application) applicationContext).registerActivityLifecycleCallbacks(a);
                        f.c("JBridgeHelper", "registerActivityLifecycleCallbacks in main process,packageName:" + packageName + ",processName:" + strA);
                    } catch (Throwable th) {
                        f.j("JBridgeHelper", "initPageLifecycle throwable=" + th);
                    }
                }
            } else {
                str = "JBridgeHelper";
                str2 = "need not registerActivityLifecycleCallbacks";
            }
            f.c(str, str2);
        } catch (Throwable th2) {
            f.j("JBridgeHelper", "registerActivityLifecycleCallbacks failed:" + th2);
            JConstants.isInstrumentationHookFailed = true;
        }
    }

    public static void a(String str, String str2) {
        ActionManager.addAction(str, str2);
    }

    public static boolean a(String str) {
        return c.a().a(str);
    }
}
