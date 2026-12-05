package com.alibaba.android.alpha;

import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class ExecuteMonitor {
    public Map<String, Long> a = new HashMap();
    public long b;
    public long c;
    public Handler d;

    public synchronized Map<String, Long> a() {
        return this.a;
    }

    public final Handler b() {
        if (this.d == null) {
            this.d = new Handler(Looper.getMainLooper());
        }
        return this.d;
    }

    public long c() {
        return this.c;
    }

    public synchronized void d(String str, long j2) {
        try {
            AlphaLog.d(AlphaLog.GLOBAL_TAG, "AlphaTask-->Startup task %s cost time: %s ms, in thread: %s", str, Long.valueOf(j2), Thread.currentThread().getName());
            if (j2 >= AlphaConfig.f()) {
                g("AlphaTask %s run too long, cost time: %s", str, Long.valueOf(j2));
            }
            this.a.put(str, Long.valueOf(j2));
        } catch (Throwable th) {
            throw th;
        }
    }

    public void e() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
        this.c = jCurrentTimeMillis;
        AlphaLog.d(AlphaLog.GLOBAL_TAG, "tm start up cost time: %s ms", Long.valueOf(jCurrentTimeMillis));
    }

    public void f() {
        this.b = System.currentTimeMillis();
    }

    public final void g(final String str, final Object... objArr) {
        if (AlphaConfig.h()) {
            b().post(new Runnable() { // from class: com.alibaba.android.alpha.ExecuteMonitor.1
                @Override // java.lang.Runnable
                public void run() {
                    Object[] objArr2 = objArr;
                    Toast.makeText(AlphaConfig.a(), objArr2 == null ? str : String.format(str, objArr2), 0).show();
                }
            });
        }
    }
}
