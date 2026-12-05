package io.cloudx.sdk.internal.bid;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BidResponse.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005HÆ\u0003JN\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\tHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006#"}, d2 = {"Lio/cloudx/sdk/internal/bid/BidResponse;", "", "auctionId", "", "seatBids", "", "Lio/cloudx/sdk/internal/bid/SeatBid;", "auctionTelemetryPayload", "nbr", "", "seatNonBids", "Lio/cloudx/sdk/internal/bid/SeatNonBid;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)V", "getAuctionId", "()Ljava/lang/String;", "getSeatBids", "()Ljava/util/List;", "getAuctionTelemetryPayload", "getNbr", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSeatNonBids", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)Lio/cloudx/sdk/internal/bid/BidResponse;", "equals", "", "other", "hashCode", "toString", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BidResponse {

    @NotNull
    private final String auctionId;

    @NotNull
    private final String auctionTelemetryPayload;

    @Nullable
    private final Integer nbr;

    @NotNull
    private final List<SeatBid> seatBids;

    @NotNull
    private final List<SeatNonBid> seatNonBids;

    public BidResponse(@NotNull String auctionId, @NotNull List<SeatBid> seatBids, @NotNull String auctionTelemetryPayload, @Nullable Integer num, @NotNull List<SeatNonBid> seatNonBids) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(seatBids, "seatBids");
        Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
        Intrinsics.checkNotNullParameter(seatNonBids, "seatNonBids");
        this.auctionId = auctionId;
        this.seatBids = seatBids;
        this.auctionTelemetryPayload = auctionTelemetryPayload;
        this.nbr = num;
        this.seatNonBids = seatNonBids;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BidResponse copy$default(BidResponse bidResponse, String str, List list, String str2, Integer num, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bidResponse.auctionId;
        }
        if ((i & 2) != 0) {
            list = bidResponse.seatBids;
        }
        List list3 = list;
        if ((i & 4) != 0) {
            str2 = bidResponse.auctionTelemetryPayload;
        }
        String str3 = str2;
        if ((i & 8) != 0) {
            num = bidResponse.nbr;
        }
        Integer num2 = num;
        if ((i & 16) != 0) {
            list2 = bidResponse.seatNonBids;
        }
        return bidResponse.copy(str, list3, str3, num2, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuctionId() {
        return this.auctionId;
    }

    @NotNull
    public final List<SeatBid> component2() {
        return this.seatBids;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuctionTelemetryPayload() {
        return this.auctionTelemetryPayload;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getNbr() {
        return this.nbr;
    }

    @NotNull
    public final List<SeatNonBid> component5() {
        return this.seatNonBids;
    }

    @NotNull
    public final BidResponse copy(@NotNull String auctionId, @NotNull List<SeatBid> seatBids, @NotNull String auctionTelemetryPayload, @Nullable Integer nbr, @NotNull List<SeatNonBid> seatNonBids) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(seatBids, "seatBids");
        Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
        Intrinsics.checkNotNullParameter(seatNonBids, "seatNonBids");
        return new BidResponse(auctionId, seatBids, auctionTelemetryPayload, nbr, seatNonBids);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BidResponse)) {
            return false;
        }
        BidResponse bidResponse = (BidResponse) other;
        return Intrinsics.areEqual(this.auctionId, bidResponse.auctionId) && Intrinsics.areEqual(this.seatBids, bidResponse.seatBids) && Intrinsics.areEqual(this.auctionTelemetryPayload, bidResponse.auctionTelemetryPayload) && Intrinsics.areEqual(this.nbr, bidResponse.nbr) && Intrinsics.areEqual(this.seatNonBids, bidResponse.seatNonBids);
    }

    @NotNull
    public final String getAuctionId() {
        return this.auctionId;
    }

    @NotNull
    public final String getAuctionTelemetryPayload() {
        return this.auctionTelemetryPayload;
    }

    @Nullable
    public final Integer getNbr() {
        return this.nbr;
    }

    @NotNull
    public final List<SeatBid> getSeatBids() {
        return this.seatBids;
    }

    @NotNull
    public final List<SeatNonBid> getSeatNonBids() {
        return this.seatNonBids;
    }

    public int hashCode() {
        int iHashCode = ((((this.auctionId.hashCode() * 31) + this.seatBids.hashCode()) * 31) + this.auctionTelemetryPayload.hashCode()) * 31;
        Integer num = this.nbr;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.seatNonBids.hashCode();
    }

    @NotNull
    public String toString() {
        return "BidResponse(auctionId=" + this.auctionId + ", seatBids=" + this.seatBids + ", auctionTelemetryPayload=" + this.auctionTelemetryPayload + ", nbr=" + this.nbr + ", seatNonBids=" + this.seatNonBids + ')';
    }

    public /* synthetic */ BidResponse(String str, List list, String str2, Integer num, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? null : num, (i & 16) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
