package com.azure.core.http.policy;

import com.azure.core.implementation.accesshelpers.FixedDelayAccessHelper;
import com.azure.core.util.logging.ClientLogger;
import java.time.Duration;
import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class FixedDelay implements RetryStrategy {
    public static final ClientLogger d = new ClientLogger((Class<?>) FixedDelay.class);
    public final int a;
    public final Duration b;
    public final Predicate<RequestRetryCondition> c;

    static {
        FixedDelayAccessHelper.setAccessor(new FixedDelayAccessHelper.FixedDelayAccessor() { // from class: com.azure.core.http.policy.n
            @Override // com.azure.core.implementation.accesshelpers.FixedDelayAccessHelper.FixedDelayAccessor
            public final FixedDelay create(FixedDelayOptions fixedDelayOptions, Predicate predicate) {
                return FixedDelay.a(fixedDelayOptions, predicate);
            }
        });
    }

    public FixedDelay(int i2, Duration duration) {
        this(i2, duration, null);
    }

    public static /* synthetic */ FixedDelay a(FixedDelayOptions fixedDelayOptions, Predicate predicate) {
        return new FixedDelay(fixedDelayOptions, (Predicate<RequestRetryCondition>) predicate);
    }

    @Override // com.azure.core.http.policy.RetryStrategy
    public Duration calculateRetryDelay(int i2) {
        return this.b;
    }

    @Override // com.azure.core.http.policy.RetryStrategy
    public int getMaxRetries() {
        return this.a;
    }

    @Override // com.azure.core.http.policy.RetryStrategy
    public boolean shouldRetryCondition(RequestRetryCondition requestRetryCondition) {
        Predicate<RequestRetryCondition> predicate = this.c;
        return predicate == null ? super.shouldRetryCondition(requestRetryCondition) : predicate.test(requestRetryCondition);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FixedDelay(FixedDelayOptions fixedDelayOptions) {
        this(fixedDelayOptions.getMaxRetries(), fixedDelayOptions.getDelay());
        Objects.requireNonNull(fixedDelayOptions, "'fixedDelayOptions' cannot be null.");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FixedDelay(FixedDelayOptions fixedDelayOptions, Predicate<RequestRetryCondition> predicate) {
        this(fixedDelayOptions.getMaxRetries(), fixedDelayOptions.getDelay(), predicate);
        Objects.requireNonNull(fixedDelayOptions, "'fixedDelayOptions' cannot be null.");
    }

    public FixedDelay(int i2, Duration duration, Predicate<RequestRetryCondition> predicate) {
        if (i2 >= 0) {
            this.a = i2;
            Objects.requireNonNull(duration, "'delay' cannot be null.");
            this.b = duration;
            this.c = predicate;
            return;
        }
        throw d.logExceptionAsError(new IllegalArgumentException("Max retries cannot be less than 0."));
    }
}
