package com.azure.core.http.policy;

import com.azure.core.http.HttpResponse;
import com.azure.core.util.Context;
import java.time.Duration;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class HttpResponseLoggingContext {
    public final HttpResponse a;
    public final Duration b;
    public final Context c;
    public final Integer d;

    public HttpResponseLoggingContext(HttpResponse httpResponse, Duration duration, Context context, Integer num) {
        this.a = httpResponse;
        this.b = duration;
        this.c = context;
        this.d = num;
    }

    public Context getContext() {
        return this.c;
    }

    public HttpResponse getHttpResponse() {
        return this.a;
    }

    public Duration getResponseDuration() {
        return this.b;
    }

    public Integer getTryCount() {
        return this.d;
    }
}
