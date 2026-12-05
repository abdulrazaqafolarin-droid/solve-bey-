package com.azure.core.http;

import com.azure.core.http.policy.HttpPipelinePolicy;
import com.azure.core.implementation.http.HttpPipelineCallState;
import com.azure.core.util.Context;
import com.azure.core.util.tracing.Tracer;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class HttpPipeline {
    public final HttpClient a;
    public final HttpPipelinePolicy[] b;
    public final Tracer c;

    public HttpPipeline(HttpClient httpClient, List<HttpPipelinePolicy> list, Tracer tracer) {
        Objects.requireNonNull(httpClient, "'httpClient' cannot be null.");
        Objects.requireNonNull(list, "'pipelinePolicies' cannot be null.");
        this.a = httpClient;
        this.b = (HttpPipelinePolicy[]) list.toArray(new HttpPipelinePolicy[0]);
        this.c = tracer;
    }

    public final /* synthetic */ Mono b(HttpPipelineCallContext httpPipelineCallContext) {
        return new HttpPipelineNextPolicy(new HttpPipelineCallState(this, httpPipelineCallContext)).process();
    }

    public HttpClient getHttpClient() {
        return this.a;
    }

    public HttpPipelinePolicy getPolicy(int i2) {
        return this.b[i2];
    }

    public int getPolicyCount() {
        return this.b.length;
    }

    public Tracer getTracer() {
        return this.c;
    }

    public Mono<HttpResponse> send(HttpRequest httpRequest) {
        return send(new HttpPipelineCallContext(httpRequest));
    }

    public HttpResponse sendSync(HttpRequest httpRequest, Context context) {
        return new HttpPipelineNextSyncPolicy(new HttpPipelineCallState(this, new HttpPipelineCallContext(httpRequest, context))).processSync();
    }

    public Mono<HttpResponse> send(HttpRequest httpRequest, Context context) {
        return send(new HttpPipelineCallContext(httpRequest, context));
    }

    public Mono<HttpResponse> send(final HttpPipelineCallContext httpPipelineCallContext) {
        return Mono.defer(new Supplier() { // from class: com.azure.core.http.g
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.b(httpPipelineCallContext);
            }
        });
    }
}
