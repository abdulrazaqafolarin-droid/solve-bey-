package io.cloudx.sdk.internal.ads;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.internal.AdType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AuctionResult.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0011\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0011¨\u0006&"}, d2 = {"Lio/cloudx/sdk/internal/ads/AuctionResult;", "", "Lio/cloudx/sdk/internal/AdType;", "adType", "", "auctionId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", "filled", "<init>", "(Lio/cloudx/sdk/internal/AdType;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Lio/cloudx/sdk/internal/AdType;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Z", "copy", "(Lio/cloudx/sdk/internal/AdType;Ljava/lang/String;Ljava/lang/String;Z)Lio/cloudx/sdk/internal/ads/AuctionResult;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/internal/AdType;", "getAdType", "b", "Ljava/lang/String;", "getAuctionId", "c", "getAdUnitId", "d", "Z", "getFilled", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AuctionResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AdType adType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String auctionId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean filled;

    public AuctionResult(@NotNull AdType adType, @NotNull String auctionId, @NotNull String adUnitId, boolean z) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        this.adType = adType;
        this.auctionId = auctionId;
        this.adUnitId = adUnitId;
        this.filled = z;
    }

    public static /* synthetic */ AuctionResult copy$default(AuctionResult auctionResult, AdType adType, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            adType = auctionResult.adType;
        }
        if ((i & 2) != 0) {
            str = auctionResult.auctionId;
        }
        if ((i & 4) != 0) {
            str2 = auctionResult.adUnitId;
        }
        if ((i & 8) != 0) {
            z = auctionResult.filled;
        }
        return auctionResult.copy(adType, str, str2, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AdType getAdType() {
        return this.adType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAuctionId() {
        return this.auctionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getFilled() {
        return this.filled;
    }

    @NotNull
    public final AuctionResult copy(@NotNull AdType adType, @NotNull String auctionId, @NotNull String adUnitId, boolean filled) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        return new AuctionResult(adType, auctionId, adUnitId, filled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuctionResult)) {
            return false;
        }
        AuctionResult auctionResult = (AuctionResult) other;
        return Intrinsics.areEqual(this.adType, auctionResult.adType) && Intrinsics.areEqual(this.auctionId, auctionResult.auctionId) && Intrinsics.areEqual(this.adUnitId, auctionResult.adUnitId) && this.filled == auctionResult.filled;
    }

    @NotNull
    public final AdType getAdType() {
        return this.adType;
    }

    @NotNull
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    public final String getAuctionId() {
        return this.auctionId;
    }

    public final boolean getFilled() {
        return this.filled;
    }

    public int hashCode() {
        return (((((this.adType.hashCode() * 31) + this.auctionId.hashCode()) * 31) + this.adUnitId.hashCode()) * 31) + Boolean.hashCode(this.filled);
    }

    @NotNull
    public String toString() {
        return "AuctionResult(adType=" + this.adType + ", auctionId=" + this.auctionId + ", adUnitId=" + this.adUnitId + ", filled=" + this.filled + ')';
    }
}
