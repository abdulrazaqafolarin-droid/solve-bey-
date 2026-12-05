package com.azure.core.implementation.http.rest;

import com.azure.core.http.HttpRequest;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class RequestDataConfiguration {
    public final HttpRequest a;
    public final SwaggerMethodParser b;
    public final boolean c;
    public final Object d;

    public RequestDataConfiguration(HttpRequest httpRequest, SwaggerMethodParser swaggerMethodParser, boolean z, Object obj) {
        this.a = httpRequest;
        this.b = swaggerMethodParser;
        this.c = z;
        this.d = obj;
    }

    public Object getBodyContent() {
        return this.d;
    }

    public HttpRequest getHttpRequest() {
        return this.a;
    }

    public SwaggerMethodParser getMethodParser() {
        return this.b;
    }

    public boolean isJson() {
        return this.c;
    }
}
