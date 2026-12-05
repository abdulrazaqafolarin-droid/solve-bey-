package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class l6 extends i5 implements q0.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.applovin.impl.sdk.network.a f882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q0.e f883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d6.b f884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private x4 f885j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private x4 f886k;
    protected q0.b l;

    public l6(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
        this(aVar, kVar, false);
    }

    public abstract void a(String str, int i2, String str2, Object obj);

    public abstract void a(String str, Object obj, int i2);

    @Override // java.lang.Runnable
    public void run() {
        q0 q0VarW = b().w();
        if (!b().E0() && !b().B0()) {
            com.applovin.impl.sdk.o.h("AppLovinSdk", "AppLovin SDK is disabled");
            a(this.f882g.f(), -22, null, null);
        } else if (!StringUtils.isValidString(this.f882g.f()) || this.f882g.f().length() < 4) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.b(this.b, "Task has an invalid or null request endpoint.");
            }
            a(this.f882g.f(), AppLovinErrorCodes.INVALID_URL, null, null);
        } else {
            if (TextUtils.isEmpty(this.f882g.h())) {
                this.f882g.b(this.f882g.b() != null ? "POST" : "GET");
            }
            q0VarW.a(this.f882g, this.l, this.f883h);
        }
    }

    public class a implements q0.e {
        final /* synthetic */ com.applovin.impl.sdk.k a;

        public a(com.applovin.impl.sdk.k kVar) {
            this.a = kVar;
        }

        @Override // com.applovin.impl.q0.e
        public void a(String str, Object obj, int i2) {
            l6.this.f882g.a(0);
            l6.this.a(str, obj, i2);
        }

        @Override // com.applovin.impl.q0.e
        public void a(String str, int i2, String str2, Object obj) {
            long millis;
            boolean z = false;
            boolean z2 = i2 < 200 || i2 >= 500;
            boolean z3 = i2 == 429;
            boolean z4 = i2 != -1009 || l6.this.f882g.q();
            boolean z5 = (i2 == -900 || i2 == -1000) ? false : true;
            if (z4 && z5 && (z2 || z3 || l6.this.f882g.p())) {
                String strA = l6.this.f882g.a();
                if (l6.this.f882g.j() <= 0) {
                    if (strA != null && strA.equals(l6.this.f882g.f())) {
                        l6 l6Var = l6.this;
                        l6Var.a(l6Var.f886k);
                    } else {
                        l6 l6Var2 = l6.this;
                        l6Var2.a(l6Var2.f885j);
                    }
                    l6 l6Var3 = l6.this;
                    l6Var3.a(l6Var3.f882g.f(), i2, str2, obj);
                    return;
                }
                com.applovin.impl.sdk.o oVar = l6.this.c;
                if (com.applovin.impl.sdk.o.a()) {
                    l6 l6Var4 = l6.this;
                    l6Var4.c.k(l6Var4.b, "Unable to send request due to server failure (code " + i2 + "). " + l6.this.f882g.j() + " attempts left, retrying in " + TimeUnit.MILLISECONDS.toSeconds(l6.this.f882g.k()) + " seconds...");
                }
                int iJ = l6.this.f882g.j() - 1;
                l6.this.f882g.a(iJ);
                if (iJ == 0) {
                    l6 l6Var5 = l6.this;
                    l6Var5.a(l6Var5.f885j);
                    if (StringUtils.isValidString(strA) && strA.length() >= 4) {
                        com.applovin.impl.sdk.o oVar2 = l6.this.c;
                        if (com.applovin.impl.sdk.o.a()) {
                            l6 l6Var6 = l6.this;
                            l6Var6.c.d(l6Var6.b, "Switching to backup endpoint " + strA);
                        }
                        l6.this.f882g.a(strA);
                        z = true;
                    }
                }
                if (((Boolean) this.a.a(x4.g3)).booleanValue() && z) {
                    millis = 0;
                } else {
                    millis = l6.this.f882g.n() ? TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, l6.this.f882g.c())) : l6.this.f882g.k();
                }
                d6 d6VarQ0 = this.a.q0();
                l6 l6Var7 = l6.this;
                d6VarQ0.a(l6Var7, l6Var7.f884i, millis);
                return;
            }
            l6 l6Var8 = l6.this;
            l6Var8.a(l6Var8.f882g.f(), i2, str2, obj);
        }
    }

    public l6(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar, boolean z) {
        super("TaskRepeatRequest", kVar, z);
        this.f884i = d6.b.OTHER;
        if (aVar == null) {
            throw new IllegalArgumentException("No request specified");
        }
        a(aVar.f());
        this.f882g = aVar;
        this.l = new q0.b();
        this.f883h = new a(kVar);
    }

    public void b(x4 x4Var) {
        this.f886k = x4Var;
    }

    public void c(x4 x4Var) {
        this.f885j = x4Var;
    }

    public void a(d6.b bVar) {
        this.f884i = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(x4 x4Var) {
        if (x4Var != null) {
            b().o0().a(x4Var, x4Var.a());
        }
    }
}
