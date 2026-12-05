package cn.jiguang.commons.a;

import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class dl {
    private String a;
    private String b;
    private byte[] f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Deprecated
    private X509TrustManager f115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Deprecated
    private HostnameVerifier f116j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f113g = true;
    private int c = -1;
    private int d = -1;
    private Map<String, String> e = new HashMap();

    public dl(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    @Deprecated
    public final X509TrustManager d() {
        return this.f115i;
    }

    @Deprecated
    public final HostnameVerifier e() {
        return this.f116j;
    }

    public final byte[] f() {
        return this.f;
    }

    public final Map<String, String> g() {
        return this.e;
    }

    public final String h() {
        return this.b;
    }

    public final boolean i() {
        return this.f113g;
    }

    public final Object j() {
        return this.f114h;
    }

    public final void a(int i2) {
        this.c = 15000;
    }

    public final void b(int i2) {
        this.d = 15000;
    }

    public final void a(Object obj) {
        this.f114h = obj;
    }

    public final void b(String str) {
        this.b = str;
    }

    public final void a(String str) {
        byte[] bytes;
        if (str == null) {
            bytes = null;
        } else {
            try {
                this.f = str.getBytes("UTF-8");
                return;
            } catch (Throwable unused) {
                bytes = str.getBytes();
            }
        }
        this.f = bytes;
    }

    public final void a(String str, String str2) {
        this.e.put(str, str2);
    }

    public final void a(Map<String, String> map) {
        if (map != null) {
            this.e.putAll(map);
        }
    }

    public final void a(boolean z) {
        this.f113g = false;
    }

    public final void a(byte[] bArr) {
        this.f = bArr;
    }
}
