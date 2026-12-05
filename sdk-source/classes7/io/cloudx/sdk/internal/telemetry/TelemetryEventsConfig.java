package io.cloudx.sdk.internal.telemetry;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TelemetryEventsConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J>\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000eJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0012R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0014¨\u0006*"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryEventsConfig;", "", "", "maxRetries", "", "retryBaseDelaySeconds", "", "maxPendingStoreSizeBytes", "", "", "oncePerAuctionEvents", "<init>", "(IDJLjava/util/Set;)V", "component1", "()I", "component2", "()D", "component3", "()J", "component4", "()Ljava/util/Set;", "copy", "(IDJLjava/util/Set;)Lio/cloudx/sdk/internal/telemetry/TelemetryEventsConfig;", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getMaxRetries", "b", "D", "getRetryBaseDelaySeconds", "c", "J", "getMaxPendingStoreSizeBytes", "d", "Ljava/util/Set;", "getOncePerAuctionEvents", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TelemetryEventsConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int maxRetries;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final double retryBaseDelaySeconds;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long maxPendingStoreSizeBytes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Set<String> oncePerAuctionEvents;

    public TelemetryEventsConfig() {
        this(0, 0.0d, 0L, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TelemetryEventsConfig copy$default(TelemetryEventsConfig telemetryEventsConfig, int i, double d, long j, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = telemetryEventsConfig.maxRetries;
        }
        if ((i2 & 2) != 0) {
            d = telemetryEventsConfig.retryBaseDelaySeconds;
        }
        double d3 = d;
        if ((i2 & 4) != 0) {
            j = telemetryEventsConfig.maxPendingStoreSizeBytes;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            set = telemetryEventsConfig.oncePerAuctionEvents;
        }
        return telemetryEventsConfig.copy(i, d3, j2, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxRetries() {
        return this.maxRetries;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getRetryBaseDelaySeconds() {
        return this.retryBaseDelaySeconds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getMaxPendingStoreSizeBytes() {
        return this.maxPendingStoreSizeBytes;
    }

    @NotNull
    public final Set<String> component4() {
        return this.oncePerAuctionEvents;
    }

    @NotNull
    public final TelemetryEventsConfig copy(int maxRetries, double retryBaseDelaySeconds, long maxPendingStoreSizeBytes, @NotNull Set<String> oncePerAuctionEvents) {
        Intrinsics.checkNotNullParameter(oncePerAuctionEvents, "oncePerAuctionEvents");
        return new TelemetryEventsConfig(maxRetries, retryBaseDelaySeconds, maxPendingStoreSizeBytes, oncePerAuctionEvents);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryEventsConfig)) {
            return false;
        }
        TelemetryEventsConfig telemetryEventsConfig = (TelemetryEventsConfig) other;
        return this.maxRetries == telemetryEventsConfig.maxRetries && Double.compare(this.retryBaseDelaySeconds, telemetryEventsConfig.retryBaseDelaySeconds) == 0 && this.maxPendingStoreSizeBytes == telemetryEventsConfig.maxPendingStoreSizeBytes && Intrinsics.areEqual(this.oncePerAuctionEvents, telemetryEventsConfig.oncePerAuctionEvents);
    }

    public final long getMaxPendingStoreSizeBytes() {
        return this.maxPendingStoreSizeBytes;
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    @NotNull
    public final Set<String> getOncePerAuctionEvents() {
        return this.oncePerAuctionEvents;
    }

    public final double getRetryBaseDelaySeconds() {
        return this.retryBaseDelaySeconds;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.maxRetries) * 31) + Double.hashCode(this.retryBaseDelaySeconds)) * 31) + Long.hashCode(this.maxPendingStoreSizeBytes)) * 31) + this.oncePerAuctionEvents.hashCode();
    }

    @NotNull
    public String toString() {
        return "TelemetryEventsConfig(maxRetries=" + this.maxRetries + ", retryBaseDelaySeconds=" + this.retryBaseDelaySeconds + ", maxPendingStoreSizeBytes=" + this.maxPendingStoreSizeBytes + ", oncePerAuctionEvents=" + this.oncePerAuctionEvents + ')';
    }

    public TelemetryEventsConfig(int i, double d, long j, @NotNull Set<String> oncePerAuctionEvents) {
        Intrinsics.checkNotNullParameter(oncePerAuctionEvents, "oncePerAuctionEvents");
        this.maxRetries = i;
        this.retryBaseDelaySeconds = d;
        this.maxPendingStoreSizeBytes = j;
        this.oncePerAuctionEvents = oncePerAuctionEvents;
    }

    public /* synthetic */ TelemetryEventsConfig(int i, double d, long j, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 3 : i, (i2 & 2) != 0 ? 1.0d : d, (i2 & 4) != 0 ? 5242880L : j, (i2 & 8) != 0 ? SetsKt.emptySet() : set);
    }
}
