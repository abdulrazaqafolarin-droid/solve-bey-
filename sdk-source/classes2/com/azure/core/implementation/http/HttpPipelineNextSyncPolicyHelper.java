package com.azure.core.implementation.http;

import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class HttpPipelineNextSyncPolicyHelper {
    public static HttpPipelineNextSyncPolicyAccessor a;

    public interface HttpPipelineNextSyncPolicyAccessor {
        HttpPipelineNextPolicy toAsyncPolicy(HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy);
    }

    public static void setAccessor(HttpPipelineNextSyncPolicyAccessor httpPipelineNextSyncPolicyAccessor) {
        a = httpPipelineNextSyncPolicyAccessor;
    }

    public static HttpPipelineNextPolicy toAsyncPolicy(HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        return a.toAsyncPolicy(httpPipelineNextSyncPolicy);
    }
}
