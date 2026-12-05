package com.azure.core.http;

import com.azure.core.implementation.ImplUtils;
import com.azure.core.implementation.util.BinaryDataHelper;
import com.azure.core.implementation.util.FluxByteBufferContent;
import com.azure.core.util.BinaryData;
import com.azure.core.util.logging.ClientLogger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import reactor.core.publisher.Flux;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HttpRequest {
    public static final ClientLogger e = new ClientLogger((Class<?>) HttpRequest.class);
    public HttpMethod a;
    public URL b;
    public HttpHeaders c;
    public BinaryData d;

    public HttpRequest(HttpMethod httpMethod, URL url) {
        this(httpMethod, url, new HttpHeaders(), (BinaryData) null);
    }

    public final void a(long j2) {
        this.c.set(HttpHeaderName.CONTENT_LENGTH, String.valueOf(j2));
    }

    public HttpRequest copy() {
        return new HttpRequest(this.a, this.b, new HttpHeaders(this.c), this.d);
    }

    public Flux<ByteBuffer> getBody() {
        BinaryData binaryData = this.d;
        if (binaryData == null) {
            return null;
        }
        return binaryData.toFluxByteBuffer();
    }

    public BinaryData getBodyAsBinaryData() {
        return this.d;
    }

    public HttpHeaders getHeaders() {
        return this.c;
    }

    public HttpMethod getHttpMethod() {
        return this.a;
    }

    public URL getUrl() {
        return this.b;
    }

    public HttpRequest setBody(String str) {
        return setBody(BinaryData.fromString(str));
    }

    @Deprecated
    public HttpRequest setHeader(String str, String str2) {
        this.c.set(str, str2);
        return this;
    }

    public HttpRequest setHeaders(HttpHeaders httpHeaders) {
        this.c = httpHeaders;
        return this;
    }

    public HttpRequest setHttpMethod(HttpMethod httpMethod) {
        this.a = httpMethod;
        return this;
    }

    public HttpRequest setUrl(URL url) {
        this.b = url;
        return this;
    }

    public HttpRequest(HttpMethod httpMethod, String str) {
        this.a = httpMethod;
        setUrl(str);
        this.c = new HttpHeaders();
    }

    public HttpRequest setBody(byte[] bArr) {
        return setBody(BinaryData.fromBytes(bArr));
    }

    public HttpRequest setHeader(HttpHeaderName httpHeaderName, String str) {
        this.c.set(httpHeaderName, str);
        return this;
    }

    public HttpRequest setUrl(String str) {
        try {
            this.b = ImplUtils.createUrl(str);
            return this;
        } catch (MalformedURLException e2) {
            throw e.logExceptionAsWarning(new IllegalArgumentException("'url' must be a valid URL.", e2));
        }
    }

    public HttpRequest setBody(Flux<ByteBuffer> flux) {
        if (flux != null) {
            this.d = BinaryDataHelper.createBinaryData(new FluxByteBufferContent(flux));
        } else {
            this.d = null;
        }
        return this;
    }

    public HttpRequest setBody(BinaryData binaryData) {
        this.d = binaryData;
        if (binaryData != null && binaryData.getLength() != null) {
            a(binaryData.getLength().longValue());
        }
        return this;
    }

    public HttpRequest(HttpMethod httpMethod, URL url, HttpHeaders httpHeaders) {
        this.a = httpMethod;
        this.b = url;
        this.c = httpHeaders;
    }

    public HttpRequest(HttpMethod httpMethod, URL url, HttpHeaders httpHeaders, Flux<ByteBuffer> flux) {
        this.a = httpMethod;
        this.b = url;
        this.c = httpHeaders;
        setBody(BinaryDataHelper.createBinaryData(new FluxByteBufferContent(flux)));
    }

    public HttpRequest(HttpMethod httpMethod, URL url, HttpHeaders httpHeaders, BinaryData binaryData) {
        this.a = httpMethod;
        this.b = url;
        this.c = httpHeaders;
        setBody(binaryData);
    }
}
