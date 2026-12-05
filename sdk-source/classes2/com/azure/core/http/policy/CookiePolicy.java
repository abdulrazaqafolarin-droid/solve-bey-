package com.azure.core.http.policy;

import com.azure.core.http.HttpHeader;
import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import com.azure.core.util.logging.ClientLogger;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import reactor.core.Exceptions;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class CookiePolicy implements HttpPipelinePolicy {
    public static final ClientLogger b = new ClientLogger((Class<?>) CookiePolicy.class);
    public final CookieHandler a = new CookieManager();

    public static HttpResponse c(HttpPipelineCallContext httpPipelineCallContext, HttpResponse httpResponse, CookieHandler cookieHandler) {
        HashMap map = new HashMap();
        for (HttpHeader httpHeader : httpResponse.getHeaders()) {
            map.put(httpHeader.getName(), httpHeader.getValuesList());
        }
        try {
            cookieHandler.put(httpPipelineCallContext.getHttpRequest().getUrl().toURI(), map);
            return httpResponse;
        } catch (IOException | URISyntaxException e) {
            throw b.logExceptionAsError(Exceptions.propagate(e));
        }
    }

    public static void d(HttpRequest httpRequest, CookieHandler cookieHandler) {
        try {
            URI uri = httpRequest.getUrl().toURI();
            HashMap map = new HashMap();
            for (HttpHeader httpHeader : httpRequest.getHeaders()) {
                map.put(httpHeader.getName(), httpHeader.getValuesList());
            }
            for (Map.Entry<String, List<String>> entry : cookieHandler.get(uri, map).entrySet()) {
                httpRequest.getHeaders().set(entry.getKey(), entry.getValue());
            }
        } catch (IOException e) {
            e = e;
            throw b.logExceptionAsError(new RuntimeException(e));
        } catch (URISyntaxException e2) {
            e = e2;
            throw b.logExceptionAsError(new RuntimeException(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Mono e(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy) {
        d(httpPipelineCallContext.getHttpRequest(), this.a);
        return httpPipelineNextPolicy.process();
    }

    public final /* synthetic */ HttpResponse f(HttpPipelineCallContext httpPipelineCallContext, HttpResponse httpResponse) {
        return c(httpPipelineCallContext, httpResponse, this.a);
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public Mono<HttpResponse> process(final HttpPipelineCallContext httpPipelineCallContext, final HttpPipelineNextPolicy httpPipelineNextPolicy) {
        return Mono.defer(new Supplier() { // from class: com.azure.core.http.policy.g
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.e(httpPipelineCallContext, httpPipelineNextPolicy);
            }
        }).map(new Function() { // from class: com.azure.core.http.policy.h
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.f(httpPipelineCallContext, (HttpResponse) obj);
            }
        });
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        d(httpPipelineCallContext.getHttpRequest(), this.a);
        return c(httpPipelineCallContext, httpPipelineNextSyncPolicy.processSync(), this.a);
    }
}
