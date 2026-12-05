package com.azure.core.http.rest;

import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpRequest;
import com.azure.core.implementation.http.rest.ErrorOptions;
import com.azure.core.implementation.http.rest.UrlEscapers;
import com.azure.core.util.BinaryData;
import com.azure.core.util.Context;
import com.azure.core.util.logging.ClientLogger;
import java.util.EnumSet;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class RequestOptions {
    public static final ClientLogger d = new ClientLogger((Class<?>) RequestOptions.class);
    public static final EnumSet<ErrorOptions> e = EnumSet.of(ErrorOptions.THROW);
    public Consumer<HttpRequest> a = new Consumer() { // from class: com.azure.core.http.rest.c0
        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            RequestOptions.m((HttpRequest) obj);
        }
    };
    public EnumSet<ErrorOptions> b = e;
    public Context c;

    public static /* synthetic */ void j(String str, String str2, HttpRequest httpRequest) {
        httpRequest.getHeaders().add(str, str2);
    }

    public static /* synthetic */ void k(HttpHeaderName httpHeaderName, String str, HttpRequest httpRequest) {
        httpRequest.getHeaders().add(httpHeaderName, str);
    }

    public static /* synthetic */ void l(boolean z, String str, String str2, HttpRequest httpRequest) {
        String string = httpRequest.getUrl().toString();
        if (!z) {
            str = UrlEscapers.QUERY_ESCAPER.escape(str);
        }
        if (!z) {
            str2 = UrlEscapers.QUERY_ESCAPER.escape(str2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(string);
        sb.append(string.contains("?") ? "&" : "?");
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        httpRequest.setUrl(sb.toString());
    }

    public static /* synthetic */ void o(String str, String str2, HttpRequest httpRequest) {
        httpRequest.getHeaders().set(str, str2);
    }

    public static /* synthetic */ void p(HttpHeaderName httpHeaderName, String str, HttpRequest httpRequest) {
        httpRequest.getHeaders().set(httpHeaderName, str);
    }

    @Deprecated
    public RequestOptions addHeader(final String str, final String str2) {
        this.a = this.a.andThen(new Consumer() { // from class: com.azure.core.http.rest.e0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                RequestOptions.j(str, str2, (HttpRequest) obj);
            }
        });
        return this;
    }

    public RequestOptions addQueryParam(String str, String str2) {
        return addQueryParam(str, str2, false);
    }

    public RequestOptions addRequestCallback(Consumer<HttpRequest> consumer) {
        Objects.requireNonNull(consumer, "'requestCallback' cannot be null.");
        this.a = this.a.andThen(consumer);
        return this;
    }

    public Context getContext() {
        return this.c;
    }

    public EnumSet<ErrorOptions> h() {
        return this.b;
    }

    public Consumer<HttpRequest> i() {
        return this.a;
    }

    public RequestOptions setBody(final BinaryData binaryData) {
        Objects.requireNonNull(binaryData, "'requestBody' cannot be null.");
        this.a = this.a.andThen(new Consumer() { // from class: com.azure.core.http.rest.z
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((HttpRequest) obj).setBody(binaryData);
            }
        });
        return this;
    }

    public RequestOptions setContext(Context context) {
        this.c = context;
        return this;
    }

    @Deprecated
    public RequestOptions setHeader(final String str, final String str2) {
        this.a = this.a.andThen(new Consumer() { // from class: com.azure.core.http.rest.d0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                RequestOptions.o(str, str2, (HttpRequest) obj);
            }
        });
        return this;
    }

    public RequestOptions addHeader(final HttpHeaderName httpHeaderName, final String str) {
        this.a = this.a.andThen(new Consumer() { // from class: com.azure.core.http.rest.y
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                RequestOptions.k(httpHeaderName, str, (HttpRequest) obj);
            }
        });
        return this;
    }

    public RequestOptions addQueryParam(final String str, final String str2, final boolean z) {
        this.a = this.a.andThen(new Consumer() { // from class: com.azure.core.http.rest.b0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                RequestOptions.l(z, str, str2, (HttpRequest) obj);
            }
        });
        return this;
    }

    public RequestOptions setHeader(final HttpHeaderName httpHeaderName, final String str) {
        this.a = this.a.andThen(new Consumer() { // from class: com.azure.core.http.rest.a0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                RequestOptions.p(httpHeaderName, str, (HttpRequest) obj);
            }
        });
        return this;
    }

    public static /* synthetic */ void m(HttpRequest httpRequest) {
    }
}
