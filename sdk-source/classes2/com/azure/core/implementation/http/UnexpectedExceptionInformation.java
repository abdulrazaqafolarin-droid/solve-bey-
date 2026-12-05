package com.azure.core.implementation.http;

import com.azure.core.exception.HttpResponseException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class UnexpectedExceptionInformation {
    public final Class<? extends HttpResponseException> a;
    public final Class<?> b;

    public UnexpectedExceptionInformation(Class<? extends HttpResponseException> cls) {
        Class<?> returnType;
        this.a = cls;
        try {
            returnType = cls.getDeclaredMethod("getValue", null).getReturnType();
        } catch (NoSuchMethodException unused) {
            returnType = Object.class;
        }
        this.b = returnType;
    }

    public Class<?> getExceptionBodyType() {
        return this.b;
    }

    public Class<? extends HttpResponseException> getExceptionType() {
        return this.a;
    }
}
