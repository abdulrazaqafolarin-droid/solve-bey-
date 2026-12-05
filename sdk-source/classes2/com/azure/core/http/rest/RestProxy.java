package com.azure.core.http.rest;

import com.azure.core.http.HttpPipeline;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import com.azure.core.implementation.http.rest.AsyncRestProxy;
import com.azure.core.implementation.http.rest.RestProxyUtils;
import com.azure.core.implementation.http.rest.SwaggerInterfaceParser;
import com.azure.core.implementation.http.rest.SwaggerMethodParser;
import com.azure.core.implementation.http.rest.SyncRestProxy;
import com.azure.core.util.Configuration;
import com.azure.core.util.Context;
import com.azure.core.util.serializer.SerializerAdapter;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class RestProxy implements InvocationHandler {
    public static final boolean e = ((Boolean) Configuration.getGlobalConfiguration().get("AZURE_HTTP_REST_PROXY_SYNC_PROXY_ENABLED", Boolean.TRUE)).booleanValue();
    public final SwaggerInterfaceParser a;
    public final AsyncRestProxy b;
    public final HttpPipeline c;
    public final SyncRestProxy d;

    public RestProxy(HttpPipeline httpPipeline, SerializerAdapter serializerAdapter, SwaggerInterfaceParser swaggerInterfaceParser) {
        this.a = swaggerInterfaceParser;
        this.b = new AsyncRestProxy(httpPipeline, serializerAdapter, swaggerInterfaceParser);
        this.d = new SyncRestProxy(httpPipeline, serializerAdapter, swaggerInterfaceParser);
        this.c = httpPipeline;
    }

    public static boolean b(Context context) {
        return !((Boolean) context.getData("com.azure.core.http.restproxy.syncproxy.enable").orElse(Boolean.valueOf(e))).booleanValue();
    }

    public static <A> A create(Class<A> cls) {
        return (A) create(cls, RestProxyUtils.createDefaultPipeline(), RestProxyUtils.createDefaultSerializer());
    }

    public final SwaggerMethodParser a(Method method) {
        return this.a.getMethodParser(method);
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        SwaggerMethodParser swaggerMethodParserA = a(method);
        RequestOptions requestOptions = swaggerMethodParserA.setRequestOptions(objArr);
        Context context = swaggerMethodParserA.setContext(objArr);
        if (swaggerMethodParserA.isReactive() || b(context)) {
            return this.b.invoke(obj, method, requestOptions, requestOptions != null ? requestOptions.h() : null, requestOptions != null ? requestOptions.i() : null, swaggerMethodParserA, swaggerMethodParserA.isReactive(), objArr);
        }
        return this.d.invoke(obj, method, requestOptions, requestOptions != null ? requestOptions.h() : null, requestOptions != null ? requestOptions.i() : null, swaggerMethodParserA, false, objArr);
    }

    public Mono<HttpResponse> send(HttpRequest httpRequest, Context context) {
        return this.c.send(httpRequest, context);
    }

    public static <A> A create(Class<A> cls, HttpPipeline httpPipeline) {
        return (A) create(cls, httpPipeline, RestProxyUtils.createDefaultSerializer());
    }

    public static <A> A create(Class<A> cls, HttpPipeline httpPipeline, SerializerAdapter serializerAdapter) {
        return (A) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new RestProxy(httpPipeline, serializerAdapter, SwaggerInterfaceParser.getInstance(cls)));
    }
}
