package io.cloudx.sdk.internal.telemetry;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TelemetryMetricsConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001c\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JD\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0013R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0015¨\u0006+"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsConfig;", "", "", "sendIntervalSeconds", "", "maxQueueSize", "", "sampleRate", "", "", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetricConfig;", "metrics", "<init>", "(JIDLjava/util/Map;)V", "component1", "()J", "component2", "()I", "component3", "()D", "component4", "()Ljava/util/Map;", "copy", "(JIDLjava/util/Map;)Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsConfig;", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getSendIntervalSeconds", "b", "I", "getMaxQueueSize", "c", "D", "getSampleRate", "d", "Ljava/util/Map;", "getMetrics", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TelemetryMetricsConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long sendIntervalSeconds;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int maxQueueSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final double sampleRate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, TelemetryMetricConfig> metrics;

    public TelemetryMetricsConfig() {
        this(0L, 0, 0.0d, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TelemetryMetricsConfig copy$default(TelemetryMetricsConfig telemetryMetricsConfig, long j, int i, double d, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = telemetryMetricsConfig.sendIntervalSeconds;
        }
        long j2 = j;
        if ((i2 & 2) != 0) {
            i = telemetryMetricsConfig.maxQueueSize;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            d = telemetryMetricsConfig.sampleRate;
        }
        double d3 = d;
        if ((i2 & 8) != 0) {
            map = telemetryMetricsConfig.metrics;
        }
        return telemetryMetricsConfig.copy(j2, i3, d3, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getSendIntervalSeconds() {
        return this.sendIntervalSeconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxQueueSize() {
        return this.maxQueueSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getSampleRate() {
        return this.sampleRate;
    }

    @NotNull
    public final Map<String, TelemetryMetricConfig> component4() {
        return this.metrics;
    }

    @NotNull
    public final TelemetryMetricsConfig copy(long sendIntervalSeconds, int maxQueueSize, double sampleRate, @NotNull Map<String, TelemetryMetricConfig> metrics) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        return new TelemetryMetricsConfig(sendIntervalSeconds, maxQueueSize, sampleRate, metrics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryMetricsConfig)) {
            return false;
        }
        TelemetryMetricsConfig telemetryMetricsConfig = (TelemetryMetricsConfig) other;
        return this.sendIntervalSeconds == telemetryMetricsConfig.sendIntervalSeconds && this.maxQueueSize == telemetryMetricsConfig.maxQueueSize && Double.compare(this.sampleRate, telemetryMetricsConfig.sampleRate) == 0 && Intrinsics.areEqual(this.metrics, telemetryMetricsConfig.metrics);
    }

    public final int getMaxQueueSize() {
        return this.maxQueueSize;
    }

    @NotNull
    public final Map<String, TelemetryMetricConfig> getMetrics() {
        return this.metrics;
    }

    public final double getSampleRate() {
        return this.sampleRate;
    }

    public final long getSendIntervalSeconds() {
        return this.sendIntervalSeconds;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.sendIntervalSeconds) * 31) + Integer.hashCode(this.maxQueueSize)) * 31) + Double.hashCode(this.sampleRate)) * 31) + this.metrics.hashCode();
    }

    @NotNull
    public String toString() {
        return "TelemetryMetricsConfig(sendIntervalSeconds=" + this.sendIntervalSeconds + ", maxQueueSize=" + this.maxQueueSize + ", sampleRate=" + this.sampleRate + ", metrics=" + this.metrics + ')';
    }

    public TelemetryMetricsConfig(long j, int i, double d, @NotNull Map<String, TelemetryMetricConfig> metrics) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        this.sendIntervalSeconds = j;
        this.maxQueueSize = i;
        this.sampleRate = d;
        this.metrics = metrics;
    }

    public /* synthetic */ TelemetryMetricsConfig(long j, int i, double d, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 60L : j, (i2 & 2) != 0 ? 300 : i, (i2 & 4) != 0 ? 1.0d : d, (i2 & 8) != 0 ? MapsKt.emptyMap() : map);
    }
}
