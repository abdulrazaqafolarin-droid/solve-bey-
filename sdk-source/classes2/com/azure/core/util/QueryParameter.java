package com.azure.core.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class QueryParameter {
    public static final String[] e = new String[0];
    public static final AtomicReferenceFieldUpdater<QueryParameter, String> f = AtomicReferenceFieldUpdater.newUpdater(QueryParameter.class, String.class, "d");
    public final String a;
    public String b;
    public List<String> c;
    public volatile String d;

    public QueryParameter(String str, String str2) {
        Objects.requireNonNull(str, "'name' cannot be null.");
        this.a = str;
        this.b = str2;
    }

    public void a(String str) {
        if (this.b == null && this.c == null) {
            this.b = str;
            return;
        }
        if (this.c == null) {
            ArrayList arrayList = new ArrayList(4);
            this.c = arrayList;
            arrayList.add(this.b);
            this.b = null;
        }
        this.c.add(str);
        f.set(this, null);
    }

    public final void b() {
        androidx.concurrent.futures.a.a(f, this, (Object) null, CoreUtils.stringJoin(",", this.c));
    }

    public String c() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        if (CoreUtils.isNullOrEmpty(this.c)) {
            return "";
        }
        b();
        return this.d;
    }

    public List<String> d() {
        String str = this.b;
        if (str != null) {
            return Collections.singletonList(str);
        }
        return !CoreUtils.isNullOrEmpty(this.c) ? Collections.unmodifiableList(this.c) : Collections.emptyList();
    }

    public String toString() {
        if (this.b != null) {
            return this.a + "=" + this.b;
        }
        if (CoreUtils.isNullOrEmpty(this.c)) {
            return "";
        }
        b();
        return this.a + "=" + f.get(this);
    }
}
