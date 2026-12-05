package cn.jiguang.an;

import android.os.Looper;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class a {
    private static boolean a(long j2) {
        return Looper.getMainLooper().getThread().getId() == j2;
    }

    public static boolean a(Thread thread) {
        return a(thread.getId());
    }
}
