package com.azure.core.http.policy;

import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import com.azure.core.util.CoreUtils;
import java.util.Objects;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class RequestIdPolicy implements HttpPipelinePolicy {
    public static final HttpHeaderName b = HttpHeaderName.fromString("x-ms-client-request-id");
    public final HttpHeaderName a;

    public RequestIdPolicy(String str) {
        Objects.requireNonNull(str, "requestIdHeaderName can not be null.");
        this.a = HttpHeaderName.fromString(str);
    }

    public static void a(HttpRequest httpRequest, HttpHeaderName httpHeaderName) {
        HttpHeaders headers = httpRequest.getHeaders();
        if (headers.getValue(httpHeaderName) == null) {
            headers.set(httpHeaderName, CoreUtils.randomUuid().toString());
        }
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public Mono<HttpResponse> process(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy) {
        a(httpPipelineCallContext.getHttpRequest(), this.a);
        return httpPipelineNextPolicy.process();
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        a(httpPipelineCallContext.getHttpRequest(), this.a);
        return httpPipelineNextSyncPolicy.processSync();
    }

    public RequestIdPolicy() {
        this.a = b;
    }
}
