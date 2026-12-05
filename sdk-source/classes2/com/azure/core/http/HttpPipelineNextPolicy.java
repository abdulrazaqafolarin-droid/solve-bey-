package com.azure.core.http;

import com.azure.core.http.policy.HttpPipelinePolicy;
import com.azure.core.implementation.http.HttpPipelineCallState;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import java.util.concurrent.Callable;
import java.util.function.Supplier;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HttpPipelineNextPolicy {
    public static final ClientLogger c = new ClientLogger((Class<?>) HttpPipelineNextPolicy.class);
    public final HttpPipelineCallState a;
    public final boolean b;

    public HttpPipelineNextPolicy(HttpPipelineCallState httpPipelineCallState) {
        this.a = httpPipelineCallState;
        this.b = false;
    }

    public final /* synthetic */ HttpResponse c() throws Exception {
        return new HttpPipelineNextSyncPolicy(this.a).processSync();
    }

    public final /* synthetic */ String d() {
        return "The pipeline switched from synchronous to asynchronous. Check if " + this.a.getCurrentPolicy().getClass().getSimpleName() + " does not override HttpPipelinePolicy.processSync";
    }

    public Mono<HttpResponse> process() {
        if (this.b && !Schedulers.isInNonBlockingThread()) {
            return Mono.fromCallable(new Callable() { // from class: com.azure.core.http.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.c();
                }
            });
        }
        if (this.b) {
            c.log(LogLevel.WARNING, new Supplier() { // from class: com.azure.core.http.i
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.a.d();
                }
            });
        }
        HttpPipelinePolicy nextPolicy = this.a.getNextPolicy();
        return nextPolicy == null ? this.a.getPipeline().getHttpClient().send(this.a.getCallContext().getHttpRequest(), this.a.getCallContext().getContext()) : nextPolicy.process(this.a.getCallContext(), this);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public HttpPipelineNextPolicy m335clone() {
        return new HttpPipelineNextPolicy(this.a.m337clone(), this.b);
    }

    public HttpPipelineNextPolicy(HttpPipelineCallState httpPipelineCallState, boolean z) {
        this.a = httpPipelineCallState;
        this.b = z;
    }
}
