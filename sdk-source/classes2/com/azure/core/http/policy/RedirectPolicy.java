package com.azure.core.http.policy;

import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class RedirectPolicy implements HttpPipelinePolicy {
    public final RedirectStrategy a;

    public RedirectPolicy() {
        this(new DefaultRedirectStrategy());
    }

    public final Mono<HttpResponse> b(final HttpPipelineCallContext httpPipelineCallContext, final HttpPipelineNextPolicy httpPipelineNextPolicy, HttpRequest httpRequest, final int i2, final Set<String> set) {
        httpPipelineCallContext.setHttpRequest(httpRequest.copy());
        return httpPipelineNextPolicy.m335clone().process().flatMap(new Function() { // from class: com.azure.core.http.policy.g0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.e(httpPipelineCallContext, i2, set, httpPipelineNextPolicy, (HttpResponse) obj);
            }
        });
    }

    public final HttpResponse c(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy, HttpRequest httpRequest, int i2, Set<String> set) {
        httpPipelineCallContext.setHttpRequest(httpRequest.copy());
        HttpResponse httpResponseProcessSync = httpPipelineNextSyncPolicy.m336clone().processSync();
        return this.a.shouldAttemptRedirect(httpPipelineCallContext, httpResponseProcessSync, i2, set) ? c(httpPipelineCallContext, httpPipelineNextSyncPolicy, d(httpResponseProcessSync), i2 + 1, set) : httpResponseProcessSync;
    }

    public final HttpRequest d(HttpResponse httpResponse) {
        httpResponse.getRequest().getHeaders().remove(HttpHeaderName.AUTHORIZATION);
        HttpRequest httpRequestCreateRedirectRequest = this.a.createRedirectRequest(httpResponse);
        httpResponse.close();
        return httpRequestCreateRedirectRequest;
    }

    public final /* synthetic */ Mono e(HttpPipelineCallContext httpPipelineCallContext, int i2, Set set, HttpPipelineNextPolicy httpPipelineNextPolicy, HttpResponse httpResponse) {
        return this.a.shouldAttemptRedirect(httpPipelineCallContext, httpResponse, i2, set) ? b(httpPipelineCallContext, httpPipelineNextPolicy, d(httpResponse), i2 + 1, set) : Mono.just(httpResponse);
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public Mono<HttpResponse> process(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy) {
        return b(httpPipelineCallContext, httpPipelineNextPolicy, httpPipelineCallContext.getHttpRequest(), 1, new HashSet());
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        return c(httpPipelineCallContext, httpPipelineNextSyncPolicy, httpPipelineCallContext.getHttpRequest(), 1, new HashSet());
    }

    public RedirectPolicy(RedirectStrategy redirectStrategy) {
        Objects.requireNonNull(redirectStrategy, "'redirectStrategy' cannot be null.");
        this.a = redirectStrategy;
    }
}
