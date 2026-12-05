package cn.jpush.android.w;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    private String a;
    private String b;
    private Map<String, Object> c;
    private int d;
    private boolean e;
    private boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f416g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f417h;

    public d() {
        this.f416g = -1;
        this.f417h = -1;
        this.c = new HashMap();
    }

    public String a() {
        return this.b;
    }

    public int b() {
        return this.f416g;
    }

    public String toString() {
        return "HttpResponse{responseBody='" + this.b + "', responseCode=" + this.f416g + '}';
    }

    public d(String str) {
        this.f416g = -1;
        this.f417h = -1;
        this.a = str;
        this.d = 0;
        this.e = false;
        this.f = false;
        this.c = new HashMap();
    }

    public void a(int i2) {
        this.f416g = i2;
    }

    public void b(int i2) {
        this.f417h = i2;
    }

    public void a(String str) {
        this.b = str;
    }

    public void a(String str, String str2) {
        Map<String, Object> map = this.c;
        if (map != null) {
            map.put(str, str2);
        }
    }
}
