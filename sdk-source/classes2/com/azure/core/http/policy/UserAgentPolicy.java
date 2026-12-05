package com.azure.core.http.policy;

import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpPipelineNextPolicy;
import com.azure.core.http.HttpPipelineNextSyncPolicy;
import com.azure.core.http.HttpResponse;
import com.azure.core.util.Configuration;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.ServiceVersion;
import com.azure.core.util.UserAgentUtil;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class UserAgentPolicy implements HttpPipelinePolicy {
    public static final String APPEND_USER_AGENT_CONTEXT_KEY = "Append-User-Agent";
    public static final String OVERRIDE_USER_AGENT_CONTEXT_KEY = "Override-User-Agent";
    public final String a;
    public final HttpPipelineSyncPolicy b;

    public UserAgentPolicy() {
        this(null);
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public Mono<HttpResponse> process(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextPolicy httpPipelineNextPolicy) {
        return this.b.process(httpPipelineCallContext, httpPipelineNextPolicy);
    }

    @Override // com.azure.core.http.policy.HttpPipelinePolicy
    public HttpResponse processSync(HttpPipelineCallContext httpPipelineCallContext, HttpPipelineNextSyncPolicy httpPipelineNextSyncPolicy) {
        return this.b.processSync(httpPipelineCallContext, httpPipelineNextSyncPolicy);
    }

    public UserAgentPolicy(String str) {
        this.b = new HttpPipelineSyncPolicy() { // from class: com.azure.core.http.policy.UserAgentPolicy.1
            @Override // com.azure.core.http.policy.HttpPipelineSyncPolicy
            public void beforeSendingRequest(HttpPipelineCallContext httpPipelineCallContext) {
                String str2 = (String) httpPipelineCallContext.getData(UserAgentPolicy.OVERRIDE_USER_AGENT_CONTEXT_KEY).orElse(null);
                String str3 = (String) httpPipelineCallContext.getData(UserAgentPolicy.APPEND_USER_AGENT_CONTEXT_KEY).orElse(null);
                if (CoreUtils.isNullOrEmpty(str2)) {
                    if (CoreUtils.isNullOrEmpty(str3)) {
                        str2 = UserAgentPolicy.this.a;
                    } else {
                        str2 = UserAgentPolicy.this.a + " " + str3;
                    }
                }
                httpPipelineCallContext.getHttpRequest().setHeader(HttpHeaderName.USER_AGENT, str2);
            }
        };
        if (str != null) {
            this.a = str;
        } else {
            this.a = UserAgentUtil.DEFAULT_USER_AGENT_HEADER;
        }
    }

    public UserAgentPolicy(String str, String str2, String str3, Configuration configuration) {
        this.b = new HttpPipelineSyncPolicy() { // from class: com.azure.core.http.policy.UserAgentPolicy.1
            @Override // com.azure.core.http.policy.HttpPipelineSyncPolicy
            public void beforeSendingRequest(HttpPipelineCallContext httpPipelineCallContext) {
                String str4 = (String) httpPipelineCallContext.getData(UserAgentPolicy.OVERRIDE_USER_AGENT_CONTEXT_KEY).orElse(null);
                String str5 = (String) httpPipelineCallContext.getData(UserAgentPolicy.APPEND_USER_AGENT_CONTEXT_KEY).orElse(null);
                if (CoreUtils.isNullOrEmpty(str4)) {
                    if (CoreUtils.isNullOrEmpty(str5)) {
                        str4 = UserAgentPolicy.this.a;
                    } else {
                        str4 = UserAgentPolicy.this.a + " " + str5;
                    }
                }
                httpPipelineCallContext.getHttpRequest().setHeader(HttpHeaderName.USER_AGENT, str4);
            }
        };
        this.a = UserAgentUtil.toUserAgentString(str, str2, str3, configuration);
    }

    @Deprecated
    public UserAgentPolicy(String str, String str2, Configuration configuration, ServiceVersion serviceVersion) {
        this.b = new HttpPipelineSyncPolicy() { // from class: com.azure.core.http.policy.UserAgentPolicy.1
            @Override // com.azure.core.http.policy.HttpPipelineSyncPolicy
            public void beforeSendingRequest(HttpPipelineCallContext httpPipelineCallContext) {
                String str4 = (String) httpPipelineCallContext.getData(UserAgentPolicy.OVERRIDE_USER_AGENT_CONTEXT_KEY).orElse(null);
                String str5 = (String) httpPipelineCallContext.getData(UserAgentPolicy.APPEND_USER_AGENT_CONTEXT_KEY).orElse(null);
                if (CoreUtils.isNullOrEmpty(str4)) {
                    if (CoreUtils.isNullOrEmpty(str5)) {
                        str4 = UserAgentPolicy.this.a;
                    } else {
                        str4 = UserAgentPolicy.this.a + " " + str5;
                    }
                }
                httpPipelineCallContext.getHttpRequest().setHeader(HttpHeaderName.USER_AGENT, str4);
            }
        };
        this.a = UserAgentUtil.toUserAgentString(null, str, str2, configuration);
    }
}
