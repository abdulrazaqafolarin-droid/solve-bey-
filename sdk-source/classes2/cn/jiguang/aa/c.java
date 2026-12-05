package cn.jiguang.aa;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.ar.n;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private static int a;
    private final Map<String, Integer> b;

    public static final class a {
        private static final c a = new c();
    }

    private c() {
        this.b = new HashMap();
    }

    public static c a() {
        return a.a;
    }

    public int b(int i2) {
        int i3 = a;
        if (i3 == 2 || i3 == 1) {
            return i3;
        }
        if (i2 == 1) {
            return 1;
        }
        if (i2 != 2) {
            return i3;
        }
        return 2;
    }

    public static void a(int i2) {
        if (i2 > 3 || i2 < 0) {
            return;
        }
        a = i2;
    }

    public void a(Context context, int i2) {
        String strA = n.a(context);
        boolean zEquals = "wifi".equals(strA);
        String strB = zEquals ? cn.jiguang.ar.a.a().b(context, false) : "";
        boolean zIsEmpty = TextUtils.isEmpty(strB);
        if (!zEquals || !zIsEmpty) {
            this.b.put(strA + strB, Integer.valueOf(i2));
        }
        if (zIsEmpty) {
            return;
        }
        l.a(context, (g<?>[]) new g[]{g.h(strB).a(Integer.valueOf(i2))});
    }
}
