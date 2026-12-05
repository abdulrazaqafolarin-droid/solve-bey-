package io.cloudx.sdk.internal.ads.nativead;

import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.CloudXNativeAdListener;
import io.cloudx.sdk.CloudXNativeAdView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: CXNativeAdLoader.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.nativead.CXNativeAdLoader$loadInternal$3", f = "CXNativeAdLoader.kt", i = {}, l = {Sdk.SDKError.Reason.AD_ALREADY_FAILED_VALUE}, m = "invokeSuspend", n = {}, s = {})
public final class CXNativeAdLoader$loadInternal$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CloudXNativeAdView $adView;
    int label;
    final /* synthetic */ CXNativeAdLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CXNativeAdLoader$loadInternal$3(CXNativeAdLoader cXNativeAdLoader, CloudXNativeAdView cloudXNativeAdView, Continuation<? super CXNativeAdLoader$loadInternal$3> continuation) {
        super(2, continuation);
        this.this$0 = cXNativeAdLoader;
        this.$adView = cloudXNativeAdView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CXNativeAdLoader$loadInternal$3(this.this$0, this.$adView, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Job job = this.this$0.initJob;
            this.label = 1;
            if (job.join(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (this.this$0.isDestroyed) {
            return Unit.INSTANCE;
        }
        CloudXError cloudXError = this.this$0.adUnitError;
        if (cloudXError != null) {
            CXNativeAdLoader cXNativeAdLoader = this.this$0;
            CloudXNativeAdListener nativeAdListener = cXNativeAdLoader.getNativeAdListener();
            if (nativeAdListener != null) {
                nativeAdListener.onNativeAdLoadFailed(cXNativeAdLoader.com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID java.lang.String, cloudXError);
            }
            return Unit.INSTANCE;
        }
        NativeManager nativeManager = this.this$0.nativeManager;
        if (nativeManager != null) {
            nativeManager.load(this.$adView);
        } else {
            CloudXError cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getINTERNAL_ERROR(), "NativeManager unavailable after initialization", null, 2, null);
            CloudXLogger.DefaultImpls.e$default(this.this$0.logger, cloudXError$default.getFormattedMessage(), null, 2, null);
            CloudXNativeAdListener nativeAdListener2 = this.this$0.getNativeAdListener();
            if (nativeAdListener2 != null) {
                nativeAdListener2.onNativeAdLoadFailed(this.this$0.com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID java.lang.String, cloudXError$default);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CXNativeAdLoader$loadInternal$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
