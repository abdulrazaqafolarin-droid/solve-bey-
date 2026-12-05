package com.azure.core.implementation.accesshelpers;

import com.azure.core.http.policy.ExponentialBackoff;
import com.azure.core.http.policy.ExponentialBackoffOptions;
import com.azure.core.http.policy.RequestRetryCondition;
import java.util.function.Predicate;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ExponentialBackoffAccessHelper {
    public static ExponentialBackoffAccessor a;

    public interface ExponentialBackoffAccessor {
        ExponentialBackoff create(ExponentialBackoffOptions exponentialBackoffOptions, Predicate<RequestRetryCondition> predicate);
    }

    public static ExponentialBackoff create(ExponentialBackoffOptions exponentialBackoffOptions, Predicate<RequestRetryCondition> predicate) {
        if (a == null) {
            new ExponentialBackoff();
        }
        return a.create(exponentialBackoffOptions, predicate);
    }

    public static void setAccessor(ExponentialBackoffAccessor exponentialBackoffAccessor) {
        a = exponentialBackoffAccessor;
    }
}
