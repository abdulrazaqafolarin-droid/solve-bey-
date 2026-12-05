package cn.jiguang.k;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import cn.jiguang.f.b;
import cn.jiguang.r.f;
import cn.jiguang.z.h;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    public static void a(Context context, int i2) {
        boolean z;
        boolean z2;
        f.c("JNotificationState", "triggerScene:" + i2);
        if (b.c(1800)) {
            boolean z3 = true;
            if (1 == i2 && !h.b().e()) {
                f.e("JNotificationState", "ismLoggedIn is false, triggerScene:" + i2);
                return;
            }
            String strE = cn.jiguang.h.b.e(context);
            boolean zA = a(context);
            if (!zA) {
                f.e("JNotificationState", "notification trigger is off, will not show notification");
            }
            if (!TextUtils.isEmpty(strE)) {
                if (TextUtils.equals("ON", strE)) {
                    z2 = true;
                    z = false;
                } else if (TextUtils.equals("OFF", strE)) {
                    z = false;
                    z2 = false;
                } else {
                    z = true;
                    z2 = false;
                }
                if (z) {
                    f.c("JNotificationState", "notification state do not changed");
                    z3 = z;
                } else if (z2 == zA) {
                    z3 = false;
                }
            }
            f.c("JNotificationState", "lastCacheNotificationState:" + strE + ",currentNotificationSate:" + zA + ",isNeedReport:" + z3 + ",triggerScene:" + i2);
            if (!z3) {
                f.c("JNotificationState", "do not need report notification state");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("notification_state", zA);
                if (b.c(1802)) {
                    jSONObject.put("device_id", cn.jiguang.ar.h.b(context));
                }
                jSONObject.put("trigger_scene", i2);
                cn.jiguang.v.b.a(context, jSONObject, "android_notification_state");
                cn.jiguang.h.b.n(context, zA ? "ON" : "OFF");
            } catch (Throwable th) {
                f.i("JNotificationState", "report notification state failed, error:" + th.getMessage());
            }
        }
    }

    @TargetApi(24)
    private static boolean b(Context context) {
        try {
            return ((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled();
        } catch (Throwable th) {
            f.i("JNotificationState", "invoke areNotificationsEnabled method failed, error:" + th.getMessage());
            return true;
        }
    }

    private static boolean c(Context context) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i2 = applicationInfo.uid;
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
            num.intValue();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i2), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        } catch (Throwable th) {
            f.i("JNotificationState", "getNotificationStateCommon failed, other error:" + th.getMessage());
            return true;
        }
    }

    public static boolean a(Context context) {
        return b(context);
    }
}
