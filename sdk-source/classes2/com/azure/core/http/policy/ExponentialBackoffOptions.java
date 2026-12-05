package com.azure.core.http.policy;

import com.azure.core.util.logging.ClientLogger;
import java.time.Duration;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ExponentialBackoffOptions {
    public static final ClientLogger d = new ClientLogger((Class<?>) ExponentialBackoffOptions.class);
    public Integer a;
    public Duration b;
    public Duration c;

    public final void a(Duration duration, Duration duration2) {
        if (duration != null && (duration.isZero() || duration.isNegative())) {
            throw d.logExceptionAsError(new IllegalArgumentException("'baseDelay' cannot be negative or 0."));
        }
        if (duration2 != null && (duration2.isZero() || duration2.isNegative())) {
            throw d.logExceptionAsError(new IllegalArgumentException("'maxDelay' cannot be negative or 0."));
        }
        if (duration != null && duration2 != null && duration.compareTo(duration2) > 0) {
            throw d.logExceptionAsError(new IllegalArgumentException("'baseDelay' cannot be greater than 'maxDelay'."));
        }
    }

    public Duration getBaseDelay() {
        return this.b;
    }

    public Duration getMaxDelay() {
        return this.c;
    }

    public Integer getMaxRetries() {
        return this.a;
    }

    public ExponentialBackoffOptions setBaseDelay(Duration duration) {
        a(duration, this.c);
        this.b = duration;
        return this;
    }

    public ExponentialBackoffOptions setMaxDelay(Duration duration) {
        a(this.b, duration);
        this.c = duration;
        return this;
    }

    public ExponentialBackoffOptions setMaxRetries(Integer num) {
        if (num != null && num.intValue() < 0) {
            throw d.logExceptionAsError(new IllegalArgumentException("Max retries cannot be less than 0."));
        }
        this.a = num;
        return this;
    }
}
