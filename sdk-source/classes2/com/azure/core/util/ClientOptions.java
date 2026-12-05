package com.azure.core.util;

import com.azure.core.util.logging.ClientLogger;
import java.util.Collections;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ClientOptions {
    public static final ClientLogger e = new ClientLogger((Class<?>) ClientOptions.class);
    public Iterable<Header> a;
    public String b;
    public MetricsOptions c;
    public TracingOptions d;

    public String getApplicationId() {
        return this.b;
    }

    public Iterable<Header> getHeaders() {
        Iterable<Header> iterable = this.a;
        return iterable == null ? Collections.emptyList() : iterable;
    }

    public MetricsOptions getMetricsOptions() {
        return this.c;
    }

    public TracingOptions getTracingOptions() {
        return this.d;
    }

    public ClientOptions setApplicationId(String str) {
        if (!CoreUtils.isNullOrEmpty(str)) {
            if (str.length() > 24) {
                throw e.logExceptionAsError(new IllegalArgumentException("'applicationId' length cannot be greater than 24"));
            }
            if (str.contains(" ")) {
                throw e.logExceptionAsError(new IllegalArgumentException("'applicationId' cannot contain spaces."));
            }
        }
        this.b = str;
        return this;
    }

    public ClientOptions setHeaders(Iterable<Header> iterable) {
        this.a = iterable;
        return this;
    }

    public ClientOptions setMetricsOptions(MetricsOptions metricsOptions) {
        this.c = metricsOptions;
        return this;
    }

    public ClientOptions setTracingOptions(TracingOptions tracingOptions) {
        this.d = tracingOptions;
        return this;
    }
}
