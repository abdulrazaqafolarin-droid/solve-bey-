package com.mathsolvenow.panda.ui.main.util;

import android.app.Activity;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.ad.AdLocal;
import com.mathsolvenow.panda.app.ad.AdStatus;
import com.mathsolvenow.panda.app.ad.helper.InterstitialAdHelper;
import com.mathsolvenow.panda.app.ad.manager.AdUnitIds;
import com.mathsolvenow.panda.app.ad.manager.InterstitialAdManager;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ScanAdHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/app/ad/manager/InterstitialAdManager;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.util.ScanAdHelper$requireAd$interstitialAdManager$1", f = "ScanAdHelper.kt", i = {}, l = {214}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nScanAdHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAdHelper.kt\ncom/mathsolvenow/panda/ui/main/util/ScanAdHelper$requireAd$interstitialAdManager$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,213:1\n426#2,11:214\n*S KotlinDebug\n*F\n+ 1 ScanAdHelper.kt\ncom/mathsolvenow/panda/ui/main/util/ScanAdHelper$requireAd$interstitialAdManager$1\n*L\n100#1:214,11\n*E\n"})
public final class ScanAdHelper$requireAd$interstitialAdManager$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterstitialAdManager>, Object> {
    final /* synthetic */ Activity $activity;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanAdHelper$requireAd$interstitialAdManager$1(Activity activity, Continuation<? super ScanAdHelper$requireAd$interstitialAdManager$1> continuation) {
        super(2, continuation);
        this.$activity = activity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScanAdHelper$requireAd$interstitialAdManager$1(this.$activity, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Activity activity = this.$activity;
            this.L$0 = activity;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            InterstitialAdHelper interstitialAdHelper = InterstitialAdHelper.INSTANCE;
            if (interstitialAdHelper.isReadyToShowAd()) {
                LogUtils.INSTANCE.debugInfo("InterstitialAd", "全局的插页广告已加载完成，使用缓存");
                if (cancellableContinuationImpl.isActive()) {
                    Result.Companion companion = Result.Companion;
                    cancellableContinuationImpl.resumeWith(Result.constructor-impl(interstitialAdHelper.getAd()));
                }
            } else {
                LogUtils.INSTANCE.debugInfo("InterstitialAd", "全局的插页广告未完成，重新请求");
                final InterstitialAdManager interstitialAdManager = new InterstitialAdManager(KtxKt.getAppContext(), AdUnitIds.INSTANCE.getINTERSTITIALS_AD_ID(), AdLocal.Solve, null, 8, null);
                interstitialAdManager.loadAd(activity, new Function1<AdStatus, Unit>() { // from class: com.mathsolvenow.panda.ui.main.util.ScanAdHelper$requireAd$interstitialAdManager$1$1$1
                    public final void a(AdStatus adStatus) {
                        Intrinsics.checkNotNullParameter(adStatus, "adStatus");
                        if (cancellableContinuationImpl.isActive()) {
                            if (adStatus != AdStatus.SUCCESS) {
                                cancellableContinuationImpl.resumeWith(Result.constructor-impl((Object) null));
                                return;
                            }
                            CancellableContinuation<InterstitialAdManager> cancellableContinuation = cancellableContinuationImpl;
                            Result.Companion companion2 = Result.Companion;
                            cancellableContinuation.resumeWith(Result.constructor-impl(interstitialAdManager));
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        a((AdStatus) obj2);
                        return Unit.INSTANCE;
                    }
                });
            }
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

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterstitialAdManager> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
