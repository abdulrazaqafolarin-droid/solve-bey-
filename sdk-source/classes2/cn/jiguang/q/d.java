package cn.jiguang.q;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.service.JCommonService;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    private static String a;
    private static String b;

    public static final class a {
        private static final d a = new d();
    }

    private d() {
    }

    public static d a() {
        return a.a;
    }

    public static String c(Context context) {
        ComponentInfo componentInfoA;
        try {
            String str = a;
            if (str != null) {
                return str;
            }
            Intent intent = new Intent();
            intent.setAction(JConstants.USER_SERVICE_ACTION);
            intent.setPackage(context.getPackageName());
            String strA = cn.jiguang.ar.a.a(context, intent, "");
            if (!TextUtils.isEmpty(strA) && JCommonService.class.isAssignableFrom(Class.forName(strA))) {
                a = strA;
                cn.jiguang.r.f.h("JCommonServiceHelper", "found userServiceClass :" + a + " by getCommonServiceNames");
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.c("JCommonServiceHelper", "getUserServiceClass failed:" + th);
        }
        if (TextUtils.isEmpty(a) && (componentInfoA = cn.jiguang.ar.a.a(context, context.getPackageName(), (Class<?>) JCommonService.class)) != null) {
            a = componentInfoA.name;
            cn.jiguang.r.f.h("JCommonServiceHelper", "found userServiceClass :" + a + " by getComponentInfo");
        }
        if (TextUtils.isEmpty(a)) {
            a = "";
        }
        return a;
    }

    public void b(Context context, String str, Bundle bundle) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("callAction action:");
            sb.append(str);
            sb.append(" bundle:");
            sb.append(bundle == null ? "null" : bundle.toString());
            cn.jiguang.r.f.f("JCommonServiceHelper", sb.toString());
            cn.jiguang.v.a.a(cn.jiguang.ar.d.a(context), str, bundle);
        } catch (Throwable th) {
            cn.jiguang.r.f.f("JCommonServiceHelper", "callAction failed", th);
        }
    }

    public static String a(Context context) {
        StringBuilder sb;
        String str;
        String str2 = b;
        if (str2 != null) {
            return str2;
        }
        String strC = c(context);
        if (TextUtils.isEmpty(strC)) {
            b = context.getPackageName();
            sb = new StringBuilder();
            str = "user serviceProcess is curProcessName:";
        } else {
            b = cn.jiguang.ar.a.a(context, strC);
            sb = new StringBuilder();
            str = "user serviceProcess is:";
        }
        sb.append(str);
        sb.append(b);
        cn.jiguang.r.f.c("JCommonServiceHelper", sb.toString());
        return b;
    }

    public static boolean b(Context context) {
        return cn.jiguang.ar.a.a(context).equals(a(context));
    }

    public void a(Context context, String str, Bundle bundle) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("onAction action:");
            sb.append(str);
            sb.append(" bundle:");
            sb.append(bundle == null ? "null" : bundle.toString());
            cn.jiguang.r.f.c("JCommonServiceHelper", sb.toString());
            String strC = c(context);
            if (TextUtils.isEmpty(strC)) {
                cn.jiguang.a.a.b(context, str, bundle);
            } else {
                e.a().a(context, strC, str, bundle);
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.f("JCommonServiceHelper", "onAction failed", th);
        }
    }
}
