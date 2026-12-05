package com.azure.core.http.policy;

import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpMethod;
import com.azure.core.http.HttpPipelineCallContext;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import com.azure.core.implementation.logging.LoggingKeys;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import com.azure.core.util.logging.LoggingEventBuilder;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class DefaultRedirectStrategy implements RedirectStrategy {
    public static final ClientLogger d = new ClientLogger((Class<?>) DefaultRedirectStrategy.class);
    public static final Set<HttpMethod> e = EnumSet.of(HttpMethod.GET, HttpMethod.HEAD);
    public final int a;
    public final HttpHeaderName b;
    public final Set<HttpMethod> c;

    public DefaultRedirectStrategy() {
        this(3, HttpHeaderName.LOCATION, e);
    }

    public static /* synthetic */ String h() {
        return "'allowedMethods' provided as null will be defaulted to " + e;
    }

    public static /* synthetic */ String i() {
        return "'locationHeader' provided as null will be defaulted to " + HttpHeaderName.LOCATION;
    }

    public static Set<HttpMethod> j(Set<HttpMethod> set) {
        if (!CoreUtils.isNullOrEmpty(set)) {
            return EnumSet.copyOf((Collection) set);
        }
        d.log(LogLevel.INFORMATIONAL, new Supplier() { // from class: com.azure.core.http.policy.i
            @Override // java.util.function.Supplier
            public final Object get() {
                return DefaultRedirectStrategy.h();
            }
        });
        return e;
    }

    public static HttpHeaderName k(String str) {
        if (!CoreUtils.isNullOrEmpty(str)) {
            return HttpHeaderName.fromString(str);
        }
        d.log(LogLevel.INFORMATIONAL, new Supplier() { // from class: com.azure.core.http.policy.k
            @Override // java.util.function.Supplier
            public final Object get() {
                return DefaultRedirectStrategy.i();
            }
        });
        return HttpHeaderName.LOCATION;
    }

    @Override // com.azure.core.http.policy.RedirectStrategy
    public HttpRequest createRedirectRequest(HttpResponse httpResponse) {
        return httpResponse.getRequest().setUrl(httpResponse.getHeaderValue(this.b));
    }

    public final boolean d(String str, Set<String> set) {
        if (!set.contains(str)) {
            return false;
        }
        d.atError().addKeyValue(LoggingKeys.REDIRECT_URL_KEY, str).log("Request was redirected more than once to the same URL.");
        return true;
    }

    public final boolean e(HttpMethod httpMethod) {
        if (this.c.contains(httpMethod)) {
            return true;
        }
        d.atError().addKeyValue(LoggingKeys.HTTP_METHOD_KEY, httpMethod).log("Request was redirected from an invalid redirect allowed method.");
        return false;
    }

    public final boolean f(int i2) {
        if (i2 < getMaxAttempts()) {
            return true;
        }
        d.atError().addKeyValue("maxAttempts", getMaxAttempts()).log("Redirect attempts have been exhausted.");
        return false;
    }

    public final boolean g(int i2) {
        return i2 == 302 || i2 == 301 || i2 == 308 || i2 == 307;
    }

    @Override // com.azure.core.http.policy.RedirectStrategy
    public int getMaxAttempts() {
        return this.a;
    }

    @Override // com.azure.core.http.policy.RedirectStrategy
    public boolean shouldAttemptRedirect(HttpPipelineCallContext httpPipelineCallContext, HttpResponse httpResponse, int i2, final Set<String> set) {
        String headerValue;
        if (!g(httpResponse.getStatusCode()) || !f(i2) || !e(httpResponse.getRequest().getHttpMethod()) || (headerValue = httpResponse.getHeaderValue(this.b)) == null || d(headerValue, set)) {
            return false;
        }
        LoggingEventBuilder loggingEventBuilderAddKeyValue = d.atVerbose().addKeyValue(LoggingKeys.TRY_COUNT_KEY, i2);
        Objects.requireNonNull(set);
        loggingEventBuilderAddKeyValue.addKeyValue("redirectUrls", new Supplier() { // from class: com.azure.core.http.policy.j
            @Override // java.util.function.Supplier
            public final Object get() {
                return set.toString();
            }
        }).log("Redirecting.");
        set.add(headerValue);
        return true;
    }

    public DefaultRedirectStrategy(int i2) {
        this(i2, HttpHeaderName.LOCATION, e);
    }

    public DefaultRedirectStrategy(int i2, String str, Set<HttpMethod> set) {
        this(i2, k(str), j(set));
    }

    public DefaultRedirectStrategy(int i2, HttpHeaderName httpHeaderName, Set<HttpMethod> set) {
        if (i2 >= 0) {
            this.a = i2;
            this.b = httpHeaderName;
            this.c = set;
            return;
        }
        throw d.logExceptionAsError(new IllegalArgumentException("Max attempts cannot be less than 0."));
    }
}
