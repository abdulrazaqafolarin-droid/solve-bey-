package com.azure.core.implementation.http.rest;

import com.azure.core.exception.HttpResponseException;
import com.azure.core.http.HttpResponse;
import com.azure.core.implementation.ReflectionUtils;
import com.azure.core.implementation.ReflectiveInvoker;
import com.azure.core.util.logging.ClientLogger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ResponseExceptionConstructorCache {
    public static final Map<Class<? extends HttpResponseException>, ReflectiveInvoker> a = new ConcurrentHashMap();
    public static final ClientLogger b = new ClientLogger((Class<?>) ResponseExceptionConstructorCache.class);

    public static <T extends HttpResponseException> T b(ReflectiveInvoker reflectiveInvoker, String str, HttpResponse httpResponse, Object obj) {
        try {
            return (T) reflectiveInvoker.invokeStatic(str, httpResponse, obj);
        } catch (Exception e) {
            if (e instanceof RuntimeException) {
                throw b.logExceptionAsError((RuntimeException) e);
            }
            throw b.logExceptionAsError(new IllegalStateException(str, e));
        }
    }

    public static /* synthetic */ ReflectiveInvoker c(Class cls, Class cls2) {
        return d(cls2, cls);
    }

    public static ReflectiveInvoker d(Class<? extends HttpResponseException> cls, Class<?> cls2) {
        try {
            return ReflectionUtils.getConstructorInvoker(cls, cls.getConstructor(String.class, HttpResponse.class, cls2));
        } catch (Exception e) {
            if (e instanceof RuntimeException) {
                throw b.logExceptionAsError((RuntimeException) e);
            }
            throw b.logExceptionAsError(new RuntimeException(e));
        }
    }

    public ReflectiveInvoker get(Class<? extends HttpResponseException> cls, final Class<?> cls2) {
        return a.computeIfAbsent(cls, new Function() { // from class: com.azure.core.implementation.http.rest.x
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ResponseExceptionConstructorCache.c(cls2, (Class) obj);
            }
        });
    }
}
