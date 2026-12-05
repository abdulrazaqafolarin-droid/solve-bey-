package cn.jiguang.commons.a;

import android.content.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class gy {
    private static volatile Context a;

    private gy() {
    }

    public static Context a() {
        return a;
    }

    public static Context a(Context context) {
        if (a == null && context != null && a == null) {
            synchronized (gy.class) {
                try {
                    if (a == null) {
                        a = context.getApplicationContext();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }
}
