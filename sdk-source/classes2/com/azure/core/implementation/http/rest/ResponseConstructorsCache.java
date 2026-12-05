package com.azure.core.implementation.http.rest;

import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import com.azure.core.http.rest.Response;
import com.azure.core.implementation.ReflectionUtils;
import com.azure.core.implementation.ReflectiveInvoker;
import com.azure.core.implementation.serializer.HttpResponseDecoder;
import com.azure.core.util.logging.ClientLogger;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ResponseConstructorsCache {
    public static final Map<Class<?>, ReflectiveInvoker> a = new ConcurrentHashMap();
    public static final ClientLogger b = new ClientLogger((Class<?>) ResponseConstructorsCache.class);

    public static Response<?> c(ReflectiveInvoker reflectiveInvoker, String str, Object... objArr) {
        try {
            return (Response) reflectiveInvoker.invokeStatic(objArr);
        } catch (Exception e) {
            if (e instanceof RuntimeException) {
                throw b.logExceptionAsError((RuntimeException) e);
            }
            throw b.logExceptionAsError(new IllegalStateException(str, e));
        }
    }

    public static /* synthetic */ int d(Integer num, Integer num2) {
        return num2.intValue() - num.intValue();
    }

    public static ReflectiveInvoker e(Class<?> cls) {
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        Arrays.sort(declaredConstructors, Comparator.comparing(new Function() { // from class: com.azure.core.implementation.http.rest.v
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((Constructor) obj).getParameterCount());
            }
        }, new Comparator() { // from class: com.azure.core.implementation.http.rest.w
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ResponseConstructorsCache.d((Integer) obj, (Integer) obj2);
            }
        }));
        for (Constructor<?> constructor : declaredConstructors) {
            int parameterCount = constructor.getParameterCount();
            if (parameterCount >= 3 && parameterCount <= 5) {
                try {
                    return ReflectionUtils.getConstructorInvoker(cls, constructor);
                } catch (Exception e) {
                    if (e instanceof RuntimeException) {
                        throw b.logExceptionAsError((RuntimeException) e);
                    }
                    throw b.logExceptionAsError(new RuntimeException(e));
                }
            }
        }
        throw b.logExceptionAsError(new RuntimeException("Cannot find suitable constructor for class " + cls));
    }

    public ReflectiveInvoker get(Class<? extends Response<?>> cls) {
        return a.computeIfAbsent(cls, new Function() { // from class: com.azure.core.implementation.http.rest.u
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ResponseConstructorsCache.e((Class) obj);
            }
        });
    }

    public Response<?> invoke(ReflectiveInvoker reflectiveInvoker, HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse, Object obj) {
        HttpResponse sourceResponse = httpDecodedResponse.getSourceResponse();
        HttpRequest request = sourceResponse.getRequest();
        int statusCode = sourceResponse.getStatusCode();
        HttpHeaders headers = sourceResponse.getHeaders();
        int parameterCount = reflectiveInvoker.getParameterCount();
        if (parameterCount == 3) {
            return c(reflectiveInvoker, "Failed to deserialize 3-parameter response.", request, Integer.valueOf(statusCode), headers);
        }
        if (parameterCount == 4) {
            return c(reflectiveInvoker, "Failed to deserialize 4-parameter response.", request, Integer.valueOf(statusCode), headers, obj);
        }
        if (parameterCount == 5) {
            return c(reflectiveInvoker, "Failed to deserialize 5-parameter response.", request, Integer.valueOf(statusCode), headers, obj, httpDecodedResponse.getDecodedHeaders());
        }
        throw b.logExceptionAsError(new IllegalStateException("Response constructor with expected parameters not found."));
    }
}
