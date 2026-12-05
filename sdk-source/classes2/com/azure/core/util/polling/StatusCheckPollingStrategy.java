package com.azure.core.util.polling;

import com.azure.core.exception.AzureException;
import com.azure.core.http.rest.Response;
import com.azure.core.implementation.ImplUtils;
import com.azure.core.implementation.serializer.DefaultJsonSerializer;
import com.azure.core.util.polling.implementation.PollingUtils;
import com.azure.core.util.serializer.ObjectSerializer;
import com.azure.core.util.serializer.TypeReference;
import java.time.Duration;
import java.util.function.Function;
import java.util.function.Supplier;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class StatusCheckPollingStrategy<T, U> implements PollingStrategy<T, U> {
    public static final ObjectSerializer b = new DefaultJsonSerializer();
    public final ObjectSerializer a;

    public StatusCheckPollingStrategy() {
        this(b);
    }

    public static /* synthetic */ PollResponse c(Duration duration, Object obj) {
        return new PollResponse(LongRunningOperationStatus.SUCCESSFULLY_COMPLETED, obj, duration);
    }

    public static /* synthetic */ PollResponse d(Duration duration) {
        return new PollResponse(LongRunningOperationStatus.SUCCESSFULLY_COMPLETED, null, duration);
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<Boolean> canPoll(Response<?> response) {
        return Mono.just(Boolean.TRUE);
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<U> getResult(PollingContext<T> pollingContext, TypeReference<U> typeReference) {
        return PollingUtils.convertResponse(pollingContext.getActivationResponse().getValue(), this.a, typeReference);
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<PollResponse<T>> onInitialResponse(Response<?> response, PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        if (response.getStatusCode() == 200 || response.getStatusCode() == 201 || response.getStatusCode() == 202 || response.getStatusCode() == 204) {
            final Duration retryAfterFromHeaders = ImplUtils.getRetryAfterFromHeaders(response.getHeaders(), new com.azure.core.http.policy.l0());
            return PollingUtils.convertResponse(response.getValue(), this.a, typeReference).map(new Function() { // from class: com.azure.core.util.polling.n1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return StatusCheckPollingStrategy.c(retryAfterFromHeaders, obj);
                }
            }).switchIfEmpty(Mono.fromSupplier(new Supplier() { // from class: com.azure.core.util.polling.o1
                @Override // java.util.function.Supplier
                public final Object get() {
                    return StatusCheckPollingStrategy.d(retryAfterFromHeaders);
                }
            }));
        }
        return Mono.error(new AzureException("Operation failed or cancelled: " + response.getStatusCode()));
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<PollResponse<T>> poll(PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        return Mono.error(new IllegalStateException("StatusCheckPollingStrategy doesn't support polling"));
    }

    public StatusCheckPollingStrategy(ObjectSerializer objectSerializer) {
        this.a = objectSerializer == null ? b : objectSerializer;
    }
}
