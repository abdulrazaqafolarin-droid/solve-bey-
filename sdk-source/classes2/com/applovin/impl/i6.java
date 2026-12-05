package com.applovin.impl;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class i6 extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final WeakReference f851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f852h;

    public i6(s4 s4Var, Object obj, String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
        this.f851g = new WeakReference(s4Var);
        this.f852h = obj;
    }

    public static void a(long j2, s4 s4Var, Object obj, String str, com.applovin.impl.sdk.k kVar) {
        if (j2 <= 0) {
            return;
        }
        kVar.q0().a(new i6(s4Var, obj, str, kVar), d6.b.TIMEOUT, j2);
    }

    @Override // java.lang.Runnable
    public void run() {
        s4 s4Var = (s4) this.f851g.get();
        if (s4Var == null || s4Var.d()) {
            return;
        }
        this.a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.a.O().d(this.b, "Attempting to timeout pending task " + s4Var.c() + " with " + this.f852h);
        }
        s4Var.c(this.f852h);
    }
}
