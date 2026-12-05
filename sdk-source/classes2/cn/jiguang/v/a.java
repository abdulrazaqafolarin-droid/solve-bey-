package cn.jiguang.v;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.r.f;
import cn.jiguang.z.d;
import cn.jiguang.z.g;
import cn.jiguang.z.h;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private static boolean a;

    private static void a() {
        if (a) {
            return;
        }
        a = true;
        f.c("JCoreActionImpl", "init jcore impl ,version:" + cn.jiguang.a.a.c + ",local version:" + JConstants.SDK_VERSION_INT);
        d.a(cn.jiguang.ar.d.a());
    }

    public static synchronized void a(Context context) {
        try {
            int iD = cn.jiguang.l.a.d();
            int iE = cn.jiguang.l.a.e();
            f.c("JCoreActionImpl", "custom:" + iD + ",dynamic:" + iE);
            cn.jiguang.c.b.a(context, "core", iD, iE, cn.jiguang.a.a.d);
            d.b(cn.jiguang.ar.d.a());
        } catch (Throwable th) {
            f.j("JCoreActionImpl", "sdk type call failed:" + th.getMessage());
        }
    }

    public static void a(Context context, String str, Bundle bundle) {
        StringBuilder sb;
        a();
        if (TextUtils.isEmpty(str)) {
            f.j("JCoreActionImpl", "handleAction Failed,action is empty");
            return;
        }
        boolean z = JConstants.isCallInit.get();
        f.c("JCoreActionImpl", " isCallInit=" + z);
        f.c("JCoreActionImpl", "handleAction action:" + str);
        String string = bundle != null ? bundle.getString("sdk_type") : "";
        String string2 = null;
        if (str.equals("a1")) {
            if (bundle != null) {
                try {
                    string2 = bundle.getString("report_data");
                } catch (Throwable th) {
                    th = th;
                    sb = new StringBuilder();
                }
            }
            b.a(context, (Object) string2);
            return;
        }
        if (str.equals("a12")) {
            if (bundle != null) {
                try {
                    string2 = bundle.getString("save_data");
                } catch (Throwable th2) {
                    th = th2;
                    sb = new StringBuilder();
                }
            }
            cn.jiguang.ah.c.a().a(string2);
            return;
        }
        if (str.startsWith("tcp_")) {
            if (z) {
                h.b().a(context, str, bundle);
                return;
            }
            return;
        }
        if (str.equals("a2")) {
            if (z) {
                g.a().a(context, true);
                return;
            }
            return;
        } else {
            if (str.equals("a3")) {
                cn.jiguang.z.c.a().a(context, string, bundle);
                return;
            }
            if (str.equals("a4")) {
                b.a(context, bundle);
                return;
            } else if (str.equals("a14")) {
                b.b(context, bundle);
                return;
            } else {
                if (str.equals("a15")) {
                    cn.jiguang.c.b.a(context, bundle);
                    return;
                }
                return;
            }
        }
        sb.append("report failed:");
        sb.append(th.getMessage());
        f.i("JCoreActionImpl", sb.toString());
    }
}
