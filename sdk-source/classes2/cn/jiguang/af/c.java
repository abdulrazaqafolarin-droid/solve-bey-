package cn.jiguang.af;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class c extends RuntimeException {
    private final cn.jiguang.ag.c a;
    private final Throwable b;
    private final Thread c;
    private final boolean d;

    public c(cn.jiguang.ag.c cVar, Throwable th, Thread thread) {
        this(cVar, th, thread, false);
    }

    public cn.jiguang.ag.c a() {
        return this.a;
    }

    public Throwable b() {
        return this.b;
    }

    public Thread c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public c(cn.jiguang.ag.c cVar, Throwable th, Thread thread, boolean z) {
        this.a = cVar;
        this.b = th;
        this.c = thread;
        this.d = z;
    }
}
