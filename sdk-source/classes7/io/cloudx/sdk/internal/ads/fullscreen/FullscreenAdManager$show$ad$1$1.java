package io.cloudx.sdk.internal.ads.fullscreen;

import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXFullscreenAdListener;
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

/* JADX INFO: compiled from: FullscreenAdManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager$show$ad$1$1", f = "FullscreenAdManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class FullscreenAdManager$show$ad$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $placement;
    final /* synthetic */ FullscreenAdManager<Delegate, DelegateEvent> $this_run;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullscreenAdManager$show$ad$1$1(FullscreenAdManager<Delegate, DelegateEvent> fullscreenAdManager, String str, Continuation<? super FullscreenAdManager$show$ad$1$1> continuation) {
        super(2, continuation);
        this.$this_run = fullscreenAdManager;
        this.$placement = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FullscreenAdManager$show$ad$1$1(this.$this_run, this.$placement, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CloudXFullscreenAdListener listener = this.$this_run.getListener();
        if (listener != null) {
            listener.onAdDisplayFailed(new UnloadedErrorCloudXAd(this.$this_run.adFormat, this.$this_run.com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID java.lang.String, this.$placement, null, null, 0.0d, 56, null), CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getAD_NOT_READY(), null, null, 3, null));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FullscreenAdManager$show$ad$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
