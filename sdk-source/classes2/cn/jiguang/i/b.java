package cn.jiguang.i;

import android.text.TextUtils;
import cn.jiguang.ar.u;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private static long a = 1;

    public static long a() {
        long j2 = a + 1;
        a = j2;
        if (j2 >= 2147483647L) {
            a = 1L;
        }
        return a;
    }

    public static byte[] a(long j2, String str) {
        cn.jiguang.j.a aVar = new cn.jiguang.j.a(20480);
        aVar.a(0);
        aVar.a(j2);
        if (str != null && !TextUtils.isEmpty(str)) {
            aVar.a(u.j(str));
        }
        return aVar.a();
    }
}
