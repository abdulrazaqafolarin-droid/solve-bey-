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
public class ProtocolPolicy implements HttpPipelinePolicy {
    public static final ClientLogger d = new ClientLogger((Class<?>) ProtocolPolicy.class);
    public final String a;
    public final boolean b;
    public final HttpPipelineSyncPolicy c = new HttpPipelineSyncPolicy() { // from class: com.azure.core.http.policy.ProtocolPolicy.1
        @Override // com.azure.core.http.policy.HttpPipelineSyncPolicy
        public void beforeSendingRequest(HttpPipelineCallContext httpPipelineCallContext) {
            UrlBuilder urlBuilder = UrlBuilder.parse(httpPipelineCallContext.getHttpRequest().getUrl());
            if (ProtocolPolicy.this.b || urlBuilder.getScheme() == null) {
                ProtocolPolicy.d.atVerbose().addKeyValue("protocol", ProtocolPolicy.this.a).log("Setting protocol");
                try {
                    httpPipelineCallContext.getHttpRequest().setUrl(urlBuilder.setScheme(ProtocolPolicy.this.a).toUrl());
                } catch (MalformedURLException e) {
                    throw ProtocolPolicy.d.logExceptionAsError(new RuntimeException("Failed to set the HTTP request protocol to " + ProtocolPolicy.this.a + ".", e));
                }
            }
        }
    };

    public ProtocolPolicy(String str, boolean z) {
        this.a = str;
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
