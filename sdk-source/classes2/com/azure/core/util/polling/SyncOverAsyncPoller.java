package com.azure.core.util.polling;

import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.polling.implementation.PollContextRequiredException;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeoutException;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class SyncOverAsyncPoller<T, U> implements SyncPoller<T, U> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ClientLogger f1309h = new ClientLogger((Class<?>) SyncOverAsyncPoller.class);
    public final Function<PollingContext<T>, Mono<PollResponse<T>>> a;
    public final BiFunction<PollingContext<T>, PollResponse<T>, Mono<T>> b;
    public final Function<PollingContext<T>, Mono<U>> c;
    public final PollResponse<T> d;
    public final PollingContext<T> e;
    public volatile PollingContext<T> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile Duration f1310g;

    public SyncOverAsyncPoller(Duration duration, Function<PollingContext<T>, PollResponse<T>> function, Function<PollingContext<T>, Mono<PollResponse<T>>> function2, BiFunction<PollingContext<T>, PollResponse<T>, Mono<T>> biFunction, Function<PollingContext<T>, Mono<U>> function3) {
        PollingContext<T> pollingContext = new PollingContext<>();
        this.e = pollingContext;
        Objects.requireNonNull(duration, "'pollInterval' cannot be null.");
        if (duration.isNegative() || duration.isZero()) {
            throw f1309h.logExceptionAsWarning(new IllegalArgumentException("Negative or zero value for 'defaultPollInterval' is not allowed."));
        }
        this.f1310g = duration;
        Objects.requireNonNull(function, "'syncActivationOperation' cannot be null.");
        Objects.requireNonNull(function2, "'pollOperation' cannot be null.");
        this.a = function2;
        Objects.requireNonNull(biFunction, "'cancelOperation' cannot be null.");
        this.b = biFunction;
        Objects.requireNonNull(function3, "'fetchResultOperation' cannot be null.");
        this.c = function3;
        PollResponse<T> pollResponseApply = function.apply(pollingContext);
        this.d = pollResponseApply;
        pollingContext.c(pollResponseApply);
        pollingContext.b(pollResponseApply);
        if (pollResponseApply.getStatus().isComplete()) {
            this.f = pollingContext;
        }
    }

    public static /* synthetic */ boolean A(LongRunningOperationStatus longRunningOperationStatus, AsyncPollResponse asyncPollResponse) {
        return PollingUtil.u(asyncPollResponse, longRunningOperationStatus);
    }

    public static /* synthetic */ boolean C(LongRunningOperationStatus longRunningOperationStatus, AsyncPollResponse asyncPollResponse) {
        return PollingUtil.u(asyncPollResponse, longRunningOperationStatus);
    }

    public static /* synthetic */ Throwable v() {
        return new TimeoutException("Polling didn't complete before the timeout period.");
    }

    public static /* synthetic */ Throwable y() {
        return new TimeoutException("Polling didn't complete before the timeout period.");
    }

    public final /* synthetic */ PollResponse B(PollingContext pollingContext, AsyncPollResponse asyncPollResponse) {
        if (asyncPollResponse.getStatus().isComplete()) {
            this.f = pollingContext;
        }
        return PollingUtil.y(asyncPollResponse);
    }

    public final /* synthetic */ Publisher D(PollingContext pollingContext, AsyncPollResponse asyncPollResponse) {
        if (asyncPollResponse.getStatus().isComplete()) {
            this.f = pollingContext;
        }
        return Mono.just(PollingUtil.y(asyncPollResponse));
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public void cancelOperation() {
        PollingContext<T> pollingContextA = this.e.a();
        if (pollingContextA.getActivationResponse() == pollingContextA.getLatestResponse()) {
            this.b.apply(pollingContextA, pollingContextA.getActivationResponse()).block();
        } else {
            this.b.apply(null, this.d).onErrorResume(PollContextRequiredException.class, new Function() { // from class: com.azure.core.util.polling.w1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.a.s((PollContextRequiredException) obj);
                }
            }).block();
        }
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public U getFinalResult() {
        PollingContext<T> pollingContext = this.f;
        if (pollingContext != null) {
            return (U) this.c.apply(pollingContext).block();
        }
        final PollingContext<T> pollingContextA = this.e.a();
        return (U) PollingUtil.x(pollingContextA, this.a, this.b, this.c, this.f1310g).last().flatMap(new Function() { // from class: com.azure.core.util.polling.s1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.u(pollingContextA, (AsyncPollResponse) obj);
            }
        }).block();
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public PollResponse<T> poll() {
        return (PollResponse) this.a.apply(this.e).map(new Function() { // from class: com.azure.core.util.polling.r1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.w((PollResponse) obj);
            }
        }).block();
    }

    public final /* synthetic */ Mono s(PollContextRequiredException pollContextRequiredException) {
        PollingContext<T> pollingContextA = this.e.a();
        return PollingUtil.x(pollingContextA, this.a, this.b, this.c, this.f1310g).next().then(this.b.apply(pollingContextA, this.d));
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public SyncPoller<T, U> setPollInterval(Duration duration) {
        this.f1310g = PollingUtil.z(duration, f1309h);
        return this;
    }

    public final /* synthetic */ Mono t(PollingContext pollingContext, AsyncPollResponse asyncPollResponse) {
        if (asyncPollResponse == null || !asyncPollResponse.getStatus().isComplete()) {
            return Mono.error(new TimeoutException("Polling didn't complete before the timeout period."));
        }
        this.f = pollingContext;
        return asyncPollResponse.getFinalResult();
    }

    public final /* synthetic */ Mono u(PollingContext pollingContext, AsyncPollResponse asyncPollResponse) {
        this.f = pollingContext;
        return asyncPollResponse.getFinalResult();
    }

    public final /* synthetic */ PollResponse w(PollResponse pollResponse) {
        this.e.b(pollResponse);
        if (pollResponse.getStatus().isComplete()) {
            this.f = this.e.a();
        }
        return pollResponse;
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public PollResponse<T> waitForCompletion() {
        PollingContext<T> pollingContext = this.f;
        if (pollingContext != null) {
            return pollingContext.getLatestResponse();
        }
        final PollingContext<T> pollingContextA = this.e.a();
        return (PollResponse) PollingUtil.x(pollingContextA, this.a, this.b, this.c, this.f1310g).last().map(new Function() { // from class: com.azure.core.util.polling.v1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.x(pollingContextA, (AsyncPollResponse) obj);
            }
        }).block();
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public PollResponse<T> waitUntil(final LongRunningOperationStatus longRunningOperationStatus) {
        Objects.requireNonNull(longRunningOperationStatus, "'statusToWaitFor' cannot be null.");
        PollingContext<T> pollingContext = this.f;
        if (pollingContext != null) {
            return pollingContext.getLatestResponse();
        }
        final PollingContext<T> pollingContextA = this.e.a();
        return (PollResponse) PollingUtil.x(pollingContextA, this.a, this.b, this.c, this.f1310g).takeUntil(new Predicate() { // from class: com.azure.core.util.polling.x1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SyncOverAsyncPoller.A(longRunningOperationStatus, (AsyncPollResponse) obj);
            }
        }).last().map(new Function() { // from class: com.azure.core.util.polling.y1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.B(pollingContextA, (AsyncPollResponse) obj);
            }
        }).block();
    }

    public final /* synthetic */ PollResponse x(PollingContext pollingContext, AsyncPollResponse asyncPollResponse) {
        this.f = pollingContext;
        return PollingUtil.y(asyncPollResponse);
    }

    public final /* synthetic */ Mono z(PollingContext pollingContext, AsyncPollResponse asyncPollResponse) {
        if (asyncPollResponse == null || !asyncPollResponse.getStatus().isComplete()) {
            return Mono.error(new TimeoutException("Polling didn't complete before the timeout period."));
        }
        this.f = pollingContext;
        return Mono.just(PollingUtil.y(asyncPollResponse));
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public U getFinalResult(Duration duration) {
        PollingContext<T> pollingContext = this.f;
        if (pollingContext != null) {
            return (U) this.c.apply(pollingContext).block();
        }
        final PollingContext<T> pollingContextA = this.e.a();
        return (U) PollingUtil.x(pollingContextA, this.a, this.b, this.c, this.f1310g).take(duration).switchIfEmpty(Mono.error(new Supplier() { // from class: com.azure.core.util.polling.b2
            @Override // java.util.function.Supplier
            public final Object get() {
                return SyncOverAsyncPoller.v();
            }
        })).last().flatMap(new Function() { // from class: com.azure.core.util.polling.q1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.t(pollingContextA, (AsyncPollResponse) obj);
            }
        }).block();
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public PollResponse<T> waitForCompletion(Duration duration) {
        PollingUtil.A(duration, f1309h);
        PollingContext<T> pollingContext = this.f;
        if (pollingContext != null) {
            return pollingContext.getLatestResponse();
        }
        final PollingContext<T> pollingContextA = this.e.a();
        return (PollResponse) PollingUtil.x(pollingContextA, this.a, this.b, this.c, this.f1310g).take(duration).switchIfEmpty(Mono.error(new Supplier() { // from class: com.azure.core.util.polling.z1
            @Override // java.util.function.Supplier
            public final Object get() {
                return SyncOverAsyncPoller.y();
            }
        })).last().flatMap(new Function() { // from class: com.azure.core.util.polling.a2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.z(pollingContextA, (AsyncPollResponse) obj);
            }
        }).block();
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public PollResponse<T> waitUntil(Duration duration, final LongRunningOperationStatus longRunningOperationStatus) {
        PollingUtil.A(duration, f1309h);
        Objects.requireNonNull(longRunningOperationStatus, "'statusToWaitFor' cannot be null.");
        PollingContext<T> pollingContext = this.f;
        if (pollingContext != null) {
            return pollingContext.getLatestResponse();
        }
        final PollingContext<T> pollingContextA = this.e.a();
        Flux fluxFlatMap = PollingUtil.x(pollingContextA, this.a, this.b, this.c, this.f1310g).take(duration).takeUntil(new Predicate() { // from class: com.azure.core.util.polling.p1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return SyncOverAsyncPoller.C(longRunningOperationStatus, (AsyncPollResponse) obj);
            }
        }).takeLast(1).flatMap(new Function() { // from class: com.azure.core.util.polling.t1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.D(pollingContextA, (AsyncPollResponse) obj);
            }
        });
        final PollingContext<T> pollingContext2 = this.e;
        Objects.requireNonNull(pollingContext2);
        return (PollResponse) fluxFlatMap.switchIfEmpty(Mono.fromCallable(new Callable() { // from class: com.azure.core.util.polling.u1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return pollingContext2.getLatestResponse();
            }
        })).blockLast();
    }
}
