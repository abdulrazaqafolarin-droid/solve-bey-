package com.azure.core.util.polling;

import com.azure.core.http.HttpHeader;
import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.rest.Response;
import com.azure.core.implementation.ImplUtils;
import com.azure.core.util.SharedExecutorService;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.polling.implementation.PollingUtils;
import java.net.MalformedURLException;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeoutException;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class PollingUtil {
    public static final ClientLogger a = new ClientLogger((Class<?>) PollingUtil.class);

    public static void A(Duration duration, ClientLogger clientLogger) {
        Objects.requireNonNull(duration, "'timeout' cannot be null.");
        if (duration.isNegative() || duration.isZero()) {
            throw clientLogger.logExceptionAsWarning(new IllegalArgumentException("Negative or zero value for timeout is not allowed."));
        }
    }

    public static <T> Duration j(PollResponse<T> pollResponse, Duration duration) {
        Duration retryAfter = pollResponse.getRetryAfter();
        return (retryAfter != null && retryAfter.compareTo(Duration.ZERO) > 0) ? retryAfter : duration;
    }

    public static /* synthetic */ PollResponse k(Function function, PollingContext pollingContext) throws Exception {
        return (PollResponse) function.apply(pollingContext);
    }

    public static /* synthetic */ PollResponse l(PollResponse pollResponse, Duration duration, Function function, PollingContext pollingContext) throws Exception {
        Thread.sleep(j(pollResponse, duration).toMillis());
        return (PollResponse) function.apply(pollingContext);
    }

    public static /* synthetic */ Mono n(Function function, PollingContext pollingContext) {
        return (Mono) function.apply(pollingContext);
    }

    public static /* synthetic */ Throwable o() {
        return new IllegalStateException("PollOperation returned Mono.empty().");
    }

    public static /* synthetic */ boolean p(PollResponse pollResponse) {
        return pollResponse.getStatus().isComplete();
    }

    public static /* synthetic */ Publisher q(PollingContext pollingContext, BiFunction biFunction, Function function, PollResponse pollResponse) {
        pollingContext.b(pollResponse);
        return Mono.just(new AsyncPollResponse(pollingContext, biFunction, function));
    }

    public static /* synthetic */ Publisher r(final Function function, Duration duration, final BiFunction biFunction, final Function function2, final PollingContext pollingContext) {
        return Mono.defer(new Supplier() { // from class: com.azure.core.util.polling.j1
            @Override // java.util.function.Supplier
            public final Object get() {
                return PollingUtil.n(function, pollingContext);
            }
        }).delaySubscription(j(pollingContext.getLatestResponse(), duration)).switchIfEmpty(Mono.error(new Supplier() { // from class: com.azure.core.util.polling.k1
            @Override // java.util.function.Supplier
            public final Object get() {
                return PollingUtil.o();
            }
        })).repeat().takeUntil(new Predicate() { // from class: com.azure.core.util.polling.l1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return PollingUtil.p((PollResponse) obj);
            }
        }).concatMap(new Function() { // from class: com.azure.core.util.polling.m1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PollingUtil.q(pollingContext, biFunction, function2, (PollResponse) obj);
            }
        });
    }

    public static boolean t(Response<?> response, String str, ClientLogger clientLogger) {
        HttpHeader httpHeader = response.getHeaders().get(HttpHeaderName.LOCATION);
        if (httpHeader != null) {
            try {
                ImplUtils.createUrl(PollingUtils.getAbsolutePath(httpHeader.getValue(), str, clientLogger));
                return true;
            } catch (MalformedURLException e) {
                clientLogger.info("Failed to parse Location header into a URL.", e);
            }
        }
        return false;
    }

    public static boolean u(AsyncPollResponse<?, ?> asyncPollResponse, LongRunningOperationStatus longRunningOperationStatus) {
        return (asyncPollResponse == null || longRunningOperationStatus == null || longRunningOperationStatus != asyncPollResponse.getStatus()) ? false : true;
    }

    public static boolean v(Response<?> response, HttpHeaderName httpHeaderName, String str, ClientLogger clientLogger) {
        HttpHeader httpHeader = response.getHeaders().get(httpHeaderName);
        if (httpHeader != null) {
            try {
                ImplUtils.createUrl(PollingUtils.getAbsolutePath(httpHeader.getValue(), str, clientLogger));
                return true;
            } catch (MalformedURLException unused) {
            }
        }
        return false;
    }

    public static <T> PollResponse<T> w(final PollingContext<T> pollingContext, Duration duration, LongRunningOperationStatus longRunningOperationStatus, final Function<PollingContext<T>, PollResponse<T>> function, final Duration duration2, boolean z) {
        Future<T> futureSubmit;
        boolean z2;
        boolean z3 = true;
        boolean z4 = duration != null;
        long millis = z4 ? duration.toMillis() : -1L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        final PollResponse<T> latestResponse = pollingContext.getLatestResponse();
        while (!latestResponse.getStatus().isComplete()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (z4 && jCurrentTimeMillis2 >= millis) {
                if (latestResponse.getStatus().equals(longRunningOperationStatus) || z) {
                    return latestResponse;
                }
                throw a.logExceptionAsError(new RuntimeException(new TimeoutException("Polling didn't complete before the timeout period.")));
            }
            if (latestResponse.getStatus().equals(longRunningOperationStatus)) {
                return latestResponse;
            }
            if (z3) {
                futureSubmit = SharedExecutorService.getInstance().submit(new Callable() { // from class: com.azure.core.util.polling.e1
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return PollingUtil.k(function, pollingContext);
                    }
                });
                z2 = false;
            } else {
                boolean z5 = z3;
                futureSubmit = SharedExecutorService.getInstance().submit(new Callable() { // from class: com.azure.core.util.polling.f1
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return PollingUtil.l(latestResponse, duration2, function, pollingContext);
                    }
                });
                z2 = z5;
            }
            try {
                PollResponse<T> pollResponse = (PollResponse) ImplUtils.getResultWithTimeout(futureSubmit, z4 ? millis - jCurrentTimeMillis2 : -1L);
                try {
                    pollingContext.b(pollResponse);
                    latestResponse = pollResponse;
                    z3 = z2;
                } catch (InterruptedException | ExecutionException | TimeoutException e) {
                    e = e;
                    latestResponse = pollResponse;
                    if (z) {
                        return latestResponse;
                    }
                    throw a.logExceptionAsError(new RuntimeException(e));
                }
            } catch (InterruptedException e2) {
                e = e2;
            } catch (ExecutionException e3) {
                e = e3;
            } catch (TimeoutException e4) {
                e = e4;
            }
        }
        return latestResponse;
    }

    public static <T, U> Flux<AsyncPollResponse<T, U>> x(final PollingContext<T> pollingContext, final Function<PollingContext<T>, Mono<PollResponse<T>>> function, final BiFunction<PollingContext<T>, PollResponse<T>, Mono<T>> biFunction, final Function<PollingContext<T>, Mono<U>> function2, final Duration duration) {
        return Flux.using(new Callable() { // from class: com.azure.core.util.polling.g1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return PollingUtil.m(pollingContext);
            }
        }, new Function() { // from class: com.azure.core.util.polling.h1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PollingUtil.r(function, duration, biFunction, function2, (PollingContext) obj);
            }
        }, new Consumer() { // from class: com.azure.core.util.polling.i1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                PollingUtil.s((PollingContext) obj);
            }
        });
    }

    public static <T, U> PollResponse<T> y(AsyncPollResponse<T, U> asyncPollResponse) {
        return new PollResponse<>(asyncPollResponse.getStatus(), asyncPollResponse.getValue(), asyncPollResponse.c());
    }

    public static Duration z(Duration duration, ClientLogger clientLogger) {
        Objects.requireNonNull(duration, "'pollInterval' cannot be null.");
        if (duration.isNegative() || duration.isZero()) {
            throw clientLogger.logExceptionAsWarning(new IllegalArgumentException("Negative or zero value for pollInterval is not allowed."));
        }
        return duration;
    }

    public static /* synthetic */ PollingContext m(PollingContext pollingContext) throws Exception {
        return pollingContext;
    }

    public static /* synthetic */ void s(PollingContext pollingContext) {
    }
}
