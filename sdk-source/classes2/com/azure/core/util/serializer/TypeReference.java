package com.azure.core.util.serializer;

import com.azure.core.implementation.TypeUtil;
import com.azure.core.util.logging.ClientLogger;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class TypeReference<T> {
    public static final ClientLogger c = new ClientLogger((Class<?>) TypeReference.class);
    public static final Map<Class<?>, TypeReference<?>> d = new ConcurrentHashMap();
    public final Type a;
    public final Class<T> b;

    public static /* synthetic */ TypeReference b(Class cls, Class cls2) {
        return new TypeReference<T>(cls) { // from class: com.azure.core.util.serializer.TypeReference.1
        };
    }

    public static <T> TypeReference<T> createInstance(final Class<T> cls) {
        return (TypeReference) d.computeIfAbsent(cls, new Function() { // from class: com.azure.core.util.serializer.u
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return TypeReference.b(cls, (Class) obj);
            }
        });
    }

    public Class<T> getJavaClass() {
        return this.b;
    }

    public Type getJavaType() {
        return this.a;
    }

    public TypeReference() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw c.logExceptionAsError(new IllegalArgumentException("Type constructed without type information."));
        }
        Type type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        this.a = type;
        this.b = (Class<T>) TypeUtil.getRawClass(type);
    }

    public TypeReference(Class<T> cls) {
        this.a = cls;
        this.b = cls;
    }
}
