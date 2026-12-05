package com.applovin.impl.sdk;

import com.applovin.impl.g7;
import com.applovin.impl.x4;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private final k a;
    private final WeakReference b;
    private final WeakReference c;
    private g7 d;

    private b(com.applovin.impl.t1 t1Var, a.InterfaceC0056a interfaceC0056a, k kVar) {
        this.b = new WeakReference(t1Var);
        this.c = new WeakReference(interfaceC0056a);
        this.a = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        d();
        this.a.f().a(this);
    }

    public com.applovin.impl.t1 b() {
        return (com.applovin.impl.t1) this.b.get();
    }

    public void d() {
        a();
        com.applovin.impl.t1 t1VarB = b();
        if (t1VarB == null) {
            return;
        }
        t1VarB.setExpired();
        a.InterfaceC0056a interfaceC0056a = (a.InterfaceC0056a) this.c.get();
        if (interfaceC0056a == null) {
            return;
        }
        interfaceC0056a.onAdExpired(t1VarB);
    }

    public static b a(com.applovin.impl.t1 t1Var, a.InterfaceC0056a interfaceC0056a, k kVar) {
        b bVar = new b(t1Var, interfaceC0056a, kVar);
        bVar.a(t1Var.getTimeToLiveMillis());
        return bVar;
    }

    public void a(long j2) {
        a();
        if (((Boolean) this.a.a(x4.b1)).booleanValue() || !this.a.m0().isApplicationPaused()) {
            this.d = g7.a(j2, this.a, new Runnable() { // from class: com.applovin.impl.sdk.z
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c();
                }
            });
        }
    }

    public void a() {
        g7 g7Var = this.d;
        if (g7Var != null) {
            g7Var.a();
            this.d = null;
        }
    }
}
