package com.azure.core.http.policy;

import com.applovin.shadow.okhttp3.internal.http2.Http2Stream;
import com.azure.core.http.ContentType;
import com.azure.core.http.HttpHeader;
import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import com.azure.core.implementation.AccessibleByteArrayOutputStream;
import com.azure.core.implementation.ImplUtils;
import com.azure.core.implementation.http.UrlSanitizer;
import com.azure.core.implementation.jackson.ObjectMapperShim;
import com.azure.core.implementation.logging.LoggingKeys;
import com.azure.core.implementation.util.BinaryDataContent;
import com.azure.core.implementation.util.BinaryDataHelper;
import com.azure.core.implementation.util.ByteArrayContent;
import com.azure.core.implementation.util.ByteBufferContent;
import com.azure.core.implementation.util.HttpHeadersAccessHelper;
import com.azure.core.implementation.util.InputStreamContent;
import com.azure.core.implementation.util.SerializableContent;
import com.azure.core.implementation.util.StringContent;
import com.azure.core.util.Context;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.FluxUtil;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import com.azure.core.util.logging.LoggingEventBuilder;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HttpLoggingPolicy implements HttpPipelinePolicy {
    public static final String RETRY_COUNT_CONTEXT = "requestRetryCount";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ObjectMapperShim f1194h = ObjectMapperShim.createPrettyPrintMapper();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f1195i = HttpHeaderName.CONTENT_LENGTH.getCaseInsensitiveName();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Map<String, ClientLogger> f1196j = new ConcurrentHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ClientLogger f1197k = new ClientLogger((Class<?>) HttpLoggingPolicy.class);
    public final HttpLogDetailLevel a;
    public final Set<String> b;
    public final UrlSanitizer c;
    public final boolean d;
    public final boolean e;
    public final HttpRequestLogger f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HttpResponseLogger f1198g;

    /* JADX INFO: renamed from: com.azure.core.http.policy.HttpLoggingPolicy$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LogLevel.values().length];
            a = iArr;
            try {
                iArr[LogLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LogLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[LogLevel.INFORMATIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[LogLevel.VERBOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public final class DefaultHttpRequestLogger implements HttpRequestLogger {
        public DefaultHttpRequestLogger() {
        }

        public final void a(LogLevel logLevel, ClientLogger clientLogger, HttpRequestLoggingContext httpRequestLoggingContext) {
            if (!clientLogger.canLogAtLevel(logLevel) || HttpLoggingPolicy.this.a == HttpLogDetailLevel.NONE) {
                return;
            }
            HttpRequest httpRequest = httpRequestLoggingContext.getHttpRequest();
            LoggingEventBuilder loggingEventBuilderAddKeyValue = HttpLoggingPolicy.y(logLevel, clientLogger).addKeyValue(LoggingKeys.HTTP_METHOD_KEY, httpRequest.getHttpMethod()).addKeyValue(LoggingKeys.URL_KEY, HttpLoggingPolicy.this.c.getRedactedUrl(httpRequest.getUrl()));
            Integer tryCount = httpRequestLoggingContext.getTryCount();
            if (tryCount != null) {
                loggingEventBuilderAddKeyValue.addKeyValue(LoggingKeys.TRY_COUNT_KEY, tryCount);
            }
            if (HttpLoggingPolicy.this.a.shouldLogHeaders() && clientLogger.canLogAtLevel(LogLevel.INFORMATIONAL)) {
                HttpLoggingPolicy.v(HttpLoggingPolicy.this.b, httpRequest.getHeaders(), loggingEventBuilderAddKeyValue, HttpLoggingPolicy.this.e);
            }
            Long lX = HttpLoggingPolicy.this.x(httpRequest.getHeaders(), loggingEventBuilderAddKeyValue, clientLogger);
            if (httpRequest.getBody() == null) {
                loggingEventBuilderAddKeyValue.log("HTTP request");
                return;
            }
            String value = httpRequest.getHeaders().getValue(HttpHeaderName.CONTENT_TYPE);
            if (!HttpLoggingPolicy.this.a.shouldLogBody() || !HttpLoggingPolicy.Q(value, lX)) {
                loggingEventBuilderAddKeyValue.log("HTTP request");
            } else {
                HttpLoggingPolicy.this.N(httpRequest, lX.intValue(), loggingEventBuilderAddKeyValue, clientLogger, value);
            }
        }

        @Override // com.azure.core.http.policy.HttpRequestLogger
        public Mono<Void> logRequest(ClientLogger clientLogger, HttpRequestLoggingContext httpRequestLoggingContext) {
            logRequestSync(clientLogger, httpRequestLoggingContext);
            return Mono.empty();
        }

        @Override // com.azure.core.http.policy.HttpRequestLogger
        public void logRequestSync(ClientLogger clientLogger, HttpRequestLoggingContext httpRequestLoggingContext) {
            a(getLogLevel(httpRequestLoggingContext), clientLogger, httpRequestLoggingContext);
        }

        public /* synthetic */ DefaultHttpRequestLogger(HttpLoggingPolicy httpLoggingPolicy, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public final class DefaultHttpResponseLogger implements HttpResponseLogger {
        public DefaultHttpResponseLogger() {
        }

        public final void c(ClientLogger clientLogger, HttpResponseLoggingContext httpResponseLoggingContext, HttpResponse httpResponse, LoggingEventBuilder loggingEventBuilder) {
            loggingEventBuilder.addKeyValue(LoggingKeys.STATUS_CODE_KEY, httpResponse.getStatusCode()).addKeyValue(LoggingKeys.URL_KEY, HttpLoggingPolicy.this.c.getRedactedUrl(httpResponse.getRequest().getUrl())).addKeyValue(LoggingKeys.DURATION_MS_KEY, httpResponseLoggingContext.getResponseDuration().toMillis());
            HttpLoggingPolicy.this.x(httpResponse.getHeaders(), loggingEventBuilder, clientLogger);
            f(clientLogger, httpResponse, loggingEventBuilder);
        }

        public final /* synthetic */ HttpResponse d(LoggingEventBuilder loggingEventBuilder, ClientLogger clientLogger, String str, HttpResponse httpResponse, byte[] bArr) {
            loggingEventBuilder.addKeyValue("body", HttpLoggingPolicy.P(clientLogger, HttpLoggingPolicy.this.d, str, new String(bArr, StandardCharsets.UTF_8)));
            return httpResponse;
        }

        public final void f(ClientLogger clientLogger, HttpResponse httpResponse, LoggingEventBuilder loggingEventBuilder) {
            if (HttpLoggingPolicy.this.a.shouldLogHeaders() && clientLogger.canLogAtLevel(LogLevel.INFORMATIONAL)) {
                HttpLoggingPolicy.v(HttpLoggingPolicy.this.b, httpResponse.getHeaders(), loggingEventBuilder, HttpLoggingPolicy.this.e);
            }
        }

        @Override // com.azure.core.http.policy.HttpResponseLogger
        public Mono<HttpResponse> logResponse(final ClientLogger clientLogger, HttpResponseLoggingContext httpResponseLoggingContext) {
            LogLevel logLevel = getLogLevel(httpResponseLoggingContext);
            HttpResponse httpResponse = httpResponseLoggingContext.getHttpResponse();
            if (!clientLogger.canLogAtLevel(logLevel) || HttpLoggingPolicy.this.a == HttpLogDetailLevel.NONE) {
                return Mono.just(httpResponse);
            }
            final LoggingEventBuilder loggingEventBuilderY = HttpLoggingPolicy.y(logLevel, clientLogger);
            c(clientLogger, httpResponseLoggingContext, httpResponse, loggingEventBuilderY);
            Long lX = HttpLoggingPolicy.this.x(httpResponse.getHeaders(), loggingEventBuilderY, clientLogger);
            Mono monoJust = Mono.just(httpResponse);
            if (HttpLoggingPolicy.this.a.shouldLogBody()) {
                final String headerValue = httpResponse.getHeaderValue(HttpHeaderName.CONTENT_TYPE);
                if (HttpLoggingPolicy.Q(headerValue, lX)) {
                    final HttpResponse httpResponseBuffer = httpResponse.buffer();
                    monoJust = FluxUtil.collectBytesInByteBufferStream(httpResponseBuffer.getBody()).map(new Function() { // from class: com.azure.core.http.policy.z
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return this.a.d(loggingEventBuilderY, clientLogger, headerValue, httpResponseBuffer, (byte[]) obj);
                        }
                    });
                }
            }
            return monoJust.doOnNext(new Consumer() { // from class: com.azure.core.http.policy.a0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    loggingEventBuilderY.log("HTTP response");
                }
            });
        }

        @Override // com.azure.core.http.policy.HttpResponseLogger
        public HttpResponse logResponseSync(ClientLogger clientLogger, HttpResponseLoggingContext httpResponseLoggingContext) {
            LogLevel logLevel = getLogLevel(httpResponseLoggingContext);
            HttpResponse httpResponse = httpResponseLoggingContext.getHttpResponse();
            if (!clientLogger.canLogAtLevel(logLevel)) {
                return httpResponse;
            }
            LoggingEventBuilder loggingEventBuilderY = HttpLoggingPolicy.y(logLevel, clientLogger);
            c(clientLogger, httpResponseLoggingContext, httpResponse, loggingEventBuilderY);
            Long lX = HttpLoggingPolicy.this.x(httpResponse.getHeaders(), loggingEventBuilderY, clientLogger);
            if (HttpLoggingPolicy.this.a.shouldLogBody()) {
                String headerValue = httpResponse.getHeaderValue(HttpHeaderName.CONTENT_TYPE);
                if (HttpLoggingPolicy.Q(headerValue, lX)) {
                    httpResponse = httpResponse.buffer();
                    loggingEventBuilderY.addKeyValue("body", HttpLoggingPolicy.P(clientLogger, HttpLoggingPolicy.this.d, headerValue, httpResponse.getBodyAsBinaryData().toString()));
                }
            }
            loggingEventBuilderY.log("HTTP response");
            return httpResponse;
        }

        public /* synthetic */ DefaultHttpResponseLogger(HttpLoggingPolicy httpLoggingPolicy, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public HttpLoggingPolicy(HttpLogOptions httpLogOptions) {
        AnonymousClass1 anonymousClass1 = null;
        if (httpLogOptions == null) {
            this.a = HttpLogDetailLevel.a;
            this.b = (Set) HttpLogOptions.f1190j.stream().map(new Function() { // from class: com.azure.core.http.policy.u
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return HttpLoggingPolicy.I((String) obj);
                }
            }).collect(Collectors.toSet());
            this.c = new UrlSanitizer(null);
            this.d = false;
            this.e = false;
            this.f = new DefaultHttpRequestLogger(this, anonymousClass1);
            this.f1198g = new DefaultHttpResponseLogger(this, anonymousClass1);
            return;
        }
        this.a = httpLogOptions.getLogLevel();
        this.b = (Set) httpLogOptions.getAllowedHeaderNames().stream().map(new Function() { // from class: com.azure.core.http.policy.v
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return HttpLoggingPolicy.J((String) obj);
            }
        }).collect(Collectors.toSet());
        this.c = new UrlSanitizer(httpLogOptions.getAllowedQueryParamNames());
        this.d = httpLogOptions.isPrettyPrintBody();
        this.e = httpLogOptions.isRedactedHeaderLoggingDisabled();
        this.f = httpLogOptions.getRequestLogger() == null ? new DefaultHttpRequestLogger(this, anonymousClass1) : httpLogOptions.getRequestLogger();
        this.f1198g = httpLogOptions.getResponseLogger() == null ? new DefaultHttpResponseLogger(this, anonymousClass1) : httpLogOptions.getResponseLogger();
    }

    public static Integer B(Context context) {
        Object objOrElse = context.getData(RETRY_COUNT_CONTEXT).orElse(null);
        if (objOrElse == null) {
            return null;
        }
        try {
            return Integer.valueOf(objOrElse.toString());
        } catch (NumberFormatException unused) {
            f1197k.atInfo().addKeyValue(LoggingKeys.TRY_COUNT_KEY, objOrElse).log("Could not parse the request retry count.");
            return null;
        }
    }

    public static /* synthetic */ void D(Set set, LoggingEventBuilder loggingEventBuilder, boolean z, StringBuilder sb, String str, HttpHeader httpHeader) {
        if (f1195i.equals(str)) {
            return;
        }
        if (set.contains(str)) {
            loggingEventBuilder.addKeyValue(httpHeader.getName(), httpHeader.getValue());
        } else {
            if (z) {
                return;
            }
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(httpHeader.getName());
        }
    }

    public static /* synthetic */ void F(AccessibleByteArrayOutputStream accessibleByteArrayOutputStream, ByteBuffer byteBuffer) {
        try {
            ImplUtils.writeByteBufferToStream(byteBuffer.duplicate(), accessibleByteArrayOutputStream);
        } catch (IOException e) {
            throw f1197k.logExceptionAsError(new UncheckedIOException(e));
        }
    }

    public static /* synthetic */ Publisher G(BinaryDataContent binaryDataContent, final AccessibleByteArrayOutputStream accessibleByteArrayOutputStream) {
        return binaryDataContent.toFluxByteBuffer().doOnNext(new Consumer() { // from class: com.azure.core.http.policy.p
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                HttpLoggingPolicy.F(accessibleByteArrayOutputStream, (ByteBuffer) obj);
            }
        });
    }

    public static /* synthetic */ String I(String str) {
        return str.toLowerCase(Locale.ROOT);
    }

    public static /* synthetic */ String J(String str) {
        return str.toLowerCase(Locale.ROOT);
    }

    public static /* synthetic */ String K() {
        return "Failed to pretty print JSON";
    }

    public static String P(ClientLogger clientLogger, boolean z, String str, String str2) {
        if (!z || str == null) {
            return str2;
        }
        if (!str.startsWith(ContentType.APPLICATION_JSON) && !str.startsWith("text/json")) {
            return str2;
        }
        try {
            ObjectMapperShim objectMapperShim = f1194h;
            return objectMapperShim.writeValueAsString(objectMapperShim.readTree(str2));
        } catch (Exception e) {
            clientLogger.log(LogLevel.WARNING, new Supplier() { // from class: com.azure.core.http.policy.y
                @Override // java.util.function.Supplier
                public final Object get() {
                    return HttpLoggingPolicy.K();
                }
            }, e);
            return str2;
        }
    }

    public static boolean Q(String str, Long l) {
        return (l == null || ContentType.APPLICATION_OCTET_STREAM.equalsIgnoreCase(str) || l.longValue() == 0 || l.longValue() >= Http2Stream.EMIT_BUFFER_SIZE) ? false : true;
    }

    public static void v(final Set<String> set, HttpHeaders httpHeaders, final LoggingEventBuilder loggingEventBuilder, final boolean z) {
        final StringBuilder sb = new StringBuilder();
        HttpHeadersAccessHelper.getRawHeaderMap(httpHeaders).forEach(new BiConsumer() { // from class: com.azure.core.http.policy.w
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                HttpLoggingPolicy.D(set, loggingEventBuilder, z, sb, (String) obj, (HttpHeader) obj2);
            }
        });
        if (sb.length() > 0) {
            loggingEventBuilder.addKeyValue("redactedHeaders", sb.toString());
        }
    }

    public static LoggingEventBuilder y(LogLevel logLevel, ClientLogger clientLogger) {
        int i2 = AnonymousClass1.a[logLevel.ordinal()];
        if (i2 == 1) {
            return clientLogger.atError();
        }
        if (i2 != 2) {
            return i2 != 3 ? clientLogger.atVerbose() : clientLogger.atInfo();
        }
        return clientLogger.atWarning();
    }

    public static ClientLogger z(Context context) {
        ClientLogger clientLogger = (ClientLogger) context.getData("caller-method-logger").orElse(null);
        if (clientLogger != null) {
            return clientLogger;
        }
        String str = (String) context.getData("caller-method").orElse("");
        Map<String, ClientLogger> map = f1196j;
        if (map.size() > 1000) {
            map.clear();
        }
        return map.computeIfAbsent(str, new Function() { // from class: com.azure.core.http.policy.x
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new ClientLogger((String) obj);
            }
        });
    }

    public final HttpRequestLoggingContext A(HttpPipelineCallContext httpPipelineCallContext) {
        return new HttpRequestLoggingContext(httpPipelineCallContext.getHttpRequest(), httpPipelineCallContext.getContext(), B(httpPipelineCallContext.getContext()));
    }

    public final HttpResponseLoggingContext C(HttpResponse httpResponse, long j2, HttpPipelineCallContext httpPipelineCallContext) {
        return new HttpResponseLoggingContext(httpResponse, Duration.ofNanos(System.nanoTime() - j2), httpPipelineCallContext.getContext(), B(httpPipelineCallContext.getContext()));
    }

    public final /* synthetic */ void H(LoggingEventBuilder loggingEventBuilder, ClientLogger clientLogger, String str, AccessibleByteArrayOutputStream accessibleByteArrayOutputStream) {
        O(loggingEventBuilder, clientLogger, str, accessibleByteArrayOutputStream.toString(StandardCharsets.UTF_8));
    }

    public final /* synthetic */ Mono L(ClientLogger clientLogger, long j2, HttpPipelineCallContext httpPipelineCallContext, HttpResponse httpResponse) {
        return this.f1198g.logResponse(clientLogger, C(httpResponse, j2, httpPipelineCallContext));
    }

    public final /* synthetic */ void M(ClientLogger clientLogger, HttpPipelineCallContext httpPipelineCallContext, Throwable th) {
        w(clientLogger, LogLevel.WARNING, httpPipelineCallContext.getHttpRequest()).log("HTTP FAILED", th);
    }

    public final void N(HttpRequest httpRequest, int i2, final LoggingEventBuilder loggingEventBuilder, final ClientLogger clientLogger, final String str) {
        final BinaryDataContent content = BinaryDataHelper.getContent(httpRequest.getBodyAsBinaryData());
        if ((content instanceof StringContent) || (content instanceof ByteBufferContent) || (content instanceof SerializableContent) || (content instanceof ByteArrayContent)) {
            O(loggingEventBuilder, clientLogger, str, content.toString());
            return;
        }
        if (!(content instanceof InputStreamContent)) {
            final AccessibleByteArrayOutputStream accessibleByteArrayOutputStream = new AccessibleByteArrayOutputStream(i2);
            httpRequest.setBody(Flux.using(new Callable() { // from class: com.azure.core.http.policy.r
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return HttpLoggingPolicy.E(accessibleByteArrayOutputStream);
                }
            }, new Function() { // from class: com.azure.core.http.policy.s
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return HttpLoggingPolicy.G(content, (AccessibleByteArrayOutputStream) obj);
                }
            }, new Consumer() { // from class: com.azure.core.http.policy.t
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.H(loggingEventBuilder, clientLogger, str, (AccessibleByteArrayOutputStream) obj);
                }
            }));
        } else {
            byte[] bytes = content.toBytes();
            httpRequest.setBody(bytes);
            O(loggingEventBuilder, clientLogger, str, new String(bytes, StandardCharsets.UTF_8));
        }
    }

    public final void O(LoggingEventBuilder loggingEventBuilder, ClientLogger clientLogger, String str, String str2) {
        loggingEventBuilder.addKeyValue("body", P(clientLogger, this.d, str, str2)).log("HTTP request");
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public Mono<HttpResponse> process(final HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy) {
        if (this.a == HttpLogDetailLevel.NONE) {
            return httpPipelineNextPolicy.process();
        }
        final ClientLogger clientLoggerZ = z(httpPipelineCallContext.getContext());
        final long jNanoTime = System.nanoTime();
        return this.f.logRequest(clientLoggerZ, A(httpPipelineCallContext)).then(httpPipelineNextPolicy.process()).flatMap(new Function() { // from class: com.azure.core.http.policy.o
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.L(clientLoggerZ, jNanoTime, httpPipelineCallContext, (HttpResponse) obj);
            }
        }).doOnError(new Consumer() { // from class: com.azure.core.http.policy.q
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.M(clientLoggerZ, httpPipelineCallContext, (Throwable) obj);
            }
        });
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        if (this.a == HttpLogDetailLevel.NONE) {
            return httpPipelineNextSyncPolicy.processSync();
        }
        ClientLogger clientLoggerZ = z(httpPipelineCallContext.getContext());
        long jNanoTime = System.nanoTime();
        this.f.logRequestSync(clientLoggerZ, A(httpPipelineCallContext));
        try {
            HttpResponse httpResponseProcessSync = httpPipelineNextSyncPolicy.processSync();
            return httpResponseProcessSync != null ? this.f1198g.logResponseSync(clientLoggerZ, C(httpResponseProcessSync, jNanoTime, httpPipelineCallContext)) : httpResponseProcessSync;
        } catch (RuntimeException e) {
            w(clientLoggerZ, LogLevel.WARNING, httpPipelineCallContext.getHttpRequest()).log("HTTP FAILED", e);
            throw e;
        }
    }

    public final LoggingEventBuilder w(ClientLogger clientLogger, LogLevel logLevel, HttpRequest httpRequest) {
        String value;
        String value2;
        LoggingEventBuilder loggingEventBuilderAtLevel = clientLogger.atLevel(logLevel);
        if (f1197k.canLogAtLevel(logLevel) && httpRequest != null) {
            Set<String> set = this.b;
            HttpHeaderName httpHeaderName = HttpHeaderName.X_MS_CLIENT_REQUEST_ID;
            if (set.contains(httpHeaderName.getCaseInsensitiveName()) && (value2 = httpRequest.getHeaders().getValue(httpHeaderName)) != null) {
                loggingEventBuilderAtLevel.addKeyValue(httpHeaderName.getCaseInsensitiveName(), value2);
            }
            Set<String> set2 = this.b;
            HttpHeaderName httpHeaderName2 = HttpHeaderName.TRACEPARENT;
            if (set2.contains(httpHeaderName2.getCaseInsensitiveName()) && (value = httpRequest.getHeaders().getValue(httpHeaderName2)) != null) {
                loggingEventBuilderAtLevel.addKeyValue(httpHeaderName2.getCaseInsensitiveName(), value);
            }
        }
        return loggingEventBuilderAtLevel;
    }

    public final Long x(HttpHeaders httpHeaders, LoggingEventBuilder loggingEventBuilder, ClientLogger clientLogger) {
        String value = httpHeaders.getValue(HttpHeaderName.CONTENT_LENGTH);
        if (CoreUtils.isNullOrEmpty(value)) {
            return null;
        }
        try {
            Long lValueOf = Long.valueOf(Long.parseLong(value));
            loggingEventBuilder.addKeyValue(f1195i, lValueOf);
            return lValueOf;
        } catch (NumberFormatException e) {
            clientLogger.atInfo().addKeyValue(f1195i, value).log("Could not parse the HTTP header content-length", e);
            return null;
        }
    }

    public static /* synthetic */ AccessibleByteArrayOutputStream E(AccessibleByteArrayOutputStream accessibleByteArrayOutputStream) throws Exception {
        return accessibleByteArrayOutputStream;
    }
}
