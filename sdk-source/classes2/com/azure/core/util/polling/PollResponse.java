package com.azure.core.util.polling;

import java.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class PollResponse<T> {
    public final LongRunningOperationStatus a;
    public final T b;
    public final Duration c;

    public PollResponse(LongRunningOperationStatus longRunningOperationStatus, T t, Duration duration) {
        Objects.requireNonNull(longRunningOperationStatus, "The status input parameter cannot be null.");
        this.a = longRunningOperationStatus;
        this.b = t;
        this.c = duration;
    }

    public Duration getRetryAfter() {
        return this.c;
    }

    public LongRunningOperationStatus getStatus() {
        return this.a;
    }

    public T getValue() {
        return this.b;
    }

    public PollResponse(LongRunningOperationStatus longRunningOperationStatus, T t) {
        this(longRunningOperationStatus, t, null);
    }
}
