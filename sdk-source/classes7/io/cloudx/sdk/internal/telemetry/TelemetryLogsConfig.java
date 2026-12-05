package io.cloudx.sdk.internal.telemetry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TelemetryLogsConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryLogsConfig;", "", "", "maxBufferSize", "", "flushIntervalSeconds", "<init>", "(IJ)V", "component1", "()I", "component2", "()J", "copy", "(IJ)Lio/cloudx/sdk/internal/telemetry/TelemetryLogsConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getMaxBufferSize", "b", "J", "getFlushIntervalSeconds", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TelemetryLogsConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int maxBufferSize;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long flushIntervalSeconds;

    public TelemetryLogsConfig() {
        this(0, 0L, 3, null);
    }

    public static /* synthetic */ TelemetryLogsConfig copy$default(TelemetryLogsConfig telemetryLogsConfig, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = telemetryLogsConfig.maxBufferSize;
        }
        if ((i2 & 2) != 0) {
            j = telemetryLogsConfig.flushIntervalSeconds;
        }
        return telemetryLogsConfig.copy(i, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxBufferSize() {
        return this.maxBufferSize;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getFlushIntervalSeconds() {
        return this.flushIntervalSeconds;
    }

    @NotNull
    public final TelemetryLogsConfig copy(int maxBufferSize, long flushIntervalSeconds) {
        return new TelemetryLogsConfig(maxBufferSize, flushIntervalSeconds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryLogsConfig)) {
            return false;
        }
        TelemetryLogsConfig telemetryLogsConfig = (TelemetryLogsConfig) other;
        return this.maxBufferSize == telemetryLogsConfig.maxBufferSize && this.flushIntervalSeconds == telemetryLogsConfig.flushIntervalSeconds;
    }

    public final long getFlushIntervalSeconds() {
        return this.flushIntervalSeconds;
    }

    public final int getMaxBufferSize() {
        return this.maxBufferSize;
    }

    public int hashCode() {
        return (Integer.hashCode(this.maxBufferSize) * 31) + Long.hashCode(this.flushIntervalSeconds);
    }

    @NotNull
    public String toString() {
        return "TelemetryLogsConfig(maxBufferSize=" + this.maxBufferSize + ", flushIntervalSeconds=" + this.flushIntervalSeconds + ')';
    }

    public TelemetryLogsConfig(int i, long j) {
        this.maxBufferSize = i;
        this.flushIntervalSeconds = j;
    }

    public /* synthetic */ TelemetryLogsConfig(int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 300 : i, (i2 & 2) != 0 ? 10L : j);
    }
}
