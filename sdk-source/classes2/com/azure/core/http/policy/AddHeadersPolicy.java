package com.azure.core.http.policy;

import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;
import com.azure.core.http.HttpResponse;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class AddHeadersPolicy implements HttpPipelinePolicy {
    public final HttpHeaders a;

    public AddHeadersPolicy(HttpHeaders httpHeaders) {
        this.a = httpHeaders;
    }

    public static void a(HttpHeaders httpHeaders, HttpHeaders httpHeaders2) {
        httpHeaders.setAllHttpHeaders(httpHeaders2);
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public Mono<HttpResponse> process(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy) {
        a(httpPipelineCallContext.getHttpRequest().getHeaders(), this.a);
        return httpPipelineNextPolicy.process();
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        a(httpPipelineCallContext.getHttpRequest().getHeaders(), this.a);
        return httpPipelineNextSyncPolicy.processSync();
    }
}
