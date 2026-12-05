package cn.jiguang.commons.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class q {
    private int a;
    private long b;
    private long c;
    private long d;
    private long e;
    private int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f188h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f189i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f190j;

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.f190j;
    }

    public final int c() {
        return this.a;
    }

    public final long d() {
        return this.e;
    }

    public final long e() {
        return this.f188h;
    }

    public final long f() {
        return this.d;
    }

    public final int g() {
        return this.f;
    }

    public final int h() {
        return this.f187g;
    }

    public final long i() {
        return this.f189i;
    }

    public final JSONObject j() {
        try {
            return new JSONObject().put("ci", this.a).put("sc", this.b).put("sr", this.c).put("bc", this.d).put("br", this.e).put("bg", this.f).put("md", this.f187g).put("rp", this.f188h).put("de", this.f189i).put("scc", this.f190j);
        } catch (JSONException unused) {
            return null;
        }
    }

    public final String toString() {
        return "JDataConfig{id=" + this.a + ", coolStartCollectDelay=" + this.b + ", reportDelay=" + this.c + ", collectInterval=" + this.d + ", reportInterval=" + this.e + ", backgroundState=" + this.f + ", methodFreq=" + this.f187g + ", registerProtectionTime=" + this.f188h + ", expiredTime=" + this.f189i + ", collectCount=" + this.f190j + '}';
    }

    public final void a(int i2) {
        this.b = i2;
    }

    public final void b(int i2) {
        this.f190j = i2;
    }

    public final void c(int i2) {
        this.e = i2;
    }

    public final void d(int i2) {
        this.c = i2;
    }

    public final void e(int i2) {
        this.a = i2;
    }

    public final void f(int i2) {
        this.d = i2;
    }

    public final void g(int i2) {
        this.f = i2;
    }

    public final void h(int i2) {
        this.f187g = i2;
    }

    public final void a(long j2) {
        this.f188h = j2;
    }

    public final void b(long j2) {
        this.f189i = j2;
    }
}
