package com.apm.insight.b;

import androidx.annotation.CallSuper;

/* JADX INFO: compiled from: AbsLooperDispatchListener.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class e {
    public static long a;
    public static long b;
    public volatile boolean c = false;

    public boolean a() {
        return false;
    }

    @CallSuper
    public void b(String str) {
        this.c = false;
    }

    @CallSuper
    public void a(String str) {
        this.c = true;
    }
}
