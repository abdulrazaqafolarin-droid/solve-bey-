package com.azure.core.http.policy;

import com.azure.core.credential.AccessToken;
import com.azure.core.credential.TokenCredential;
import com.azure.core.credential.TokenRequestContext;
import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;
import com.azure.core.http.HttpResponse;
import com.azure.core.implementation.AccessTokenCache;
import com.azure.core.util.logging.ClientLogger;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class BearerTokenAuthenticationPolicy implements HttpPipelinePolicy {
    public static final ClientLogger c = new ClientLogger((Class<?>) BearerTokenAuthenticationPolicy.class);
    public final String[] a;
    public final AccessTokenCache b;

    public BearerTokenAuthenticationPolicy(TokenCredential tokenCredential, String... strArr) {
        Objects.requireNonNull(tokenCredential);
        this.a = strArr;
        this.b = new AccessTokenCache(tokenCredential);
    }

    public static /* synthetic */ Mono d(HttpResponse httpResponse, HttpPipelineNextPolicy httpPipelineNextPolicy, Boolean bool) {
        if (!bool.booleanValue()) {
            return Mono.just(httpResponse);
        }
        httpResponse.close();
        return httpPipelineNextPolicy.process();
    }

    public static /* synthetic */ Mono f(HttpPipelineCallContext httpPipelineCallContext, AccessToken accessToken) {
        g(httpPipelineCallContext.getHttpRequest().getHeaders(), accessToken.getToken());
        return Mono.empty();
    }

    public static void g(HttpHeaders httpHeaders, String str) {
        httpHeaders.set(HttpHeaderName.AUTHORIZATION, "Bearer " + str);
    }

    public Mono<Void> authorizeRequest(HttpPipelineCallContext httpPipelineCallContext) {
        return this.a == null ? Mono.empty() : h(httpPipelineCallContext, new TokenRequestContext().addScopes(this.a), false);
    }

    public Mono<Boolean> authorizeRequestOnChallenge(HttpPipelineCallContext httpPipelineCallContext, HttpResponse httpResponse) {
        return Mono.just(Boolean.FALSE);
    }

    public boolean authorizeRequestOnChallengeSync(HttpPipelineCallContext httpPipelineCallContext, HttpResponse httpResponse) {
        return false;
    }

    public void authorizeRequestSync(HttpPipelineCallContext httpPipelineCallContext) {
        i(httpPipelineCallContext, new TokenRequestContext().addScopes(this.a), false);
    }

    public final /* synthetic */ Mono e(HttpPipelineCallContext httpPipelineCallContext, final HttpPipelineNextPolicy httpPipelineNextPolicy, final HttpResponse httpResponse) {
        return (httpResponse.getStatusCode() != 401 || httpResponse.getHeaderValue(HttpHeaderName.WWW_AUTHENTICATE) == null) ? Mono.just(httpResponse) : authorizeRequestOnChallenge(httpPipelineCallContext, httpResponse).flatMap(new Function() { // from class: com.azure.core.http.policy.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return BearerTokenAuthenticationPolicy.d(httpResponse, httpPipelineNextPolicy, (Boolean) obj);
            }
        });
    }

    public final Mono<Void> h(final HttpPipelineCallContext httpPipelineCallContext, TokenRequestContext tokenRequestContext, boolean z) {
        return this.b.getToken(tokenRequestContext, z).flatMap(new Function() { // from class: com.azure.core.http.policy.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return BearerTokenAuthenticationPolicy.f(httpPipelineCallContext, (AccessToken) obj);
            }
        });
    }

    public final void i(HttpPipelineCallContext httpPipelineCallContext, TokenRequestContext tokenRequestContext, boolean z) {
        g(httpPipelineCallContext.getHttpRequest().getHeaders(), this.b.getTokenSync(tokenRequestContext, z).getToken());
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public Mono<HttpResponse> process(final HttpPipelineCallContext httpPipelineCallContext, final HttpPipelineNextPolicy httpPipelineNextPolicy) {
        if (!"https".equals(httpPipelineCallContext.getHttpRequest().getUrl().getProtocol())) {
            return Mono.error(new RuntimeException("token credentials require a URL using the HTTPS protocol scheme"));
        }
        final HttpPipelineNextPolicy httpPipelineNextPolicyM335clone = httpPipelineNextPolicy.m335clone();
        return authorizeRequest(httpPipelineCallContext).then(Mono.defer(new Supplier() { // from class: com.azure.core.http.policy.d
            @Override // java.util.function.Supplier
            public final Object get() {
                return httpPipelineNextPolicy.process();
            }
        })).flatMap(new Function() { // from class: com.azure.core.http.policy.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.e(httpPipelineCallContext, httpPipelineNextPolicyM335clone, (HttpResponse) obj);
            }
        });
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        if (!"https".equals(httpPipelineCallContext.getHttpRequest().getUrl().getProtocol())) {
            throw c.logExceptionAsError(new RuntimeException("token credentials require a URL using the HTTPS protocol scheme"));
        }
        HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicyM336clone = httpPipelineNextSyncPolicy.m336clone();
        authorizeRequestSync(httpPipelineCallContext);
        HttpResponse httpResponseProcessSync = httpPipelineNextSyncPolicy.processSync();
        String headerValue = httpResponseProcessSync.getHeaderValue(HttpHeaderName.WWW_AUTHENTICATE);
        if (httpResponseProcessSync.getStatusCode() != 401 || headerValue == null || !authorizeRequestOnChallengeSync(httpPipelineCallContext, httpResponseProcessSync)) {
            return httpResponseProcessSync;
        }
        httpResponseProcessSync.close();
        return httpPipelineNextSyncPolicyM336clone.processSync();
    }

    public Mono<Void> setAuthorizationHeader(HttpPipelineCallContext httpPipelineCallContext, TokenRequestContext tokenRequestContext) {
        return h(httpPipelineCallContext, tokenRequestContext, true);
    }

    public void setAuthorizationHeaderSync(HttpPipelineCallContext httpPipelineCallContext, TokenRequestContext tokenRequestContext) {
        i(httpPipelineCallContext, tokenRequestContext, true);
    }
}
