package com.azure.core.http.policy;

import com.azure.core.credential.KeyCredential;
import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;
import com.azure.core.http.HttpResponse;
import com.azure.core.util.FluxUtil;
import com.azure.core.util.logging.ClientLogger;
import java.util.Objects;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class KeyCredentialPolicy implements HttpPipelinePolicy {
    public static final ClientLogger d = new ClientLogger((Class<?>) KeyCredentialPolicy.class);
    public final HttpHeaderName a;
    public final KeyCredential b;
    public final String c;

    public KeyCredentialPolicy(String str, KeyCredential keyCredential) {
        this(str, keyCredential, (String) null);
    }

    public static HttpHeaderName b(String str) {
        Objects.requireNonNull(str, "'name' cannot be null.");
        if (str.isEmpty()) {
            throw d.logExceptionAsError(new IllegalArgumentException("'name' cannot be empty."));
        }
        return HttpHeaderName.fromString(str);
    }

    public void a(HttpHeaders httpHeaders) {
        String key = this.b.getKey();
        HttpHeaderName httpHeaderName = this.a;
        if (this.c != null) {
            key = this.c + " " + key;
        }
        httpHeaders.set(httpHeaderName, key);
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public Mono<HttpResponse> process(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy) {
        if (!"https".equals(httpPipelineCallContext.getHttpRequest().getUrl().getProtocol())) {
            return FluxUtil.monoError(d, new IllegalStateException("Key credentials require HTTPS to prevent leaking the key."));
        }
        a(httpPipelineCallContext.getHttpRequest().getHeaders());
        return httpPipelineNextPolicy.process();
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        if (!"https".equals(httpPipelineCallContext.getHttpRequest().getUrl().getProtocol())) {
            throw d.logExceptionAsError(new IllegalStateException("Key credentials require HTTPS to prevent leaking the key."));
        }
        a(httpPipelineCallContext.getHttpRequest().getHeaders());
        return httpPipelineNextSyncPolicy.processSync();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KeyCredentialPolicy(String str, KeyCredential keyCredential, String str2) {
        HttpHeaderName httpHeaderNameB = b(str);
        Objects.requireNonNull(keyCredential, "'credential' cannot be null.");
        this(httpHeaderNameB, keyCredential, str2);
    }

    public KeyCredentialPolicy(HttpHeaderName httpHeaderName, KeyCredential keyCredential, String str) {
        this.a = httpHeaderName;
        this.b = keyCredential;
        this.c = str != null ? str.trim() : null;
    }
}
