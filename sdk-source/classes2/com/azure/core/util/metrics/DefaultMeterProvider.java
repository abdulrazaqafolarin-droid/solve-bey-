package com.azure.core.util.metrics;

import com.azure.core.implementation.util.Providers;
import com.azure.core.util.MetricsOptions;
import com.azure.core.util.TelemetryAttributes;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class DefaultMeterProvider implements MeterProvider {
    public static final MeterProvider a = new DefaultMeterProvider();
    public static final MetricsOptions b = new MetricsOptions();
    public static final AutoCloseable c = new AutoCloseable() { // from class: com.azure.core.util.metrics.a
        @Override // java.lang.AutoCloseable
        public final void close() throws Exception {
            DefaultMeterProvider.f();
        }
    };
    public static final Providers<MeterProvider, Meter> d = new Providers<>(MeterProvider.class, null, "A request was made to load the default MeterProvider provider but one could not be found on the classpath. If you are using a dependency manager, consider including a dependency on azure-core-metrics-opentelemetry or enabling instrumentation package.");
    public static final LongGauge e = new LongGauge() { // from class: com.azure.core.util.metrics.DefaultMeterProvider.1
        @Override // com.azure.core.util.metrics.LongGauge
        public boolean isEnabled() {
            return false;
        }

        @Override // com.azure.core.util.metrics.LongGauge
        public AutoCloseable registerCallback(Supplier<Long> supplier, TelemetryAttributes telemetryAttributes) {
            return DefaultMeterProvider.c;
        }
    };

    public static MeterProvider d() {
        return a;
    }

    public static /* synthetic */ Meter e(String str, String str2, MetricsOptions metricsOptions, MeterProvider meterProvider) {
        return meterProvider.createMeter(str, str2, metricsOptions);
    }

    @Override // com.azure.core.util.metrics.MeterProvider
    public Meter createMeter(final String str, final String str2, final MetricsOptions metricsOptions) {
        Objects.requireNonNull(str, "'libraryName' cannot be null.");
        if (metricsOptions == null) {
            metricsOptions = b;
        }
        return d.create(new Function() { // from class: com.azure.core.util.metrics.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DefaultMeterProvider.e(str, str2, metricsOptions, (MeterProvider) obj);
            }
        }, NoopMeter.a, metricsOptions.getMeterProvider());
    }

    public static /* synthetic */ void f() throws Exception {
    }
}
