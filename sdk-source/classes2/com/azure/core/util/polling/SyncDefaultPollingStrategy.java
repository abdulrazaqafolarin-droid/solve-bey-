package com.azure.core.util.polling;

import com.azure.core.http.HttpPipeline;
import com.azure.core.http.rest.Response;
import com.azure.core.implementation.serializer.DefaultJsonSerializer;
import com.azure.core.util.Context;
import com.azure.core.util.serializer.JsonSerializer;
import com.azure.core.util.serializer.TypeReference;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class SyncDefaultPollingStrategy<T, U> implements SyncPollingStrategy<T, U> {
    public final SyncChainedPollingStrategy<T, U> a;

    public SyncDefaultPollingStrategy(HttpPipeline httpPipeline) {
        this(httpPipeline, new DefaultJsonSerializer(), Context.NONE);
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public boolean canPoll(Response<?> response) {
        return this.a.canPoll(response);
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public T cancel(PollingContext<T> pollingContext, PollResponse<T> pollResponse) {
        return this.a.cancel(pollingContext, pollResponse);
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public U getResult(PollingContext<T> pollingContext, TypeReference<U> typeReference) {
        return this.a.getResult(pollingContext, typeReference);
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public PollResponse<T> onInitialResponse(Response<?> response, PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        return this.a.onInitialResponse(response, pollingContext, typeReference);
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public PollResponse<T> poll(PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        return this.a.poll(pollingContext, typeReference);
    }

    public SyncDefaultPollingStrategy(HttpPipeline httpPipeline, JsonSerializer jsonSerializer) {
        this(httpPipeline, jsonSerializer, Context.NONE);
    }

    public SyncDefaultPollingStrategy(HttpPipeline httpPipeline, JsonSerializer jsonSerializer, Context context) {
        this(httpPipeline, null, jsonSerializer, context);
    }

    public SyncDefaultPollingStrategy(HttpPipeline httpPipeline, String str, JsonSerializer jsonSerializer, Context context) {
        this.a = new SyncChainedPollingStrategy<>(Arrays.asList(new SyncOperationResourcePollingStrategy(httpPipeline, str, jsonSerializer, null, context), new SyncLocationPollingStrategy(httpPipeline, str, jsonSerializer, context), new SyncStatusCheckPollingStrategy(jsonSerializer)));
    }

    public SyncDefaultPollingStrategy(PollingStrategyOptions pollingStrategyOptions) {
        Objects.requireNonNull(pollingStrategyOptions, "'pollingStrategyOptions' cannot be null");
        this.a = new SyncChainedPollingStrategy<>(Arrays.asList(new SyncOperationResourcePollingStrategy(null, pollingStrategyOptions), new SyncLocationPollingStrategy(pollingStrategyOptions), new SyncStatusCheckPollingStrategy(pollingStrategyOptions.getSerializer())));
    }
}
