package com.azure.core.implementation.http.rest;

import com.azure.core.annotation.Host;
import com.azure.core.annotation.ServiceInterface;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class SwaggerInterfaceParser {
    public static final Map<Class<?>, SwaggerInterfaceParser> d = new ConcurrentHashMap();
    public final String a;
    public final String b;
    public final Map<Method, SwaggerMethodParser> c = new ConcurrentHashMap();

    public SwaggerInterfaceParser(Class<?> cls) {
        Host host = (Host) cls.getAnnotation(Host.class);
        if (host == null || host.value().isEmpty()) {
            throw new MissingRequiredAnnotationException((Class<? extends Annotation>) Host.class, cls);
        }
        this.a = host.value();
        ServiceInterface serviceInterface = (ServiceInterface) cls.getAnnotation(ServiceInterface.class);
        if (serviceInterface == null || serviceInterface.name().isEmpty()) {
            throw new MissingRequiredAnnotationException((Class<? extends Annotation>) ServiceInterface.class, cls);
        }
        this.b = serviceInterface.name();
    }

    public static SwaggerInterfaceParser getInstance(Class<?> cls) {
        Map<Class<?>, SwaggerInterfaceParser> map = d;
        if (map.size() >= 10000) {
            map.clear();
        }
        return map.computeIfAbsent(cls, new Function() { // from class: com.azure.core.implementation.http.rest.b0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new SwaggerInterfaceParser((Class) obj);
            }
        });
    }

    public final /* synthetic */ SwaggerMethodParser b(Method method) {
        return new SwaggerMethodParser(this, method);
    }

    public String getHost() {
        return this.a;
    }

    public SwaggerMethodParser getMethodParser(Method method) {
        return this.c.computeIfAbsent(method, new Function() { // from class: com.azure.core.implementation.http.rest.c0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.b((Method) obj);
            }
        });
    }

    public String getServiceName() {
        return this.b;
    }
}
