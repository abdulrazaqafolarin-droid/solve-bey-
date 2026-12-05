package cn.jpush.android.ab;

import android.content.Context;
import cn.jiguang.api.JCoreManager;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.ActionHelper;
import cn.jpush.android.local.JPushConstants;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    public static String a = "JPushStatusUtils";
    private static boolean b = false;

    public static void a(Context context) {
        try {
            if (Math.abs(System.currentTimeMillis() - ((Long) Sp.get(context, Key.PushStatusSyncTime())).longValue()) > -1702967296) {
                boolean zE = cn.jpush.android.cache.a.e(context);
                String str = a;
                StringBuilder sb = new StringBuilder();
                sb.append("push current status  =");
                sb.append(zE ? "stop " : "resume");
                Logger.d(str, sb.toString());
                if (zE) {
                    b = true;
                    JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "resume", null);
                    ActionHelper.getInstance().setPushStatusWithCallBack(context, 4, 0);
                }
            }
        } catch (Throwable th) {
            Logger.d(a, "syncCurrentStatus throwable=" + th);
        }
    }

    public static void a(Context context, int i2, int i3) {
        String str;
        if (i2 == 0) {
            str = "set success";
            if (i3 == 0) {
                if (b) {
                    b = false;
                    Sp.set(context, Key.PushStatusSyncTime().set(Long.valueOf(System.currentTimeMillis())));
                } else {
                    cn.jpush.android.x.b.a(context, 2007, i2, "set success");
                }
                cn.jpush.android.cache.a.a(context, 1);
                JCoreManager.onEvent(context, JPushConstants.SDK_TYPE, 0, null, null, new Object[0]);
                ActionHelper.getInstance().doSingleAction(context, "third_stop", null);
                return;
            }
            if (1 != i3) {
                return;
            }
        } else {
            str = "set fail";
            if (i3 == 0) {
                cn.jpush.android.x.b.a(context, 2007, i2, "set fail");
                return;
            } else if (1 != i3) {
                return;
            }
        }
        cn.jpush.android.x.b.a(context, 2006, i2, str);
    }

    public static void a(Context context, long j2, int i2) {
        Logger.d(a, "dealCallBack code=" + i2);
        c.a aVarA = c.a().a(context, j2, i2);
        a(context, i2, aVarA != null ? aVarA.b : -1);
    }
}
