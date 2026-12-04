package com.mathsolvenow.panda.ui.main.util;

import android.app.Activity;
import com.mathsolvenow.libbase.network.NetworkUtil;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.AdStatus;
import com.mathsolvenow.panda.app.ad.manager.AdCallbacks;
import com.mathsolvenow.panda.app.ad.manager.InterstitialAdManager;
import com.mathsolvenow.panda.app.ad.manager.RewardedAdManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ScanAdHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0086@¢\u0006\u0004\b\f\u0010\rJ;\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/util/ScanAdHelper;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "coinNumber", "Lkotlin/Function1;", "Lcom/mathsolvenow/panda/app/ad/AdStatus;", "", "onAdFinishListener", "requireAd", "(Landroid/app/Activity;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/app/ad/manager/RewardedAdManager;", "adManager", "onAdSuccess", "o", "(Landroid/app/Activity;ILcom/mathsolvenow/panda/app/ad/manager/RewardedAdManager;Lkotlin/jvm/functions/Function1;)V", "Lcom/mathsolvenow/panda/app/ad/manager/InterstitialAdManager;", "interstitialAdManager", "j", "(Landroid/app/Activity;Lcom/mathsolvenow/panda/app/ad/manager/InterstitialAdManager;ILkotlin/jvm/functions/Function1;)V", "i", "(Landroid/app/Activity;ILkotlin/jvm/functions/Function1;)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAdHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAdHelper.kt\ncom/mathsolvenow/panda/ui/main/util/ScanAdHelper\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,213:1\n426#2,11:214\n*S KotlinDebug\n*F\n+ 1 ScanAdHelper.kt\ncom/mathsolvenow/panda/ui/main/util/ScanAdHelper\n*L\n80#1:214,11\n*E\n"})
public final class ScanAdHelper {

