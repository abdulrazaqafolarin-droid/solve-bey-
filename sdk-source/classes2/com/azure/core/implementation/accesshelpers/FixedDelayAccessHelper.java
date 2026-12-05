package com.azure.core.implementation.accesshelpers;

import com.azure.core.http.policy.FixedDelay;
import com.azure.core.http.policy.FixedDelayOptions;
import com.azure.core.http.policy.RequestRetryCondition;
import java.time.Duration;
import java.util.function.Predicate;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class FixedDelayAccessHelper {
    public static FixedDelayAccessor a;

    public interface FixedDelayAccessor {
        FixedDelay create(FixedDelayOptions fixedDelayOptions, Predicate<RequestRetryCondition> predicate);
    }

    public static FixedDelay create(FixedDelayOptions fixedDelayOptions, Predicate<RequestRetryCondition> predicate) {
        if (a == null) {
            new FixedDelay(1, Duration.ofMillis(1L));
        }
        return a.create(fixedDelayOptions, predicate);
    }

    public static void setAccessor(FixedDelayAccessor fixedDelayAccessor) {
        a = fixedDelayAccessor;
    }
}
