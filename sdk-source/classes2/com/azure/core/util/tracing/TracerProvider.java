package com.azure.core.util.tracing;

import com.azure.core.util.TracingOptions;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface TracerProvider {
    static TracerProvider getDefaultProvider() {
        return DefaultTracerProvider.d();
    }

    Tracer createTracer(String str, String str2, String str3, TracingOptions tracingOptions);
}
