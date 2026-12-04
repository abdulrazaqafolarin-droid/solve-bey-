package com.mathsolvenow.panda.app.ad.cloudx;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdRetryConfigManager;
import com.mathsolvenow.panda.app.ad.AdStatus;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.cloudx.CloudXInterstitialAdHelper;
import com.mathsolvenow.panda.app.ad.manager.AdCallbacks;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXInterstitialAdHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0003R\u001b\u0010\u001d\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\tR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0011\u0010,\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/CloudXInterstitialAdHelper;", "", "<init>", "()V", "", "isReadyToShowAd", "()Z", "Lcom/mathsolvenow/panda/app/ad/cloudx/CloudXInterstitialAdManager;", "getAd", "()Lcom/mathsolvenow/panda/app/ad/cloudx/CloudXInterstitialAdManager;", "Lkotlin/Function1;", "Lcom/mathsolvenow/panda/app/ad/AdStatus;", "", "onAdLoaded", "loadAd", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/app/Activity;", "activity", "Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "callbacks", "showAd", "(Landroid/app/Activity;Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;)V", "destroy", CampaignEx.JSON_KEY_AD_K, "l", "i", "a", "Lkotlin/Lazy;", "f", "adManager", "Landroid/os/Handler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/os/Handler;", "retryHandler", "Ljava/lang/Runnable;", "c", "Ljava/lang/Runnable;", "retryRunnable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isRetryEnabled", "Lcom/mathsolvenow/panda/app/ad/AdType;", "getAdType", "()Lcom/mathsolvenow/panda/app/ad/AdType;", "adType", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudXInterstitialAdHelper {

    @NotNull
    public static final CloudXInterstitialAdHelper INSTANCE = new CloudXInterstitialAdHelper();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Lazy adManager = LazyKt.lazy(new Function0() { // from class: v0.g
        public final Object invoke() {
            return CloudXInterstitialAdHelper.e();
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static Handler retryHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static Runnable retryRunnable;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static boolean isRetryEnabled;

    public static final CloudXInterstitialAdManager e() {
        return new CloudXInterstitialAdManager(KtxKt.getAppContext(), CloudXAdUnitIds.INSTANCE.getOCR_INTERSTITIAL(), AdPosition.Ocr);
    }

    public static final Unit g(AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "it");
        return Unit.INSTANCE;
    }

    public static final Unit h(Function1 function1, AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "status");
        if (adStatus == AdStatus.SUCCESS) {
            LogUtils.INSTANCE.debugInfo("广告服务-CloudX", "CloudX 加载成功，开启过期重试定时器");
            INSTANCE.k();
        }
        function1.invoke(adStatus);
        return Unit.INSTANCE;
    }

    public static final Unit j(AdStatus adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "status");
        LogUtils.INSTANCE.debugInfo("广告服务-CloudX", INSTANCE.getAdType().getTypeName() + " CloudX 重试结果：" + adStatus);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadAd$default(CloudXInterstitialAdHelper cloudXInterstitialAdHelper, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: v0.h
                public final Object invoke(Object obj2) {
                    return CloudXInterstitialAdHelper.g((AdStatus) obj2);
                }
            };
        }
        cloudXInterstitialAdHelper.loadAd(function1);
    }

    public final void destroy() {
        l();
        f().destroy();
    }

    public final CloudXInterstitialAdManager f() {
        return (CloudXInterstitialAdManager) adManager.getValue();
    }

    @NotNull
    public final CloudXInterstitialAdManager getAd() {
        return f();
    }

    @NotNull
    public final AdType getAdType() {
        return AdType.INTERSTITIAL;
    }

    public final void i() {
        f().resetAdState();
        loadAd(new Function1() { // from class: v0.i
            public final Object invoke(Object obj) {
                return CloudXInterstitialAdHelper.j((AdStatus) obj);
            }
        });
    }

    public final boolean isReadyToShowAd() {
        return CloudXHandler.INSTANCE.isInit() && f().isReadyToShowAd();
    }

    public final void k() {
        if (FirebaseConfigManager.INSTANCE.getBoolean("isCloseRetryAd")) {
            return;
        }
        l();
        long retryInterval = AdRetryConfigManager.INSTANCE.getRetryInterval(getAdType());
        isRetryEnabled = true;
        retryHandler = new Handler(Looper.getMainLooper());
        retryRunnable = new Runnable() { // from class: com.mathsolvenow.panda.app.ad.cloudx.CloudXInterstitialAdHelper$startRetryTimer$1
            @Override // java.lang.Runnable
            public void run() {
                if (CloudXInterstitialAdHelper.isRetryEnabled) {
                    LogUtils logUtils = LogUtils.INSTANCE;
                    CloudXInterstitialAdHelper cloudXInterstitialAdHelper = CloudXInterstitialAdHelper.INSTANCE;
                    logUtils.debugInfo("广告服务-CloudX", cloudXInterstitialAdHelper.getAdType().getTypeName() + " CloudX 执行过期重试");
                    FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Request_Timeout, MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, cloudXInterstitialAdHelper.getAdType().getTypeName()), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, AdPosition.Ocr.getValue()), TuplesKt.to("platform", "CloudX")}));
                    cloudXInterstitialAdHelper.i();
                }
            }
        };
        LogUtils.INSTANCE.debugInfo("广告服务-CloudX", getAdType().getTypeName() + " CloudX 启动重试定时器，间隔：" + ((retryInterval / ((long) 1000)) / 60.0f) + "分钟");
        Handler handler = retryHandler;
        if (handler != null) {
            Runnable runnable = retryRunnable;
            Intrinsics.checkNotNull(runnable);
            handler.postDelayed(runnable, retryInterval);
        }
    }

    public final void l() {
        Handler handler;
        isRetryEnabled = false;
        Runnable runnable = retryRunnable;
        if (runnable != null && (handler = retryHandler) != null) {
            handler.removeCallbacks(runnable);
        }
        retryHandler = null;
        retryRunnable = null;
    }

    public final void loadAd(@NotNull final Function1<? super AdStatus, Unit> onAdLoaded) {
        Intrinsics.checkNotNullParameter(onAdLoaded, "onAdLoaded");
        if (CloudXHandler.INSTANCE.isInit()) {
            f().loadAd(new Function1() { // from class: v0.j
                public final Object invoke(Object obj) {
                    return CloudXInterstitialAdHelper.h(onAdLoaded, (AdStatus) obj);
                }
            });
        } else {
            onAdLoaded.invoke(AdStatus.FAIL);
        }
    }

    public final void showAd(@NotNull Activity activity, @NotNull AdCallbacks callbacks) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        f().showAd(activity, callbacks);
    }
}
