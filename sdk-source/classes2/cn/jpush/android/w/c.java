package cn.jpush.android.w;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private String a;
    private String b;
    private Map<String, String> e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f412h;
    private X509TrustManager l;
    private HostnameVerifier m;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f413i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f414j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f415k = false;
    private int c = -1;
    private int d = -1;
    private Map<String, String> f = new HashMap();

    public c(String str) {
        this.a = str;
    }

    public String a() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }

    public boolean d() {
        return this.f412h;
    }

    public boolean e() {
        return this.f415k;
    }

    public X509TrustManager f() {
        return this.l;
    }

    public HostnameVerifier g() {
        return this.m;
    }

    public byte[] h() {
        Object obj = this.f411g;
        if (obj != null) {
            if (obj instanceof String) {
                if (!TextUtils.isEmpty((CharSequence) obj)) {
                    return ((String) this.f411g).getBytes();
                }
            } else if (obj instanceof byte[]) {
                return (byte[]) obj;
            }
        }
        String strA = e.a(this.e);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return strA.getBytes();
    }

    public Map<String, String> i() {
        return this.f;
    }

    public boolean j() {
        return this.f413i;
    }

    public boolean k() {
        return this.f414j;
    }

    public String l() {
        return this.b;
    }

    public void a(Object obj) {
        this.f411g = obj;
    }

    public void a(String str) {
        this.b = str;
    }

    public void a(String str, String str2) {
        this.f.put(str, str2);
    }
}
