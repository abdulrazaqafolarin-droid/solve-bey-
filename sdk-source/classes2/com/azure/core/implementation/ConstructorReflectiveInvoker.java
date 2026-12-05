package com.azure.core.implementation;

import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ConstructorReflectiveInvoker implements ReflectiveInvoker {
    public final Constructor<?> a;

    public ConstructorReflectiveInvoker(Constructor<?> constructor) {
        this.a = constructor;
    }

    @Override // com.azure.core.implementation.ReflectiveInvoker
    public int getParameterCount() {
        return this.a.getParameterCount();
    }

    @Override // com.azure.core.implementation.ReflectiveInvoker
    public Object invokeStatic(Object... objArr) throws Exception {
        return this.a.newInstance(objArr);
    }

    @Override // com.azure.core.implementation.ReflectiveInvoker
    public Object invokeWithArguments(Object obj, Object... objArr) throws Exception {
        return this.a.newInstance(MethodHandleReflectiveInvoker.a(objArr, new Object[0]));
    }
}
