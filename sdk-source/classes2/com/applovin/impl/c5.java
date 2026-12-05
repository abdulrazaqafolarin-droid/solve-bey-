package com.applovin.impl;

import com.applovin.mediation.MaxError;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c5 {
    private final d5 a;
    private final String b;
    private final String c;
    private final String d;
    private final MaxError e;
    private final long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f750g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f751h;

    public interface a {
        void a(c5 c5Var);
    }

    private c5(d5 d5Var, com.applovin.impl.mediation.h hVar, String str, MaxError maxError, long j2, long j3) {
        this(d5Var, str, maxError, j2, j3, hVar != null ? hVar.i() : null, hVar != null ? hVar.b() : null, false);
    }

    public static c5 a(d5 d5Var, com.applovin.impl.mediation.h hVar, String str, long j2, long j3) {
        if (d5Var == null) {
            throw new IllegalArgumentException("No spec specified");
        }
        if (hVar != null) {
            return new c5(d5Var, hVar, str, null, j2, j3);
        }
        throw new IllegalArgumentException("No adapterWrapper specified");
    }

    public long b() {
        return this.f750g;
    }

    public MaxError c() {
        return this.e;
    }

    public String d() {
        return this.b;
    }

    public String e() {
        return this.d;
    }

    public d5 f() {
        return this.a;
    }

    public boolean g() {
        return this.f751h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SignalCollectionResult{mSignalProviderSpec=");
        sb.append(this.a);
        sb.append(", mSdkVersion='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", mAdapterVersion='");
        sb.append(this.c);
        sb.append('\'');
        sb.append(", mSignalDataLength='");
        String str = this.d;
        sb.append(str != null ? str.length() : 0);
        sb.append('\'');
        sb.append(", mErrorMessage=");
        MaxError maxError = this.e;
        sb.append(maxError != null ? maxError.getMessage() : "");
        sb.append('}');
        return sb.toString();
    }

    private c5(d5 d5Var, String str, MaxError maxError, long j2, long j3, String str2, String str3, boolean z) {
        this.a = d5Var;
        this.d = str;
        this.e = maxError;
        this.f = j2;
        this.f750g = j3;
        this.b = str2;
        this.c = str3;
        this.f751h = z;
    }

    public static c5 a(d5 d5Var, MaxError maxError) {
        return a(d5Var, (com.applovin.impl.mediation.h) null, maxError, -1L, -1L);
    }

    public static c5 a(d5 d5Var, com.applovin.impl.mediation.h hVar, MaxError maxError, long j2, long j3) {
        if (d5Var != null) {
            return new c5(d5Var, hVar, null, maxError, j2, j3);
        }
        throw new IllegalArgumentException("No spec specified");
    }

    public static c5 a(c5 c5Var) {
        return new c5(c5Var.f(), c5Var.e(), c5Var.c(), c5Var.f, c5Var.f750g, c5Var.d(), c5Var.a(), true);
    }

    public String a() {
        return this.c;
    }
}
