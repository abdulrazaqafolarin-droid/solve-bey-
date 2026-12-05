package io.cloudx.sdk.internal.ads.fullscreen.rewarded;

import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.CloudXError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: RewardedAdapterDelegate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.rewarded.RewardedAdapterDelegateImpl$createAdapterListener$1$onAdError$1", f = "RewardedAdapterDelegate.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE}, m = "invokeSuspend", n = {}, s = {})
public final class RewardedAdapterDelegateImpl$createAdapterListener$1$onAdError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CloudXError $error;
    int label;
    final /* synthetic */ RewardedAdapterDelegateImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardedAdapterDelegateImpl$createAdapterListener$1$onAdError$1(RewardedAdapterDelegateImpl rewardedAdapterDelegateImpl, CloudXError cloudXError, Continuation<? super RewardedAdapterDelegateImpl$createAdapterListener$1$onAdError$1> continuation) {
        super(2, continuation);
        this.this$0 = rewardedAdapterDelegateImpl;
        this.$error = cloudXError;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardedAdapterDelegateImpl$createAdapterListener$1$onAdError$1(this.this$0, this.$error, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow mutableSharedFlow = this.this$0._event;
            RewardedAdapterDelegateEvent.Error error = new RewardedAdapterDelegateEvent.Error(this.$error);
            this.label = 1;
            if (mutableSharedFlow.emit(error, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0._lastErrorEvent.setValue(this.$error);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RewardedAdapterDelegateImpl$createAdapterListener$1$onAdError$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
