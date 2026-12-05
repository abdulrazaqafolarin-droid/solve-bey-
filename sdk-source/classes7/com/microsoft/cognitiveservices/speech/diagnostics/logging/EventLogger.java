package com.microsoft.cognitiveservices.speech.diagnostics.logging;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class EventLogger {
    public static final Object a = new Object();
    public static EventHandler b;
    public static SafeHandle c;

    public interface EventHandler {
        void logMessage(String str);
    }

    public static void setCallback() {
        setCallback(null);
    }

    public static void setFilters() {
        Logger.f(new String[0]);
    }

    public static void setLevel(Level level) {
        Contracts.throwIfNull(level, "level");
        Logger.g(Logger.Type.Event, level);
    }

    public static void setCallback(EventHandler eventHandler) {
        synchronized (a) {
            try {
                if (eventHandler != null) {
                    SafeHandle safeHandle = new SafeHandle(System.identityHashCode(eventHandler), SafeHandleType.EventLoggerCallback);
                    c = safeHandle;
                    Contracts.throwIfNull(safeHandle, "safeHandle");
                    b = eventHandler;
                    Logger.e(eventHandler, c.getValue());
                } else {
                    b = null;
                    c = null;
                    Logger.e(null, 0L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setFilters(String[] strArr) {
        Contracts.throwIfNull(strArr, "filters");
        Logger.f(strArr);
    }
}
