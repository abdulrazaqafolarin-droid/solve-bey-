package com.azure.core.implementation;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class MethodReflectiveInvoker implements ReflectiveInvoker {
    public final Method a;

    public MethodReflectiveInvoker(Method method) {
        this.a = method;
    }

    @Override // com.azure.core.implementation.ReflectiveInvoker
    public int getParameterCount() {
        return this.a.getParameterCount();
    }

    @Override // com.azure.core.implementation.ReflectiveInvoker
    public Object invokeStatic(Object... objArr) throws Exception {
        return this.a.invoke(null, objArr);
    }

    @Override // com.azure.core.implementation.ReflectiveInvoker
    public Object invokeWithArguments(Object obj, Object... objArr) throws Exception {
        return this.a.invoke(obj, objArr);
    }
}
