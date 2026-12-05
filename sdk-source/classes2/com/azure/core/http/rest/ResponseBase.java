package com.azure.core.http.rest;

import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpRequest;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ResponseBase<H, T> implements Response<T> {
    public final HttpRequest a;
    public final int b;
    public final H c;
    public final HttpHeaders d;
    public final T e;

    public ResponseBase(HttpRequest httpRequest, int i2, HttpHeaders httpHeaders, T t, H h2) {
        this.a = httpRequest;
        this.b = i2;
        this.d = httpHeaders;
        this.c = h2;
        this.e = t;
    }

    public H getDeserializedHeaders() {
        return this.c;
    }

    @Override // com.azure.core.http.rest.Response
    public HttpHeaders getHeaders() {
        return this.d;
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
        return this.e;
    }
}
