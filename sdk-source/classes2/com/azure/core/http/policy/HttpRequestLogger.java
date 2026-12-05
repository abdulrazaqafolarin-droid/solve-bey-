package com.azure.core.http.policy;

import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@FunctionalInterface
public interface HttpRequestLogger {
    default LogLevel getLogLevel(HttpRequestLoggingContext httpRequestLoggingContext) {
        return LogLevel.INFORMATIONAL;
    }

    Mono<Void> logRequest(ClientLogger clientLogger, HttpRequestLoggingContext httpRequestLoggingContext);

    default void logRequestSync(ClientLogger clientLogger, HttpRequestLoggingContext httpRequestLoggingContext) {
        logRequest(clientLogger, httpRequestLoggingContext).block();
    }
}
