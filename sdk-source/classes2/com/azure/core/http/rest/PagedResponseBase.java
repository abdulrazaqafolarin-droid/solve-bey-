package com.azure.core.http.rest;

import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpRequest;
import com.azure.core.util.IterableStream;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class PagedResponseBase<H, T> implements PagedResponse<T> {
    public final HttpRequest a;
    public final int b;
    public final H c;
    public final HttpHeaders d;
    public final List<T> e;
    public final String f;

    public PagedResponseBase(HttpRequest httpRequest, int i2, HttpHeaders httpHeaders, Page<T> page, H h2) {
        this(httpRequest, i2, httpHeaders, page.getItems(), page.getContinuationToken(), h2);
    }

    public H getDeserializedHeaders() {
        return this.c;
    }

    @Override // com.azure.core.util.paging.ContinuablePage
    public IterableStream<T> getElements() {
        return IterableStream.of(this.e);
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

    public PagedResponseBase(HttpRequest httpRequest, int i2, HttpHeaders httpHeaders, List<T> list, String str, H h2) {
        this.a = httpRequest;
        this.b = i2;
        this.d = httpHeaders;
        this.e = list;
        this.f = str;
        this.c = h2;
    }

    @Override // com.azure.core.util.paging.ContinuablePage
    public String getContinuationToken() {
        return this.f;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
