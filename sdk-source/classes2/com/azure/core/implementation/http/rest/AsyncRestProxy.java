package com.azure.core.implementation.http.rest;

import com.azure.core.exception.HttpResponseException;
import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpMethod;
import com.azure.core.http.HttpPipeline;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import com.azure.core.http.rest.RequestOptions;
import com.azure.core.http.rest.Response;
import com.azure.core.http.rest.StreamResponse;
import com.azure.core.implementation.ReflectionSerializable;
import com.azure.core.implementation.TypeUtil;
import com.azure.core.implementation.logging.LoggingKeys;
import com.azure.core.implementation.serializer.HttpResponseDecoder;
import com.azure.core.util.Base64Url;
import com.azure.core.util.BinaryData;
import com.azure.core.util.Context;
import com.azure.core.util.FluxUtil;
import com.azure.core.util.serializer.SerializerAdapter;
import com.azure.core.util.serializer.SerializerEncoding;
import com.azure.core.util.tracing.Tracer;
import com.azure.json.JsonSerializable;
import com.azure.xml.XmlSerializable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.util.EnumSet;
import java.util.concurrent.Callable;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Signal;
import reactor.core.publisher.SynchronousSink;
import reactor.core.scheduler.Schedulers;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class AsyncRestProxy extends RestProxyBase {
    public AsyncRestProxy(HttpPipeline httpPipeline, SerializerAdapter serializerAdapter, SwaggerInterfaceParser swaggerInterfaceParser) {
        super(httpPipeline, serializerAdapter, swaggerInterfaceParser);
    }

    public static /* synthetic */ Mono A(final HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse, final byte[] bArr) {
        return Mono.fromCallable(new Callable() { // from class: com.azure.core.implementation.http.rest.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return httpDecodedResponse.getDecodedBody(bArr);
            }
        }).publishOn(Schedulers.boundedElastic()).handle(new BiConsumer() { // from class: com.azure.core.implementation.http.rest.j
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                AsyncRestProxy.C(obj, (SynchronousSink) obj2);
            }
        });
    }

    public static /* synthetic */ void C(Object obj, SynchronousSink synchronousSink) {
        if (obj == null) {
            synchronousSink.complete();
        } else {
            synchronousSink.next(obj);
            synchronousSink.complete();
        }
    }

    public static /* synthetic */ HttpResponseException F(SwaggerMethodParser swaggerMethodParser, int i2, HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse, byte[] bArr) {
        return RestProxyBase.instantiateUnexpectedException(swaggerMethodParser.getUnexpectedException(i2), httpDecodedResponse.getSourceResponse(), bArr, httpDecodedResponse.getDecodedBody(bArr));
    }

    public static /* synthetic */ HttpResponseException G(SwaggerMethodParser swaggerMethodParser, int i2, HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse) {
        return RestProxyBase.instantiateUnexpectedException(swaggerMethodParser.getUnexpectedException(i2), httpDecodedResponse.getSourceResponse(), null, null);
    }

    public static /* synthetic */ Mono H(final SwaggerMethodParser swaggerMethodParser, RequestOptions requestOptions, EnumSet enumSet, final HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse) {
        final int statusCode = httpDecodedResponse.getSourceResponse().getStatusCode();
        return (swaggerMethodParser.isExpectedResponseStatusCode(statusCode) || (requestOptions != null && enumSet.contains(ErrorOptions.NO_THROW))) ? Mono.just(httpDecodedResponse) : httpDecodedResponse.getSourceResponse().getBodyAsByteArray().map(new Function() { // from class: com.azure.core.implementation.http.rest.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AsyncRestProxy.F(swaggerMethodParser, statusCode, httpDecodedResponse, (byte[]) obj);
            }
        }).switchIfEmpty(Mono.fromSupplier(new Supplier() { // from class: com.azure.core.implementation.http.rest.e
            @Override // java.util.function.Supplier
            public final Object get() {
                return AsyncRestProxy.G(swaggerMethodParser, statusCode, httpDecodedResponse);
            }
        })).flatMap(new Function() { // from class: com.azure.core.implementation.http.rest.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.error((HttpResponseException) obj);
            }
        });
    }

    public static /* synthetic */ byte[] I(byte[] bArr) {
        return new Base64Url(bArr).decodedBytes();
    }

    public static /* synthetic */ StreamResponse J(HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse) {
        return new StreamResponse(httpDecodedResponse.getSourceResponse());
    }

    public static /* synthetic */ Publisher O(HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse) {
        return httpDecodedResponse.getSourceResponse().getBody();
    }

    public static Function<byte[], Mono<Object>> u(final HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse) {
        return new Function() { // from class: com.azure.core.implementation.http.rest.g
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AsyncRestProxy.A(httpDecodedResponse, (byte[]) obj);
            }
        };
    }

    public static Mono<?> x(HttpResponse httpResponse, Function<byte[], Mono<Object>> function, SwaggerMethodParser swaggerMethodParser, Type type) {
        int statusCode = httpResponse.getStatusCode();
        HttpMethod httpMethod = swaggerMethodParser.getHttpMethod();
        Type returnValueWireType = swaggerMethodParser.getReturnValueWireType();
        if (httpMethod == HttpMethod.HEAD && (TypeUtil.isTypeOrSubTypeOf(type, Boolean.TYPE) || TypeUtil.isTypeOrSubTypeOf(type, Boolean.class))) {
            return Mono.just(Boolean.valueOf(statusCode / 100 == 2));
        }
        if (TypeUtil.isTypeOrSubTypeOf(type, byte[].class)) {
            Mono bodyAsByteArray = httpResponse.getBodyAsByteArray();
            return returnValueWireType == Base64Url.class ? bodyAsByteArray.mapNotNull(new Function() { // from class: com.azure.core.implementation.http.rest.h
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return AsyncRestProxy.I((byte[]) obj);
                }
            }) : bodyAsByteArray;
        }
        if (FluxUtil.isFluxByteBuffer(type)) {
            return Mono.just(httpResponse.getBody());
        }
        if (!TypeUtil.isTypeOrSubTypeOf(type, BinaryData.class)) {
            return TypeUtil.isTypeOrSubTypeOf(type, InputStream.class) ? httpResponse.getBodyAsInputStream() : httpResponse.getBodyAsByteArray().flatMap(function);
        }
        String value = httpResponse.getHeaders().getValue(HttpHeaderName.CONTENT_TYPE);
        return (value == null || !value.startsWith("text/event-stream")) ? BinaryData.fromFlux(httpResponse.getBody()) : BinaryData.fromFlux(httpResponse.getBody(), null, false);
    }

    public final /* synthetic */ void D(Context context, Signal signal) {
        if (signal.hasValue()) {
            int statusCode = ((HttpResponseDecoder.HttpDecodedResponse) signal.get()).getSourceResponse().getStatusCode();
            this.tracer.end(statusCode >= 400 ? String.valueOf(statusCode) : null, (Throwable) null, context);
        } else if (signal.isOnError()) {
            this.tracer.end((String) null, signal.getThrowable(), context);
        }
    }

    public final /* synthetic */ void E(Context context) {
        this.tracer.end(LoggingKeys.CANCELLED_ERROR_TYPE, (Throwable) null, context);
    }

    public final /* synthetic */ Response K(HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse, Type type) throws Exception {
        return createResponse(httpDecodedResponse, type, null);
    }

    public final /* synthetic */ Response L(HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse, Type type, Object obj) {
        return createResponse(httpDecodedResponse, type, obj);
    }

    public final /* synthetic */ Response M(HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse, Type type) throws Exception {
        return createResponse(httpDecodedResponse, type, null);
    }

    public final /* synthetic */ Mono Q(Context context, HttpRequest httpRequest) {
        try {
            AutoCloseable autoCloseableMakeSpanCurrent = this.tracer.makeSpanCurrent(context);
            try {
                Mono<HttpResponse> monoR = R(httpRequest, context);
                if (autoCloseableMakeSpanCurrent != null) {
                    autoCloseableMakeSpanCurrent.close();
                }
                return monoR;
            } catch (Throwable th) {
                if (autoCloseableMakeSpanCurrent != null) {
                    try {
                        autoCloseableMakeSpanCurrent.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            return Mono.error(th3);
        }
    }

    public Mono<HttpResponse> R(HttpRequest httpRequest, Context context) {
        return this.a.send(httpRequest, context);
    }

    @Override // com.azure.core.implementation.http.rest.RestProxyBase
    public Object invoke(Object obj, Method method, RequestOptions requestOptions, EnumSet<ErrorOptions> enumSet, Consumer<HttpRequest> consumer, SwaggerMethodParser swaggerMethodParser, HttpRequest httpRequest, Context context) {
        final Context contextC = c(swaggerMethodParser, context);
        if (requestOptions != null && consumer != null) {
            consumer.accept(httpRequest);
        }
        return z(this.d.decode(RestProxyUtils.validateLengthAsync(httpRequest).flatMap(new Function() { // from class: com.azure.core.implementation.http.rest.a
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                return this.a.Q(contextC, (HttpRequest) obj2);
            }
        }), swaggerMethodParser), swaggerMethodParser, swaggerMethodParser.getReturnType(), contextC, requestOptions, enumSet);
    }

    @Override // com.azure.core.implementation.http.rest.RestProxyBase
    public void updateRequest(RequestDataConfiguration requestDataConfiguration, SerializerAdapter serializerAdapter) throws IOException {
        boolean zIsJson = requestDataConfiguration.isJson();
        HttpRequest httpRequest = requestDataConfiguration.getHttpRequest();
        Object bodyContent = requestDataConfiguration.getBodyContent();
        SwaggerMethodParser methodParser = requestDataConfiguration.getMethodParser();
        if (bodyContent == null) {
            return;
        }
        if (ReflectionSerializable.supportsJsonSerializable(bodyContent.getClass())) {
            httpRequest.setBody(ReflectionSerializable.serializeJsonSerializableToBytes((JsonSerializable) bodyContent));
            return;
        }
        if (ReflectionSerializable.supportsXmlSerializable(bodyContent.getClass())) {
            httpRequest.setBody(ReflectionSerializable.serializeXmlSerializableToBytes((XmlSerializable) bodyContent));
            return;
        }
        if (zIsJson) {
            httpRequest.setBody(serializerAdapter.serializeToBytes(bodyContent, SerializerEncoding.JSON));
            return;
        }
        if (FluxUtil.isFluxByteBuffer(methodParser.getBodyJavaType())) {
            httpRequest.setBody((Flux<ByteBuffer>) bodyContent);
            return;
        }
        if (bodyContent instanceof byte[]) {
            httpRequest.setBody((byte[]) bodyContent);
            return;
        }
        if (bodyContent instanceof String) {
            String str = (String) bodyContent;
            if (str.isEmpty()) {
                return;
            }
            httpRequest.setBody(str);
            return;
        }
        if (bodyContent instanceof ByteBuffer) {
            httpRequest.setBody(BinaryData.fromByteBuffer((ByteBuffer) bodyContent));
        } else {
            httpRequest.setBody(serializerAdapter.serializeToBytes(bodyContent, SerializerEncoding.fromHeaders(httpRequest.getHeaders())));
        }
    }

    public final Mono<HttpResponseDecoder.HttpDecodedResponse> v(Mono<HttpResponseDecoder.HttpDecodedResponse> mono, final Context context) {
        return isTracingEnabled(context) ? mono.doOnEach(new Consumer() { // from class: com.azure.core.implementation.http.rest.s
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.D(context, (Signal) obj);
            }
        }).doOnCancel(new Runnable() { // from class: com.azure.core.implementation.http.rest.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.E(context);
            }
        }).contextWrite(reactor.util.context.Context.of(Tracer.PARENT_TRACE_CONTEXT_KEY, context)) : mono;
    }

    public final Mono<HttpResponseDecoder.HttpDecodedResponse> w(Mono<HttpResponseDecoder.HttpDecodedResponse> mono, final SwaggerMethodParser swaggerMethodParser, final RequestOptions requestOptions, final EnumSet<ErrorOptions> enumSet) {
        return mono.flatMap(new Function() { // from class: com.azure.core.implementation.http.rest.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AsyncRestProxy.H(swaggerMethodParser, requestOptions, enumSet, (HttpResponseDecoder.HttpDecodedResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final Mono<?> P(final HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse, SwaggerMethodParser swaggerMethodParser, final Type type) {
        if (swaggerMethodParser.isStreamResponse()) {
            return Mono.fromSupplier(new Supplier() { // from class: com.azure.core.implementation.http.rest.o
                @Override // java.util.function.Supplier
                public final Object get() {
                    return AsyncRestProxy.J(httpDecodedResponse);
                }
            });
        }
        if (!TypeUtil.isTypeOrSubTypeOf(type, Response.class)) {
            return x(httpDecodedResponse.getSourceResponse(), u(httpDecodedResponse), swaggerMethodParser, type);
        }
        Type restResponseBodyType = TypeUtil.getRestResponseBodyType(type);
        return TypeUtil.isTypeOrSubTypeOf(restResponseBodyType, Void.class) ? httpDecodedResponse.getSourceResponse().getBody().ignoreElements().then(Mono.fromCallable(new Callable() { // from class: com.azure.core.implementation.http.rest.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.K(httpDecodedResponse, type);
            }
        })) : x(httpDecodedResponse.getSourceResponse(), u(httpDecodedResponse), swaggerMethodParser, restResponseBodyType).map(new Function() { // from class: com.azure.core.implementation.http.rest.q
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.L(httpDecodedResponse, type, obj);
            }
        }).switchIfEmpty(Mono.fromCallable(new Callable() { // from class: com.azure.core.implementation.http.rest.r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.M(httpDecodedResponse, type);
            }
        }));
    }

    public final Object z(Mono<HttpResponseDecoder.HttpDecodedResponse> mono, final SwaggerMethodParser swaggerMethodParser, final Type type, Context context, RequestOptions requestOptions, EnumSet<ErrorOptions> enumSet) {
        Mono<HttpResponseDecoder.HttpDecodedResponse> monoV = v(w(mono, swaggerMethodParser, requestOptions, enumSet), context);
        if (TypeUtil.isTypeOrSubTypeOf(type, Mono.class)) {
            final Type typeArgument = TypeUtil.getTypeArgument(type);
            return TypeUtil.isTypeOrSubTypeOf(typeArgument, Void.class) ? monoV.doOnNext(new Consumer() { // from class: com.azure.core.implementation.http.rest.k
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((HttpResponseDecoder.HttpDecodedResponse) obj).close();
                }
            }).then() : monoV.flatMap(new Function() { // from class: com.azure.core.implementation.http.rest.l
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.a.N(swaggerMethodParser, typeArgument, (HttpResponseDecoder.HttpDecodedResponse) obj);
                }
            });
        }
        if (FluxUtil.isFluxByteBuffer(type)) {
            return monoV.flatMapMany(new Function() { // from class: com.azure.core.implementation.http.rest.m
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return AsyncRestProxy.O((HttpResponseDecoder.HttpDecodedResponse) obj);
                }
            });
        }
        if (!TypeUtil.isTypeOrSubTypeOf(type, Void.TYPE) && !TypeUtil.isTypeOrSubTypeOf(type, Void.class)) {
            return monoV.flatMap(new Function() { // from class: com.azure.core.implementation.http.rest.n
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.a.P(swaggerMethodParser, type, (HttpResponseDecoder.HttpDecodedResponse) obj);
                }
            }).block();
        }
        monoV.doOnNext(new Consumer() { // from class: com.azure.core.implementation.http.rest.k
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((HttpResponseDecoder.HttpDecodedResponse) obj).close();
            }
        }).block();
        return null;
    }
}
