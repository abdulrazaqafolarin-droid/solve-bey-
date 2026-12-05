package com.azure.core.util;

import com.azure.core.implementation.ImplUtils;
import com.azure.core.util.metrics.MeterProvider;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class MetricsOptions {
    public static final ConfigurationProperty<Boolean> c = ConfigurationPropertyBuilder.ofBoolean("metrics.disabled").environmentVariableName(Configuration.PROPERTY_AZURE_METRICS_DISABLED).shared(true).defaultValue(Boolean.FALSE).build();
    public static final ConfigurationProperty<String> d = ConfigurationPropertyBuilder.ofString("metrics.provider.implementation").environmentVariableName(Configuration.PROPERTY_AZURE_METRICS_IMPLEMENTATION).shared(true).build();
    public static final Configuration e = Configuration.getGlobalConfiguration();
    public final Class<? extends MeterProvider> a;
    public boolean b;

    public MetricsOptions() {
        this(e);
    }

    public static MetricsOptions fromConfiguration(Configuration configuration) {
        ConfigurationProperty<Boolean> configurationProperty = c;
        return configuration.contains(configurationProperty) ? new MetricsOptions().setEnabled(!((Boolean) configuration.get(configurationProperty)).booleanValue()) : new MetricsOptions();
    }

    public Class<? extends MeterProvider> getMeterProvider() {
        return this.a;
    }

    public boolean isEnabled() {
        return this.b;
    }

    public MetricsOptions setEnabled(boolean z) {
        this.b = z;
        return this;
    }

    public MetricsOptions(Class<? extends MeterProvider> cls) {
        this.b = !((Boolean) e.get(c)).booleanValue();
        this.a = cls;
    }

    public MetricsOptions(Configuration configuration) {
        this.b = !((Boolean) configuration.get(c)).booleanValue();
        String str = (String) configuration.get(d);
        this.a = str != null ? ImplUtils.getClassByName(str) : null;
    }
}
