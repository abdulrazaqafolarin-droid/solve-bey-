package com.azure.core.util;

import com.azure.core.http.HttpClientProvider;
import com.azure.core.http.ProxyOptions;
import com.azure.core.implementation.util.HttpUtils;
import com.azure.core.util.logging.ClientLogger;
import java.time.Duration;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class HttpClientOptions extends ClientOptions {
    public static final Duration o = Duration.ofSeconds(60);
    public static final ClientLogger p = new ClientLogger((Class<?>) HttpClientOptions.class);
    public ProxyOptions f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Configuration f1265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Duration f1266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Duration f1267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Duration f1268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Duration f1269k;
    public Integer l;
    public Duration m;
    public Class<? extends HttpClientProvider> n;

    public Configuration getConfiguration() {
        return this.f1265g;
    }

    public Duration getConnectTimeout() {
        return HttpUtils.getTimeout(this.f1266h, HttpUtils.getDefaultConnectTimeout());
    }

    public Duration getConnectionIdleTimeout() {
        return HttpUtils.getTimeout(this.m, o);
    }

    public Class<? extends HttpClientProvider> getHttpClientProvider() {
        return this.n;
    }

    public Integer getMaximumConnectionPoolSize() {
        return this.l;
    }

    public ProxyOptions getProxyOptions() {
        return this.f;
    }

    public Duration getReadTimeout() {
        return HttpUtils.getTimeout(this.f1269k, HttpUtils.getDefaultReadTimeout());
    }

    public Duration getResponseTimeout() {
        return HttpUtils.getTimeout(this.f1268j, HttpUtils.getDefaultResponseTimeout());
    }

    public Duration getWriteTimeout() {
        return HttpUtils.getTimeout(this.f1267i, HttpUtils.getDefaultWriteTimeout());
    }

    public HttpClientOptions readTimeout(Duration duration) {
        this.f1269k = duration;
        return this;
    }

    public HttpClientOptions responseTimeout(Duration duration) {
        this.f1268j = duration;
        return this;
    }

    public HttpClientOptions setConfiguration(Configuration configuration) {
        this.f1265g = configuration;
        return this;
    }

    public HttpClientOptions setConnectTimeout(Duration duration) {
        this.f1266h = duration;
        return this;
    }

    public HttpClientOptions setConnectionIdleTimeout(Duration duration) {
        this.m = duration;
        return this;
    }

    @Override // com.azure.core.util.ClientOptions
    public /* bridge */ /* synthetic */ ClientOptions setHeaders(Iterable iterable) {
        return setHeaders((Iterable<Header>) iterable);
    }

    public HttpClientOptions setHttpClientProvider(Class<? extends HttpClientProvider> cls) {
        this.n = cls;
        return this;
    }

    public HttpClientOptions setMaximumConnectionPoolSize(Integer num) {
        if (num != null && num.intValue() <= 0) {
            throw p.logExceptionAsError(new IllegalArgumentException("'maximumConnectionPoolSize' cannot be less than 1."));
        }
        this.l = num;
        return this;
    }

    public HttpClientOptions setProxyOptions(ProxyOptions proxyOptions) {
        this.f = proxyOptions;
        return this;
    }

    public HttpClientOptions setReadTimeout(Duration duration) {
        this.f1269k = duration;
        return this;
    }

    public HttpClientOptions setResponseTimeout(Duration duration) {
        this.f1268j = duration;
        return this;
    }

    public HttpClientOptions setWriteTimeout(Duration duration) {
        this.f1267i = duration;
        return this;
    }

    @Override // com.azure.core.util.ClientOptions
    public HttpClientOptions setApplicationId(String str) {
        super.setApplicationId(str);
        return this;
    }

    @Override // com.azure.core.util.ClientOptions
    public HttpClientOptions setHeaders(Iterable<Header> iterable) {
        super.setHeaders(iterable);
        return this;
    }
}
