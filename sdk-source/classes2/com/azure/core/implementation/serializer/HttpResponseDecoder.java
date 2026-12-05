package com.azure.core.implementation.serializer;

import com.azure.core.http.HttpResponse;
import com.azure.core.util.serializer.SerializerAdapter;
import java.io.Closeable;
import java.util.function.Function;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class HttpResponseDecoder {
    public final SerializerAdapter a;

    public static class HttpDecodedResponse implements Closeable {
        public final HttpResponse a;
        public final SerializerAdapter b;
        public final HttpResponseDecodeData c;
        public Object d;
        public Object e;

        public HttpDecodedResponse(HttpResponse httpResponse, SerializerAdapter serializerAdapter, HttpResponseDecodeData httpResponseDecodeData) {
            this.a = httpResponse;
            this.b = serializerAdapter;
            this.c = httpResponseDecodeData;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
        }

        public Object getDecodedBody(byte[] bArr) {
            if (this.d == null) {
                this.d = HttpResponseBodyDecoder.d(bArr, this.a, this.b, this.c);
            }
            return this.d;
        }

        public Object getDecodedHeaders() {
            if (this.e == null) {
                this.e = HttpResponseHeaderDecoder.a(this.a, this.b, this.c.getHeadersType());
            }
            return this.e;
        }

        public HttpResponse getSourceResponse() {
            return this.a;
        }
    }

    public HttpResponseDecoder(SerializerAdapter serializerAdapter) {
        this.a = serializerAdapter;
    }

    public final /* synthetic */ HttpDecodedResponse b(HttpResponseDecodeData httpResponseDecodeData, HttpResponse httpResponse) {
        return new HttpDecodedResponse(httpResponse, this.a, httpResponseDecodeData);
    }

    public Mono<HttpDecodedResponse> decode(Mono<HttpResponse> mono, final HttpResponseDecodeData httpResponseDecodeData) {
        return mono.map(new Function() { // from class: com.azure.core.implementation.serializer.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.b(httpResponseDecodeData, (HttpResponse) obj);
            }
        });
    }

    public HttpDecodedResponse decodeSync(HttpResponse httpResponse, HttpResponseDecodeData httpResponseDecodeData) {
        return new HttpDecodedResponse(httpResponse, this.a, httpResponseDecodeData);
    }
}
