package com.azure.core.http.policy;

import com.azure.core.http.HttpResponse;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class RequestRetryCondition {
    public final HttpResponse a;
    public final Throwable b;
    public final int c;
    public final List<Throwable> d;

    public RequestRetryCondition(HttpResponse httpResponse, Throwable th, int i2, List<Throwable> list) {
        this.a = httpResponse;
        this.b = th;
        this.c = i2;
        this.d = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
    }

    public HttpResponse getResponse() {
        return this.a;
    }

    public List<Throwable> getRetriedThrowables() {
        return this.d;
    }

    public Throwable getThrowable() {
        return this.b;
    }

    public int getTryCount() {
        return this.c;
    }
}
