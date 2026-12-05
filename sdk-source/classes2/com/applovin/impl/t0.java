package com.applovin.impl;

import com.applovin.impl.sdk.utils.StringUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class t0 {
    private final StringBuilder a = new StringBuilder();

    public void a(v0 v0Var, long j2) {
        if (v0Var.d() == v0.b.DECISION) {
            return;
        }
        a(a(v0Var), j2);
    }

    public void b() {
        a("Invalid Activity");
    }

    public String toString() {
        return this.a.toString();
    }

    public void b(String str) {
        a("Invalid state: " + str);
    }

    public void a(v0 v0Var, boolean z, long j2) {
        a(a(v0Var) + ": " + z, j2);
    }

    public void a() {
        this.a.setLength(0);
    }

    private void a(String str, long j2) {
        a(str + " after " + j2 + "ms");
    }

    private void a(String str) {
        StringBuilder sb = this.a;
        sb.append(str);
        sb.append("\n");
    }

    private String a(v0 v0Var) {
        v0.b bVarD = v0Var.d();
        if (bVarD == v0.b.EVENT) {
            return ((y0) v0Var).g();
        }
        if (bVarD == v0.b.DECISION) {
            return StringUtils.emptyIfNull(v0Var.b());
        }
        return StringUtils.emptyIfNull(v0Var.e());
    }
}
