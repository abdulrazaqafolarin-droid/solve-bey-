package com.azure.core.http.policy;

import com.azure.core.util.AuthorizationChallengeHandler;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.polling.implementation.PollingConstants;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HttpLogOptions {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ClientLogger f1189i = new ClientLogger((Class<?>) HttpLogOptions.class);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final List<String> f1190j = Arrays.asList("x-ms-request-id", "x-ms-client-request-id", "x-ms-return-client-request-id", "traceparent", "MS-CV", "Accept", "Cache-Control", "Connection", "Content-Length", "Content-Type", "Date", "ETag", "Expires", "If-Match", "If-Modified-Since", "If-None-Match", "If-Unmodified-Since", "Last-Modified", "Pragma", "Request-Id", PollingConstants.RETRY_AFTER, "Server", "Transfer-Encoding", "User-Agent", AuthorizationChallengeHandler.WWW_AUTHENTICATE);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final List<String> f1191k = Collections.singletonList("api-version");
    public boolean e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HttpRequestLogger f1192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HttpResponseLogger f1193h;
    public HttpLogDetailLevel b = HttpLogDetailLevel.a;
    public Set<String> c = new HashSet(f1190j);
    public Set<String> d = new HashSet(f1191k);
    public String a = null;

    public HttpLogOptions addAllowedHeaderName(String str) {
        Objects.requireNonNull(str);
        this.c.add(str);
        return this;
    }

    public HttpLogOptions addAllowedQueryParamName(String str) {
        this.d.add(str);
        return this;
    }

    public HttpLogOptions disableRedactedHeaderLogging(boolean z) {
        this.f = z;
        return this;
    }

    public Set<String> getAllowedHeaderNames() {
        return this.c;
    }

    public Set<String> getAllowedQueryParamNames() {
        return this.d;
    }

    @Deprecated
    public String getApplicationId() {
        return this.a;
    }

    public HttpLogDetailLevel getLogLevel() {
        return this.b;
    }

    public HttpRequestLogger getRequestLogger() {
        return this.f1192g;
    }

    public HttpResponseLogger getResponseLogger() {
        return this.f1193h;
    }

    public boolean isPrettyPrintBody() {
        return this.e;
    }

    public boolean isRedactedHeaderLoggingDisabled() {
        return this.f;
    }

    public HttpLogOptions setAllowedHeaderNames(Set<String> set) {
        if (set == null) {
            set = new HashSet<>();
        }
        this.c = set;
        return this;
    }

    public HttpLogOptions setAllowedQueryParamNames(Set<String> set) {
        if (set == null) {
            set = new HashSet<>();
        }
        this.d = set;
        return this;
    }

    @Deprecated
    public HttpLogOptions setApplicationId(String str) {
        if (!CoreUtils.isNullOrEmpty(str)) {
            if (str.length() > 24) {
                throw f1189i.logExceptionAsError(new IllegalArgumentException("'applicationId' length cannot be greater than 24"));
            }
            if (str.contains(" ")) {
                throw f1189i.logExceptionAsError(new IllegalArgumentException("'applicationId' cannot contain spaces."));
            }
        }
        this.a = str;
        return this;
    }

    public HttpLogOptions setLogLevel(HttpLogDetailLevel httpLogDetailLevel) {
        if (httpLogDetailLevel == null) {
            httpLogDetailLevel = HttpLogDetailLevel.NONE;
        }
        this.b = httpLogDetailLevel;
        return this;
    }

    public HttpLogOptions setPrettyPrintBody(boolean z) {
        this.e = z;
        return this;
    }

    public HttpLogOptions setRequestLogger(HttpRequestLogger httpRequestLogger) {
        this.f1192g = httpRequestLogger;
        return this;
    }

    public HttpLogOptions setResponseLogger(HttpResponseLogger httpResponseLogger) {
        this.f1193h = httpResponseLogger;
        return this;
    }
}
