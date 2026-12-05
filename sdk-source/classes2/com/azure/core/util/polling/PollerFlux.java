package com.azure.core.util.polling;

import com.azure.core.http.rest.Response;
import com.azure.core.util.FluxUtil;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.serializer.TypeReference;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class PollerFlux<T, U> extends Flux<AsyncPollResponse<T, U>> {
    public static final ClientLogger n = new ClientLogger((Class<?>) PollerFlux.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PollingContext<T> f1297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function<PollingContext<T>, Mono<PollResponse<T>>> f1298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BiFunction<PollingContext<T>, PollResponse<T>, Mono<T>> f1299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function<PollingContext<T>, Mono<U>> f1300j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Mono<Boolean> f1301k;
    public final Function<PollingContext<T>, PollResponse<T>> l;
    public volatile Duration m;

    public static final class OneTimeActivation<V, R> {
        public final PollingContext<V> a;
        public final Function<PollingContext<V>, Mono<R>> b;
        public final Function<R, PollResponse<V>> c;
        public volatile boolean d = false;
        public final AtomicBoolean e = new AtomicBoolean(false);

        public OneTimeActivation(PollingContext<V> pollingContext, Function<PollingContext<V>, Mono<R>> function, Function<R, PollResponse<V>> function2) {
            this.a = pollingContext;
            this.b = function;
            this.c = function2;
        }

        public static /* synthetic */ PollResponse h() {
            return new PollResponse(LongRunningOperationStatus.NOT_STARTED, null);
        }

        public static /* synthetic */ Publisher l(Long l) {
            return Flux.just(Boolean.TRUE);
        }

        public static /* synthetic */ Publisher m(Flux flux) {
            return flux.concatMap(new Function() { // from class: com.azure.core.util.polling.d1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return PollerFlux.OneTimeActivation.l((Long) obj);
                }
            });
        }

        public Mono<Boolean> g() {
            return Mono.defer(new Supplier() { // from class: com.azure.core.util.polling.y0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.a.k();
                }
            }).repeatWhenEmpty(new Function() { // from class: com.azure.core.util.polling.z0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return PollerFlux.OneTimeActivation.m((Flux) obj);
                }
            });
        }

        public final /* synthetic */ Boolean i(PollResponse pollResponse) {
            this.a.c(pollResponse);
            this.d = true;
            return Boolean.TRUE;
        }

        public final /* synthetic */ void j(Throwable th) {
            this.e.set(false);
        }

        public final /* synthetic */ Mono k() {
            if (this.d) {
                return Mono.just(Boolean.TRUE);
            }
            if (!this.e.compareAndSet(false, true)) {
                return Mono.empty();
            }
            try {
                return this.b.apply(this.a).map(this.c).switchIfEmpty(Mono.fromSupplier(new Supplier() { // from class: com.azure.core.util.polling.a1
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return PollerFlux.OneTimeActivation.h();
                    }
                })).map(new Function() { // from class: com.azure.core.util.polling.b1
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return this.a.i((PollResponse) obj);
                    }
                }).doOnError(new Consumer() { // from class: com.azure.core.util.polling.c1
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.a.j((Throwable) obj);
                    }
                });
            } catch (RuntimeException e) {
                this.e.set(false);
                return FluxUtil.monoError(PollerFlux.n, e);
            }
        }
    }

    public PollerFlux(Duration duration, final Function<PollingContext<T>, Mono<T>> function, Function<PollingContext<T>, Mono<PollResponse<T>>> function2, BiFunction<PollingContext<T>, PollResponse<T>, Mono<T>> biFunction, Function<PollingContext<T>, Mono<U>> function3) {
        PollingContext<T> pollingContext = new PollingContext<>();
        this.f1297g = pollingContext;
        Objects.requireNonNull(duration, "'pollInterval' cannot be null.");
        if (duration.compareTo(Duration.ZERO) <= 0) {
            throw n.logExceptionAsWarning(new IllegalArgumentException("Negative or zero value for 'defaultPollInterval' is not allowed."));
        }
        this.m = duration;
        Objects.requireNonNull(function, "'activationOperation' cannot be null.");
        Objects.requireNonNull(function2, "'pollOperation' cannot be null.");
        this.f1298h = function2;
        Objects.requireNonNull(biFunction, "'cancelOperation' cannot be null.");
        this.f1299i = biFunction;
        Objects.requireNonNull(function3, "'fetchResultOperation' cannot be null.");
        this.f1300j = function3;
        this.f1301k = new OneTimeActivation(pollingContext, function, new Function() { // from class: com.azure.core.util.polling.o0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PollerFlux.t2(obj);
            }
        }).g();
        this.l = new Function() { // from class: com.azure.core.util.polling.q0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PollerFlux.u2(function, (PollingContext) obj);
            }
        };
    }

    public static <T, U> PollerFlux<T, U> create(Duration duration, Function<PollingContext<T>, Mono<PollResponse<T>>> function, Function<PollingContext<T>, Mono<PollResponse<T>>> function2, BiFunction<PollingContext<T>, PollResponse<T>, Mono<T>> biFunction, Function<PollingContext<T>, Mono<U>> function3) {
        return new PollerFlux<>(duration, function, function2, biFunction, function3, true);
    }

    public static <T, U> PollerFlux<T, U> error(final Exception exc) {
        return new PollerFlux<>(Duration.ofMillis(1L), new Function() { // from class: com.azure.core.util.polling.w0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PollerFlux.r2(exc, (PollingContext) obj);
            }
        }, new Function() { // from class: com.azure.core.util.polling.x0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PollerFlux.s2(exc, (PollingContext) obj);
            }
        }, new BiFunction() { // from class: com.azure.core.util.polling.e0
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return PollerFlux.p2(exc, (PollingContext) obj, (PollResponse) obj2);
            }
        }, new Function() { // from class: com.azure.core.util.polling.f0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PollerFlux.q2(exc, (PollingContext) obj);
            }
        });
    }

    public static /* synthetic */ Mono k2(PollingStrategy pollingStrategy, Response response, PollingContext pollingContext, TypeReference typeReference, Boolean bool) {
        if (bool.booleanValue()) {
            return pollingStrategy.onInitialResponse(response, pollingContext, typeReference);
        }
        return Mono.error(new IllegalStateException("Cannot poll with strategy " + pollingStrategy.getClass().getSimpleName()));
    }

    public static /* synthetic */ Mono l2(final PollingStrategy pollingStrategy, final PollingContext pollingContext, final TypeReference typeReference, final Response response) {
        return pollingStrategy.canPoll(response).flatMap(new Function() { // from class: com.azure.core.util.polling.k0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PollerFlux.k2(pollingStrategy, response, pollingContext, typeReference, (Boolean) obj);
            }
        });
    }

    public static /* synthetic */ Mono m2(Supplier supplier, final PollingStrategy pollingStrategy, final TypeReference typeReference, final PollingContext pollingContext) {
        return ((Mono) supplier.get()).flatMap(new Function() { // from class: com.azure.core.util.polling.j0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PollerFlux.l2(pollingStrategy, pollingContext, typeReference, (Response) obj);
            }
        });
    }

    public static /* synthetic */ Mono n2(PollingStrategy pollingStrategy, TypeReference typeReference, PollingContext pollingContext) {
        return pollingStrategy.poll(pollingContext, typeReference);
    }

    public static /* synthetic */ Mono o2(PollingStrategy pollingStrategy, TypeReference typeReference, PollingContext pollingContext) {
        return pollingStrategy.getResult(pollingContext, typeReference);
    }

    public static /* synthetic */ Mono p2(Exception exc, PollingContext pollingContext, PollResponse pollResponse) {
        return Mono.error(exc);
    }

    public static /* synthetic */ Mono q2(Exception exc, PollingContext pollingContext) {
        return Mono.error(exc);
    }

    public static /* synthetic */ Mono r2(Exception exc, PollingContext pollingContext) {
        return Mono.error(exc);
    }

    public static /* synthetic */ Mono s2(Exception exc, PollingContext pollingContext) {
        return Mono.error(exc);
    }

    public static /* synthetic */ PollResponse t2(Object obj) {
        return new PollResponse(LongRunningOperationStatus.NOT_STARTED, obj);
    }

    public static /* synthetic */ PollResponse u2(Function function, PollingContext pollingContext) {
        return new PollResponse(LongRunningOperationStatus.NOT_STARTED, ((Mono) function.apply(pollingContext)).block());
    }

    public static /* synthetic */ PollResponse v2(Function function, PollingContext pollingContext) {
        return (PollResponse) ((Mono) function.apply(pollingContext)).block();
    }

    public static /* synthetic */ Throwable y2() {
        return new IllegalStateException("PollOperation returned Mono.empty().");
    }

    public static /* synthetic */ boolean z2(PollResponse pollResponse) {
        return pollResponse.getStatus().isComplete();
    }

    public final /* synthetic */ Publisher A2(PollingContext pollingContext, PollResponse pollResponse) {
        pollingContext.b(pollResponse);
        return Mono.just(new AsyncPollResponse(pollingContext, this.f1299i, this.f1300j));
    }

    public final /* synthetic */ Publisher B2(final PollingContext pollingContext) {
        return Mono.defer(new Supplier() { // from class: com.azure.core.util.polling.l0
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.x2(pollingContext);
            }
        }).switchIfEmpty(Mono.error(new Supplier() { // from class: com.azure.core.util.polling.m0
            @Override // java.util.function.Supplier
            public final Object get() {
                return PollerFlux.y2();
            }
        })).repeat().takeUntil(new Predicate() { // from class: com.azure.core.util.polling.n0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return PollerFlux.z2((PollResponse) obj);
            }
        }).concatMap(new Function() { // from class: com.azure.core.util.polling.p0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.A2(pollingContext, (PollResponse) obj);
            }
        });
    }

    public final /* synthetic */ Publisher D2(Boolean bool) {
        return this.f1297g.getActivationResponse().getStatus().isComplete() ? Flux.just(new AsyncPollResponse(this.f1297g, this.f1299i, this.f1300j)) : E2();
    }

    public final Flux<AsyncPollResponse<T, U>> E2() {
        return Flux.using(new Callable() { // from class: com.azure.core.util.polling.g0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.w2();
            }
        }, new Function() { // from class: com.azure.core.util.polling.h0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.B2((PollingContext) obj);
            }
        }, new Consumer() { // from class: com.azure.core.util.polling.i0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                PollerFlux.C2((PollingContext) obj);
            }
        });
    }

    public Duration getPollInterval() {
        return this.m;
    }

    public SyncPoller<T, U> getSyncPoller() {
        return new SyncOverAsyncPoller(this.m, this.l, this.f1298h, this.f1299i, this.f1300j);
    }

    public final Duration j2(PollResponse<T> pollResponse) {
        Duration retryAfter = pollResponse.getRetryAfter();
        return (retryAfter == null || retryAfter.isNegative() || retryAfter.isZero()) ? this.m : retryAfter;
    }

    public PollerFlux<T, U> setPollInterval(Duration duration) {
        Objects.requireNonNull(duration, "'pollInterval' cannot be null.");
        if (duration.isNegative() || duration.isZero()) {
            throw n.logExceptionAsWarning(new IllegalArgumentException("Negative or zero value for 'pollInterval' is not allowed."));
        }
        this.m = duration;
        return this;
    }

    public void subscribe(CoreSubscriber<? super AsyncPollResponse<T, U>> coreSubscriber) {
        this.f1301k.flatMapMany(new Function() { // from class: com.azure.core.util.polling.d0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.D2((Boolean) obj);
            }
        }).subscribe(coreSubscriber);
    }

    public final /* synthetic */ PollingContext w2() throws Exception {
        return this.f1297g.a();
    }

    public final /* synthetic */ Mono x2(PollingContext pollingContext) {
        return this.f1298h.apply(pollingContext).delaySubscription(j2(pollingContext.getLatestResponse()));
    }

    public static <T, U> PollerFlux<T, U> create(Duration duration, final Supplier<Mono<? extends Response<?>>> supplier, final PollingStrategy<T, U> pollingStrategy, final TypeReference<T> typeReference, final TypeReference<U> typeReference2) {
        Function function = new Function() { // from class: com.azure.core.util.polling.s0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PollerFlux.m2(supplier, pollingStrategy, typeReference, (PollingContext) obj);
            }
        };
        Function function2 = new Function() { // from class: com.azure.core.util.polling.t0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PollerFlux.n2(pollingStrategy, typeReference, (PollingContext) obj);
            }
        };
        Objects.requireNonNull(pollingStrategy);
        return create(duration, function, function2, new BiFunction() { // from class: com.azure.core.util.polling.u0
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return pollingStrategy.cancel((PollingContext) obj, (PollResponse) obj2);
            }
        }, new Function() { // from class: com.azure.core.util.polling.v0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PollerFlux.o2(pollingStrategy, typeReference2, (PollingContext) obj);
            }
        });
    }

    public PollerFlux(Duration duration, final Function<PollingContext<T>, Mono<PollResponse<T>>> function, Function<PollingContext<T>, Mono<PollResponse<T>>> function2, BiFunction<PollingContext<T>, PollResponse<T>, Mono<T>> biFunction, Function<PollingContext<T>, Mono<U>> function3, boolean z) {
        PollingContext<T> pollingContext = new PollingContext<>();
        this.f1297g = pollingContext;
        Objects.requireNonNull(duration, "'pollInterval' cannot be null.");
        if (!duration.isNegative() && !duration.isZero()) {
            this.m = duration;
            Objects.requireNonNull(function, "'activationOperation' cannot be null.");
            Objects.requireNonNull(function2, "'pollOperation' cannot be null.");
            this.f1298h = function2;
            Objects.requireNonNull(biFunction, "'cancelOperation' cannot be null.");
            this.f1299i = biFunction;
            Objects.requireNonNull(function3, "'fetchResultOperation' cannot be null.");
            this.f1300j = function3;
            this.f1301k = new OneTimeActivation(pollingContext, function, Function.identity()).g();
            this.l = new Function() { // from class: com.azure.core.util.polling.r0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return PollerFlux.v2(function, (PollingContext) obj);
                }
            };
            return;
        }
        throw n.logExceptionAsWarning(new IllegalArgumentException("Negative or zero value for 'pollInterval' is not allowed."));
    }

    public static /* synthetic */ void C2(PollingContext pollingContext) {
    }
}
