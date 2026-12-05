package cn.jiguang.r;

import android.content.Context;
import cn.jiguang.e.m;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    public static synchronized void a(Context context) {
        m.a(context, 1);
        f.c("LogRefManager", "Log reference count increased to: 1");
    }

    public static synchronized void b(Context context) {
        int iC = m.c(context);
        if (iC > 0) {
            int i2 = iC - 1;
            m.a(context, i2);
            f.c("LogRefManager", "Log reference count decreased to: " + i2);
        }
    }

    public static synchronized boolean c(Context context) {
        boolean z;
        z = m.c(context) == 0;
        f.c("LogRefManager", "Can clear log: " + z);
        return z;
    }
}
