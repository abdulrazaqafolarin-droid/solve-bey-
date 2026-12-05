package com.azure.core.implementation.util;

import com.azure.core.util.Configuration;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.logging.ClientLogger;
import java.time.Duration;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class HttpUtils {
    public static final String AZURE_EAGERLY_CONVERT_HEADERS = "azure-eagerly-convert-headers";
    public static final String AZURE_EAGERLY_READ_RESPONSE = "azure-eagerly-read-response";
    public static final String AZURE_IGNORE_RESPONSE_BODY = "azure-ignore-response-body";
    public static final String AZURE_RESPONSE_TIMEOUT = "azure-response-timeout";
    public static final ClientLogger a;
    public static final Duration b;
    public static final Duration c;
    public static final Duration d;
    public static final Duration e;
    public static final Duration f;

    static {
        ClientLogger clientLogger = new ClientLogger((Class<?>) HttpUtils.class);
        a = clientLogger;
        b = Duration.ofMillis(1L);
        Configuration globalConfiguration = Configuration.getGlobalConfiguration();
        c = CoreUtils.getDefaultTimeoutFromEnvironment(globalConfiguration, Configuration.PROPERTY_AZURE_REQUEST_CONNECT_TIMEOUT, Duration.ofSeconds(10L), clientLogger);
        d = CoreUtils.getDefaultTimeoutFromEnvironment(globalConfiguration, Configuration.PROPERTY_AZURE_REQUEST_WRITE_TIMEOUT, Duration.ofSeconds(60L), clientLogger);
        e = CoreUtils.getDefaultTimeoutFromEnvironment(globalConfiguration, Configuration.PROPERTY_AZURE_REQUEST_RESPONSE_TIMEOUT, Duration.ofSeconds(60L), clientLogger);
        f = CoreUtils.getDefaultTimeoutFromEnvironment(globalConfiguration, Configuration.PROPERTY_AZURE_REQUEST_READ_TIMEOUT, Duration.ofSeconds(60L), clientLogger);
    }

    public static Duration getDefaultConnectTimeout() {
        return c;
    }

    public static Duration getDefaultReadTimeout() {
        return f;
    }

    public static Duration getDefaultResponseTimeout() {
        return e;
    }

    public static Duration getDefaultWriteTimeout() {
        return d;
    }

    public static Duration getTimeout(Duration duration, Duration duration2) {
        if (duration == null) {
            return duration2;
        }
        if (duration.isZero() || duration.isNegative()) {
            return Duration.ZERO;
        }
        Duration duration3 = b;
        return duration.compareTo(duration3) < 0 ? duration3 : duration;
    }
}
