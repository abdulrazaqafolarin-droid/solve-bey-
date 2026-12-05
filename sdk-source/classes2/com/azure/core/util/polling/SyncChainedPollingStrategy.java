package com.azure.core.util.polling;

import com.azure.core.http.rest.Response;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.serializer.TypeReference;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class SyncChainedPollingStrategy<T, U> implements SyncPollingStrategy<T, U> {
    public static final ClientLogger c = new ClientLogger((Class<?>) SyncChainedPollingStrategy.class);
    public final List<SyncPollingStrategy<T, U>> a;
    public SyncPollingStrategy<T, U> b = null;

    public SyncChainedPollingStrategy(List<SyncPollingStrategy<T, U>> list) {
        Objects.requireNonNull(list, "'strategies' cannot be null.");
        if (list.isEmpty()) {
            throw c.logExceptionAsError(new IllegalArgumentException("'strategies' cannot be empty."));
        }
        this.a = Collections.unmodifiableList(list);
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public boolean canPoll(Response<?> response) {
        for (SyncPollingStrategy<T, U> syncPollingStrategy : this.a) {
            if (syncPollingStrategy.canPoll(response)) {
                this.b = syncPollingStrategy;
                return true;
            }
        }
        return false;
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public T cancel(PollingContext<T> pollingContext, PollResponse<T> pollResponse) {
        return this.b.cancel(pollingContext, pollResponse);
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public U getResult(PollingContext<T> pollingContext, TypeReference<U> typeReference) {
        return this.b.getResult(pollingContext, typeReference);
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public PollResponse<T> onInitialResponse(Response<?> response, PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        return this.b.onInitialResponse(response, pollingContext, typeReference);
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public PollResponse<T> poll(PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        return this.b.poll(pollingContext, typeReference);
    }
}
