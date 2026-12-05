package com.applovin.impl;

import android.app.Activity;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class k5 extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Activity f861h;

    public k5(List list, Activity activity, com.applovin.impl.sdk.k kVar) {
        super("TaskAutoInitAdapters", kVar, true);
        this.f860g = list;
        this.f861h = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(k3 k3Var) {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Auto-initing adapter: " + k3Var);
        }
        this.a.S().a(k3Var, this.f861h);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f860g.size() > 0) {
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVar = this.c;
                String str = this.b;
                StringBuilder sb = new StringBuilder();
                sb.append("Auto-initing ");
                sb.append(this.f860g.size());
                sb.append(" adapters");
                sb.append(this.a.s0().c() ? " in test mode" : "");
                sb.append("...");
                oVar.a(str, sb.toString());
            }
            if (TextUtils.isEmpty(this.a.V())) {
                this.a.O0();
            } else if (!this.a.G0()) {
                com.applovin.impl.sdk.o.h("AppLovinSdk", "Auto-initing adapters for non-MAX mediation provider: " + this.a.V());
            }
            if (this.f861h == null) {
                com.applovin.impl.sdk.o.h("AppLovinSdk", "\n**********\nAttempting to init 3rd-party SDKs without an Activity instance.\n**********\n");
            }
            for (final k3 k3Var : this.f860g) {
                if (k3Var.s()) {
                    this.a.q0().a(new Runnable() { // from class: com.applovin.impl.jb
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.a(k3Var);
                        }
                    }, d6.b.MEDIATION);
                } else {
                    this.a.O();
                    if (com.applovin.impl.sdk.o.a()) {
                        this.a.O().a(this.b, "Skipping eager auto-init for adapter " + k3Var);
                    }
                }
            }
        }
    }
}
