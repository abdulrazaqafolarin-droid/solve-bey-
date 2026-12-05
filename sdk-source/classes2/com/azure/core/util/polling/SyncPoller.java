package com.azure.core.util.polling;

import com.azure.core.http.rest.Response;
import com.azure.core.util.serializer.TypeReference;
import java.time.Duration;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface SyncPoller<T, U> {
    static /* synthetic */ PollResponse b(SyncPollingStrategy syncPollingStrategy, TypeReference typeReference, PollingContext pollingContext) {
        return syncPollingStrategy.poll(pollingContext, typeReference);
    }

    static /* synthetic */ Object c(SyncPollingStrategy syncPollingStrategy, TypeReference typeReference, PollingContext pollingContext) {
        return syncPollingStrategy.getResult(pollingContext, typeReference);
    }

    static <T, U> SyncPoller<T, U> createPoller(Duration duration, Function<PollingContext<T>, PollResponse<T>> function, Function<PollingContext<T>, PollResponse<T>> function2, BiFunction<PollingContext<T>, PollResponse<T>, T> biFunction, Function<PollingContext<T>, U> function3) {
        return new SimpleSyncPoller(duration, function, function2, biFunction, function3);
    }

    static /* synthetic */ PollResponse e(Supplier supplier, SyncPollingStrategy syncPollingStrategy, TypeReference typeReference, PollingContext pollingContext) {
        Response<?> response = (Response) supplier.get();
        if (syncPollingStrategy.canPoll(response)) {
            return syncPollingStrategy.onInitialResponse(response, pollingContext, typeReference);
        }
        throw new IllegalStateException("Cannot poll with strategy " + syncPollingStrategy.getClass().getSimpleName());
    }

    void cancelOperation();

    U getFinalResult();

    default U getFinalResult(Duration duration) {
        return getFinalResult();
    }

    PollResponse<T> poll();

    PollResponse<T> waitForCompletion();

    PollResponse<T> waitForCompletion(Duration duration);

    PollResponse<T> waitUntil(LongRunningOperationStatus longRunningOperationStatus);

    PollResponse<T> waitUntil(Duration duration, LongRunningOperationStatus longRunningOperationStatus);

    static <T, U> SyncPoller<T, U> createPoller(Duration duration, final Supplier<Response<?>> supplier, final SyncPollingStrategy<T, U> syncPollingStrategy, final TypeReference<T> typeReference, final TypeReference<U> typeReference2) {
        Function function = new Function() { // from class: com.azure.core.util.polling.c2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return SyncPoller.e(supplier, syncPollingStrategy, typeReference, (PollingContext) obj);
            }
        };
        Function function2 = new Function() { // from class: com.azure.core.util.polling.d2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return SyncPoller.b(syncPollingStrategy, typeReference, (PollingContext) obj);
            }
        };
        Objects.requireNonNull(syncPollingStrategy);
        return createPoller(duration, function, function2, new BiFunction() { // from class: com.azure.core.util.polling.e2
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return syncPollingStrategy.cancel((PollingContext) obj, (PollResponse) obj2);
            }
        }, new Function() { // from class: com.azure.core.util.polling.f2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return SyncPoller.c(syncPollingStrategy, typeReference2, (PollingContext) obj);
            }
        });
    }

    default SyncPoller<T, U> setPollInterval(Duration duration) {
        return this;
    }
}
