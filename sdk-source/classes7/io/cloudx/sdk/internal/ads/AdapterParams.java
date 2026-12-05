package io.cloudx.sdk.internal.ads;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.internal.bid.Bid;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdapterParams.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010\rR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010\r¨\u0006+"}, d2 = {"Lio/cloudx/sdk/internal/ads/AdapterParams;", "", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "Lio/cloudx/sdk/internal/bid/Bid;", "bid", "", "revenue", "auctionId", "auctionTelemetryPayload", "<init>", "(Ljava/lang/String;Lio/cloudx/sdk/internal/bid/Bid;DLjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lio/cloudx/sdk/internal/bid/Bid;", "component3", "()D", "component4", "component5", "copy", "(Ljava/lang/String;Lio/cloudx/sdk/internal/bid/Bid;DLjava/lang/String;Ljava/lang/String;)Lio/cloudx/sdk/internal/ads/AdapterParams;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAdUnitId", "b", "Lio/cloudx/sdk/internal/bid/Bid;", "getBid", "c", "D", "getRevenue", "d", "getAuctionId", "e", "getAuctionTelemetryPayload", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AdapterParams {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bid bid;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final double revenue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String auctionId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String auctionTelemetryPayload;

    public AdapterParams(@NotNull String adUnitId, @NotNull Bid bid, double d, @NotNull String auctionId, @NotNull String auctionTelemetryPayload) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
        this.adUnitId = adUnitId;
        this.bid = bid;
        this.revenue = d;
        this.auctionId = auctionId;
        this.auctionTelemetryPayload = auctionTelemetryPayload;
    }

    public static /* synthetic */ AdapterParams copy$default(AdapterParams adapterParams, String str, Bid bid, double d, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = adapterParams.adUnitId;
        }
        if ((i & 2) != 0) {
            bid = adapterParams.bid;
        }
        Bid bid2 = bid;
        if ((i & 4) != 0) {
            d = adapterParams.revenue;
        }
        double d3 = d;
        if ((i & 8) != 0) {
            str2 = adapterParams.auctionId;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            str3 = adapterParams.auctionTelemetryPayload;
        }
        return adapterParams.copy(str, bid2, d3, str4, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Bid getBid() {
        return this.bid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getRevenue() {
        return this.revenue;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAuctionId() {
        return this.auctionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAuctionTelemetryPayload() {
        return this.auctionTelemetryPayload;
    }

    @NotNull
    public final AdapterParams copy(@NotNull String adUnitId, @NotNull Bid bid, double revenue, @NotNull String auctionId, @NotNull String auctionTelemetryPayload) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
        return new AdapterParams(adUnitId, bid, revenue, auctionId, auctionTelemetryPayload);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdapterParams)) {
            return false;
        }
        AdapterParams adapterParams = (AdapterParams) other;
        return Intrinsics.areEqual(this.adUnitId, adapterParams.adUnitId) && Intrinsics.areEqual(this.bid, adapterParams.bid) && Double.compare(this.revenue, adapterParams.revenue) == 0 && Intrinsics.areEqual(this.auctionId, adapterParams.auctionId) && Intrinsics.areEqual(this.auctionTelemetryPayload, adapterParams.auctionTelemetryPayload);
    }

    @NotNull
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    public final String getAuctionId() {
        return this.auctionId;
    }

    @NotNull
    public final String getAuctionTelemetryPayload() {
        return this.auctionTelemetryPayload;
    }

    @NotNull
    public final Bid getBid() {
        return this.bid;
    }

    public final double getRevenue() {
        return this.revenue;
    }

    public int hashCode() {
        return (((((((this.adUnitId.hashCode() * 31) + this.bid.hashCode()) * 31) + Double.hashCode(this.revenue)) * 31) + this.auctionId.hashCode()) * 31) + this.auctionTelemetryPayload.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdapterParams(adUnitId=" + this.adUnitId + ", bid=" + this.bid + ", revenue=" + this.revenue + ", auctionId=" + this.auctionId + ", auctionTelemetryPayload=" + this.auctionTelemetryPayload + ')';
    }
}
