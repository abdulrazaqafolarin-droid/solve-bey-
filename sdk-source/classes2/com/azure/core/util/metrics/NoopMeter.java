package com.azure.core.util.metrics;

import com.azure.core.util.Context;
import com.azure.core.util.TelemetryAttributes;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class NoopMeter implements Meter {
    public static final Meter a = new NoopMeter();
    public static final DoubleHistogram b = new DoubleHistogram() { // from class: com.azure.core.util.metrics.NoopMeter.1
        @Override // com.azure.core.util.metrics.DoubleHistogram
        public boolean isEnabled() {
            return false;
        }

        @Override // com.azure.core.util.metrics.DoubleHistogram
        public void record(double d2, TelemetryAttributes telemetryAttributes, Context context) {
        }
    };
    public static final LongCounter c = new LongCounter() { // from class: com.azure.core.util.metrics.NoopMeter.2
        @Override // com.azure.core.util.metrics.LongCounter
        public boolean isEnabled() {
            return false;
        }

        @Override // com.azure.core.util.metrics.LongCounter
        public void add(long j2, TelemetryAttributes telemetryAttributes, Context context) {
        }
    };
    public static final TelemetryAttributes d = new TelemetryAttributes() { // from class: com.azure.core.util.metrics.NoopMeter.3
    };

    @Override // com.azure.core.util.metrics.Meter
    public TelemetryAttributes createAttributes(Map<String, Object> map) {
        Objects.requireNonNull(map, "'attributeMap' cannot be null.");
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Objects.requireNonNull(entry.getKey(), "'key' cannot be null.");
            Objects.requireNonNull(entry.getValue(), "'value' cannot be null.");
        }
        return d;
    }

    @Override // com.azure.core.util.metrics.Meter
    public DoubleHistogram createDoubleHistogram(String str, String str2, String str3) {
        Objects.requireNonNull(str, "'name' cannot be null.");
        Objects.requireNonNull(str2, "'description' cannot be null.");
        return b;
    }

    @Override // com.azure.core.util.metrics.Meter
    public LongCounter createLongCounter(String str, String str2, String str3) {
        Objects.requireNonNull(str, "'name' cannot be null.");
        Objects.requireNonNull(str2, "'description' cannot be null.");
        return c;
    }

    @Override // com.azure.core.util.metrics.Meter
    public LongCounter createLongUpDownCounter(String str, String str2, String str3) {
        Objects.requireNonNull(str, "'name' cannot be null.");
        Objects.requireNonNull(str2, "'description' cannot be null.");
        return c;
    }

    @Override // com.azure.core.util.metrics.Meter
    public boolean isEnabled() {
        return false;
    }

    @Override // com.azure.core.util.metrics.Meter, java.lang.AutoCloseable
    public void close() {
    }
}
