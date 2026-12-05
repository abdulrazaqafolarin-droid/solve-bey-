package com.azure.core.credential;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class TokenRequestContext {
    public final List<String> a = new ArrayList();
    public String b;
    public String c;
    public boolean d;

    public TokenRequestContext addScopes(String... strArr) {
        this.a.addAll(Arrays.asList(strArr));
        return this;
    }

    public String getClaims() {
        return this.b;
    }

    public List<String> getScopes() {
        return this.a;
    }

    public String getTenantId() {
        return this.c;
    }

    public boolean isCaeEnabled() {
        return this.d;
    }

    public TokenRequestContext setCaeEnabled(boolean z) {
        this.d = z;
        return this;
    }

    public TokenRequestContext setClaims(String str) {
        this.b = str;
        return this;
    }

    public TokenRequestContext setScopes(List<String> list) {
        Objects.requireNonNull(list, "'scopes' cannot be null.");
        this.a.clear();
        this.a.addAll(list);
        return this;
    }

    public TokenRequestContext setTenantId(String str) {
        this.c = str;
        return this;
    }
}
