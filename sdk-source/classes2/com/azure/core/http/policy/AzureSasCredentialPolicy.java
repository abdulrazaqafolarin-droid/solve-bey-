package com.azure.core.http.policy;

import com.azure.core.credential.AzureSasCredential;
import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import com.azure.core.util.logging.ClientLogger;
import java.util.Objects;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class AzureSasCredentialPolicy implements HttpPipelinePolicy {
    public static final ClientLogger d = new ClientLogger((Class<?>) AzureSasCredentialPolicy.class);
    public final AzureSasCredential a;
    public final boolean b;
    public final HttpPipelineSyncPolicy c;

    public AzureSasCredentialPolicy(AzureSasCredential azureSasCredential) {
        this(azureSasCredential, true);
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public Mono<HttpResponse> process(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy) {
        return this.c.process(httpPipelineCallContext, httpPipelineNextPolicy);
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        return this.c.processSync(httpPipelineCallContext, httpPipelineNextSyncPolicy);
    }

    public AzureSasCredentialPolicy(AzureSasCredential azureSasCredential, boolean z) {
        this.c = new HttpPipelineSyncPolicy() { // from class: com.azure.core.http.policy.AzureSasCredentialPolicy.1
            @Override // com.azure.core.http.policy.HttpPipelineSyncPolicy
            public void beforeSendingRequest(HttpPipelineCallContext httpPipelineCallContext) {
                String str;
                HttpRequest httpRequest = httpPipelineCallContext.getHttpRequest();
                if (AzureSasCredentialPolicy.this.b && !"https".equals(httpRequest.getUrl().getProtocol())) {
                    throw AzureSasCredentialPolicy.d.logExceptionAsError(new IllegalStateException("Shared access signature credentials require HTTPS to prevent leaking the shared access signature."));
                }
                String signature = AzureSasCredentialPolicy.this.a.getSignature();
                if (signature.startsWith("?")) {
                    signature = signature.substring(1);
                }
                String query = httpRequest.getUrl().getQuery();
                String string = httpRequest.getUrl().toString();
                if (query != null && !query.isEmpty()) {
                    str = string + "&" + signature;
                } else if (string.endsWith("?")) {
                    str = string + signature;
                } else {
                    str = string + "?" + signature;
                }
                httpRequest.setUrl(str);
            }
        };
        Objects.requireNonNull(azureSasCredential, "'credential' cannot be null.");
        this.a = azureSasCredential;
        this.b = z;
    }
}
