package cn.jiguang.af;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class f implements e {
    private final Handler a;

    public f() {
        this(Looper.getMainLooper());
    }

    @Override // cn.jiguang.af.e
    public Thread a() {
        return this.a.getLooper().getThread();
    }

    public f(Looper looper) {
        this.a = new Handler(looper);
    }

    @Override // cn.jiguang.af.e
    public void a(Runnable runnable) {
        this.a.post(runnable);
    }
}
