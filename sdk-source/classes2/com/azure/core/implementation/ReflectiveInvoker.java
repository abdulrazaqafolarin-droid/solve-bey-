package com.azure.core.implementation;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface ReflectiveInvoker {
    int getParameterCount();

    Object invokeStatic(Object... objArr) throws Exception;

    Object invokeWithArguments(Object obj, Object... objArr) throws Exception;
}
