package com.azure.core.exception;

import com.azure.core.http.HttpRequest;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HttpRequestException extends AzureException {
    public final transient HttpRequest a;

    public HttpRequestException(HttpRequest httpRequest) {
        this.a = httpRequest;
    }

    public HttpRequest getRequest() {
        return this.a;
    }

    public HttpRequestException(String str, HttpRequest httpRequest) {
        super(str);
        this.a = httpRequest;
    }

    public HttpRequestException(HttpRequest httpRequest, Throwable th) {
        super(th);
        this.a = httpRequest;
    }

    public HttpRequestException(String str, HttpRequest httpRequest, Throwable th) {
        super(str, th);
        this.a = httpRequest;
    }

    public HttpRequestException(String str, HttpRequest httpRequest, Throwable th, boolean z, boolean z2) {
        super(str, th, z, z2);
        this.a = httpRequest;
    }
}
