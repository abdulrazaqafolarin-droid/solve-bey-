package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.k;
import com.applovin.impl.u4;
import com.applovin.impl.x4;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private String a;
    private String b;
    private Map c;
    private Map d;
    private final JSONObject e;
    private String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f1072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f1073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1074i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f1075j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f1076k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final u4.a p;
    private final boolean q;
    private final boolean r;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.network.a$a, reason: collision with other inner class name */
    public static class C0060a {
        String a;
        String b;
        String c;
        Map e;
        JSONObject f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f1077g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f1079i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f1080j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f1081k;
        boolean m;
        boolean n;
        boolean o;
        boolean p;
        u4.a q;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f1078h = 1;
        boolean l = true;
        Map d = new HashMap();

        public C0060a(k kVar) {
            this.f1079i = ((Integer) kVar.a(x4.T2)).intValue();
            this.f1080j = ((Integer) kVar.a(x4.S2)).intValue();
            this.m = ((Boolean) kVar.a(x4.p3)).booleanValue();
            this.n = ((Boolean) kVar.a(x4.k5)).booleanValue();
            this.q = u4.a.a(((Integer) kVar.a(x4.l5)).intValue());
            this.p = ((Boolean) kVar.a(x4.K5)).booleanValue();
        }

        public C0060a a(Map map) {
            this.e = map;
            return this;
        }

        public C0060a b(String str) {
            this.b = str;
            return this;
        }

        public C0060a c(String str) {
            this.a = str;
            return this;
        }

        public C0060a d(boolean z) {
            this.l = z;
            return this;
        }

        public C0060a e(boolean z) {
            this.m = z;
            return this;
        }

        public C0060a f(boolean z) {
            this.o = z;
            return this;
        }

        public C0060a a(JSONObject jSONObject) {
            this.f = jSONObject;
            return this;
        }

        public C0060a b(Map map) {
            this.d = map;
            return this;
        }

        public C0060a c(int i2) {
            this.f1079i = i2;
            return this;
        }

        public C0060a a(String str) {
            this.c = str;
            return this;
        }

        public C0060a b(int i2) {
            this.f1080j = i2;
            return this;
        }

        public C0060a c(boolean z) {
            this.f1081k = z;
            return this;
        }

        public C0060a a(Object obj) {
            this.f1077g = obj;
            return this;
        }

        public C0060a b(boolean z) {
            this.p = z;
            return this;
        }

        public C0060a a(int i2) {
            this.f1078h = i2;
            return this;
        }

        public C0060a a(boolean z) {
            this.n = z;
            return this;
        }

        public C0060a a(u4.a aVar) {
            this.q = aVar;
            return this;
        }

        public a a() {
            return new a(this);
        }
    }

    public a(C0060a c0060a) {
        this.a = c0060a.b;
        this.b = c0060a.a;
        this.c = c0060a.d;
        this.d = c0060a.e;
        this.e = c0060a.f;
        this.f = c0060a.c;
        this.f1072g = c0060a.f1077g;
        int i2 = c0060a.f1078h;
        this.f1073h = i2;
        this.f1074i = i2;
        this.f1075j = c0060a.f1079i;
        this.f1076k = c0060a.f1080j;
        this.l = c0060a.f1081k;
        this.m = c0060a.l;
        this.n = c0060a.m;
        this.o = c0060a.n;
        this.p = c0060a.q;
        this.q = c0060a.o;
        this.r = c0060a.p;
    }

    public void a(String str) {
        this.a = str;
    }

    public void b(String str) {
        this.b = str;
    }

    public int c() {
        return this.f1073h - this.f1074i;
    }

    public Object d() {
        return this.f1072g;
    }

    public u4.a e() {
        return this.p;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.a;
        if (str == null ? aVar.a != null : !str.equals(aVar.a)) {
            return false;
        }
        Map map = this.c;
        if (map == null ? aVar.c != null : !map.equals(aVar.c)) {
            return false;
        }
        Map map2 = this.d;
        if (map2 == null ? aVar.d != null : !map2.equals(aVar.d)) {
            return false;
        }
        String str2 = this.f;
        if (str2 == null ? aVar.f != null : !str2.equals(aVar.f)) {
            return false;
        }
        String str3 = this.b;
        if (str3 == null ? aVar.b != null : !str3.equals(aVar.b)) {
            return false;
        }
        JSONObject jSONObject = this.e;
        if (jSONObject == null ? aVar.e != null : !jSONObject.equals(aVar.e)) {
            return false;
        }
        Object obj2 = this.f1072g;
        if (obj2 == null ? aVar.f1072g == null : obj2.equals(aVar.f1072g)) {
            return this.f1073h == aVar.f1073h && this.f1074i == aVar.f1074i && this.f1075j == aVar.f1075j && this.f1076k == aVar.f1076k && this.l == aVar.l && this.m == aVar.m && this.n == aVar.n && this.o == aVar.o && this.p == aVar.p && this.q == aVar.q && this.r == aVar.r;
        }
        return false;
    }

    public String f() {
        return this.a;
    }

    public Map g() {
        return this.d;
    }

    public String h() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.a;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.b;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Object obj = this.f1072g;
        int iHashCode5 = ((((((((((((((((((((((iHashCode4 + (obj != null ? obj.hashCode() : 0)) * 31) + this.f1073h) * 31) + this.f1074i) * 31) + this.f1075j) * 31) + this.f1076k) * 31) + (this.l ? 1 : 0)) * 31) + (this.m ? 1 : 0)) * 31) + (this.n ? 1 : 0)) * 31) + (this.o ? 1 : 0)) * 31) + this.p.b()) * 31) + (this.q ? 1 : 0)) * 31) + (this.r ? 1 : 0);
        Map map = this.c;
        if (map != null) {
            iHashCode5 = (iHashCode5 * 31) + map.hashCode();
        }
        Map map2 = this.d;
        if (map2 != null) {
            iHashCode5 = (iHashCode5 * 31) + map2.hashCode();
        }
        JSONObject jSONObject = this.e;
        if (jSONObject == null) {
            return iHashCode5;
        }
        char[] charArray = jSONObject.toString().toCharArray();
        Arrays.sort(charArray);
        return (iHashCode5 * 31) + new String(charArray).hashCode();
    }

    public Map i() {
        return this.c;
    }

    public int j() {
        return this.f1074i;
    }

    public int k() {
        return this.f1076k;
    }

    public int l() {
        return this.f1075j;
    }

    public boolean m() {
        return this.o;
    }

    public boolean n() {
        return this.l;
    }

    public boolean o() {
        return this.r;
    }

    public boolean p() {
        return this.m;
    }

    public boolean q() {
        return this.n;
    }

    public boolean r() {
        return this.q;
    }

    public String toString() {
        return "HttpRequest {endpoint=" + this.a + ", backupEndpoint=" + this.f + ", httpMethod=" + this.b + ", httpHeaders=" + this.d + ", body=" + this.e + ", emptyResponse=" + this.f1072g + ", initialRetryAttempts=" + this.f1073h + ", retryAttemptsLeft=" + this.f1074i + ", timeoutMillis=" + this.f1075j + ", retryDelayMillis=" + this.f1076k + ", exponentialRetries=" + this.l + ", retryOnAllErrors=" + this.m + ", retryOnNoConnection=" + this.n + ", encodingEnabled=" + this.o + ", encodingType=" + this.p + ", trackConnectionSpeed=" + this.q + ", gzipBodyEncoding=" + this.r + '}';
    }

    public String a() {
        return this.f;
    }

    public JSONObject b() {
        return this.e;
    }

    public void a(int i2) {
        this.f1074i = i2;
    }

    public static C0060a a(k kVar) {
        return new C0060a(kVar);
    }
}
