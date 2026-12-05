package io.cloudx.sdk.internal.ads;

import io.cloudx.sdk.internal.ads.CXAdapterDelegate;
import io.cloudx.sdk.internal.bid.Bid;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AuctionResponse.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B-\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ@\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001e\b\u0002\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR-\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000e¨\u0006!"}, d2 = {"Lio/cloudx/sdk/internal/ads/RankedBid;", "Lio/cloudx/sdk/internal/ads/CXAdapterDelegate;", "T", "", "Lio/cloudx/sdk/internal/bid/Bid;", "bid", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "createAdapter", "<init>", "(Lio/cloudx/sdk/internal/bid/Bid;Lkotlin/jvm/functions/Function1;)V", "component1", "()Lio/cloudx/sdk/internal/bid/Bid;", "component2", "()Lkotlin/jvm/functions/Function1;", "copy", "(Lio/cloudx/sdk/internal/bid/Bid;Lkotlin/jvm/functions/Function1;)Lio/cloudx/sdk/internal/ads/RankedBid;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/internal/bid/Bid;", "getBid", "b", "Lkotlin/jvm/functions/Function1;", "getCreateAdapter", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RankedBid<T extends CXAdapterDelegate> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bid bid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Continuation<? super T>, Object> createAdapter;

    /* JADX WARN: Multi-variable type inference failed */
    public RankedBid(@NotNull Bid bid, @NotNull Function1<? super Continuation<? super T>, ? extends Object> createAdapter) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(createAdapter, "createAdapter");
        this.bid = bid;
        this.createAdapter = createAdapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RankedBid copy$default(RankedBid rankedBid, Bid bid, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            bid = rankedBid.bid;
        }
        if ((i & 2) != 0) {
            function1 = rankedBid.createAdapter;
        }
        return rankedBid.copy(bid, function1);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Bid getBid() {
        return this.bid;
    }

    @NotNull
    public final Function1<Continuation<? super T>, Object> component2() {
        return this.createAdapter;
    }

    @NotNull
    public final RankedBid<T> copy(@NotNull Bid bid, @NotNull Function1<? super Continuation<? super T>, ? extends Object> createAdapter) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(createAdapter, "createAdapter");
        return new RankedBid<>(bid, createAdapter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RankedBid)) {
            return false;
        }
        RankedBid rankedBid = (RankedBid) other;
        return Intrinsics.areEqual(this.bid, rankedBid.bid) && Intrinsics.areEqual(this.createAdapter, rankedBid.createAdapter);
    }

    @NotNull
    public final Bid getBid() {
        return this.bid;
    }

    @NotNull
    public final Function1<Continuation<? super T>, Object> getCreateAdapter() {
        return this.createAdapter;
    }

    public int hashCode() {
        return (this.bid.hashCode() * 31) + this.createAdapter.hashCode();
    }

    @NotNull
    public String toString() {
        return "RankedBid(bid=" + this.bid + ", createAdapter=" + this.createAdapter + ')';
    }
}
