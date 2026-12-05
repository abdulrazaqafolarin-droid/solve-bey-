package com.azure.core.util.polling;

import com.azure.core.http.rest.Response;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.serializer.TypeReference;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple2;
import reactor.util.function.Tuples;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ChainedPollingStrategy<T, U> implements PollingStrategy<T, U> {
    public static final ClientLogger c = new ClientLogger((Class<?>) ChainedPollingStrategy.class);
    public final List<PollingStrategy<T, U>> a;
    public PollingStrategy<T, U> b = null;

    public ChainedPollingStrategy(List<PollingStrategy<T, U>> list) {
        Objects.requireNonNull(list, "'strategies' cannot be null.");
        if (list.isEmpty()) {
            throw c.logExceptionAsError(new IllegalArgumentException("'strategies' cannot be empty."));
        }
        this.a = Collections.unmodifiableList(list);
    }

    public static /* synthetic */ Publisher e(Response response, final PollingStrategy pollingStrategy) {
        return pollingStrategy.canPoll(response).map(new Function() { // from class: com.azure.core.util.polling.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Tuples.of(pollingStrategy, (Boolean) obj);
            }
        });
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<Boolean> canPoll(final Response<?> response) {
        return Flux.fromIterable(this.a).concatMap(new Function() { // from class: com.azure.core.util.polling.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ChainedPollingStrategy.e(response, (PollingStrategy) obj);
            }
        }).takeUntil(new Predicate() { // from class: com.azure.core.util.polling.d
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Boolean) ((Tuple2) obj).getT2()).booleanValue();
            }
        }).last().map(new Function() { // from class: com.azure.core.util.polling.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.f((Tuple2) obj);
            }
        }).defaultIfEmpty(Boolean.FALSE);
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<T> cancel(PollingContext<T> pollingContext, PollResponse<T> pollResponse) {
        return this.b.cancel(pollingContext, pollResponse);
    }

    public final /* synthetic */ Boolean f(Tuple2 tuple2) {
        this.b = (PollingStrategy) tuple2.getT1();
        return Boolean.TRUE;
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<U> getResult(PollingContext<T> pollingContext, TypeReference<U> typeReference) {
        return this.b.getResult(pollingContext, typeReference);
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<PollResponse<T>> onInitialResponse(Response<?> response, PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        return this.b.onInitialResponse(response, pollingContext, typeReference);
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<PollResponse<T>> poll(PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        return this.b.poll(pollingContext, typeReference);
    }
}
