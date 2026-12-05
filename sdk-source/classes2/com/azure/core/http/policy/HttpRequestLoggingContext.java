package com.azure.core.http.policy;

import com.azure.core.http.HttpRequest;
import com.azure.core.util.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class HttpRequestLoggingContext {
    public final HttpRequest a;
    public final Context b;
    public final Integer c;

    public HttpRequestLoggingContext(HttpRequest httpRequest, Context context, Integer num) {
        this.a = httpRequest;
        this.b = context;
        this.c = num;
    }

    public Context getContext() {
        return this.b;
    }

    public HttpRequest getHttpRequest() {
        return this.a;
    }

    public Integer getTryCount() {
        return this.c;
    }
}
