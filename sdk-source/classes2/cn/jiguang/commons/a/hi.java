package cn.jiguang.commons.a;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class hi implements Runnable {
    private final Runnable a;
    private final String b;
    private final AtomicBoolean c = new AtomicBoolean(false);

    public hi(Runnable runnable, String str) {
        this.a = runnable;
        this.b = str;
    }

    public final void a() {
        this.c.set(true);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        try {
            if (!this.c.get() && (runnable = this.a) != null) {
                runnable.run();
            }
        } catch (Throwable unused) {
        }
        hg.c.remove(this.b, this);
    }
}
