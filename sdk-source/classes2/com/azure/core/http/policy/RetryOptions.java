package com.azure.core.http.policy;

import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class RetryOptions {
    public final ExponentialBackoffOptions a;
    public final FixedDelayOptions b;
    public Predicate<RequestRetryCondition> c;

    public RetryOptions(ExponentialBackoffOptions exponentialBackoffOptions) {
        Objects.requireNonNull(exponentialBackoffOptions, "'exponentialBackoffOptions' cannot be null.");
        this.a = exponentialBackoffOptions;
        this.b = null;
    }

    public ExponentialBackoffOptions getExponentialBackoffOptions() {
        return this.a;
    }

    public FixedDelayOptions getFixedDelayOptions() {
        return this.b;
    }

    public Predicate<RequestRetryCondition> getShouldRetryCondition() {
        return this.c;
    }

    public RetryOptions setShouldRetryCondition(Predicate<RequestRetryCondition> predicate) {
        this.c = predicate;
        return this;
    }

    public RetryOptions(FixedDelayOptions fixedDelayOptions) {
        Objects.requireNonNull(fixedDelayOptions, "'fixedDelayOptions' cannot be null.");
        this.b = fixedDelayOptions;
        this.a = null;
    }
}
