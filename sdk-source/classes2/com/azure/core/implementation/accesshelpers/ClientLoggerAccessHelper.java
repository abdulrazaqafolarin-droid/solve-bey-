package com.azure.core.implementation.accesshelpers;

import com.azure.core.util.logging.ClientLogger;
import java.util.Map;
import org.slf4j.Logger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ClientLoggerAccessHelper {
    public static ClientLoggerAccessor a;

    public interface ClientLoggerAccessor {
        ClientLogger createClientLogger(Logger logger, Map<String, Object> map);
    }

    public static ClientLogger createClientLogger(Logger logger, Map<String, Object> map) {
        if (a == null) {
            new ClientLogger((Class<?>) ClientLoggerAccessHelper.class);
        }
        return a.createClientLogger(logger, map);
    }

    public static void setAccessor(ClientLoggerAccessor clientLoggerAccessor) {
        a = clientLoggerAccessor;
    }
}
