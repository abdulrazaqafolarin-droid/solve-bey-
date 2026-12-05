package cn.jpush.android.v;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private long a = 0;
    private int b = 0;
    private int c = 0;
    private int d = 0;
    private String e = "";
    private long f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f406g = 0;

    public long a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public String d() {
        return this.e;
    }

    public long e() {
        return this.f406g;
    }

    public long f() {
        return this.f;
    }

    public String toString() {
        return "LocalNotificationDBData [ln_id=" + this.a + ", ln_count=" + this.b + ", ln_remove=" + this.c + ", ln_type=" + this.d + ", ln_extra=" + this.e + ", ln_trigger_time=" + this.f + ", ln_add_time=" + this.f406g + "]";
    }

    public void a(int i2) {
        this.b = i2;
    }

    public void b(int i2) {
        this.c = i2;
    }

    public void c(int i2) {
        this.d = i2;
    }

    public void a(long j2) {
        this.a = j2;
    }

    public void b(long j2) {
        this.f406g = j2;
    }

    public void c(long j2) {
        this.f = j2;
    }

    public void a(String str) {
        this.e = str;
    }
}
