package cn.jiguang.ag;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class a extends RuntimeException {
    private final Thread a;

    public a(String str, Thread thread) {
        super(str);
        this.a = thread;
        setStackTrace(thread.getStackTrace());
    }

    public Thread a() {
        return this.a;
    }
}
