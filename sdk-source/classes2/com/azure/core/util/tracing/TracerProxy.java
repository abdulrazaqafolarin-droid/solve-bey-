package com.azure.core.util.tracing;

import com.azure.core.util.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Deprecated
public final class TracerProxy {
    public static Tracer a = TracerProvider.getDefaultProvider().createTracer("azure-core", null, null, null);

    public static void end(int i2, Throwable th, Context context) {
        a.end(i2, th, context);
    }

    public static boolean isTracingEnabled() {
        return a.isEnabled();
    }

    public static void setAttribute(String str, String str2, Context context) {
        a.setAttribute(str, str2, context);
    }

    public static Context setSpanName(String str, Context context) {
        return a.setSpanName(str, context);
    }

    public static Context start(String str, Context context) {
        Tracer tracer = a;
        return tracer == null ? context : tracer.start(str, context);
    }

    public static Context start(String str, StartSpanOptions startSpanOptions, Context context) {
        return a.start(str, startSpanOptions, context);
    }
}
