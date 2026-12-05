package com.azure.core.util.polling;

import com.azure.core.http.HttpPipeline;
import com.azure.core.util.Context;
import com.azure.core.util.serializer.ObjectSerializer;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class PollingStrategyOptions {
    public final HttpPipeline a;
    public String b;
    public ObjectSerializer c;
    public Context d;
    public String e;

    public PollingStrategyOptions(HttpPipeline httpPipeline) {
        Objects.requireNonNull(httpPipeline, "'httpPipeline' cannot be null");
        this.a = httpPipeline;
    }

    public Context getContext() {
        return this.d;
    }

    public String getEndpoint() {
        return this.b;
    }

    public HttpPipeline getHttpPipeline() {
        return this.a;
    }

    public ObjectSerializer getSerializer() {
        return this.c;
    }

    public String getServiceVersion() {
        return this.e;
    }

    public PollingStrategyOptions setContext(Context context) {
        this.d = context;
        return this;
    }

    public PollingStrategyOptions setEndpoint(String str) {
        this.b = str;
        return this;
    }

    public PollingStrategyOptions setSerializer(ObjectSerializer objectSerializer) {
        this.c = objectSerializer;
        return this;
    }

    public PollingStrategyOptions setServiceVersion(String str) {
        this.e = str;
        return this;
    }
}
