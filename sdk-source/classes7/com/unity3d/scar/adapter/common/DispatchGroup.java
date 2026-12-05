package com.unity3d.scar.adapter.common;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class DispatchGroup {
    public int a = 0;
    public Runnable b;

    public final void a() {
        Runnable runnable;
        if (this.a > 0 || (runnable = this.b) == null) {
            return;
        }
        runnable.run();
    }

    public synchronized void enter() {
        this.a++;
    }

    public synchronized void leave() {
        this.a--;
        a();
    }

    public void notify(Runnable runnable) {
        this.b = runnable;
        a();
    }
}
