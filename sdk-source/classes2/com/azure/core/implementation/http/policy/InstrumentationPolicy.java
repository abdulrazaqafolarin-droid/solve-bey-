package com.azure.core.implementation.http.policy;

import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import com.azure.core.http.policy.HttpLoggingPolicy;
import com.azure.core.http.policy.HttpPipelinePolicy;
import com.azure.core.implementation.http.UrlSanitizer;
import com.azure.core.implementation.logging.LoggingKeys;
import com.azure.core.util.BinaryData;
import com.azure.core.util.Context;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.tracing.SpanKind;
import com.azure.core.util.tracing.StartSpanOptions;
import com.azure.core.util.tracing.Tracer;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class InstrumentationPolicy implements HttpPipelinePolicy {
    public static final ClientLogger c = new ClientLogger((Class<?>) InstrumentationPolicy.class);
    public UrlSanitizer a;
    public Tracer b;

    public static final class TraceableResponse extends HttpResponse {
        public static final AtomicIntegerFieldUpdater<TraceableResponse> f = AtomicIntegerFieldUpdater.newUpdater(TraceableResponse.class, "e");
        public final HttpResponse b;
        public final Context c;
        public final Tracer d;
        public volatile int e;

        public TraceableResponse(HttpResponse httpResponse, Tracer tracer, Context context) {
            super(httpResponse.getRequest());
            this.e = 0;
            this.b = httpResponse;
            this.c = context;
            this.d = tracer;
        }

        public static HttpResponse p(HttpResponse httpResponse, Tracer tracer, Context context) {
            if (tracer.isRecording(context)) {
                return new TraceableResponse(httpResponse, tracer, context);
            }
            tracer.end((String) null, (Throwable) null, context);
            return httpResponse;
        }

        public final /* synthetic */ Publisher A(Context context) {
            return this.b.getBody().doOnError(new Consumer() { // from class: com.azure.core.implementation.http.policy.n
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.y((Throwable) obj);
                }
            }).doOnCancel(new Runnable() { // from class: com.azure.core.implementation.http.policy.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.z();
                }
            });
        }

        public final /* synthetic */ void B(Context context) {
            q();
        }

        public final void C(String str, Throwable th) {
            if (f.compareAndSet(this, 0, 1)) {
                this.d.end(str, th, this.c);
            }
        }

        @Override // com.azure.core.http.HttpResponse, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.b.close();
            q();
        }

        @Override // com.azure.core.http.HttpResponse
        public Flux<ByteBuffer> getBody() {
            return Flux.using(new Callable() { // from class: com.azure.core.implementation.http.policy.k
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.x();
                }
            }, new Function() { // from class: com.azure.core.implementation.http.policy.l
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.a.A((Context) obj);
                }
            }, new Consumer() { // from class: com.azure.core.implementation.http.policy.m
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.B((Context) obj);
                }
            });
        }

        @Override // com.azure.core.http.HttpResponse
        public BinaryData getBodyAsBinaryData() {
            try {
                try {
                    BinaryData bodyAsBinaryData = this.b.getBodyAsBinaryData();
                    q();
                    return bodyAsBinaryData;
                } catch (Exception e) {
                    C(null, e);
                    throw e;
                }
            } catch (Throwable th) {
                q();
                throw th;
            }
        }

        @Override // com.azure.core.http.HttpResponse
        public Mono<byte[]> getBodyAsByteArray() {
            return r(this.b.getBodyAsByteArray());
        }

        @Override // com.azure.core.http.HttpResponse
        public Mono<InputStream> getBodyAsInputStream() {
            return r(this.b.getBodyAsInputStream());
        }

        @Override // com.azure.core.http.HttpResponse
        public Mono<String> getBodyAsString() {
            return r(this.b.getBodyAsString());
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

        public final void q() {
            String strValueOf;
            if (f.compareAndSet(this, 0, 1)) {
                HttpResponse httpResponse = this.b;
                if (httpResponse == null) {
                    strValueOf = "_OTHER";
                } else {
                    strValueOf = httpResponse.getStatusCode() >= 400 ? String.valueOf(this.b.getStatusCode()) : null;
                }
                this.d.end(strValueOf, (Throwable) null, this.c);
            }
        }

        public final <T> Mono<T> r(final Mono<T> mono) {
            return Mono.using(new Callable() { // from class: com.azure.core.implementation.http.policy.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.s();
                }
            }, new Function() { // from class: com.azure.core.implementation.http.policy.i
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.a.v(mono, (Context) obj);
                }
            }, new Consumer() { // from class: com.azure.core.implementation.http.policy.j
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.w((Context) obj);
                }
            });
        }

        public final /* synthetic */ Context s() throws Exception {
            return this.c;
        }

        public final /* synthetic */ void t(Throwable th) {
            C(null, th);
        }

        public final /* synthetic */ void u() {
            C(LoggingKeys.CANCELLED_ERROR_TYPE, null);
        }

        public final /* synthetic */ Mono v(Mono mono, Context context) {
            return mono.doOnError(new Consumer() { // from class: com.azure.core.implementation.http.policy.p
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.t((Throwable) obj);
                }
            }).doOnCancel(new Runnable() { // from class: com.azure.core.implementation.http.policy.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.u();
                }
            });
        }

        public final /* synthetic */ void w(Context context) {
            q();
        }

        public final /* synthetic */ Context x() throws Exception {
            return this.c;
        }

        public final /* synthetic */ void y(Throwable th) {
            C(null, th);
        }

        public final /* synthetic */ void z() {
            C(LoggingKeys.CANCELLED_ERROR_TYPE, null);
        }

        @Override // com.azure.core.http.HttpResponse
        public Mono<String> getBodyAsString(Charset charset) {
            return r(this.b.getBodyAsString(charset));
        }

        @Override // com.azure.core.http.HttpResponse
        public String getHeaderValue(HttpHeaderName httpHeaderName) {
            return this.b.getHeaderValue(httpHeaderName);
        }
    }

    public static int i(URL url) {
        int port = url.getPort();
        return port == -1 ? url.getDefaultPort() : port;
    }

    public static /* synthetic */ void q(HttpRequest httpRequest, String str, String str2) {
        httpRequest.getHeaders().set(str, str2);
    }

    public final void h(Context context, HttpRequest httpRequest) {
        Object objOrElse = context.getData(HttpLoggingPolicy.RETRY_COUNT_CONTEXT).orElse(null);
        if (objOrElse instanceof Integer) {
            Integer num = (Integer) objOrElse;
            if (num.intValue() > 0) {
                this.b.setAttribute("http.request.resend_count", num.longValue(), context);
            }
        }
        String value = httpRequest.getHeaders().getValue(HttpHeaderName.X_MS_CLIENT_REQUEST_ID);
        if (CoreUtils.isNullOrEmpty(value)) {
            return;
        }
        this.b.setAttribute("requestId", value, context);
    }

    public void initialize(Tracer tracer, UrlSanitizer urlSanitizer) {
        this.b = tracer;
        this.a = urlSanitizer;
    }

    public final boolean j(HttpPipelineCallContext httpPipelineCallContext) {
        Tracer tracer = this.b;
        return (tracer == null || !tracer.isEnabled() || ((Boolean) httpPipelineCallContext.getData(Tracer.DISABLE_TRACING_KEY).orElse(Boolean.FALSE)).booleanValue()) ? false : true;
    }

    public final /* synthetic */ HttpResponse l(Context context, HttpResponse httpResponse) {
        r(httpResponse, context);
        return TraceableResponse.p(httpResponse, this.b, context);
    }

    public final /* synthetic */ void m(Context context) {
        this.b.end(LoggingKeys.CANCELLED_ERROR_TYPE, (Throwable) null, context);
    }

    public final /* synthetic */ void n(Context context, Throwable th) {
        this.b.end((String) null, th, context);
    }

    public final /* synthetic */ Mono o(HttpPipelineNextPolicy httpPipelineNextPolicy, final Context context) {
        return httpPipelineNextPolicy.process().map(new Function() { // from class: com.azure.core.implementation.http.policy.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.l(context, (HttpResponse) obj);
            }
        }).doOnCancel(new Runnable() { // from class: com.azure.core.implementation.http.policy.f
            @Override // java.lang.Runnable
            public final void run() {
                this.a.m(context);
            }
        }).doOnError(new Consumer() { // from class: com.azure.core.implementation.http.policy.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.n(context, (Throwable) obj);
            }
        });
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public Mono<HttpResponse> process(final HttpPipelineCallContext httpPipelineCallContext, final HttpPipelineNextPolicy httpPipelineNextPolicy) {
        return !j(httpPipelineCallContext) ? httpPipelineNextPolicy.process() : Mono.using(new Callable() { // from class: com.azure.core.implementation.http.policy.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.k(httpPipelineCallContext);
            }
        }, new Function() { // from class: com.azure.core.implementation.http.policy.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.o(httpPipelineNextPolicy, (Context) obj);
            }
        }, new Consumer() { // from class: com.azure.core.implementation.http.policy.c
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                InstrumentationPolicy.p((Context) obj);
            }
        });
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        if (!j(httpPipelineCallContext)) {
            return httpPipelineNextSyncPolicy.processSync();
        }
        Context contextK = k(httpPipelineCallContext);
        try {
            AutoCloseable autoCloseableMakeSpanCurrent = this.b.makeSpanCurrent(contextK);
            try {
                HttpResponse httpResponseProcessSync = httpPipelineNextSyncPolicy.processSync();
                r(httpResponseProcessSync, contextK);
                HttpResponse httpResponseP = TraceableResponse.p(httpResponseProcessSync, this.b, contextK);
                if (autoCloseableMakeSpanCurrent != null) {
                    autoCloseableMakeSpanCurrent.close();
                }
                return httpResponseP;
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
        } catch (RuntimeException e) {
            this.b.end((String) null, e, contextK);
            throw e;
        } catch (Exception e2) {
            this.b.end((String) null, e2, contextK);
            throw c.logExceptionAsWarning(new RuntimeException(e2));
        }
    }

    public final void r(HttpResponse httpResponse, Context context) {
        if (httpResponse == null || !this.b.isRecording(context)) {
            return;
        }
        this.b.setAttribute("http.status_code", httpResponse.getStatusCode(), context);
        String headerValue = httpResponse.getHeaderValue(HttpHeaderName.X_MS_REQUEST_ID);
        if (headerValue != null) {
            this.b.setAttribute("serviceRequestId", headerValue, context);
        }
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final Context k(HttpPipelineCallContext httpPipelineCallContext) {
        final HttpRequest httpRequest = httpPipelineCallContext.getHttpRequest();
        String string = httpRequest.getHttpMethod().toString();
        Context contextStart = this.b.start(string, new StartSpanOptions(SpanKind.CLIENT).setAttribute("http.method", string).setAttribute("http.url", this.a.getRedactedUrl(httpRequest.getUrl())).setAttribute("server.address", httpRequest.getUrl().getHost()).setAttribute("server.port", Integer.valueOf(i(httpRequest.getUrl()))), httpPipelineCallContext.getContext());
        h(contextStart, httpRequest);
        this.b.injectContext(new BiConsumer() { // from class: com.azure.core.implementation.http.policy.d
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                InstrumentationPolicy.q(httpRequest, (String) obj, (String) obj2);
            }
        }, contextStart);
        return contextStart;
    }

    public static /* synthetic */ void p(Context context) {
    }
}
