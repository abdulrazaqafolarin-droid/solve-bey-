package cn.jiguang.commons.a;

import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class dw implements Runnable {
    final /* synthetic */ ec a;
    final /* synthetic */ boolean b;
    final /* synthetic */ boolean c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;
    final /* synthetic */ dv f;

    public dw(dv dvVar, ec ecVar, boolean z, boolean z2, String str, String str2) {
        this.f = dvVar;
        this.a = ecVar;
        this.b = z;
        this.c = z2;
        this.d = str;
        this.e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.k(3069);
        try {
            String strH = dz.h();
            if (TextUtils.isEmpty(strH)) {
                this.a.k(3073);
                if (this.b) {
                    ea.a(this.c);
                    return;
                }
                return;
            }
            du unused = this.f.b;
            if (!du.a(strH)) {
                di.d("JSM", "no md5, skip d");
                this.a.k(3074);
                if (this.b) {
                    ea.a(this.c);
                    return;
                }
                return;
            }
            dx dxVarA = this.f.b.a(strH, this.d);
            if (!dxVarA.a) {
                StringBuilder sb = new StringBuilder("d f");
                sb.append(this.b ? ", no load" : "");
                di.e("JSM", sb.toString());
                if (this.b) {
                    ea.a(this.c);
                    return;
                }
                return;
            }
            this.a.k(3071);
            dz.f();
            dv.a(dxVarA.b);
            di.a("JSM", "d ok, load=" + this.b);
            if (this.b) {
                ea.a(this.e, this.c);
                if (dz.e()) {
                    dv dvVar = this.f;
                    dv.b();
                    dz.g();
                }
            }
        } catch (Throwable th) {
            this.a.k(3076);
            StringBuilder sb2 = new StringBuilder("err d");
            sb2.append(this.b ? " load" : "");
            sb2.append(": ");
            sb2.append(th.getMessage());
            di.e("JSM", sb2.toString());
            if (this.b) {
                ea.a(this.c);
            }
        }
    }
}
