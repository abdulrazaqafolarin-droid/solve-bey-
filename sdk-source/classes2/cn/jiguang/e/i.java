package cn.jiguang.e;

import android.os.SystemClock;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class i<T> {
    private final h a;
    private final a<T> b;
    private volatile T d;
    private volatile h.b e;
    private final Object c = new Object();
    private volatile long f = Long.MIN_VALUE;

    public interface a<T> {
    }

    public i(h hVar, a<T> aVar) {
        this.a = hVar;
        this.b = aVar;
    }

    public T a() {
        return this.d;
    }

    public void a(T t) {
        synchronized (this.c) {
            this.d = t;
            this.e = null;
            this.f = SystemClock.elapsedRealtime();
        }
    }
}
