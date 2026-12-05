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
public class PortPolicy implements HttpPipelinePolicy {
    public static final ClientLogger d = new ClientLogger((Class<?>) PortPolicy.class);
    public final int a;
    public final boolean b;
    public final HttpPipelineSyncPolicy c = new HttpPipelineSyncPolicy() { // from class: com.azure.core.http.policy.PortPolicy.1
        @Override // com.azure.core.http.policy.HttpPipelineSyncPolicy
        public void beforeSendingRequest(HttpPipelineCallContext httpPipelineCallContext) {
            UrlBuilder urlBuilder = UrlBuilder.parse(httpPipelineCallContext.getHttpRequest().getUrl());
            if (PortPolicy.this.b || urlBuilder.getPort() == null) {
                PortPolicy.d.atVerbose().addKeyValue("port", PortPolicy.this.a).log("Changing host");
                try {
                    httpPipelineCallContext.getHttpRequest().setUrl(urlBuilder.setPort(PortPolicy.this.a).toUrl());
                } catch (MalformedURLException e) {
                    throw PortPolicy.d.logExceptionAsError(new RuntimeException("Failed to set the HTTP request port to " + PortPolicy.this.a + ".", e));
                }
            }
        }
    };

    public PortPolicy(int i2, boolean z) {
        this.a = i2;
        this.b = z;
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public Mono<HttpResponse> process(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy) {
        return this.c.process(httpPipelineCallContext, httpPipelineNextPolicy);
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        return this.c.processSync(httpPipelineCallContext, httpPipelineNextSyncPolicy);
    }
}
