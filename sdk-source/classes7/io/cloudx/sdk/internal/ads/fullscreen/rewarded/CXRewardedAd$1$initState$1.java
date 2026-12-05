package io.cloudx.sdk.internal.ads.fullscreen.rewarded;

import io.cloudx.sdk.internal.initialization.InitializationState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: CXRewardedAd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lio/cloudx/sdk/internal/initialization/InitializationState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.rewarded.CXRewardedAd$1$initState$1", f = "CXRewardedAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class CXRewardedAd$1$initState$1 extends SuspendLambda implements Function2<InitializationState, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    int label;

    public CXRewardedAd$1$initState$1(Continuation<? super CXRewardedAd$1$initState$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(InitializationState initializationState, Continuation<? super Boolean> continuation) {
        return ((CXRewardedAd$1$initState$1) create(initializationState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CXRewardedAd$1$initState$1 cXRewardedAd$1$initState$1 = new CXRewardedAd$1$initState$1(continuation);
        cXRewardedAd$1$initState$1.L$0 = obj;
        return cXRewardedAd$1$initState$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(((InitializationState) this.L$0) instanceof InitializationState.Initialized);
    }
}
