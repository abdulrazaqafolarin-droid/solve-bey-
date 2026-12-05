package com.azure.core.implementation.http.rest;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class QuerySubstitution extends Substitution {
    public final boolean d;

    public QuerySubstitution(String str, int i2, boolean z, boolean z2) {
        super(str, i2, z);
        this.d = z2;
    }

    public boolean mergeParameters() {
        return this.d;
    }
}
