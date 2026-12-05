package com.azure.core.http.policy;

import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;
import com.azure.core.http.HttpResponse;
import java.util.concurrent.Callable;
import java.util.function.Function;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HttpPipelineSyncPolicy implements HttpPipelinePolicy {
    public static /* synthetic */ Mono e(HttpPipelineNextPolicy httpPipelineNextPolicy, HttpPipelineNextPolicy httpPipelineNextPolicy2) {
        return httpPipelineNextPolicy.process();
    }

    public final /* synthetic */ HttpPipelineNextPolicy d(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy) throws Exception {
        beforeSendingRequest(httpPipelineCallContext);
        return httpPipelineNextPolicy;
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public final Mono<HttpResponse> process(final HttpPipelineCallContext httpPipelineCallContext, final HttpPipelineNextPolicy httpPipelineNextPolicy) {
        return Mono.fromCallable(new Callable() { // from class: com.azure.core.http.policy.b0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.d(httpPipelineCallContext, httpPipelineNextPolicy);
            }
        }).flatMap(new Function() { // from class: com.azure.core.http.policy.c0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return HttpPipelineSyncPolicy.e(httpPipelineNextPolicy, (HttpPipelineNextPolicy) obj);
            }
        }).map(new Function() { // from class: com.azure.core.http.policy.d0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.f(httpPipelineCallContext, (HttpResponse) obj);
            }
        });
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public final HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        beforeSendingRequest(httpPipelineCallContext);
        return f(httpPipelineCallContext, httpPipelineNextSyncPolicy.processSync());
    }

    public void beforeSendingRequest(HttpPipelineCallContext httpPipelineCallContext) {
    }

    /* JADX INFO: renamed from: afterReceivedResponse, reason: merged with bridge method [inline-methods] */
    public HttpResponse f(HttpPipelineCallContext httpPipelineCallContext, HttpResponse httpResponse) {
        return httpResponse;
    }
}
