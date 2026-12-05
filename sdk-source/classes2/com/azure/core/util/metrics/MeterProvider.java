package com.azure.core.util.metrics;

import com.azure.core.util.MetricsOptions;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface MeterProvider {
    static MeterProvider getDefaultProvider() {
        return DefaultMeterProvider.d();
    }

    Meter createMeter(String str, String str2, MetricsOptions metricsOptions);
}
