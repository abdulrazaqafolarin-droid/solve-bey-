package com.azure.core.http;

import com.azure.core.implementation.http.BufferedHttpResponse;
import com.azure.core.implementation.util.BinaryDataHelper;
import com.azure.core.implementation.util.FluxByteBufferContent;
import com.azure.core.util.BinaryData;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.FluxUtil;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class HttpResponse implements Closeable {
    public final HttpRequest a;

    public HttpResponse(HttpRequest httpRequest) {
        this.a = httpRequest;
    }

    public static /* synthetic */ Mono e(Flux flux, WritableByteChannel writableByteChannel, HttpResponse httpResponse) {
        return FluxUtil.writeToWritableByteChannel(flux, writableByteChannel);
    }

    public HttpResponse buffer() {
        return new BufferedHttpResponse(this);
    }

    public abstract Flux<ByteBuffer> getBody();

    public BinaryData getBodyAsBinaryData() {
        String headerValue = getHeaderValue(HttpHeaderName.CONTENT_LENGTH);
        Flux<ByteBuffer> body = getBody();
        if (CoreUtils.isNullOrEmpty(headerValue)) {
            return BinaryDataHelper.createBinaryData(new FluxByteBufferContent(body));
        }
        try {
            return BinaryDataHelper.createBinaryData(new FluxByteBufferContent(body, Long.valueOf(Long.parseLong(headerValue))));
        } catch (NumberFormatException unused) {
            return BinaryDataHelper.createBinaryData(new FluxByteBufferContent(body));
        }
    }

    public abstract Mono<byte[]> getBodyAsByteArray();

    public Mono<InputStream> getBodyAsInputStream() {
        return getBodyAsByteArray().map(new Function() { // from class: com.azure.core.http.n
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new ByteArrayInputStream((byte[]) obj);
            }
        });
    }

    public abstract Mono<String> getBodyAsString();

    public abstract Mono<String> getBodyAsString(Charset charset);

    public String getHeaderValue(HttpHeaderName httpHeaderName) {
        return getHeaders().getValue(httpHeaderName);
    }

    @Deprecated
    public abstract String getHeaderValue(String str);

    public abstract HttpHeaders getHeaders();

    public final HttpRequest getRequest() {
        return this.a;
    }

    public abstract int getStatusCode();

    public void writeBodyTo(final WritableByteChannel writableByteChannel) throws IOException {
        final Flux<ByteBuffer> body = getBody();
        if (body != null) {
            Mono.using(new Callable() { // from class: com.azure.core.http.k
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.d();
                }
            }, new Function() { // from class: com.azure.core.http.l
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return HttpResponse.e(body, writableByteChannel, (HttpResponse) obj);
                }
            }, new Consumer() { // from class: com.azure.core.http.m
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((HttpResponse) obj).close();
                }
            }).block();
        }
    }

    public Mono<Void> writeBodyToAsync(AsynchronousByteChannel asynchronousByteChannel) {
        Objects.requireNonNull(asynchronousByteChannel, "'channel' must not be null");
        Flux<ByteBuffer> body = getBody();
        return body != null ? FluxUtil.writeToAsynchronousByteChannel(body, asynchronousByteChannel) : Mono.empty();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public final /* synthetic */ HttpResponse d() throws Exception {
        return this;
    }
}
