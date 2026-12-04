package com.mathsolvenow.panda.app.ad.manager;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.AdjustLogger;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.AdLocal;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdStatus;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.preload.GlobalInterstitialAdPreloadManager;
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

/* JADX INFO: compiled from: InterstitialAdManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJD\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062*\u0010\u000f\u001a&\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u000e0\u0010H\u0016JX\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u001a\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u000e0\u00152\"\u0010\u0017\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0014J \u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0002H\u0016¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/manager/InterstitialAdManager;", "Lcom/mathsolvenow/panda/app/ad/manager/BaseAdManager;", "Lcom/google/android/gms/ads/interstitial/InterstitialAd;", "context", "Landroid/content/Context;", "adUnitId", "", "adLocal", "Lcom/mathsolvenow/panda/app/ad/AdLocal;", "adPosition", "Lcom/mathsolvenow/panda/app/ad/AdPosition;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/mathsolvenow/panda/app/ad/AdLocal;Lcom/mathsolvenow/panda/app/ad/AdPosition;)V", "loadAdInternal", "", "onAdLoaded", "Lkotlin/Function4;", "Lcom/mathsolvenow/panda/app/ad/AdStatus;", "", "loadPreAd", "onLoadSuccess", "Lkotlin/Function2;", "", "onLoadFail", "Lkotlin/Function3;", "clearPreviousCallbacks", "showAdInternal", "activity", "Landroid/app/Activity;", "ad", "callbacks", "Lcom/mathsolvenow/panda/app/ad/manager/AdCallbacks;", "setOnPaidEventListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InterstitialAdManager extends BaseAdManager<InterstitialAd> {
    public InterstitialAdManager() {
        this(null, null, null, null, 15, null);
    }

    public static final void u(InterstitialAd interstitialAd, InterstitialAdManager interstitialAdManager, AdValue adValue) {
        Intrinsics.checkNotNullParameter(adValue, "adValue");
        LogUtils.INSTANCE.debugInfo("InterstitialAdManager", "收到收入回调：" + (adValue.getValueMicros() / 1000000.0d));
        AdjustLogger.INSTANCE.logAdmobRevenue(adValue);
        FirebaseLogger.INSTANCE.logAdmobRevenue(adValue, interstitialAd.getResponseInfo().getMediationAdapterClassName(), interstitialAdManager.getAdUnitId(), interstitialAdManager.getAdType().getTypeName(), interstitialAdManager.getAdPosition().getValue(), interstitialAdManager.getLoadAdValue(), interstitialAdManager.getLoadAdValueCurrency(), interstitialAdManager.getLoadAdValuePrecision());
    }

    @Override // com.mathsolvenow.panda.app.ad.manager.BaseAdManager
    public void clearPreviousCallbacks() {
        if (getCurrentPreloadCallbacks() != null) {
            GlobalInterstitialAdPreloadManager globalInterstitialAdPreloadManager = GlobalInterstitialAdPreloadManager.INSTANCE;
            String adUnitId = getAdUnitId();
            Pair<Function2<Long, String, Unit>, Function3<Integer, String, Long, Unit>> currentPreloadCallbacks = getCurrentPreloadCallbacks();
            Intrinsics.checkNotNull(currentPreloadCallbacks);
            Function2<? super Long, ? super String, Unit> function2 = (Function2) currentPreloadCallbacks.getFirst();
            Pair<Function2<Long, String, Unit>, Function3<Integer, String, Long, Unit>> currentPreloadCallbacks2 = getCurrentPreloadCallbacks();
            Intrinsics.checkNotNull(currentPreloadCallbacks2);
            globalInterstitialAdPreloadManager.removeCallbacks(adUnitId, function2, (Function3) currentPreloadCallbacks2.getSecond());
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
        InterstitialAd.load(context, adUnitId, adRequestBuild, new InterstitialAdLoadCallback() { // from class: com.mathsolvenow.panda.app.ad.manager.InterstitialAdManager.loadAdInternal.1
            public void onAdFailedToLoad(LoadAdError adError) {
                Intrinsics.checkNotNullParameter(adError, "adError");
                onAdLoaded.invoke(AdStatus.FAIL, Integer.valueOf(adError.getCode()), adError.getMessage(), (Object) null);
            }

            public void onAdLoaded(InterstitialAd interstitialAd) {
                Intrinsics.checkNotNullParameter(interstitialAd, "interstitialAd");
                InterstitialAdManager.this.setAd(interstitialAd);
                String mediationAdapterClassName = interstitialAd.getResponseInfo().getMediationAdapterClassName();
                String strSubstringAfterLast$default = mediationAdapterClassName != null ? StringsKt.substringAfterLast$default(mediationAdapterClassName, ".", (String) null, 2, (Object) null) : null;
                Bundle responseExtras = interstitialAd.getResponseInfo().getResponseExtras();
                Intrinsics.checkNotNullExpressionValue(responseExtras, "getResponseExtras(...)");
                double d = responseExtras.getDouble("ad_value", -1.0d);
                InterstitialAdManager.this.setLoadAdValue(d >= 0.0d ? Double.valueOf(d) : null);
                InterstitialAdManager.this.setLoadAdValueCurrency(responseExtras.getString("ad_value_currency"));
                InterstitialAdManager.this.setLoadAdValuePrecision(responseExtras.getString("ad_value_precision"));
                onAdLoaded.invoke(AdStatus.SUCCESS, (Object) null, (Object) null, strSubstringAfterLast$default);
            }
        });
    }

    @Override // com.mathsolvenow.panda.app.ad.manager.BaseAdManager
    public void loadPreAd(@NotNull Context context, @NotNull String adUnitId, @NotNull Function2<? super Long, ? super String, Unit> onLoadSuccess, @NotNull Function3<? super Integer, ? super String, ? super Long, Unit> onLoadFail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(onLoadSuccess, "onLoadSuccess");
        Intrinsics.checkNotNullParameter(onLoadFail, "onLoadFail");
        GlobalInterstitialAdPreloadManager.INSTANCE.startPreload(adUnitId, getBufferSize(), onLoadSuccess, onLoadFail);
    }

    public /* synthetic */ InterstitialAdManager(Context context, String str, AdLocal adLocal, AdPosition adPosition, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? KtxKt.getAppContext() : context, (i & 2) != 0 ? AdUnitIds.INSTANCE.getINTERSTITIALS_AD_ID() : str, (i & 4) != 0 ? AdLocal.Solve : adLocal, (i & 8) != 0 ? AdPosition.Ocr : adPosition);
    }

    @Override // com.mathsolvenow.panda.app.ad.manager.BaseAdManager
    public void setOnPaidEventListener(@NotNull final InterstitialAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ad.setOnPaidEventListener(new OnPaidEventListener() { // from class: com.mathsolvenow.panda.app.ad.manager.h1
            public final void onPaidEvent(AdValue adValue) {
                InterstitialAdManager.u(ad, this, adValue);
            }
        });
    }

    @Override // com.mathsolvenow.panda.app.ad.manager.BaseAdManager
    public void showAdInternal(@NotNull Activity activity, @NotNull InterstitialAd ad, @NotNull AdCallbacks callbacks) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        ad.setImmersiveMode(true);
        ad.show(activity);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterstitialAdManager(@NotNull Context context, @NotNull String str, @NotNull AdLocal adLocal, @NotNull AdPosition adPosition) {
        super(context, str, AdType.INTERSTITIAL, adPosition, new AdFirebaseEvents(FirebaseEvent.ads_int_load_success, FirebaseEvent.ads_int_load_fail, FirebaseEvent.ads_int_show_success, FirebaseEvent.ads_int_show_fail, FirebaseEvent.ads_int_show_reject, FirebaseEvent.ads_int_clicked, FirebaseEvent.ads_int_closed, FirebaseEvent.ads_int_request_sent, FirebaseEvent.Intmode_Int_request_to_close_time));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "adUnitId");
        Intrinsics.checkNotNullParameter(adLocal, "adLocal");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
    }
}
