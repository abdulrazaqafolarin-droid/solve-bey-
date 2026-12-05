package io.cloudx.sdk.internal.ads;

import io.cloudx.sdk.internal.bid.Bid;
import io.cloudx.sdk.internal.bid.BidRequestProvider;
import io.cloudx.sdk.internal.bid.BidResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: AuctionCoordinator.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "T", "Lio/cloudx/sdk/internal/ads/CXAdapterDelegate;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.AuctionCoordinator$toAuctionResponse$rankedBids$2$1", f = "AuctionCoordinator.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
public final class AuctionCoordinator$toAuctionResponse$rankedBids$2$1<T> extends SuspendLambda implements Function1<Continuation<? super T>, Object> {
    final /* synthetic */ String $auctionId;
    final /* synthetic */ Bid $bid;
    final /* synthetic */ BidRequestProvider.Params $bidRequestParams;
    final /* synthetic */ Function2<AdapterParams, Continuation<? super T>, Object> $createAdapter;
    final /* synthetic */ BidResponse $this_toAuctionResponse;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AuctionCoordinator$toAuctionResponse$rankedBids$2$1(Function2<? super AdapterParams, ? super Continuation<? super T>, ? extends Object> function2, BidRequestProvider.Params params, Bid bid, String str, BidResponse bidResponse, Continuation<? super AuctionCoordinator$toAuctionResponse$rankedBids$2$1> continuation) {
        super(1, continuation);
        this.$createAdapter = function2;
        this.$bidRequestParams = params;
        this.$bid = bid;
        this.$auctionId = str;
        this.$this_toAuctionResponse = bidResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AuctionCoordinator$toAuctionResponse$rankedBids$2$1(this.$createAdapter, this.$bidRequestParams, this.$bid, this.$auctionId, this.$this_toAuctionResponse, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function2<AdapterParams, Continuation<? super T>, Object> function2 = this.$createAdapter;
            String adUnitId = this.$bidRequestParams.getAdUnitId();
            Bid bid = this.$bid;
            AdapterParams adapterParams = new AdapterParams(adUnitId, bid, bid.getRevenue(), this.$auctionId, this.$this_toAuctionResponse.getAuctionTelemetryPayload());
            this.label = 1;
            obj = function2.invoke(adapterParams, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super T> continuation) {
        return ((AuctionCoordinator$toAuctionResponse$rankedBids$2$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
