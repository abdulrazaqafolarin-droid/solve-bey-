package com.azure.core.implementation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ReflectionUtilsClassic implements ReflectionUtilsApi {
    @Override // com.azure.core.implementation.ReflectionUtilsApi
    public ReflectiveInvoker a(Class<?> cls, Method method, boolean z) {
        return new MethodReflectiveInvoker(method);
    }

    @Override // com.azure.core.implementation.ReflectionUtilsApi
    public ReflectiveInvoker b(Class<?> cls, Constructor<?> constructor, boolean z) {
        return new ConstructorReflectiveInvoker(constructor);
    }

    @Override // com.azure.core.implementation.ReflectionUtilsApi
    public boolean c() {
        return false;
    }
}
