package com.azure.core.util.tracing;

import com.azure.core.implementation.util.Providers;
import com.azure.core.util.TracingOptions;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import java.util.Iterator;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class DefaultTracerProvider implements TracerProvider {
    public static final TracerProvider a = new DefaultTracerProvider();
    public static final ClientLogger b = new ClientLogger((Class<?>) DefaultTracerProvider.class);
    public static final TracingOptions c = new TracingOptions();
    public static final Providers<TracerProvider, Tracer> d = new Providers<>(TracerProvider.class, null, "A request was made to load the default TracerProvider provider but one could not be found on the classpath. If you are using a dependency manager, consider including a dependency on azure-core-tracing-opentelemetry or enabling instrumentation java agent.");
    public static final Tracer e = c();

    public static Tracer c() {
        Iterator it = ServiceLoader.load(Tracer.class, Tracer.class.getClassLoader()).iterator();
        if (!it.hasNext()) {
            return NoopTracer.a;
        }
        final Tracer tracer = (Tracer) it.next();
        b.log(LogLevel.INFORMATIONAL, new Supplier() { // from class: com.azure.core.util.tracing.a
            @Override // java.util.function.Supplier
            public final Object get() {
                return DefaultTracerProvider.e(tracer);
            }
        });
        return tracer;
    }

    public static TracerProvider d() {
        return a;
    }

    public static /* synthetic */ String e(Tracer tracer) {
        return "Found Tracer implementation on the classpath: " + tracer.getClass().getName();
    }

    public static /* synthetic */ Tracer f(String str, String str2, String str3, TracingOptions tracingOptions, TracerProvider tracerProvider) {
        return tracerProvider.createTracer(str, str2, str3, tracingOptions);
    }

    @Override // com.azure.core.util.tracing.TracerProvider
    public Tracer createTracer(final String str, final String str2, final String str3, final TracingOptions tracingOptions) {
        Objects.requireNonNull(str, "'libraryName' cannot be null.");
        if (tracingOptions == null) {
            tracingOptions = c;
        }
        return tracingOptions.isEnabled() ? d.create(new Function() { // from class: com.azure.core.util.tracing.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DefaultTracerProvider.f(str, str2, str3, tracingOptions, (TracerProvider) obj);
            }
        }, e, tracingOptions.getTracerProvider()) : NoopTracer.a;
    }
}
