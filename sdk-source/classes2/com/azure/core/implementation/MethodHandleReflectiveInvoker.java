package com.azure.core.implementation;

import com.azure.core.util.logging.ClientLogger;
import java.lang.invoke.MethodHandle;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class MethodHandleReflectiveInvoker implements ReflectiveInvoker {
    public static final ClientLogger b = new ClientLogger((Class<?>) MethodHandleReflectiveInvoker.class);
    public static final Object[] c = new Object[0];
    public final MethodHandle a;

    public MethodHandleReflectiveInvoker(MethodHandle methodHandle) {
        this.a = methodHandle;
    }

    public static Object[] a(Object obj, Object... objArr) {
        if (obj == null && (objArr == null || objArr.length == 0)) {
            return c;
        }
        if (objArr == null || objArr.length == 0) {
            return new Object[]{obj};
        }
        Object[] objArr2 = new Object[objArr.length + 1];
        objArr2[0] = obj;
        System.arraycopy(objArr, 0, objArr2, 1, objArr.length);
        return objArr2;
    }

    @Override // com.azure.core.implementation.ReflectiveInvoker
    public int getParameterCount() {
        return this.a.type().parameterCount();
    }

    @Override // com.azure.core.implementation.ReflectiveInvoker
    public Object invokeStatic(Object... objArr) throws Exception {
        try {
            return this.a.invokeWithArguments(objArr);
        } catch (Throwable th) {
            if (th instanceof Error) {
                throw ((Error) b.logThrowableAsError((Error) th));
            }
            throw ((Exception) b.logThrowableAsError((Exception) th));
        }
    }

    @Override // com.azure.core.implementation.ReflectiveInvoker
    public Object invokeWithArguments(Object obj, Object... objArr) throws Exception {
        try {
            return this.a.invokeWithArguments(a(obj, objArr));
        } catch (Throwable th) {
            if (th instanceof Error) {
                throw ((Error) b.logThrowableAsError((Error) th));
            }
            throw ((Exception) b.logThrowableAsError((Exception) th));
        }
    }
}
