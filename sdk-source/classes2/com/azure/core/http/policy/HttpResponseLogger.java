package com.azure.core.http.policy;

import com.azure.core.http.HttpResponse;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@FunctionalInterface
public interface HttpResponseLogger {
    default LogLevel getLogLevel(HttpResponseLoggingContext httpResponseLoggingContext) {
        return LogLevel.INFORMATIONAL;
    }

    Mono<HttpResponse> logResponse(ClientLogger clientLogger, HttpResponseLoggingContext httpResponseLoggingContext);

    default HttpResponse logResponseSync(ClientLogger clientLogger, HttpResponseLoggingContext httpResponseLoggingContext) {
        return (HttpResponse) logResponse(clientLogger, httpResponseLoggingContext).block();
    }
}
