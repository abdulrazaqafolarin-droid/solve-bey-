package com.azure.core.http;

import com.azure.core.util.Context;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class HttpPipelineCallContext {
    public HttpRequest a;
    public Context b;

    public HttpPipelineCallContext(HttpRequest httpRequest) {
        this(httpRequest, Context.NONE);
    }

    public Context getContext() {
        return this.b;
    }

    public Optional<Object> getData(String str) {
        return this.b.getData(str);
    }

    public HttpRequest getHttpRequest() {
        return this.a;
    }

    public void setData(String str, Object obj) {
        this.b = this.b.addData(str, obj);
    }

    public HttpPipelineCallContext setHttpRequest(HttpRequest httpRequest) {
        this.a = httpRequest;
        return this;
    }

    public HttpPipelineCallContext(HttpRequest httpRequest, Context context) {
        Objects.requireNonNull(httpRequest, "'httpRequest' cannot be null.");
        Objects.requireNonNull(context, "'data' cannot be null.");
        this.a = httpRequest;
        this.b = context;
    }
}
