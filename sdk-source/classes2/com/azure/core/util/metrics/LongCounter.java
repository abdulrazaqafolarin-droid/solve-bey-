package com.azure.core.util.metrics;

import com.azure.core.util.Context;
import com.azure.core.util.TelemetryAttributes;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface LongCounter {
    void add(long j2, TelemetryAttributes telemetryAttributes, Context context);

    boolean isEnabled();
}
