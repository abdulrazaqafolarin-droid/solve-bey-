package cn.jiguang.ag;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class c {
    private final transient Thread a;
    private String b;
    private Boolean c;

    public c() {
        this(null);
    }

    public String a() {
        return this.b;
    }

    public Boolean b() {
        return this.c;
    }

    public c(Thread thread) {
        this.a = thread;
    }

    public void a(Boolean bool) {
        this.c = bool;
    }

    public void a(String str) {
        this.b = str;
    }
}
