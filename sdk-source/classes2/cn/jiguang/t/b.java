package cn.jiguang.t;

import android.content.Context;
import android.util.Base64;
import cn.jiguang.af.i;
import cn.jiguang.ar.u;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private Context a;
    private byte[] b;
    private String c;
    private String d;
    private String e;
    private String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g.a f260h;

    public b(Context context, g.a aVar) {
        this.a = context;
        this.f260h = aVar;
        this.b = aVar.d();
    }

    public void a() {
        String str;
        String strC;
        try {
            cn.jiguang.r.f.c("AuthenticationHeaders", "buildHeaders authentication headers...");
            int iD = this.f260h.f().d();
            Integer numValueOf = Integer.valueOf(iD);
            cn.jiguang.r.f.c("AuthenticationHeaders", "keyType: " + numValueOf);
            if (1 == iD) {
                strC = this.f260h.f().c();
                this.c = "5.2";
            } else {
                String strEncodeToString = Base64.encodeToString(this.f260h.f().a(), 2);
                if (3 == iD) {
                    str = "5.0";
                } else {
                    if (2 == iD) {
                        str = "5.1";
                    } else {
                        cn.jiguang.r.f.m("AuthenticationHeaders", "unknown keyType = " + numValueOf);
                    }
                    strC = strEncodeToString;
                }
                this.c = str;
                strC = strEncodeToString;
            }
            cn.jiguang.r.f.c("AuthenticationHeaders", "Version set: " + this.c);
            this.d = "Basic " + Base64.encodeToString((cn.jiguang.d.a.e(this.a) + ":" + strC).getBytes(), 2);
            this.e = Base64.encodeToString((this.f260h.a() + ":" + cn.jiguang.a.a.c + "_jcore_android:" + this.f260h.e() + ":" + this.f260h.g()).getBytes(), 2);
            this.f259g = String.valueOf(System.currentTimeMillis());
            String strD = u.d(this.f260h.b());
            StringBuilder sb = new StringBuilder();
            sb.append(strD);
            sb.append(this.f259g);
            this.f = i.a(u.d(sb.toString()), this.d + this.e + this.f259g + this.c + u.d(this.b));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("");
            sb2.append(this);
            cn.jiguang.r.f.c("AuthenticationHeaders", sb2.toString());
        } catch (Throwable th) {
            cn.jiguang.r.f.d("AuthenticationHeaders", "Exception in init: " + th.getMessage(), th);
        }
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.f;
    }

    public String e() {
        return this.f259g;
    }

    public String f() {
        return this.c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AuthenticationHeaders{version='");
        sb.append(this.c);
        sb.append('\'');
        sb.append(", bodyLen=");
        byte[] bArr = this.b;
        sb.append(bArr == null ? 0 : bArr.length);
        sb.append(", authorizationLen=");
        String str = this.d;
        sb.append(str == null ? 0 : str.length());
        sb.append(", tokenLen=");
        String str2 = this.e;
        sb.append(str2 == null ? 0 : str2.length());
        sb.append(", signLen=");
        String str3 = this.f;
        sb.append(str3 != null ? str3.length() : 0);
        sb.append(", timestamp='");
        sb.append(this.f259g);
        sb.append('\'');
        sb.append('}');
        return sb.toString();
    }
}
