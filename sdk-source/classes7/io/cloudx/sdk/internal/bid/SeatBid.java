package io.cloudx.sdk.internal.bid;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BidResponse.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lio/cloudx/sdk/internal/bid/SeatBid;", "", "", "Lio/cloudx/sdk/internal/bid/Bid;", "bids", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lio/cloudx/sdk/internal/bid/SeatBid;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getBids", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SeatBid {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Bid> bids;

    public SeatBid(@NotNull List<Bid> bids) {
        Intrinsics.checkNotNullParameter(bids, "bids");
        this.bids = bids;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SeatBid copy$default(SeatBid seatBid, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = seatBid.bids;
        }
        return seatBid.copy(list);
    }

    @NotNull
    public final List<Bid> component1() {
        return this.bids;
    }

    @NotNull
    public final SeatBid copy(@NotNull List<Bid> bids) {
        Intrinsics.checkNotNullParameter(bids, "bids");
        return new SeatBid(bids);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SeatBid) && Intrinsics.areEqual(this.bids, ((SeatBid) other).bids);
    }

    @NotNull
    public final List<Bid> getBids() {
        return this.bids;
    }

    public int hashCode() {
        return this.bids.hashCode();
    }

    @NotNull
    public String toString() {
        return "SeatBid(bids=" + this.bids + ')';
    }
}
