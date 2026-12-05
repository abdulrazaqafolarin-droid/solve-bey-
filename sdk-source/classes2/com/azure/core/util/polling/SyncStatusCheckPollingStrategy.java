package com.azure.core.util.polling;

import com.azure.core.exception.AzureException;
import com.azure.core.http.rest.Response;
import com.azure.core.implementation.ImplUtils;
import com.azure.core.implementation.serializer.DefaultJsonSerializer;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.polling.implementation.PollingUtils;
import com.azure.core.util.serializer.ObjectSerializer;
import com.azure.core.util.serializer.TypeReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class SyncStatusCheckPollingStrategy<T, U> implements SyncPollingStrategy<T, U> {
    public static final ClientLogger b = new ClientLogger((Class<?>) SyncStatusCheckPollingStrategy.class);
    public static final ObjectSerializer c = new DefaultJsonSerializer();
    public final ObjectSerializer a;

    public SyncStatusCheckPollingStrategy() {
        this(c);
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public boolean canPoll(Response<?> response) {
        return true;
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public U getResult(PollingContext<T> pollingContext, TypeReference<U> typeReference) {
        return (U) PollingUtils.convertResponseSync(pollingContext.getActivationResponse().getValue(), this.a, typeReference);
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public PollResponse<T> onInitialResponse(Response<?> response, PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        if (response.getStatusCode() == 200 || response.getStatusCode() == 201 || response.getStatusCode() == 202 || response.getStatusCode() == 204) {
            return new PollResponse<>(LongRunningOperationStatus.SUCCESSFULLY_COMPLETED, PollingUtils.convertResponseSync(response.getValue(), this.a, typeReference), ImplUtils.getRetryAfterFromHeaders(response.getHeaders(), new com.azure.core.http.policy.l0()));
        }
        throw b.logExceptionAsError(new AzureException("Operation failed or cancelled: " + response.getStatusCode()));
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public PollResponse<T> poll(PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        throw b.logExceptionAsError(new IllegalStateException("StatusCheckPollingStrategy doesn't support polling"));
    }

    public SyncStatusCheckPollingStrategy(ObjectSerializer objectSerializer) {
        this.a = objectSerializer == null ? c : objectSerializer;
    }
}
