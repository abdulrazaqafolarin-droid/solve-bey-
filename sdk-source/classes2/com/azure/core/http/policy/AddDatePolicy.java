package com.azure.core.http.policy;

import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;
import com.azure.core.http.HttpResponse;
import com.azure.core.util.DateTimeRfc1123;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.function.Supplier;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class AddDatePolicy implements HttpPipelinePolicy {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("EEE, dd MMM yyyy HH:mm:ss 'GMT'").withZone(ZoneOffset.UTC).withLocale(Locale.US);

    public static /* synthetic */ Mono b(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy) {
        c(httpPipelineCallContext);
        return httpPipelineNextPolicy.process();
    }

    public static void c(HttpPipelineCallContext httpPipelineCallContext) {
        OffsetDateTime offsetDateTimeNow = OffsetDateTime.now(ZoneOffset.UTC);
        try {
            httpPipelineCallContext.getHttpRequest().setHeader(HttpHeaderName.DATE, DateTimeRfc1123.toRfc1123String(offsetDateTimeNow));
        } catch (IllegalArgumentException unused) {
            httpPipelineCallContext.getHttpRequest().setHeader(HttpHeaderName.DATE, a.format(offsetDateTimeNow));
        }
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public Mono<HttpResponse> process(final HttpPipelineCallContext httpPipelineCallContext, final HttpPipelineNextPolicy httpPipelineNextPolicy) {
        return Mono.defer(new Supplier() { // from class: com.azure.core.http.policy.a
            @Override // java.util.function.Supplier
            public final Object get() {
                return AddDatePolicy.b(httpPipelineCallContext, httpPipelineNextPolicy);
            }
        });
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        c(httpPipelineCallContext);
        return httpPipelineNextSyncPolicy.processSync();
    }
}
