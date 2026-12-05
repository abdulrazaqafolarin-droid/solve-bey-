package com.azure.core.http.policy;

import com.azure.core.util.logging.ClientLogger;
import java.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class FixedDelayOptions {
    public static final ClientLogger c = new ClientLogger((Class<?>) FixedDelayOptions.class);
    public final int a;
    public final Duration b;

    public FixedDelayOptions(int i2, Duration duration) {
        if (i2 < 0) {
            throw c.logExceptionAsError(new IllegalArgumentException("Max retries cannot be less than 0."));
        }
        this.a = i2;
        Objects.requireNonNull(duration, "'delay' cannot be null.");
        this.b = duration;
    }

    public Duration getDelay() {
        return this.b;
    }

    public int getMaxRetries() {
        return this.a;
    }
}
