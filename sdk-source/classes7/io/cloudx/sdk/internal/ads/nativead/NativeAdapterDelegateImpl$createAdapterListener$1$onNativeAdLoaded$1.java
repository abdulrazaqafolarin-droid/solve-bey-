package io.cloudx.sdk.internal.ads.nativead;

import android.os.Bundle;
import io.cloudx.sdk.CloudXNativeAd;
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

/* JADX INFO: compiled from: NativeAdapterDelegate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.nativead.NativeAdapterDelegateImpl$createAdapterListener$1$onNativeAdLoaded$1", f = "NativeAdapterDelegate.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
public final class NativeAdapterDelegateImpl$createAdapterListener$1$onNativeAdLoaded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bundle $extraInfo;
    final /* synthetic */ CloudXNativeAd $nativeAd;
    int label;
    final /* synthetic */ NativeAdapterDelegateImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdapterDelegateImpl$createAdapterListener$1$onNativeAdLoaded$1(NativeAdapterDelegateImpl nativeAdapterDelegateImpl, CloudXNativeAd cloudXNativeAd, Bundle bundle, Continuation<? super NativeAdapterDelegateImpl$createAdapterListener$1$onNativeAdLoaded$1> continuation) {
        super(2, continuation);
        this.this$0 = nativeAdapterDelegateImpl;
        this.$nativeAd = cloudXNativeAd;
        this.$extraInfo = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NativeAdapterDelegateImpl$createAdapterListener$1$onNativeAdLoaded$1(this.this$0, this.$nativeAd, this.$extraInfo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.loadedNativeAd = this.$nativeAd;
            MutableSharedFlow mutableSharedFlow = this.this$0._event;
            NativeAdapterDelegateEvent.NativeAdLoaded nativeAdLoaded = new NativeAdapterDelegateEvent.NativeAdLoaded(this.$nativeAd, this.$extraInfo);
            this.label = 1;
            if (mutableSharedFlow.emit(nativeAdLoaded, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NativeAdapterDelegateImpl$createAdapterListener$1$onNativeAdLoaded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
