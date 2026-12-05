package com.azure.core.exception;

import com.azure.core.http.HttpResponse;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ResourceNotFoundException extends HttpResponseException {
    public ResourceNotFoundException(String str, HttpResponse httpResponse) {
        super(str, httpResponse);
    }

    public ResourceNotFoundException(String str, HttpResponse httpResponse, Object obj) {
        super(str, httpResponse, obj);
    }

    public ResourceNotFoundException(String str, HttpResponse httpResponse, Throwable th) {
        super(str, httpResponse, th);
    }
}
