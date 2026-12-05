package cn.jpush.android.ac;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.helper.Logger;
import java.util.LinkedList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    public static int a;

    public static cn.jpush.android.d.d a(Context context, String str, String str2) {
        return cn.jpush.android.d.d.a(context, str, str2);
    }

    private static void b(Context context, cn.jpush.android.d.d dVar, String str, int i2) {
        Logger.v("PluginPlatformsNotificationHelper", "Action - onNotificationMessageUnShow in foreground");
        dVar.e = i2;
        cn.jpush.android.x.b.a(context, "cn.jpush.android.intent.NOTIFICATION_UN_SHOW", dVar, (Intent) null);
        cn.jpush.android.helper.c.a(dVar.d, str, dVar.ai, 1060L, context);
    }

    private static void c(Context context, cn.jpush.android.d.d dVar, String str, int i2) {
        Logger.v("PluginPlatformsNotificationHelper", "Action - onNotificationMessageClick");
        if (!dVar.Y) {
            cn.jpush.android.x.b.a(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar, (Intent) null);
        } else if (dVar.ai == 8) {
            a(context, dVar);
        }
    }

    private static void a(Context context, cn.jpush.android.d.d dVar) {
        Intent intentB = 2 == dVar.ad ? cn.jpush.android.x.b.b(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar) : cn.jpush.android.x.b.a(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
        if (intentB != null) {
            intentB.addFlags(268435456);
            context.getApplicationContext().startActivity(intentB);
        }
    }

    private static void a(Context context, cn.jpush.android.d.d dVar, String str, int i2) {
        Logger.v("PluginPlatformsNotificationHelper", "Action - onNotificationMessageArrived");
        cn.jpush.android.x.b.a(context, "cn.jpush.android.intent.NOTIFICATION_ARRIVED", dVar, (Intent) null);
        cn.jpush.android.helper.c.a(dVar.d, str, dVar.ai, 1018L, context);
    }

    public static void a(Context context, String str, String str2, int i2, byte b, int i3) {
        String str3;
        if (context == null) {
            str3 = "context was null";
        } else if (TextUtils.isEmpty(str)) {
            str3 = "content was null";
        } else {
            Logger.v("PluginPlatformsNotificationHelper", "message content:" + str);
            cn.jpush.android.d.d dVarA = a(context, str, str2);
            Logger.v("PluginPlatformsNotificationHelper", "entity:" + dVarA);
            if (dVarA == null) {
                str3 = "entity was null";
            } else {
                if (!TextUtils.isEmpty(dVarA.d)) {
                    dVarA.ai = b;
                    dVarA.e = i2;
                    if (i3 == 0) {
                        c(context, dVarA, str2, i2);
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(dVarA.d);
                        cn.jpush.android.x.d.a(context, linkedList, 1);
                        return;
                    }
                    if (i3 == 1) {
                        a(context, dVarA, str2, i2);
                        return;
                    } else {
                        if (i3 != 2) {
                            return;
                        }
                        b(context, dVarA, str2, i2);
                        return;
                    }
                }
                str3 = "message id was empty";
            }
        }
        Logger.ww("PluginPlatformsNotificationHelper", str3);
    }
}
