package com.azure.core.http.policy;

import com.azure.core.http.HttpResponse;
import java.time.Duration;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface RetryStrategy {
    public static final int HTTP_STATUS_TOO_MANY_REQUESTS = 429;

    Duration calculateRetryDelay(int i2);

    int getMaxRetries();

    default boolean shouldRetry(HttpResponse httpResponse) {
        int statusCode = httpResponse.getStatusCode();
        return statusCode == 408 || statusCode == 429 || !(statusCode < 500 || statusCode == 501 || statusCode == 505);
    }

    default boolean shouldRetryCondition(RequestRetryCondition requestRetryCondition) {
        return requestRetryCondition.getResponse() != null ? shouldRetry(requestRetryCondition.getResponse()) : shouldRetryException(requestRetryCondition.getThrowable());
    }

    default boolean shouldRetryException(Throwable th) {
        return th instanceof Exception;
    }
}
