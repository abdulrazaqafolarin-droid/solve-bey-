package reactor.util;

import io.micrometer.core.instrument.MeterRegistry;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public class Metrics {
    public static final boolean a;

    public static class MicrometerConfiguration {
        public static MeterRegistry a = io.micrometer.core.instrument.Metrics.globalRegistry;

        public static MeterRegistry getRegistry() {
            return a;
        }

        public static MeterRegistry useRegistry(MeterRegistry meterRegistry) {
            MeterRegistry meterRegistry2 = a;
            a = meterRegistry;
            return meterRegistry2;
        }
    }

    static {
        boolean z;
        try {
            io.micrometer.core.instrument.Metrics.globalRegistry.getRegistries();
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        a = z;
    }

    public static final boolean isInstrumentationAvailable() {
        return a;
    }
}
