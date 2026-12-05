package com.azure.core.http.rest;

import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpRequest;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class SimpleResponse<T> implements Response<T> {
    public final HttpRequest a;
    public final int b;
    public final HttpHeaders c;
    public final T d;

    public SimpleResponse(HttpRequest httpRequest, int i2, HttpHeaders httpHeaders, T t) {
        this.a = httpRequest;
        this.b = i2;
        this.c = httpHeaders;
        this.d = t;
    }

    @Override // com.azure.core.http.rest.Response
    public HttpHeaders getHeaders() {
        return this.c;
    }

    @Override // com.azure.core.http.rest.Response
    public HttpRequest getRequest() {
        return this.a;
    }

    @Override // com.azure.core.http.rest.Response
    public int getStatusCode() {
        return this.b;
    }

    @Override // com.azure.core.http.rest.Response
    public T getValue() {
        return this.d;
    }

    public SimpleResponse(Response<?> response, T t) {
        this.a = response.getRequest();
        this.b = response.getStatusCode();
        this.c = response.getHeaders();
        this.d = t;
    }
}
