package com.azure.core.util.metrics;

import com.azure.core.util.TelemetryAttributes;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface LongGauge {
    boolean isEnabled();

    AutoCloseable registerCallback(Supplier<Long> supplier, TelemetryAttributes telemetryAttributes);
}
