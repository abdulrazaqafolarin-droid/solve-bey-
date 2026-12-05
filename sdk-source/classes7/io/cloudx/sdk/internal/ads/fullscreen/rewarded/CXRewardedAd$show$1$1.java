package io.cloudx.sdk.internal.ads.fullscreen.rewarded;

import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXRewardedListener;
import io.cloudx.sdk.internal.UnloadedErrorCloudXAd;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CXRewardedAd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.rewarded.CXRewardedAd$show$1$1", f = "CXRewardedAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class CXRewardedAd$show$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CloudXAdFormat $adFormat;
    final /* synthetic */ CloudXError $error;
    final /* synthetic */ String $placement;
    int label;
    final /* synthetic */ CXRewardedAd this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CXRewardedAd$show$1$1(CXRewardedAd cXRewardedAd, CloudXAdFormat cloudXAdFormat, String str, CloudXError cloudXError, Continuation<? super CXRewardedAd$show$1$1> continuation) {
        super(2, continuation);
        this.this$0 = cXRewardedAd;
        this.$adFormat = cloudXAdFormat;
        this.$placement = str;
        this.$error = cloudXError;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CXRewardedAd$show$1$1(this.this$0, this.$adFormat, this.$placement, this.$error, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CloudXRewardedListener listener = this.this$0.getListener();
        if (listener != null) {
            listener.onAdDisplayFailed(new UnloadedErrorCloudXAd(this.$adFormat, this.this$0.com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID java.lang.String, this.$placement, null, null, 0.0d, 56, null), this.$error);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CXRewardedAd$show$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
