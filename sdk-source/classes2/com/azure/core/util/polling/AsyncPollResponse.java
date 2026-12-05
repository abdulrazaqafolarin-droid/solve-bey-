package com.azure.core.util.polling;

import com.azure.core.util.FluxUtil;
import com.azure.core.util.logging.ClientLogger;
import java.time.Duration;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class AsyncPollResponse<T, U> {
    public static final ClientLogger e = new ClientLogger((Class<?>) AsyncPollResponse.class);
    public final PollingContext<T> a;
    public final BiFunction<PollingContext<T>, PollResponse<T>, Mono<T>> b;
    public final Function<PollingContext<T>, Mono<U>> c;
    public final PollResponse<T> d;

    public AsyncPollResponse(PollingContext<T> pollingContext, BiFunction<PollingContext<T>, PollResponse<T>, Mono<T>> biFunction, Function<PollingContext<T>, Mono<U>> function) {
        Objects.requireNonNull(pollingContext, "'pollingContext' cannot be null.");
        this.a = pollingContext;
        Objects.requireNonNull(biFunction, "'cancellationOperation' cannot be null.");
        this.b = biFunction;
        Objects.requireNonNull(function, "'fetchResultOperation' cannot be null.");
        this.c = function;
        this.d = pollingContext.getLatestResponse();
    }

    public Duration c() {
        return this.d.getRetryAfter();
    }

    public Mono<T> cancelOperation() {
        return Mono.defer(new Supplier() { // from class: com.azure.core.util.polling.a
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.d();
            }
        });
    }

    public final /* synthetic */ Mono d() {
        try {
            BiFunction<PollingContext<T>, PollResponse<T>, Mono<T>> biFunction = this.b;
            PollingContext<T> pollingContext = this.a;
            return biFunction.apply(pollingContext, pollingContext.getActivationResponse());
        } catch (RuntimeException e2) {
            return FluxUtil.monoError(e, e2);
        }
    }

    public final /* synthetic */ Mono e() {
        if (!this.d.getStatus().isComplete()) {
            return Mono.empty();
        }
        try {
            return this.c.apply(this.a);
        } catch (RuntimeException e2) {
            return FluxUtil.monoError(e, e2);
        }
    }

    public Mono<U> getFinalResult() {
        return Mono.defer(new Supplier() { // from class: com.azure.core.util.polling.b
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.e();
            }
        });
    }

    public LongRunningOperationStatus getStatus() {
        return this.d.getStatus();
    }

    public T getValue() {
        return this.d.getValue();
    }
}
