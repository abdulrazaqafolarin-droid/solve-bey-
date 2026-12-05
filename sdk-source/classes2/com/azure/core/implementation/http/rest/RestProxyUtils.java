package com.azure.core.implementation.http.rest;

import com.azure.core.annotation.ResumeOperation;
import com.azure.core.exception.UnexpectedLengthException;
import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpPipeline;
import com.azure.core.http.HttpPipelineBuilder;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.policy.CookiePolicy;
import com.azure.core.http.policy.HttpPipelinePolicy;
import com.azure.core.http.policy.RetryPolicy;
import com.azure.core.http.policy.UserAgentPolicy;
import com.azure.core.http.rest.RequestOptions;
import com.azure.core.implementation.util.BinaryDataContent;
import com.azure.core.implementation.util.BinaryDataHelper;
import com.azure.core.implementation.util.FluxByteBufferContent;
import com.azure.core.implementation.util.InputStreamContent;
import com.azure.core.util.BinaryData;
import com.azure.core.util.Context;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.serializer.JacksonAdapter;
import com.azure.core.util.serializer.SerializerAdapter;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.SynchronousSink;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class RestProxyUtils {
    public static final String BODY_TOO_LARGE = "Request body emitted %d bytes, more than the expected %d bytes.";
    public static final String BODY_TOO_SMALL = "Request body emitted %d bytes, less than the expected %d bytes.";
    public static final ByteBuffer a = ByteBuffer.allocate(0);
    public static final ClientLogger LOGGER = new ClientLogger((Class<?>) RestProxyUtils.class);

    public static HttpPipeline createDefaultPipeline() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new UserAgentPolicy());
        arrayList.add(new RetryPolicy());
        arrayList.add(new CookiePolicy());
        return new HttpPipelineBuilder().policies((HttpPipelinePolicy[]) arrayList.toArray(new HttpPipelinePolicy[0])).build();
    }

    public static SerializerAdapter createDefaultSerializer() {
        return JacksonAdapter.createDefaultSerializerAdapter();
    }

    public static /* synthetic */ void d(long j2, long[] jArr, ByteBuffer byteBuffer, SynchronousSink synchronousSink) {
        if (byteBuffer == null) {
            return;
        }
        if (byteBuffer == a) {
            if (j2 != jArr[0]) {
                synchronousSink.error(new UnexpectedLengthException(String.format(BODY_TOO_SMALL, Long.valueOf(jArr[0]), Long.valueOf(j2)), jArr[0], j2));
                return;
            } else {
                synchronousSink.complete();
                return;
            }
        }
        long jRemaining = jArr[0] + ((long) byteBuffer.remaining());
        jArr[0] = jRemaining;
        if (jRemaining > j2) {
            synchronousSink.error(new UnexpectedLengthException(String.format(BODY_TOO_LARGE, Long.valueOf(jArr[0]), Long.valueOf(j2)), jArr[0], j2));
        } else {
            synchronousSink.next(byteBuffer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Publisher e(Flux flux, final long j2) {
        final long[] jArr = new long[1];
        return Flux.concat(new Publisher[]{flux, Flux.just(a)}).handle(new BiConsumer() { // from class: com.azure.core.implementation.http.rest.a0
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                RestProxyUtils.d(j2, jArr, (ByteBuffer) obj, (SynchronousSink) obj2);
            }
        });
    }

    public static /* synthetic */ HttpRequest f(BinaryData binaryData, HttpRequest httpRequest) throws Exception {
        Long length;
        BinaryDataContent content = BinaryDataHelper.getContent(binaryData);
        long j2 = Long.parseLong(httpRequest.getHeaders().getValue(HttpHeaderName.CONTENT_LENGTH));
        if (content instanceof InputStreamContent) {
            httpRequest.setBody(BinaryData.fromStream(new LengthValidatingInputStream(content.toStream(), j2), Long.valueOf(j2)));
        } else if ((content instanceof FluxByteBufferContent) || (length = binaryData.getLength()) == null) {
            httpRequest.setBody(g(binaryData.toFluxByteBuffer(), j2));
        } else {
            if (length.longValue() < j2) {
                throw new UnexpectedLengthException(String.format(BODY_TOO_SMALL, length, Long.valueOf(j2)), length.longValue(), j2);
            }
            if (length.longValue() > j2) {
                throw new UnexpectedLengthException(String.format(BODY_TOO_LARGE, length, Long.valueOf(j2)), length.longValue(), j2);
            }
        }
        return httpRequest;
    }

    public static Flux<ByteBuffer> g(final Flux<ByteBuffer> flux, final long j2) {
        return flux == null ? Flux.empty() : Flux.defer(new Supplier() { // from class: com.azure.core.implementation.http.rest.z
            @Override // java.util.function.Supplier
            public final Object get() {
                return RestProxyUtils.e(flux, j2);
            }
        });
    }

    public static void h(long j2, long j3) {
        if (j2 > j3) {
            throw new UnexpectedLengthException(String.format(BODY_TOO_LARGE, Long.valueOf(j2), Long.valueOf(j3)), j2, j3);
        }
        if (j2 < j3) {
            throw new UnexpectedLengthException(String.format(BODY_TOO_SMALL, Long.valueOf(j2), Long.valueOf(j3)), j2, j3);
        }
    }

    public static Context mergeRequestOptionsContext(Context context, RequestOptions requestOptions) {
        Context context2;
        return (requestOptions == null || (context2 = requestOptions.getContext()) == null || context2 == Context.NONE) ? context : CoreUtils.mergeContexts(context, context2);
    }

    public static Mono<HttpRequest> validateLengthAsync(final HttpRequest httpRequest) {
        final BinaryData bodyAsBinaryData = httpRequest.getBodyAsBinaryData();
        return bodyAsBinaryData == null ? Mono.just(httpRequest) : Mono.fromCallable(new Callable() { // from class: com.azure.core.implementation.http.rest.y
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return RestProxyUtils.f(bodyAsBinaryData, httpRequest);
            }
        });
    }

    public static BinaryData validateLengthSync(HttpRequest httpRequest) {
        BinaryData bodyAsBinaryData = httpRequest.getBodyAsBinaryData();
        if (bodyAsBinaryData == null) {
            return null;
        }
        long j2 = Long.parseLong(httpRequest.getHeaders().getValue(HttpHeaderName.CONTENT_LENGTH));
        Long length = bodyAsBinaryData.getLength();
        BinaryDataContent content = BinaryDataHelper.getContent(bodyAsBinaryData);
        if (content instanceof FluxByteBufferContent) {
            throw new IllegalStateException("Flux Byte Buffer is not supported in Synchronous Rest Proxy.");
        }
        if (content instanceof InputStreamContent) {
            return BinaryData.fromStream(new LengthValidatingInputStream(((InputStreamContent) content).toStream(), j2), Long.valueOf(j2));
        }
        if (length != null) {
            h(length.longValue(), j2);
            return bodyAsBinaryData;
        }
        byte[] bytes = content.toBytes();
        h(Integer.valueOf(bytes.length).longValue(), j2);
        return BinaryData.fromBytes(bytes);
    }

    public static void validateResumeOperationIsNotPresent(Method method) {
        if (method.isAnnotationPresent(ResumeOperation.class)) {
            throw LOGGER.logExceptionAsError(new IllegalStateException("'ResumeOperation' isn't supported."));
        }
    }
}
