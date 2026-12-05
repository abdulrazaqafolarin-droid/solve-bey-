package com.azure.core.exception;

import com.azure.core.http.HttpResponse;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ResourceExistsException extends HttpResponseException {
    public ResourceExistsException(String str, HttpResponse httpResponse) {
        super(str, httpResponse);
    }

    public ResourceExistsException(String str, HttpResponse httpResponse, Object obj) {
        super(str, httpResponse, obj);
    }

    public ResourceExistsException(String str, HttpResponse httpResponse, Throwable th) {
        super(str, httpResponse, th);
    }
}
