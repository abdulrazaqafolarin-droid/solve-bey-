package io.cloudx.sdk.internal.ads.nativead;

import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.CloudXNativeAdListener;
import io.cloudx.sdk.internal.CXAdKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: NativeManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.nativead.NativeManager$resumeExpirationTimer$1", f = "NativeManager.kt", i = {}, l = {357}, m = "invokeSuspend", n = {}, s = {})
public final class NativeManager$resumeExpirationTimer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NativeAdapterDelegate $delegate;
    final /* synthetic */ long $remaining;
    int label;
    final /* synthetic */ NativeManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeManager$resumeExpirationTimer$1(long j, NativeManager nativeManager, NativeAdapterDelegate nativeAdapterDelegate, Continuation<? super NativeManager$resumeExpirationTimer$1> continuation) {
        super(2, continuation);
        this.$remaining = j;
        this.this$0 = nativeManager;
        this.$delegate = nativeAdapterDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NativeManager$resumeExpirationTimer$1(this.$remaining, this.this$0, this.$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$remaining;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (this.this$0.currentDelegate == this.$delegate) {
            CloudXLogger.DefaultImpls.i$default(this.this$0.logger, "Native ad expired after 3600s", null, 2, null);
            CloudXNativeAdListener nativeAdListener = this.this$0.getNativeAdListener();
            if (nativeAdListener != null) {
                nativeAdListener.onNativeAdExpired(CXAdKt.toDto(this.$delegate));
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NativeManager$resumeExpirationTimer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
