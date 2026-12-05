package io.cloudx.sdk.internal.telemetry;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TelemetryMetricsConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetricConfig;", "", "", "sampleRate", "<init>", "(D)V", "component1", "()D", "copy", "(D)Lio/cloudx/sdk/internal/telemetry/TelemetryMetricConfig;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "D", "getSampleRate", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TelemetryMetricConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final double sampleRate;

    public TelemetryMetricConfig(double d) {
        this.sampleRate = d;
    }

    public static /* synthetic */ TelemetryMetricConfig copy$default(TelemetryMetricConfig telemetryMetricConfig, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = telemetryMetricConfig.sampleRate;
        }
        return telemetryMetricConfig.copy(d);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getSampleRate() {
        return this.sampleRate;
    }

    @NotNull
    public final TelemetryMetricConfig copy(double sampleRate) {
        return new TelemetryMetricConfig(sampleRate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TelemetryMetricConfig) && Double.compare(this.sampleRate, ((TelemetryMetricConfig) other).sampleRate) == 0;
    }

    public final double getSampleRate() {
        return this.sampleRate;
    }

    public int hashCode() {
        return Double.hashCode(this.sampleRate);
    }

    @NotNull
    public String toString() {
        return "TelemetryMetricConfig(sampleRate=" + this.sampleRate + ')';
    }
}