    @NotNull
    public static final ScanAdHelper INSTANCE = new ScanAdHelper();

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.util.ScanAdHelper$requireAd$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScanAdHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.util.ScanAdHelper", f = "ScanAdHelper.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {52, 214, 99}, m = "requireAd", n = {"this", "activity", "onAdFinishListener", "coinNumber", "this", "activity", "onAdFinishListener", "rewardedAdManager", "coinNumber", "this", "activity", "onAdFinishListener", "coinNumber"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "I$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScanAdHelper.this.requireAd(null, 0, null, this);
        }
    }

    public static final Unit k(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    public static final Unit l(Activity activity, int i, Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "插页广告关闭");
        INSTANCE.i(activity, i, function1);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Freemode_Rwdfail_Intshow);
        firebaseLogger.logEvent(FirebaseEvent.Freemode_Int_ShowSuc_CoinGet);
        return Unit.INSTANCE;
    }

    public static final Unit m(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    public static final Unit n(Activity activity, int i, Function1 function1, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "msg");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "插页广告展示失败，依旧送金币");
        INSTANCE.i(activity, i, function1);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Freemode_Rwdfail_Intfail, MapsKt.mapOf(TuplesKt.to("errorMsg", str)));
        firebaseLogger.logEvent(FirebaseEvent.Freemode_AD_Finish_CoinGet);
        return Unit.INSTANCE;
    }

    public static final Unit p(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "激励广告获取激励成功回调");
        return Unit.INSTANCE;
    }

    public static final Unit q(Activity activity, int i, Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        INSTANCE.i(activity, i, function1);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Freemode_Rwd_Show_Success);
        firebaseLogger.logEvent(FirebaseEvent.Freemode_Rwd_ShowSuc_CoinGet);
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "激励广告关闭");
        return Unit.INSTANCE;
    }

    public static final Unit r(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "激励广告被点击");
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Freemode_Rwd_Clicked);
        return Unit.INSTANCE;
    }

    public static final Unit s(Function1 function1, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "msg");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "激励广告展示异常:" + str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Freemode_Rwd_Show_Fail, MapsKt.mapOf(TuplesKt.to("errorMsg", str)));
        function1.invoke(AdStatus.FAIL);
        return Unit.INSTANCE;
    }

    public final void i(Activity activity, int coinNumber, Function1<? super AdStatus, Unit> onAdFinishListener) {
        onAdFinishListener.invoke(AdStatus.SUCCESS);
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "激励广告观看完成,请求服务器添加金币：" + coinNumber);
    }

    public final void j(final Activity activity, InterstitialAdManager interstitialAdManager, final int coinNumber, final Function1<? super AdStatus, Unit> onAdFinishListener) {
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "插页广告加载成功，开始显示");
        interstitialAdManager.showAd(activity, new AdCallbacks(new Function1() { // from class: com.mathsolvenow.panda.ui.main.util.e
            public final Object invoke(Object obj) {
                return ScanAdHelper.k((String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.main.util.f
            public final Object invoke(Object obj) {
                return ScanAdHelper.l(activity, coinNumber, onAdFinishListener, (String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.main.util.g
            public final Object invoke(Object obj) {
                return ScanAdHelper.m((String) obj);
            }
        }, new Function2() { // from class: com.mathsolvenow.panda.ui.main.util.h
            public final Object invoke(Object obj, Object obj2) {
                return ScanAdHelper.n(activity, coinNumber, onAdFinishListener, (String) obj, (String) obj2);
            }
        }, null, 16, null));
    }

    public final void o(final Activity activity, final int coinNumber, RewardedAdManager adManager, final Function1<? super AdStatus, Unit> onAdSuccess) {
        adManager.showAd(activity, new AdCallbacks(new Function1() { // from class: com.mathsolvenow.panda.ui.main.util.a
            public final Object invoke(Object obj) {
                return ScanAdHelper.p((String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.main.util.b
            public final Object invoke(Object obj) {
                return ScanAdHelper.q(activity, coinNumber, onAdSuccess, (String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.main.util.c
            public final Object invoke(Object obj) {
                return ScanAdHelper.r((String) obj);
            }
        }, new Function2() { // from class: com.mathsolvenow.panda.ui.main.util.d
            public final Object invoke(Object obj, Object obj2) {
                return ScanAdHelper.s(onAdSuccess, (String) obj, (String) obj2);
            }
        }, null, 16, null));
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00cf A[Catch: Exception -> 0x010e, TryCatch #2 {Exception -> 0x010e, blocks: (B:45:0x00cb, B:47:0x00cf, B:49:0x010a), top: B:83:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:49:0x010a A[Catch: Exception -> 0x010e, TRY_LEAVE, TryCatch #2 {Exception -> 0x010e, blocks: (B:45:0x00cb, B:47:0x00cf, B:49:0x010a), top: B:83:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0114  */
    /* JADX WARN: Code duplicated, block: B:58:0x011b A[Catch: Exception -> 0x0121, TryCatch #7 {Exception -> 0x0121, blocks: (B:56:0x0115, B:58:0x011b, B:63:0x0125), top: B:93:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0124  */
    /* JADX WARN: Code duplicated, block: B:65:0x014d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x014e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0153 A[Catch: Exception -> 0x0157, TryCatch #6 {Exception -> 0x0157, blocks: (B:67:0x014f, B:69:0x0153, B:72:0x0159), top: B:91:0x014f }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0159 A[Catch: Exception -> 0x0157, TRY_LEAVE, TryCatch #6 {Exception -> 0x0157, blocks: (B:67:0x014f, B:69:0x0153, B:72:0x0159), top: B:91:0x014f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Nullable
    public final Object requireAd(@NotNull Activity activity, int i, @NotNull Function1<? super AdStatus, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        int i2;
        ScanAdHelper scanAdHelper;
        ScanAdHelper scanAdHelper2;
        RewardedAdManager rewardedAdManager;
        ScanAdHelper scanAdHelper3;
        AdStatus adStatus;
        InterstitialAdManager interstitialAdManager;
        int i3;
        Activity activity2;
        Activity activity3 = activity;
        Function1<? super AdStatus, Unit> function2 = function1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objWithTimeoutOrNull = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = anonymousClass1.label;
        if (i5 != 0) {
            if (i5 == 1) {
                i3 = anonymousClass1.I$0;
                function2 = (Function1) anonymousClass1.L$2;
                activity2 = (Activity) anonymousClass1.L$1;
                scanAdHelper2 = (ScanAdHelper) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                    i2 = i3;
                    activity3 = activity2;
                    try {
                        rewardedAdManager = (RewardedAdManager) objWithTimeoutOrNull;
                        if (rewardedAdManager != null) {
                            LogUtils.INSTANCE.debugInfo("InterstitialAd", "激励广告加载成功，开始show");
                            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Freemode_Rwd_Load_Success);
                            anonymousClass1.L$0 = scanAdHelper2;
                            anonymousClass1.L$1 = activity3;
                            anonymousClass1.L$2 = function2;
                            anonymousClass1.L$3 = rewardedAdManager;
                            anonymousClass1.I$0 = i2;
                            anonymousClass1.label = 2;
                            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass1), 1);
                            cancellableContinuationImpl.initCancellability();
                            INSTANCE.o(activity3, i2, rewardedAdManager, new Function1<AdStatus, Unit>() { // from class: com.mathsolvenow.panda.ui.main.util.ScanAdHelper$requireAd$rewardedAdStatus$1$1
                                public final void a(AdStatus adStatus2) {
                                    Intrinsics.checkNotNullParameter(adStatus2, "adStatus");
                                    if (cancellableContinuationImpl.isActive()) {
                                        cancellableContinuationImpl.resumeWith(Result.constructor-impl(adStatus2));
                                    }
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    a((AdStatus) obj);
                                    return Unit.INSTANCE;
                                }
                            });
                            objWithTimeoutOrNull = cancellableContinuationImpl.getResult();
                            if (objWithTimeoutOrNull == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
                            }
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            scanAdHelper3 = scanAdHelper2;
                            adStatus = (AdStatus) objWithTimeoutOrNull;
                            if (adStatus == AdStatus.SUCCESS) {
                                function2.invoke(adStatus);
                                return Unit.INSTANCE;
                            }
                        } else {
                            scanAdHelper3 = scanAdHelper2;
                        }
                        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Freemode_Rwd_Load_Fail);
                        LogUtils.INSTANCE.debugInfo("InterstitialAd", "激励广告加载失败或超时，开始加载插页广告");
                        ScanAdHelper$requireAd$interstitialAdManager$1 scanAdHelper$requireAd$interstitialAdManager$1 = new ScanAdHelper$requireAd$interstitialAdManager$1(activity3, null);
                        anonymousClass1.L$0 = scanAdHelper3;
                        anonymousClass1.L$1 = activity3;
                        anonymousClass1.L$2 = function2;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.I$0 = i2;
                        anonymousClass1.label = 3;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(5000L, scanAdHelper$requireAd$interstitialAdManager$1, anonymousClass1);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        scanAdHelper = scanAdHelper3;
                        interstitialAdManager = (InterstitialAdManager) objWithTimeoutOrNull;
                        if (interstitialAdManager != null) {
                            scanAdHelper.j(activity3, interstitialAdManager, i2, function2);
                        } else {
                            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                            firebaseLogger.logEvent(FirebaseEvent.Freemode_Rwdfail_Intfail);
                            LogUtils.INSTANCE.debugInfo("InterstitialAd", "插页广告加载失败或超时，免费送金币");
                            scanAdHelper.i(activity3, i2, function2);
                            firebaseLogger.logEvent(FirebaseEvent.Freemode_AD_Finish_CoinGet);
                        }
                    } catch (Exception e) {
                        e = e;
                        scanAdHelper = scanAdHelper2;
                    }
                } catch (Exception e2) {
                    e = e2;
                    scanAdHelper = scanAdHelper2;
                    Activity activity4 = activity2;
                    i2 = i3;
                    activity3 = activity4;
                }
            } else if (i5 == 2) {
                i3 = anonymousClass1.I$0;
                function2 = (Function1) anonymousClass1.L$2;
                activity2 = (Activity) anonymousClass1.L$1;
                scanAdHelper3 = (ScanAdHelper) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                    i2 = i3;
                    activity3 = activity2;
                    try {
                        adStatus = (AdStatus) objWithTimeoutOrNull;
                        if (adStatus == AdStatus.SUCCESS) {
                            function2.invoke(adStatus);
                            return Unit.INSTANCE;
                        }
                        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Freemode_Rwd_Load_Fail);
                        LogUtils.INSTANCE.debugInfo("InterstitialAd", "激励广告加载失败或超时，开始加载插页广告");
                        ScanAdHelper$requireAd$interstitialAdManager$1 scanAdHelper$requireAd$interstitialAdManager$2 = new ScanAdHelper$requireAd$interstitialAdManager$1(activity3, null);
                        anonymousClass1.L$0 = scanAdHelper3;
                        anonymousClass1.L$1 = activity3;
                        anonymousClass1.L$2 = function2;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.I$0 = i2;
                        anonymousClass1.label = 3;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(5000L, scanAdHelper$requireAd$interstitialAdManager$2, anonymousClass1);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        scanAdHelper = scanAdHelper3;
                        interstitialAdManager = (InterstitialAdManager) objWithTimeoutOrNull;
                        if (interstitialAdManager != null) {
                            scanAdHelper.j(activity3, interstitialAdManager, i2, function2);
                        } else {
                            FirebaseLogger firebaseLogger2 = FirebaseLogger.INSTANCE;
                            firebaseLogger2.logEvent(FirebaseEvent.Freemode_Rwdfail_Intfail);
                            LogUtils.INSTANCE.debugInfo("InterstitialAd", "插页广告加载失败或超时，免费送金币");
                            scanAdHelper.i(activity3, i2, function2);
                            firebaseLogger2.logEvent(FirebaseEvent.Freemode_AD_Finish_CoinGet);
                        }
                    } catch (Exception e3) {
                        e = e3;
                        scanAdHelper = scanAdHelper3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    scanAdHelper = scanAdHelper3;
                    Activity activity5 = activity2;
                    i2 = i3;
                    activity3 = activity5;
                }
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i6 = anonymousClass1.I$0;
                function2 = (Function1) anonymousClass1.L$2;
                Activity activity6 = (Activity) anonymousClass1.L$1;
                scanAdHelper = (ScanAdHelper) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                    i2 = i6;
                    activity3 = activity6;
                    try {
                        interstitialAdManager = (InterstitialAdManager) objWithTimeoutOrNull;
                        if (interstitialAdManager != null) {
                            scanAdHelper.j(activity3, interstitialAdManager, i2, function2);
                        } else {
                            FirebaseLogger firebaseLogger3 = FirebaseLogger.INSTANCE;
                            firebaseLogger3.logEvent(FirebaseEvent.Freemode_Rwdfail_Intfail);
                            LogUtils.INSTANCE.debugInfo("InterstitialAd", "插页广告加载失败或超时，免费送金币");
                            scanAdHelper.i(activity3, i2, function2);
                            firebaseLogger3.logEvent(FirebaseEvent.Freemode_AD_Finish_CoinGet);
                        }
                    } catch (Exception e5) {
                        e = e5;
                        LogUtils.INSTANCE.debugInfo("InterstitialAd", "广告加载异常,免费送金币: " + e.getMessage());
                        scanAdHelper.i(activity3, i2, function2);
                        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Freemode_AD_Finish_CoinGet);
                    }
                } catch (Exception e6) {
                    e = e6;
                    i2 = i6;
                    activity3 = activity6;
                }
            }
            Activity activity7 = activity2;
            i2 = i3;
            activity3 = activity7;
            LogUtils.INSTANCE.debugInfo("InterstitialAd", "广告加载异常,免费送金币: " + e.getMessage());
            scanAdHelper.i(activity3, i2, function2);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Freemode_AD_Finish_CoinGet);
        } else {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            try {
                if (!NetworkUtil.isNetworkAvailable(activity)) {
                    function2.invoke(AdStatus.FAIL);
                    return Unit.INSTANCE;
                }
                ScanAdHelper$requireAd$rewardedAdManager$1 scanAdHelper$requireAd$rewardedAdManager$1 = new ScanAdHelper$requireAd$rewardedAdManager$1(activity3, null);
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = activity3;
                anonymousClass1.L$2 = function2;
                i2 = i;
                try {
                    anonymousClass1.I$0 = i2;
                    anonymousClass1.label = 1;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(5000L, scanAdHelper$requireAd$rewardedAdManager$1, anonymousClass1);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    scanAdHelper2 = this;
                    rewardedAdManager = (RewardedAdManager) objWithTimeoutOrNull;
                    if (rewardedAdManager != null) {
                        LogUtils.INSTANCE.debugInfo("InterstitialAd", "激励广告加载成功，开始show");
                        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Freemode_Rwd_Load_Success);
                        anonymousClass1.L$0 = scanAdHelper2;
                        anonymousClass1.L$1 = activity3;
                        anonymousClass1.L$2 = function2;
                        anonymousClass1.L$3 = rewardedAdManager;
                        anonymousClass1.I$0 = i2;
                        anonymousClass1.label = 2;
                        final CancellableContinuation<? super AdStatus> cancellableContinuationImpl2 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass1), 1);
                        cancellableContinuationImpl2.initCancellability();
                        INSTANCE.o(activity3, i2, rewardedAdManager, new Function1<AdStatus, Unit>() { // from class: com.mathsolvenow.panda.ui.main.util.ScanAdHelper$requireAd$rewardedAdStatus$1$1
                            public final void a(AdStatus adStatus2) {
                                Intrinsics.checkNotNullParameter(adStatus2, "adStatus");
                                if (cancellableContinuationImpl2.isActive()) {
                                    cancellableContinuationImpl2.resumeWith(Result.constructor-impl(adStatus2));
                                }
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                a((AdStatus) obj);
                                return Unit.INSTANCE;
                            }
                        });
                        objWithTimeoutOrNull = cancellableContinuationImpl2.getResult();
                        if (objWithTimeoutOrNull == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
                        }
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        scanAdHelper3 = scanAdHelper2;
                        adStatus = (AdStatus) objWithTimeoutOrNull;
                        if (adStatus == AdStatus.SUCCESS) {
                            function2.invoke(adStatus);
                            return Unit.INSTANCE;
                        }
                    } else {
                        scanAdHelper3 = scanAdHelper2;
                    }
                    FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Freemode_Rwd_Load_Fail);
                    LogUtils.INSTANCE.debugInfo("InterstitialAd", "激励广告加载失败或超时，开始加载插页广告");
                    ScanAdHelper$requireAd$interstitialAdManager$1 scanAdHelper$requireAd$interstitialAdManager$3 = new ScanAdHelper$requireAd$interstitialAdManager$1(activity3, null);
                    anonymousClass1.L$0 = scanAdHelper3;
                    anonymousClass1.L$1 = activity3;
                    anonymousClass1.L$2 = function2;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.I$0 = i2;
                    anonymousClass1.label = 3;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(5000L, scanAdHelper$requireAd$interstitialAdManager$3, anonymousClass1);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    scanAdHelper = scanAdHelper3;
                    interstitialAdManager = (InterstitialAdManager) objWithTimeoutOrNull;
                    if (interstitialAdManager != null) {
                        scanAdHelper.j(activity3, interstitialAdManager, i2, function2);
                    } else {
                        FirebaseLogger firebaseLogger4 = FirebaseLogger.INSTANCE;
                        firebaseLogger4.logEvent(FirebaseEvent.Freemode_Rwdfail_Intfail);
                        LogUtils.INSTANCE.debugInfo("InterstitialAd", "插页广告加载失败或超时，免费送金币");
                        scanAdHelper.i(activity3, i2, function2);
                        firebaseLogger4.logEvent(FirebaseEvent.Freemode_AD_Finish_CoinGet);
                    }
                } catch (Exception e7) {
                    e = e7;
                    scanAdHelper = this;
                }
            } catch (Exception e8) {
                e = e8;
                i2 = i;
            }
        }
        return Unit.INSTANCE;
    }
}
