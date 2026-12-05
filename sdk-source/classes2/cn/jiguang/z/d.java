package cn.jiguang.z;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.ar.u;
import cn.jiguang.e.l;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    public static boolean a(Context context) {
        String strA = cn.jiguang.e.a.a(context);
        String strE = cn.jiguang.d.a.e(context);
        cn.jiguang.r.f.c("InitHelper", "appkey=" + strE + " last=" + strA);
        if (!u.a(strA) && !"null".equals(strA) && strA.equalsIgnoreCase(strE)) {
            return false;
        }
        cn.jiguang.e.a.a(context, strE);
        cn.jiguang.r.f.d("InitHelper", "We found the appKey changed or register appkey empty. Will re-register.");
        cn.jiguang.v.b.a(context);
        return true;
    }

    public static void b(Context context) {
        String str = (String) l.a(context, cn.jiguang.e.g.am());
        if (!TextUtils.isEmpty(str)) {
            str.startsWith("1.");
        }
        if (TextUtils.isEmpty(str) || !"5.6.0".equals(str)) {
            l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.am().a("5.6.0")});
        }
    }
}
