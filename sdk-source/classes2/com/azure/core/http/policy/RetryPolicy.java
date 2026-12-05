package com.azure.core.http.policy;

import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import com.azure.core.implementation.ImplUtils;
import com.azure.core.implementation.logging.LoggingKeys;
import com.azure.core.util.BinaryData;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LoggingEventBuilder;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import reactor.core.Exceptions;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class RetryPolicy implements HttpPipelinePolicy {
    public static final ClientLogger d = new ClientLogger((Class<?>) RetryPolicy.class);
    public final RetryStrategy a;
    public final HttpHeaderName b;
    public final ChronoUnit c;

    public RetryPolicy() {
        this(new ExponentialBackoff(), null, null);
    }

    public static Duration f(HttpResponse httpResponse, int i2, RetryStrategy retryStrategy, HttpHeaderName httpHeaderName, ChronoUnit chronoUnit) {
        if (httpHeaderName == null) {
            return g(httpResponse.getHeaders(), i2, retryStrategy, new l0());
        }
        String headerValue = httpResponse.getHeaderValue(httpHeaderName);
        return CoreUtils.isNullOrEmpty(headerValue) ? retryStrategy.calculateRetryDelay(i2) : Duration.of(Integer.parseInt(headerValue), chronoUnit);
    }

    public static Duration g(HttpHeaders httpHeaders, int i2, RetryStrategy retryStrategy, Supplier<OffsetDateTime> supplier) {
        Duration retryAfterFromHeaders = ImplUtils.getRetryAfterFromHeaders(httpHeaders, supplier);
        return retryAfterFromHeaders != null ? retryAfterFromHeaders : retryStrategy.calculateRetryDelay(i2);
    }

    public static void k(int i2, Duration duration) {
        d.atVerbose().addKeyValue(LoggingKeys.TRY_COUNT_KEY, i2).addKeyValue(LoggingKeys.DURATION_MS_KEY, duration.toMillis()).log("Retrying.");
    }

    public static void l(int i2) {
        d.atInfo().addKeyValue(LoggingKeys.TRY_COUNT_KEY, i2).log("Retry attempts have been exhausted.");
    }

    public static void m(LoggingEventBuilder loggingEventBuilder, int i2, String str, Throwable th) {
        loggingEventBuilder.addKeyValue(LoggingKeys.TRY_COUNT_KEY, i2).log(str, th);
    }

    public static boolean n(RetryStrategy retryStrategy, HttpResponse httpResponse, int i2, List<Throwable> list) {
        return i2 < retryStrategy.getMaxRetries() && retryStrategy.shouldRetryCondition(new RequestRetryCondition(httpResponse, null, i2, list));
    }

    public static boolean o(RetryStrategy retryStrategy, Throwable th, int i2, List<Throwable> list) {
        if (i2 >= retryStrategy.getMaxRetries()) {
            return false;
        }
        Throwable thUnwrap = Exceptions.unwrap(th);
        RequestRetryCondition requestRetryCondition = new RequestRetryCondition(null, thUnwrap, i2, list);
        while (thUnwrap != null) {
            if (retryStrategy.shouldRetryCondition(requestRetryCondition)) {
                return true;
            }
            thUnwrap = thUnwrap.getCause();
            requestRetryCondition = new RequestRetryCondition(null, thUnwrap, i2, list);
        }
        return false;
    }

    public final Mono<HttpResponse> d(final HttpPipelineCallContext httpPipelineCallContext, final HttpPipelineNextPolicy httpPipelineNextPolicy, final HttpRequest httpRequest, final int i2, final List<Throwable> list) {
        httpPipelineCallContext.setData(HttpLoggingPolicy.RETRY_COUNT_CONTEXT, Integer.valueOf(i2 + 1));
        httpPipelineCallContext.setHttpRequest(httpRequest.copy());
        return httpPipelineNextPolicy.m335clone().process().flatMap(new Function() { // from class: com.azure.core.http.policy.j0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.h(i2, list, httpPipelineCallContext, httpPipelineNextPolicy, httpRequest, (HttpResponse) obj);
            }
        }).onErrorResume(Exception.class, new Function() { // from class: com.azure.core.http.policy.k0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.i(i2, list, httpPipelineCallContext, httpPipelineNextPolicy, httpRequest, (Exception) obj);
            }
        });
    }

    public final HttpResponse e(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy, HttpRequest httpRequest, int i2, List<Throwable> list) {
        try {
            int i3 = i2 + 1;
            httpPipelineCallContext.setData(HttpLoggingPolicy.RETRY_COUNT_CONTEXT, Integer.valueOf(i3));
            httpPipelineCallContext.setHttpRequest(httpRequest.copy());
            HttpResponse httpResponseProcessSync = httpPipelineNextSyncPolicy.m336clone().processSync();
            if (!n(this.a, httpResponseProcessSync, i2, list)) {
                if (i2 >= this.a.getMaxRetries()) {
                    l(i2);
                }
                return httpResponseProcessSync;
            }
            Duration durationF = f(httpResponseProcessSync, i2, this.a, this.b, this.c);
            k(i2, durationF);
            httpResponseProcessSync.close();
            try {
                Thread.sleep(durationF.toMillis());
                return e(httpPipelineCallContext, httpPipelineNextSyncPolicy, httpRequest, i3, list);
            } catch (InterruptedException e) {
                throw d.logExceptionAsError(new RuntimeException(e));
            }
        } catch (RuntimeException e2) {
            if (!o(this.a, e2, i2, list)) {
                ClientLogger clientLogger = d;
                m(clientLogger.atError(), i2, "Retry attempts have been exhausted.", e2);
                if (list != null) {
                    list.forEach(new Consumer() { // from class: com.azure.core.http.policy.h0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            e2.addSuppressed((Throwable) obj);
                        }
                    });
                }
                throw clientLogger.logExceptionAsError(e2);
            }
            m(d.atVerbose(), i2, "Error resume.", e2);
            try {
                Thread.sleep(this.a.calculateRetryDelay(i2).toMillis());
                if (list == null) {
                    list = new LinkedList<>();
                }
                List<Throwable> list2 = list;
                list2.add(e2);
                return e(httpPipelineCallContext, httpPipelineNextSyncPolicy, httpRequest, i2 + 1, list2);
            } catch (InterruptedException e3) {
                e2.addSuppressed(e3);
                throw d.logExceptionAsError(e2);
            }
        }
    }

    public final /* synthetic */ Mono h(int i2, List list, HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy, HttpRequest httpRequest, HttpResponse httpResponse) {
        if (!n(this.a, httpResponse, i2, list)) {
            if (i2 >= this.a.getMaxRetries()) {
                l(i2);
            }
            return Mono.just(httpResponse);
        }
        Duration durationF = f(httpResponse, i2, this.a, this.b, this.c);
        k(i2, durationF);
        httpResponse.close();
        return d(httpPipelineCallContext, httpPipelineNextPolicy, httpRequest, i2 + 1, list).delaySubscription(durationF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Mono i(int i2, List list, HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy, HttpRequest httpRequest, final Exception exc) {
        if (!o(this.a, exc, i2, list)) {
            m(d.atError(), i2, "Retry attempts have been exhausted.", exc);
            if (list != null) {
                Objects.requireNonNull(exc);
                list.forEach(new Consumer() { // from class: com.azure.core.http.policy.m0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        exc.addSuppressed((Throwable) obj);
                    }
                });
            }
            return Mono.error(exc);
        }
        m(d.atVerbose(), i2, "Error resume.", exc);
        if (list == null) {
            list = new LinkedList();
        }
        List list2 = list;
        list2.add(exc);
        return d(httpPipelineCallContext, httpPipelineNextPolicy, httpRequest, i2 + 1, list2).delaySubscription(this.a.calculateRetryDelay(i2));
    }

    public final /* synthetic */ Mono j(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy, HttpRequest httpRequest, BinaryData binaryData) {
        httpPipelineCallContext.getHttpRequest().setBody(binaryData);
        return d(httpPipelineCallContext, httpPipelineNextPolicy, httpRequest, 0, null);
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public Mono<HttpResponse> process(final HttpPipelineCallContext httpPipelineCallContext, final HttpPipelineNextPolicy httpPipelineNextPolicy) {
        final HttpRequest httpRequest = httpPipelineCallContext.getHttpRequest();
        BinaryData bodyAsBinaryData = httpRequest.getBodyAsBinaryData();
        return (this.a.getMaxRetries() <= 0 || bodyAsBinaryData == null || bodyAsBinaryData.isReplayable()) ? d(httpPipelineCallContext, httpPipelineNextPolicy, httpRequest, 0, null) : bodyAsBinaryData.toReplayableBinaryDataAsync().flatMap(new Function() { // from class: com.azure.core.http.policy.i0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.j(httpPipelineCallContext, httpPipelineNextPolicy, httpRequest, (BinaryData) obj);
            }
        });
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        HttpRequest httpRequest = httpPipelineCallContext.getHttpRequest();
        BinaryData bodyAsBinaryData = httpRequest.getBodyAsBinaryData();
        if (this.a.getMaxRetries() > 0 && bodyAsBinaryData != null && !bodyAsBinaryData.isReplayable()) {
            httpPipelineCallContext.getHttpRequest().setBody(httpPipelineCallContext.getHttpRequest().getBodyAsBinaryData().toReplayableBinaryData());
        }
        return e(httpPipelineCallContext, httpPipelineNextSyncPolicy, httpRequest, 0, null);
    }

    public RetryPolicy(String str, ChronoUnit chronoUnit) {
        this(new ExponentialBackoff(), str, chronoUnit);
    }

    public RetryPolicy(RetryStrategy retryStrategy, String str, ChronoUnit chronoUnit) {
        Objects.requireNonNull(retryStrategy, "'retryStrategy' cannot be null.");
        this.a = retryStrategy;
        this.b = HttpHeaderName.fromString(str);
        this.c = chronoUnit;
        if (CoreUtils.isNullOrEmpty(str)) {
            return;
        }
        Objects.requireNonNull(chronoUnit, "'retryAfterTimeUnit' cannot be null.");
    }

    public RetryPolicy(RetryStrategy retryStrategy) {
        this(retryStrategy, null, null);
    }

    public RetryPolicy(RetryOptions retryOptions) {
        this(ImplUtils.getRetryStrategyFromOptions(retryOptions), null, null);
    }
}
