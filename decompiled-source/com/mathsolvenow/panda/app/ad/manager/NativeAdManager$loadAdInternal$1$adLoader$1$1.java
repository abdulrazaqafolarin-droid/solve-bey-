package com.mathsolvenow.panda.app.ad.manager;

import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import com.mathsolvenow.panda.app.ad.AdStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: NativeAdManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.ad.manager.NativeAdManager$loadAdInternal$1$adLoader$1$1", f = "NativeAdManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class NativeAdManager$loadAdInternal$1$adLoader$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NativeAd $nativeAd;
    final /* synthetic */ Function4<AdStatus, Integer, String, String, Unit> $onAdLoaded;
    int label;
    final /* synthetic */ NativeAdManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NativeAdManager$loadAdInternal$1$adLoader$1$1(NativeAdManager nativeAdManager, NativeAd nativeAd, Function4<? super AdStatus, ? super Integer, ? super String, ? super String, Unit> function4, Continuation<? super NativeAdManager$loadAdInternal$1$adLoader$1$1> continuation) {
        super(2, continuation);
        this.this$0 = nativeAdManager;
        this.$nativeAd = nativeAd;
        this.$onAdLoaded = function4;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NativeAdManager$loadAdInternal$1$adLoader$1$1(this.this$0, this.$nativeAd, this.$onAdLoaded, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String mediationAdapterClassName;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.setAd(this.$nativeAd);
        this.this$0.setAdLoadedAndReadyToShow(true);
        ResponseInfo responseInfo = this.$nativeAd.getResponseInfo();
        this.$onAdLoaded.invoke(AdStatus.SUCCESS, (Object) null, (Object) null, (responseInfo == null || (mediationAdapterClassName = responseInfo.getMediationAdapterClassName()) == null) ? null : StringsKt.substringAfterLast$default(mediationAdapterClassName, ".", (String) null, 2, (Object) null));
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
