package io.cloudx.sdk.internal.bid;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: JsonToBidResponse.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lio/cloudx/sdk/internal/bid/NonBidInfo;", "", "", "nbr", "", "Lio/cloudx/sdk/internal/bid/SeatNonBid;", "seatNonBids", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "b", "Ljava/util/List;", "()Ljava/util/List;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class NonBidInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer nbr;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SeatNonBid> seatNonBids;

    public NonBidInfo(@Nullable Integer num, @NotNull List<SeatNonBid> seatNonBids) {
        Intrinsics.checkNotNullParameter(seatNonBids, "seatNonBids");
        this.nbr = num;
        this.seatNonBids = seatNonBids;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getNbr() {
        return this.nbr;
    }

    @NotNull
    public final List<SeatNonBid> b() {
        return this.seatNonBids;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NonBidInfo)) {
            return false;
        }
        NonBidInfo nonBidInfo = (NonBidInfo) other;
        return Intrinsics.areEqual(this.nbr, nonBidInfo.nbr) && Intrinsics.areEqual(this.seatNonBids, nonBidInfo.seatNonBids);
    }

    public int hashCode() {
        Integer num = this.nbr;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.seatNonBids.hashCode();
    }

    @NotNull
    public String toString() {
        return "NonBidInfo(nbr=" + this.nbr + ", seatNonBids=" + this.seatNonBids + ')';
    }
}
