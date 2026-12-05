package com.azure.core.http;

import com.azure.core.http.policy.HttpPipelinePolicy;
import com.azure.core.implementation.http.UrlSanitizer;
import com.azure.core.implementation.http.policy.InstrumentationPolicy;
import com.azure.core.util.ClientOptions;
import com.azure.core.util.HttpClientOptions;
import com.azure.core.util.tracing.Tracer;
import com.azure.core.util.tracing.TracerProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HttpPipelineBuilder {
    public HttpClient a;
    public List<HttpPipelinePolicy> b;
    public ClientOptions c;
    public Tracer d;

    public static Set<String> b(ClientOptions clientOptions) {
        if (clientOptions == null || clientOptions.getTracingOptions() == null) {
            return null;
        }
        return clientOptions.getTracingOptions().getAllowedTracingQueryParamNames();
    }

    public final void a(List<HttpPipelinePolicy> list, ClientOptions clientOptions) {
        if (this.d == null) {
            this.d = TracerProvider.getDefaultProvider().createTracer("azure-core", null, null, clientOptions == null ? null : clientOptions.getTracingOptions());
        }
        for (HttpPipelinePolicy httpPipelinePolicy : list) {
            if (httpPipelinePolicy instanceof InstrumentationPolicy) {
                ((InstrumentationPolicy) httpPipelinePolicy).initialize(this.d, new UrlSanitizer(b(clientOptions)));
            }
        }
    }

    public HttpPipeline build() {
        List<HttpPipelinePolicy> arrayList = this.b;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        HttpClient httpClientCreateDefault = this.a;
        if (httpClientCreateDefault == null) {
            ClientOptions clientOptions = this.c;
            httpClientCreateDefault = clientOptions instanceof HttpClientOptions ? HttpClient.createDefault((HttpClientOptions) clientOptions) : HttpClient.createDefault();
        }
        a(arrayList, this.c);
        return new HttpPipeline(httpClientCreateDefault, arrayList, this.d);
    }

    public HttpPipelineBuilder clientOptions(ClientOptions clientOptions) {
        this.c = clientOptions;
        return this;
    }

    public HttpPipelineBuilder httpClient(HttpClient httpClient) {
        this.a = httpClient;
        return this;
    }

    public HttpPipelineBuilder policies(HttpPipelinePolicy... httpPipelinePolicyArr) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        this.b.addAll(Arrays.asList(httpPipelinePolicyArr));
        return this;
    }

    public HttpPipelineBuilder tracer(Tracer tracer) {
        this.d = tracer;
        return this;
    }
}
