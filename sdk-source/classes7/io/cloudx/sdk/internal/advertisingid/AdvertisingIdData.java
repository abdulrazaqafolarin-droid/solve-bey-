package io.cloudx.sdk.internal.advertisingid;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdvertisingIdData.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u001a"}, d2 = {"Lio/cloudx/sdk/internal/advertisingid/AdvertisingIdData;", "", "", "advertisingId", "", "isLimitAdTrackingEnabled", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lio/cloudx/sdk/internal/advertisingid/AdvertisingIdData;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAdvertisingId", "b", "Z", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AdvertisingIdData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String advertisingId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isLimitAdTrackingEnabled;

    public AdvertisingIdData(@NotNull String advertisingId, boolean z) {
        Intrinsics.checkNotNullParameter(advertisingId, "advertisingId");
        this.advertisingId = advertisingId;
        this.isLimitAdTrackingEnabled = z;
    }

    public static /* synthetic */ AdvertisingIdData copy$default(AdvertisingIdData advertisingIdData, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = advertisingIdData.advertisingId;
        }
        if ((i & 2) != 0) {
            z = advertisingIdData.isLimitAdTrackingEnabled;
        }
        return advertisingIdData.copy(str, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdvertisingId() {
        return this.advertisingId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsLimitAdTrackingEnabled() {
        return this.isLimitAdTrackingEnabled;
    }

    @NotNull
    public final AdvertisingIdData copy(@NotNull String advertisingId, boolean isLimitAdTrackingEnabled) {
        Intrinsics.checkNotNullParameter(advertisingId, "advertisingId");
        return new AdvertisingIdData(advertisingId, isLimitAdTrackingEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvertisingIdData)) {
            return false;
        }
        AdvertisingIdData advertisingIdData = (AdvertisingIdData) other;
        return Intrinsics.areEqual(this.advertisingId, advertisingIdData.advertisingId) && this.isLimitAdTrackingEnabled == advertisingIdData.isLimitAdTrackingEnabled;
    }

    @NotNull
    public final String getAdvertisingId() {
        return this.advertisingId;
    }

    public int hashCode() {
        return (this.advertisingId.hashCode() * 31) + Boolean.hashCode(this.isLimitAdTrackingEnabled);
    }

    public final boolean isLimitAdTrackingEnabled() {
        return this.isLimitAdTrackingEnabled;
    }

    @NotNull
    public String toString() {
        return "AdvertisingIdData(advertisingId=" + this.advertisingId + ", isLimitAdTrackingEnabled=" + this.isLimitAdTrackingEnabled + ')';
    }
}
