package com.azure.core.implementation.http.rest;

import com.azure.core.http.HttpHeaderName;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class HeaderSubstitution extends Substitution {
    public final HttpHeaderName d;

    public HeaderSubstitution(String str, int i2, boolean z) {
        super(str, i2, z);
        this.d = str == null ? null : HttpHeaderName.fromString(str);
    }

    public HttpHeaderName getHeaderName() {
        return this.d;
    }
}
