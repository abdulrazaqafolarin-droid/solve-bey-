package io.cloudx.sdk.internal.bid;

import android.content.Context;
import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.adapter.CloudXAdapterBidExtrasListener;
import io.cloudx.sdk.adapter.CloudXAdapterBidRequestExtrasProvider;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.adapter.AdapterParamsFactory;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.CXResultKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: BidRequestProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/util/CXResult;", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.bid.BidRequestProviderKt$awaitBidExtras$block$1", f = "BidRequestProvider.kt", i = {}, l = {698}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nBidRequestProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BidRequestProvider.kt\nio/cloudx/sdk/internal/bid/BidRequestProviderKt$awaitBidExtras$block$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,697:1\n426#2,11:698\n*S KotlinDebug\n*F\n+ 1 BidRequestProvider.kt\nio/cloudx/sdk/internal/bid/BidRequestProviderKt$awaitBidExtras$block$1\n*L\n377#1:698,11\n*E\n"})
public final class BidRequestProviderKt$awaitBidExtras$block$1 extends SuspendLambda implements Function1<Continuation<? super CXResult<? extends Map<String, ? extends String>>>, Object> {
    final /* synthetic */ CloudXAdFormat $adFormat;
    final /* synthetic */ Context $context;
    final /* synthetic */ AdNetwork $network;
    final /* synthetic */ CloudXAdapterBidRequestExtrasProvider $provider;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BidRequestProviderKt$awaitBidExtras$block$1(Context context, CloudXAdFormat cloudXAdFormat, AdNetwork adNetwork, CloudXAdapterBidRequestExtrasProvider cloudXAdapterBidRequestExtrasProvider, Continuation<? super BidRequestProviderKt$awaitBidExtras$block$1> continuation) {
        super(1, continuation);
        this.$context = context;
        this.$adFormat = cloudXAdFormat;
        this.$network = adNetwork;
        this.$provider = cloudXAdapterBidRequestExtrasProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BidRequestProviderKt$awaitBidExtras$block$1(this.$context, this.$adFormat, this.$network, this.$provider, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super CXResult<? extends Map<String, ? extends String>>> continuation) {
        return invoke2((Continuation<? super CXResult<? extends Map<String, String>>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            CloudXAdFormat cloudXAdFormat = this.$adFormat;
            AdNetwork adNetwork = this.$network;
            CloudXAdapterBidRequestExtrasProvider cloudXAdapterBidRequestExtrasProvider = this.$provider;
            this.L$0 = context;
            this.L$1 = cloudXAdFormat;
            this.L$2 = adNetwork;
            this.L$3 = cloudXAdapterBidRequestExtrasProvider;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            cloudXAdapterBidRequestExtrasProvider.provideExtras(AdapterParamsFactory.INSTANCE.createBidExtrasParams(context, cloudXAdFormat, new CloudXAdapterBidExtrasListener() { // from class: io.cloudx.sdk.internal.bid.BidRequestProviderKt$awaitBidExtras$block$1$1$params$1
                @Override // io.cloudx.sdk.adapter.CloudXAdapterBidExtrasListener
                public void onExtrasProvided(Map<String, String> extras) {
                    Intrinsics.checkNotNullParameter(extras, "extras");
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<CXResult<? extends Map<String, String>>> cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m282constructorimpl(CXResultKt.toSuccess(extras)));
                    }
                }

                @Override // io.cloudx.sdk.adapter.CloudXAdapterBidExtrasListener
                public void onExtrasProvisionFailed(CloudXError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<CXResult<? extends Map<String, String>>> cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m282constructorimpl(CXResultKt.toFailure(error)));
                    }
                }
            }, adNetwork + "BidRequestExtrasProvider"));
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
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

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super CXResult<? extends Map<String, String>>> continuation) {
        return ((BidRequestProviderKt$awaitBidExtras$block$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
