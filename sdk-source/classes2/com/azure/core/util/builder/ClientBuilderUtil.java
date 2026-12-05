package com.azure.core.util.builder;

import com.azure.core.http.policy.HttpPipelinePolicy;
import com.azure.core.http.policy.RetryOptions;
import com.azure.core.http.policy.RetryPolicy;
import com.azure.core.util.logging.ClientLogger;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ClientBuilderUtil {
    public static final ClientLogger a = new ClientLogger((Class<?>) ClientBuilderUtil.class);
    public static final RetryPolicy b = new RetryPolicy();

    public static HttpPipelinePolicy validateAndGetRetryPolicy(HttpPipelinePolicy httpPipelinePolicy, RetryOptions retryOptions) {
        return validateAndGetRetryPolicy(httpPipelinePolicy, retryOptions, b);
    }

    public static HttpPipelinePolicy validateAndGetRetryPolicy(HttpPipelinePolicy httpPipelinePolicy, RetryOptions retryOptions, HttpPipelinePolicy httpPipelinePolicy2) {
        Objects.requireNonNull(httpPipelinePolicy2, "'defaultPolicy' cannot be null.");
        if (httpPipelinePolicy != null && retryOptions != null) {
            throw a.logExceptionAsWarning(new IllegalStateException("'retryPolicy' and 'retryOptions' cannot both be set"));
        }
        if (httpPipelinePolicy != null) {
            return httpPipelinePolicy;
        }
        return retryOptions != null ? new RetryPolicy(retryOptions) : httpPipelinePolicy2;
    }
}
