package com.azure.core.http.policy;

import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;
import com.azure.core.http.HttpResponse;
import com.azure.core.util.UrlBuilder;
import com.azure.core.util.logging.ClientLogger;
import java.net.MalformedURLException;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HostPolicy implements HttpPipelinePolicy {
    public static final ClientLogger c = new ClientLogger((Class<?>) HostPolicy.class);
    public final String a;
    public final HttpPipelineSyncPolicy b = new HttpPipelineSyncPolicy() { // from class: com.azure.core.http.policy.HostPolicy.1
        @Override // com.azure.core.http.policy.HttpPipelineSyncPolicy
        public void beforeSendingRequest(HttpPipelineCallContext httpPipelineCallContext) {
            HostPolicy.c.atVerbose().addKeyValue("host", HostPolicy.this.a).log("Setting host");
            try {
                httpPipelineCallContext.getHttpRequest().setUrl(UrlBuilder.parse(httpPipelineCallContext.getHttpRequest().getUrl()).setHost(HostPolicy.this.a).toUrl());
            } catch (MalformedURLException e) {
                throw HostPolicy.c.logExceptionAsError(new RuntimeException(String.format("Host URL '%s' is invalid.", HostPolicy.this.a), e));
            }
        }
    };

    public HostPolicy(String str) {
        this.a = str;
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public Mono<HttpResponse> process(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy) {
        return this.b.process(httpPipelineCallContext, httpPipelineNextPolicy);
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        return this.b.processSync(httpPipelineCallContext, httpPipelineNextSyncPolicy);
    }
}
