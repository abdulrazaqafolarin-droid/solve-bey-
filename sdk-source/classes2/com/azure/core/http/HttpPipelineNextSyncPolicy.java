package com.azure.core.http;

import com.azure.core.http.policy.HttpPipelinePolicy;
import com.azure.core.implementation.http.HttpPipelineCallState;
import com.azure.core.implementation.http.HttpPipelineNextSyncPolicyHelper;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HttpPipelineNextSyncPolicy {
    public final HttpPipelineCallState a;

    static {
        HttpPipelineNextSyncPolicyHelper.setAccessor(new HttpPipelineNextSyncPolicyHelper.HttpPipelineNextSyncPolicyAccessor() { // from class: com.azure.core.http.j
            @Override // com.azure.core.implementation.http.HttpPipelineNextSyncPolicyHelper.HttpPipelineNextSyncPolicyAccessor
            public final HttpPipelineNextPolicy toAsyncPolicy(HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
                return httpPipelineNextSyncPolicy.a();
            }
        });
    }

    public HttpPipelineNextSyncPolicy(HttpPipelineCallState httpPipelineCallState) {
        this.a = httpPipelineCallState;
    }

    public HttpPipelineNextPolicy a() {
        return new HttpPipelineNextPolicy(this.a, true);
    }

    public HttpResponse processSync() {
        HttpPipelinePolicy nextPolicy = this.a.getNextPolicy();
        return nextPolicy == null ? this.a.getPipeline().getHttpClient().sendSync(this.a.getCallContext().getHttpRequest(), this.a.getCallContext().getContext()) : nextPolicy.processSync(this.a.getCallContext(), this);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public HttpPipelineNextSyncPolicy m336clone() {
        return new HttpPipelineNextSyncPolicy(this.a.m337clone());
    }
}
