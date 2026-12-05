package com.azure.core.implementation.http;

import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpResponse;
import com.azure.core.implementation.http.BufferedHttpResponse;
import com.azure.core.implementation.util.IterableOfByteBuffersInputStream;
import com.azure.core.util.BinaryData;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.FluxUtil;
import com.azure.core.util.logging.ClientLogger;
import j.e;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class BufferedHttpResponse extends HttpResponse {
    public static final ClientLogger e = new ClientLogger((Class<?>) BufferedHttpResponse.class);
    public final HttpResponse b;
    public final Mono<List<ByteBuffer>> c;
    public final AtomicLong d;

    public BufferedHttpResponse(HttpResponse httpResponse) {
        super(httpResponse.getRequest());
        this.d = new AtomicLong();
        this.b = httpResponse;
        this.c = httpResponse.getBody().map(new Function() { // from class: j.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.k((ByteBuffer) obj);
            }
        }).collectList().cache();
    }

    public static /* synthetic */ String j(Charset charset, byte[] bArr) {
        return new String(bArr, charset);
    }

    @Override // com.azure.core.http.HttpResponse
    public BufferedHttpResponse buffer() {
        return this;
    }

    @Override // com.azure.core.http.HttpResponse
    public Flux<ByteBuffer> getBody() {
        return this.c.flatMapMany(new Function() { // from class: j.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.fromIterable((List) obj);
            }
        }).map(new e());
    }

    @Override // com.azure.core.http.HttpResponse
    public BinaryData getBodyAsBinaryData() {
        return (BinaryData) BinaryData.fromFlux(getBody(), Long.valueOf(this.d.get()), false).block();
    }

    @Override // com.azure.core.http.HttpResponse
    public Mono<byte[]> getBodyAsByteArray() {
        if (this.d.get() <= 2147483647L) {
            return FluxUtil.collectBytesInByteBufferStream(getBody(), (int) this.d.get());
        }
        return FluxUtil.monoError(e, new IllegalStateException("Response with body size " + this.d.get() + " doesn't fit into a byte array."));
    }

    @Override // com.azure.core.http.HttpResponse
    public Mono<InputStream> getBodyAsInputStream() {
        return getBody().collectList().map(new Function() { // from class: j.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new IterableOfByteBuffersInputStream((List) obj);
            }
        });
    }

    @Override // com.azure.core.http.HttpResponse
    public Mono<String> getBodyAsString() {
        if (this.d.get() <= 2147483647L) {
            return getBodyAsByteArray().map(new Function() { // from class: j.f
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.a.i((byte[]) obj);
                }
            });
        }
        return FluxUtil.monoError(e, new IllegalStateException("Response with body size " + this.d.get() + " doesn't fit into a String."));
    }

    @Override // com.azure.core.http.HttpResponse
    @Deprecated
    public String getHeaderValue(String str) {
        return this.b.getHeaderValue(str);
    }

    @Override // com.azure.core.http.HttpResponse
    public HttpHeaders getHeaders() {
        return this.b.getHeaders();
    }

    @Override // com.azure.core.http.HttpResponse
    public int getStatusCode() {
        return this.b.getStatusCode();
    }

    public final /* synthetic */ String i(byte[] bArr) {
        return CoreUtils.bomAwareToString(bArr, this.b.getHeaderValue(HttpHeaderName.CONTENT_TYPE));
    }

    public final /* synthetic */ ByteBuffer k(ByteBuffer byteBuffer) {
        this.d.addAndGet(byteBuffer.remaining());
        return ByteBuffer.wrap(FluxUtil.byteBufferToArray(byteBuffer));
    }

    @Override // com.azure.core.http.HttpResponse
    public void writeBodyTo(WritableByteChannel writableByteChannel) throws IOException {
        FluxUtil.writeToWritableByteChannel(getBody(), writableByteChannel).block();
    }

    @Override // com.azure.core.http.HttpResponse
    public Mono<Void> writeBodyToAsync(AsynchronousByteChannel asynchronousByteChannel) {
        return FluxUtil.writeToAsynchronousByteChannel(getBody(), asynchronousByteChannel);
    }

    @Override // com.azure.core.http.HttpResponse
    public String getHeaderValue(HttpHeaderName httpHeaderName) {
        return this.b.getHeaderValue(httpHeaderName);
    }

    @Override // com.azure.core.http.HttpResponse
    public Mono<String> getBodyAsString(final Charset charset) {
        if (this.d.get() > 2147483647L) {
            return FluxUtil.monoError(e, new IllegalStateException("Response with body size " + this.d.get() + " doesn't fit into a String."));
        }
        return getBodyAsByteArray().map(new Function() { // from class: j.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return BufferedHttpResponse.j(charset, (byte[]) obj);
            }
        });
    }
}
