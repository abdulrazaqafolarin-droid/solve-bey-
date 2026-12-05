package cn.jiguang.commons.a;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class dm {
    private String a;
    private String b;
    private byte[] c;
    private int e = -1;
    private Map<String, String> d = new HashMap();

    public dm() {
    }

    public final String a() {
        return this.b;
    }

    public final byte[] b() {
        return this.c;
    }

    public final int c() {
        return this.e;
    }

    public final Map<String, String> d() {
        return this.d;
    }

    public final String toString() {
        return "HttpResponse{responseBody='" + this.b + "', responseCode=" + this.e + '}';
    }

    public dm(String str) {
        this.a = str;
    }

    public final void a(int i2) {
        this.e = i2;
    }

    public final void a(String str) {
        this.b = str;
    }

    public final void a(String str, String str2) {
        Map<String, String> map = this.d;
        if (map != null) {
            map.put(str, str2);
        }
    }

    public final void a(byte[] bArr) {
        this.c = bArr;
    }
}
