package com.mathsolvenow.panda.app.ad.manager;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.AdjustLogger;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdStatus;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.preload.GlobalRewardedAdPreloadManager;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RewardedAdManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJD\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062*\u0010\r\u001a&\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\f0\u000eH\u0016JX\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\f0\u00132\"\u0010\u0015\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f0\u0016H\u0016J\b\u0010\u0017\u001a\u00020\fH\u0014J \u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/manager/RewardedAdManager;", "Lcom/mathsolvenow/panda/app/ad/manager/BaseAdManager;", "Lcom/google/android/gms/ads/rewarded/RewardedAd;", "context", "Landroid/content/Context;", "adUnitId", "", "adPosition", "Lcom/mathsolvenow/panda/app/ad/AdPosition;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/mathsolvenow/panda/app/ad/AdPosition;)V", "loadAdInternal", "", "onAdLoaded", "Lkotlin/Function4;", "Lcom/mathsolvenow/panda/app/ad/AdStatus;", "", "loadPreAd", "onLoadSuccess", "Lkotlin/Function2;", "", "onLoadFail", "Lkotlin/Function3;", "clearPreviousCallbacks", "showAdInternal", "activity", "Landroid/app/Activity;", "ad", "callbacks", "Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "setOnPaidEventListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RewardedAdManager extends BaseAdManager<RewardedAd> {
    public RewardedAdManager() {
        this(null, null, null, 7, null);
    }

    public static final void v(RewardedAd rewardedAd, RewardedAdManager rewardedAdManager, AdValue adValue) {
        Intrinsics.checkNotNullParameter(adValue, "adValue");
        LogUtils.INSTANCE.debugInfo("RewardedAdManager", "收到收入回调：" + (adValue.getValueMicros() / 1000000.0d));
        AdjustLogger.INSTANCE.logAdmobRevenue(adValue);
        FirebaseLogger.INSTANCE.logAdmobRevenue(adValue, rewardedAd.getResponseInfo().getMediationAdapterClassName(), rewardedAdManager.getAdUnitId(), rewardedAdManager.getAdType().getTypeName(), rewardedAdManager.getAdPosition().getValue(), (224 & 32) != 0 ? null : null, (224 & 64) != 0 ? null : null, (224 & 128) != 0 ? null : null);
    }

    public static final void w(RewardItem rewardItem) {
        Intrinsics.checkNotNullParameter(rewardItem, "rewardItem");
        LogUtils.INSTANCE.debugInfo("RewardedAdManager", "用户获得激励: " + rewardItem.getAmount() + " " + rewardItem.getType());
    }

    @Override // com.mathsolvenow.panda.app.ad.manager.BaseAdManager
    public void clearPreviousCallbacks() {
        if (getCurrentPreloadCallbacks() != null) {
            GlobalRewardedAdPreloadManager globalRewardedAdPreloadManager = GlobalRewardedAdPreloadManager.INSTANCE;
            String adUnitId = getAdUnitId();
            Pair<Function2<Long, String, Unit>, Function3<Integer, String, Long, Unit>> currentPreloadCallbacks = getCurrentPreloadCallbacks();
            Intrinsics.checkNotNull(currentPreloadCallbacks);
            Function2<? super Long, ? super String, Unit> function2 = (Function2) currentPreloadCallbacks.getFirst();
            Pair<Function2<Long, String, Unit>, Function3<Integer, String, Long, Unit>> currentPreloadCallbacks2 = getCurrentPreloadCallbacks();
            Intrinsics.checkNotNull(currentPreloadCallbacks2);
            globalRewardedAdPreloadManager.removeCallbacks(adUnitId, function2, (Function3) currentPreloadCallbacks2.getSecond());
            setCurrentPreloadCallbacks(null);
        }
    }

    @Override // com.mathsolvenow.panda.app.ad.manager.BaseAdManager
    public void loadAdInternal(@NotNull Context context, @NotNull String adUnitId, @NotNull final Function4<? super AdStatus, ? super Integer, ? super String, ? super String, Unit> onAdLoaded) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(onAdLoaded, "onAdLoaded");
        AdRequest adRequestBuild = new AdRequest.Builder().build();
        Intrinsics.checkNotNullExpressionValue(adRequestBuild, "build(...)");
        RewardedAd.load(context, adUnitId, adRequestBuild, new RewardedAdLoadCallback() { // from class: com.mathsolvenow.panda.app.ad.manager.RewardedAdManager.loadAdInternal.1
            public void onAdFailedToLoad(LoadAdError adError) {
                Intrinsics.checkNotNullParameter(adError, "adError");
                LogUtils.INSTANCE.debugInfo("RewardedAdManager", "激励视频加载失败: " + adError);
                onAdLoaded.invoke(AdStatus.FAIL, Integer.valueOf(adError.getCode()), adError.getMessage(), (Object) null);
            }

            public void onAdLoaded(RewardedAd rewardedAd) {
                Intrinsics.checkNotNullParameter(rewardedAd, "rewardedAd");
                LogUtils.INSTANCE.debugInfo("RewardedAdManager", "激励视频加载完成: " + rewardedAd);
                RewardedAdManager.this.setAd(rewardedAd);
                String mediationAdapterClassName = rewardedAd.getResponseInfo().getMediationAdapterClassName();
                onAdLoaded.invoke(AdStatus.SUCCESS, (Object) null, (Object) null, mediationAdapterClassName != null ? StringsKt.substringAfterLast$default(mediationAdapterClassName, ".", (String) null, 2, (Object) null) : null);
            }
        });
    }

    @Override // com.mathsolvenow.panda.app.ad.manager.BaseAdManager
    public void loadPreAd(@NotNull Context context, @NotNull String adUnitId, @NotNull Function2<? super Long, ? super String, Unit> onLoadSuccess, @NotNull Function3<? super Integer, ? super String, ? super Long, Unit> onLoadFail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(onLoadSuccess, "onLoadSuccess");
        Intrinsics.checkNotNullParameter(onLoadFail, "onLoadFail");
        GlobalRewardedAdPreloadManager.INSTANCE.startPreload(adUnitId, getBufferSize(), onLoadSuccess, onLoadFail);
    }

    public /* synthetic */ RewardedAdManager(Context context, String str, AdPosition adPosition, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? KtxKt.getAppContext() : context, (i & 2) != 0 ? AdUnitIds.INSTANCE.getREWARDED_AD_ID() : str, (i & 4) != 0 ? AdPosition.HotStart : adPosition);
    }

    @Override // com.mathsolvenow.panda.app.ad.manager.BaseAdManager
    public void setOnPaidEventListener(@NotNull final RewardedAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ad.setOnPaidEventListener(new OnPaidEventListener() { // from class: com.mathsolvenow.panda.app.ad.manager.k1
            public final void onPaidEvent(AdValue adValue) {
                RewardedAdManager.v(ad, this, adValue);
            }
        });
    }

    @Override // com.mathsolvenow.panda.app.ad.manager.BaseAdManager
    public void showAdInternal(@NotNull Activity activity, @NotNull RewardedAd ad, @NotNull AdCallbacks callbacks) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        ad.setImmersiveMode(true);
        ad.show(activity, new OnUserEarnedRewardListener() { // from class: com.mathsolvenow.panda.app.ad.manager.l1
            public final void onUserEarnedReward(RewardItem rewardItem) {
                RewardedAdManager.w(rewardItem);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardedAdManager(@NotNull Context context, @NotNull String str, @NotNull AdPosition adPosition) {
        super(context, str, AdType.REWARDED, adPosition, new AdFirebaseEvents("rewarded_ad_load_success", "rewarded_ad_load_fail", "rewarded_ad_show_success", "rewarded_ad_show_fail", "rewarded_ad_show_reject", "rewarded_ad_clicked", "rewarded_ad_closed", null, FirebaseEvent.Intmode_Int_request_to_close_time, 128, null));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "adUnitId");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
    }
}
