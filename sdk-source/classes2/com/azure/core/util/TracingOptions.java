package com.azure.core.util;

import com.azure.core.implementation.ImplUtils;
import com.azure.core.util.tracing.TracerProvider;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class TracingOptions {
    public static final ConfigurationProperty<Boolean> d = ConfigurationPropertyBuilder.ofBoolean("tracing.disabled").environmentVariableName(Configuration.PROPERTY_AZURE_TRACING_DISABLED).shared(true).defaultValue(Boolean.FALSE).build();
    public static final ConfigurationProperty<String> e = ConfigurationPropertyBuilder.ofString("tracing.provider.implementation").environmentVariableName(Configuration.PROPERTY_AZURE_TRACING_IMPLEMENTATION).shared(true).build();
    public static final Configuration f = Configuration.getGlobalConfiguration();
    public final Class<? extends TracerProvider> a;
    public Set<String> b;
    public boolean c;

    public TracingOptions() {
        this(f);
    }

    public static TracingOptions fromConfiguration(Configuration configuration) {
        return new TracingOptions(configuration);
    }

    public Set<String> getAllowedTracingQueryParamNames() {
        return this.b;
    }

    public Class<? extends TracerProvider> getTracerProvider() {
        return this.a;
    }

    public boolean isEnabled() {
        return this.c;
    }

    public TracingOptions setAllowedTracingQueryParamNames(Set<String> set) {
        this.b = set;
        return this;
    }

    public TracingOptions setEnabled(boolean z) {
        this.c = z;
        return this;
    }

    public TracingOptions(Class<? extends TracerProvider> cls) {
        this.a = cls;
        this.c = !((Boolean) f.get(d)).booleanValue();
    }

    public TracingOptions(Configuration configuration) {
        this.c = !((Boolean) configuration.get(d)).booleanValue();
        String str = (String) configuration.get(e);
        this.a = str != null ? ImplUtils.getClassByName(str) : null;
    }
}
