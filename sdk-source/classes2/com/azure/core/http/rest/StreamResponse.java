package com.azure.core.http.rest;

import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import com.azure.core.util.FluxUtil;
import com.azure.core.util.logging.ClientLogger;
import java.io.Closeable;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class StreamResponse extends SimpleResponse<Flux<ByteBuffer>> implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ClientLogger f1201g = new ClientLogger((Class<?>) StreamResponse.class);
    public volatile boolean e;
    public final HttpResponse f;

    @Deprecated
    public StreamResponse(HttpRequest httpRequest, int i2, HttpHeaders httpHeaders, Flux<ByteBuffer> flux) {
        super(httpRequest, i2, httpHeaders, flux);
        this.f = null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.e) {
            return;
        }
        this.e = true;
        HttpResponse httpResponse = this.f;
        if (httpResponse == null) {
            getValue().subscribe().dispose();
        } else {
            httpResponse.close();
        }
    }

    public final /* synthetic */ Publisher i(StreamResponse streamResponse) {
        return (Publisher) super.getValue();
    }

    public final /* synthetic */ HttpResponse k() throws Exception {
        return this.f;
    }

    public final /* synthetic */ void l(HttpResponse httpResponse) {
        this.e = true;
        httpResponse.close();
    }

    public void writeValueTo(WritableByteChannel writableByteChannel) {
        Objects.requireNonNull(writableByteChannel, "'channel' must not be null");
        HttpResponse httpResponse = this.f;
        if (httpResponse == null) {
            FluxUtil.writeToWritableByteChannel(getValue(), writableByteChannel).block();
            return;
        }
        try {
            httpResponse.writeBodyTo(writableByteChannel);
        } catch (IOException e) {
            throw f1201g.logExceptionAsError(new UncheckedIOException(e));
        }
    }

    public Mono<Void> writeValueToAsync(AsynchronousByteChannel asynchronousByteChannel) {
        Objects.requireNonNull(asynchronousByteChannel, "'channel' must not be null");
        HttpResponse httpResponse = this.f;
        return httpResponse == null ? FluxUtil.writeToAsynchronousByteChannel(getValue(), asynchronousByteChannel) : httpResponse.writeBodyToAsync(asynchronousByteChannel);
    }

    @Override // com.azure.core.http.rest.SimpleResponse, com.azure.core.http.rest.Response
    public Flux<ByteBuffer> getValue() {
        return this.f == null ? Flux.using(new Callable() { // from class: com.azure.core.http.rest.f0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.h();
            }
        }, new Function() { // from class: com.azure.core.http.rest.g0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.i((StreamResponse) obj);
            }
        }, new Consumer() { // from class: com.azure.core.http.rest.h0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((StreamResponse) obj).e = true;
            }
        }) : Flux.using(new Callable() { // from class: com.azure.core.http.rest.i0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.k();
            }
        }, new Function() { // from class: com.azure.core.http.rest.j0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((HttpResponse) obj).getBody();
            }
        }, new Consumer() { // from class: com.azure.core.http.rest.k0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.l((HttpResponse) obj);
            }
        });
    }

    public StreamResponse(HttpResponse httpResponse) {
        super(httpResponse.getRequest(), httpResponse.getStatusCode(), httpResponse.getHeaders(), null);
        this.f = httpResponse;
    }

    public final /* synthetic */ StreamResponse h() throws Exception {
        return this;
    }
}
