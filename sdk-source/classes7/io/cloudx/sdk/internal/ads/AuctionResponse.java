package io.cloudx.sdk.internal.ads;

import io.cloudx.sdk.internal.ads.CXAdapterDelegate;
import io.cloudx.sdk.internal.bid.BidResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AuctionResponse.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B-\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J@\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR#\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0010R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0012¨\u0006&"}, d2 = {"Lio/cloudx/sdk/internal/ads/AuctionResponse;", "Lio/cloudx/sdk/internal/ads/CXAdapterDelegate;", "T", "", "", "Lio/cloudx/sdk/internal/ads/RankedBid;", "rankedBids", "", "auctionId", "Lio/cloudx/sdk/internal/bid/BidResponse;", "bidResponse", "<init>", "(Ljava/util/List;Ljava/lang/String;Lio/cloudx/sdk/internal/bid/BidResponse;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "()Lio/cloudx/sdk/internal/bid/BidResponse;", "copy", "(Ljava/util/List;Ljava/lang/String;Lio/cloudx/sdk/internal/bid/BidResponse;)Lio/cloudx/sdk/internal/ads/AuctionResponse;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getRankedBids", "b", "Ljava/lang/String;", "getAuctionId", "c", "Lio/cloudx/sdk/internal/bid/BidResponse;", "getBidResponse", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AuctionResponse<T extends CXAdapterDelegate> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<RankedBid<T>> rankedBids;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String auctionId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final BidResponse bidResponse;

    public AuctionResponse(@NotNull List<RankedBid<T>> rankedBids, @NotNull String auctionId, @NotNull BidResponse bidResponse) {
        Intrinsics.checkNotNullParameter(rankedBids, "rankedBids");
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(bidResponse, "bidResponse");
        this.rankedBids = rankedBids;
        this.auctionId = auctionId;
        this.bidResponse = bidResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AuctionResponse copy$default(AuctionResponse auctionResponse, List list, String str, BidResponse bidResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            list = auctionResponse.rankedBids;
        }
        if ((i & 2) != 0) {
            str = auctionResponse.auctionId;
        }
        if ((i & 4) != 0) {
            bidResponse = auctionResponse.bidResponse;
        }
        return auctionResponse.copy(list, str, bidResponse);
    }

    @NotNull
    public final List<RankedBid<T>> component1() {
        return this.rankedBids;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAuctionId() {
        return this.auctionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BidResponse getBidResponse() {
        return this.bidResponse;
    }

    @NotNull
    public final AuctionResponse<T> copy(@NotNull List<RankedBid<T>> rankedBids, @NotNull String auctionId, @NotNull BidResponse bidResponse) {
        Intrinsics.checkNotNullParameter(rankedBids, "rankedBids");
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(bidResponse, "bidResponse");
        return new AuctionResponse<>(rankedBids, auctionId, bidResponse);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuctionResponse)) {
            return false;
        }
        AuctionResponse auctionResponse = (AuctionResponse) other;
        return Intrinsics.areEqual(this.rankedBids, auctionResponse.rankedBids) && Intrinsics.areEqual(this.auctionId, auctionResponse.auctionId) && Intrinsics.areEqual(this.bidResponse, auctionResponse.bidResponse);
    }

    @NotNull
    public final String getAuctionId() {
        return this.auctionId;
    }

    @NotNull
    public final BidResponse getBidResponse() {
        return this.bidResponse;
    }

    @NotNull
    public final List<RankedBid<T>> getRankedBids() {
        return this.rankedBids;
    }

    public int hashCode() {
        return (((this.rankedBids.hashCode() * 31) + this.auctionId.hashCode()) * 31) + this.bidResponse.hashCode();
    }

    @NotNull
    public String toString() {
        return "AuctionResponse(rankedBids=" + this.rankedBids + ", auctionId=" + this.auctionId + ", bidResponse=" + this.bidResponse + ')';
    }

    public /* synthetic */ AuctionResponse(List list, String str, BidResponse bidResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, (i & 4) != 0 ? new BidResponse(str, CollectionsKt.emptyList(), null, null, null, 28, null) : bidResponse);
    }
}
