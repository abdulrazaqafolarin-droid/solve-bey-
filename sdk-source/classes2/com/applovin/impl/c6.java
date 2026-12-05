package com.applovin.impl;

import android.app.Activity;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c6 extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f752g;

    public c6(com.applovin.impl.sdk.k kVar) {
        super("TaskInitializeSdk", kVar, true);
        this.f752g = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, p2 p2Var, Exception exc) {
        if (exc != null) {
            this.f752g.D().a("license_validation", exc);
        }
        this.f752g.q0().a(new s6(this.f752g, p2Var, exc));
    }

    private void g() {
        String str;
        String str2;
        boolean zC = this.f752g.o0().c();
        Map mapP = this.f752g.A().p();
        Map mapM = this.f752g.A().M();
        String strA = zC ? this.f752g.A().f().a() : "<Enable verbose logging to see the GAID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        if (zC) {
            str = mapP.get("idfv") + " (use this for test devices)";
        } else {
            str = "<Enable verbose logging to see the App Set ID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        }
        v2 v2Var = new v2();
        v2Var.a().a("=====AppLovin SDK=====");
        v2Var.a("===SDK Versions===").a("Version", AppLovinSdk.VERSION).a("Plugin Version", this.f752g.a(x4.L3)).a("Ad Review Version", j.b()).a("OM SDK Version", this.f752g.e0().c());
        v2Var.a("===Device Info===").a("OS", n7.d()).a("GAID", strA).a("App Set ID", str).a("Model", mapP.get("model")).a("Locale", mapP.get("locale")).a("Emulator", mapP.get("sim")).a("Tablet", mapP.get("is_tablet"));
        v2Var.a("===App Info===").a("Application ID", mapM.get("package_name")).a("Target SDK", mapM.get("target_sdk"));
        v2Var.a("===SDK Settings===").a("SDK Key", this.f752g.i0()).a("Mediation Provider", this.f752g.V()).a("TG", m7.a(this.f752g)).a("MD", this.f752g.a(x4.t)).a("Test Mode On", Boolean.valueOf(this.f752g.s0().c())).a("Verbose Logging On", Boolean.valueOf(zC));
        v2Var.a("===Privacy States===\nPlease review AppLovin MAX documentation to be compliant with regional privacy policies.").a(p0.a(a()));
        v2Var.a("===MAX Terms and Privcay Policy Flow===");
        u0 u0VarX = this.f752g.x();
        boolean zJ = u0VarX.j();
        v2Var.a("Enabled", Boolean.valueOf(zJ));
        if (zJ) {
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography = this.f752g.v().getConsentFlowUserGeography();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeographyD = u0VarX.d();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography2 = AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
            String str3 = "Other";
            if (consentFlowUserGeography == consentFlowUserGeography2) {
                str2 = "GDPR";
            } else {
                str2 = consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER ? "Other" : "Unknown";
            }
            v2Var.a("Consent Flow Geography", str2);
            if (n7.c(this.f752g)) {
                if (consentFlowUserGeographyD == consentFlowUserGeography2) {
                    str3 = "GDPR";
                } else if (consentFlowUserGeography != AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER) {
                    str3 = "None";
                }
                v2Var.a("Debug User Geography", str3);
            }
        }
        v2Var.a("Privacy Policy URI", u0VarX.f()).a("Terms of Service URI", u0VarX.h());
        v2Var.a("===CMP (CONSENT MANAGEMENT PLATFORM)===").a(this.f752g.r0().i());
        v2Var.a();
        com.applovin.impl.sdk.o.g("AppLovinSdk", v2Var.toString());
    }

    private void h() {
        Long l = (Long) this.f752g.a(x4.y);
        if (l.longValue() < 0) {
            return;
        }
        Boolean bool = (Boolean) a5.a(z4.f1149i, Boolean.FALSE, com.applovin.impl.sdk.k.o());
        Boolean bool2 = (Boolean) this.f752g.a(x4.z);
        if (!bool.booleanValue() || bool2.booleanValue()) {
            this.f752g.N().a(l.longValue()).a(this.f752g.q0().a("lv_task"), new s4.b() { // from class: com.applovin.impl.j9
                @Override // com.applovin.impl.s4.b
                public final void a(boolean z, Object obj, Object obj2) {
                    this.a.a(z, (p2) obj, (Exception) obj2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x01e8 A[PHI: r8 r9 r10
  0x01e8: PHI (r8v18 com.applovin.impl.sdk.o) = (r8v14 com.applovin.impl.sdk.o), (r8v66 com.applovin.impl.sdk.o) binds: [B:45:0x01e6, B:32:0x0179] A[DONT_GENERATE, DONT_INLINE]
  0x01e8: PHI (r9v9 java.lang.String) = (r9v8 java.lang.String), (r9v18 java.lang.String) binds: [B:45:0x01e6, B:32:0x0179] A[DONT_GENERATE, DONT_INLINE]
  0x01e8: PHI (r10v4 java.lang.StringBuilder) = (r10v3 java.lang.StringBuilder), (r10v8 java.lang.StringBuilder) binds: [B:45:0x01e6, B:32:0x0179] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    public void run() {
        com.applovin.impl.sdk.o oVar;
        String str;
        StringBuilder sb;
        String str2 = "failed";
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Initializing AppLovin SDK v" + AppLovinSdk.VERSION + "...");
        }
        try {
            this.f752g.G().b(a());
            this.f752g.G().e(a());
            this.f752g.q0().a((i5) new j5(this.f752g), d6.b.OTHER);
            this.f752g.A().b0();
            this.f752g.l0().c();
            this.f752g.y().l();
            if (n7.c(this.f752g)) {
                this.f752g.a();
            }
            this.f752g.X0();
            g();
            f();
            this.f752g.a(true);
            h();
            this.f752g.f0().b();
            this.f752g.k().maybeFireAppKilledWhilePlayingAdPostback();
            if (((Boolean) this.f752g.a(x4.C2)).booleanValue()) {
                this.f752g.X().maybeFireAppKilledWhilePlayingMediatedAdPostback();
            }
            this.f752g.F().maybeTrackAppOpenEvent();
            this.f752g.z().a();
            if (((Boolean) this.f752g.a(x4.P2)).booleanValue()) {
                this.f752g.x0().b();
            }
            if (((Boolean) this.f752g.a(x4.X0)).booleanValue()) {
                this.f752g.h().b();
            } else {
                this.f752g.h().g();
            }
            if (this.f752g.U().g() || (((Boolean) this.f752g.a(r3.u7)).booleanValue() && n7.c(this.f752g) && this.f752g.G0())) {
                this.f752g.U().e();
            }
            this.f752g.e0().i();
            if (com.applovin.impl.sdk.o.a()) {
                oVar = this.c;
                str = this.b;
                sb = new StringBuilder();
                sb.append("AppLovin SDK ");
                sb.append(AppLovinSdk.VERSION);
                sb.append(" initialization ");
                if (this.f752g.B0()) {
                    str2 = "succeeded";
                }
                sb.append(str2);
                sb.append(" in ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("ms");
                oVar.a(str, sb.toString());
            }
        } catch (Throwable th) {
            try {
                com.applovin.impl.sdk.o.c("AppLovinSdk", "Failed to initialize SDK!", th);
                this.f752g.a(false);
                a(th);
                if (((Boolean) this.f752g.a(x4.f1135i)).booleanValue()) {
                    this.f752g.f0().a();
                }
                if (((Boolean) this.f752g.a(x4.f1134h)).booleanValue()) {
                    this.f752g.T0();
                }
                this.f752g.e0().i();
                if (!com.applovin.impl.sdk.o.a()) {
                    return;
                }
                oVar = this.c;
                str = this.b;
                sb = new StringBuilder();
                sb.append("AppLovin SDK ");
                sb.append(AppLovinSdk.VERSION);
                sb.append(" initialization ");
                if (this.f752g.B0()) {
                    str2 = "succeeded";
                }
            } catch (Throwable th2) {
                this.f752g.e0().i();
                if (com.applovin.impl.sdk.o.a()) {
                    com.applovin.impl.sdk.o oVar2 = this.c;
                    String str3 = this.b;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("AppLovin SDK ");
                    sb2.append(AppLovinSdk.VERSION);
                    sb2.append(" initialization ");
                    sb2.append(this.f752g.B0() ? "succeeded" : "failed");
                    sb2.append(" in ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb2.append("ms");
                    oVar2.a(str3, sb2.toString());
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f752g.S().a(this.f752g.e().b());
    }

    private void f() {
        if (this.f752g.S().c()) {
            return;
        }
        Activity activityU0 = this.f752g.u0();
        if (activityU0 != null) {
            this.f752g.S().a(activityU0);
            return;
        }
        this.f752g.D().a(d2.D0, this.b + ":maybeInitializeAdapters()");
        this.f752g.q0().a(new r6(this.f752g, true, "initializeAdapters", new Runnable() { // from class: com.applovin.impl.i9
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e();
            }
        }), d6.b.CORE, TimeUnit.SECONDS.toMillis(1L));
    }
}
