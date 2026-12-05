package com.azure.core.http.policy;

import com.azure.core.implementation.accesshelpers.ExponentialBackoffAccessHelper;
import com.azure.core.implementation.util.ObjectsUtil;
import com.azure.core.util.Configuration;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ExponentialBackoff implements RetryStrategy {
    public static final int e;
    public static final Duration f = Duration.ofMillis(800);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Duration f1187g = Duration.ofSeconds(8);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ClientLogger f1188h = new ClientLogger((Class<?>) ExponentialBackoff.class);
    public final int a;
    public final long b;
    public final long c;
    public final Predicate<RequestRetryCondition> d;

    static {
        String str = Configuration.getGlobalConfiguration().get(Configuration.PROPERTY_AZURE_REQUEST_RETRY_COUNT);
        int i2 = 3;
        if (!CoreUtils.isNullOrEmpty(str)) {
            try {
                int i3 = Integer.parseInt(str);
                if (i3 >= 0) {
                    i2 = i3;
                }
            } catch (NumberFormatException unused) {
                f1188h.log(LogLevel.VERBOSE, new Supplier() { // from class: com.azure.core.http.policy.l
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return ExponentialBackoff.c();
                    }
                });
            }
        }
        e = i2;
        ExponentialBackoffAccessHelper.setAccessor(new ExponentialBackoffAccessHelper.ExponentialBackoffAccessor() { // from class: com.azure.core.http.policy.m
            @Override // com.azure.core.implementation.accesshelpers.ExponentialBackoffAccessHelper.ExponentialBackoffAccessor
            public final ExponentialBackoff create(ExponentialBackoffOptions exponentialBackoffOptions, Predicate predicate) {
                return ExponentialBackoff.a(exponentialBackoffOptions, predicate);
            }
        });
    }

    public ExponentialBackoff() {
        this(e, f, f1187g);
    }

    public static /* synthetic */ ExponentialBackoff a(ExponentialBackoffOptions exponentialBackoffOptions, Predicate predicate) {
        return new ExponentialBackoff(exponentialBackoffOptions, predicate);
    }

    public static /* synthetic */ String c() {
        return "AZURE_REQUEST_RETRY_COUNT was loaded but is an invalid number. Using 3 retries as the maximum.";
    }

    @Override // com.azure.core.http.policy.RetryStrategy
    public Duration calculateRetryDelay(int i2) {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        long j2 = this.b;
        return Duration.ofNanos(Math.min((1 << i2) * threadLocalRandomCurrent.nextLong((long) (j2 * 0.95d), (long) (j2 * 1.05d)), this.c));
    }

    @Override // com.azure.core.http.policy.RetryStrategy
    public int getMaxRetries() {
        return this.a;
    }

    @Override // com.azure.core.http.policy.RetryStrategy
    public boolean shouldRetryCondition(RequestRetryCondition requestRetryCondition) {
        Predicate<RequestRetryCondition> predicate = this.d;
        return predicate == null ? super.shouldRetryCondition(requestRetryCondition) : predicate.test(requestRetryCondition);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExponentialBackoff(ExponentialBackoffOptions exponentialBackoffOptions) {
        this(((Integer) ObjectsUtil.requireNonNullElse(exponentialBackoffOptions.getMaxRetries(), Integer.valueOf(e))).intValue(), (Duration) ObjectsUtil.requireNonNullElse(exponentialBackoffOptions.getBaseDelay(), f), (Duration) ObjectsUtil.requireNonNullElse(exponentialBackoffOptions.getMaxDelay(), f1187g));
        Objects.requireNonNull(exponentialBackoffOptions, "'options' cannot be null.");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExponentialBackoff(ExponentialBackoffOptions exponentialBackoffOptions, Predicate<RequestRetryCondition> predicate) {
        this(((Integer) ObjectsUtil.requireNonNullElse(exponentialBackoffOptions.getMaxRetries(), Integer.valueOf(e))).intValue(), (Duration) ObjectsUtil.requireNonNullElse(exponentialBackoffOptions.getBaseDelay(), f), (Duration) ObjectsUtil.requireNonNullElse(exponentialBackoffOptions.getMaxDelay(), f1187g), predicate);
        Objects.requireNonNull(exponentialBackoffOptions, "'options' cannot be null.");
    }

    public ExponentialBackoff(int i2, Duration duration, Duration duration2) {
        this(i2, duration, duration2, null);
    }

    public ExponentialBackoff(int i2, Duration duration, Duration duration2, Predicate<RequestRetryCondition> predicate) {
        if (i2 >= 0) {
            Objects.requireNonNull(duration, "'baseDelay' cannot be null.");
            Objects.requireNonNull(duration2, "'maxDelay' cannot be null.");
            if (!duration.isZero() && !duration.isNegative()) {
                if (duration.compareTo(duration2) <= 0) {
                    this.a = i2;
                    this.b = duration.toNanos();
                    this.c = duration2.toNanos();
                    this.d = predicate;
                    return;
                }
                throw f1188h.logExceptionAsError(new IllegalArgumentException("'baseDelay' cannot be greater than 'maxDelay'."));
            }
            throw f1188h.logExceptionAsError(new IllegalArgumentException("'baseDelay' cannot be negative or 0."));
        }
        throw f1188h.logExceptionAsError(new IllegalArgumentException("Max retries cannot be less than 0."));
    }
}
