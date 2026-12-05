package com.azure.core.implementation.http;

import com.azure.core.http.HttpPipeline;
import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.policy.HttpPipelinePolicy;
import com.azure.core.util.logging.ClientLogger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HttpPipelineCallState {
    public static final ClientLogger d = new ClientLogger((Class<?>) HttpPipelineCallState.class);
    public final HttpPipeline a;
    public final HttpPipelineCallContext b;
    public int c = -1;

    public HttpPipelineCallState(HttpPipeline httpPipeline, HttpPipelineCallContext httpPipelineCallContext) {
        this.a = httpPipeline;
        this.b = httpPipelineCallContext;
    }

    public HttpPipelineCallContext getCallContext() {
        return this.b;
    }

    public HttpPipelinePolicy getCurrentPolicy() {
        return this.a.getPolicy(this.c);
    }

    public HttpPipelinePolicy getNextPolicy() {
        int policyCount = this.a.getPolicyCount();
        int i2 = this.c + 1;
        this.c = i2;
        if (i2 > policyCount) {
            throw d.logExceptionAsError(new IllegalStateException("There is no more policies to execute."));
        }
        if (i2 == policyCount) {
            return null;
        }
        return this.a.getPolicy(i2);
    }

    public HttpPipeline getPipeline() {
        return this.a;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public HttpPipelineCallState m337clone() {
        HttpPipelineCallState httpPipelineCallState = new HttpPipelineCallState(this.a, this.b);
        httpPipelineCallState.c = this.c;
        return httpPipelineCallState;
    }
}
