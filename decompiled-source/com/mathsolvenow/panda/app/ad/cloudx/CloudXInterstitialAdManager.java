package com.mathsolvenow.panda.app.ad.cloudx;

import android.app.Activity;
import android.content.Context;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdStatus;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.manager.AdFirebaseEvents;
import io.cloudx.sdk.CloudX;
import io.cloudx.sdk.CloudXAd;
import io.cloudx.sdk.CloudXAdRevenueListener;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXInterstitialAd;
import io.cloudx.sdk.CloudXInterstitialListener;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXInterstitialAdManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0014JT\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000622\u0010\u000f\u001a.\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u000e0\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0002H\u0014J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0002H\u0014¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/cloudx/CloudXInterstitialAdManager;", "Lcom/mathsolvenow/panda/app/ad/cloudx/CloudXBaseAdManager;", "Lio/cloudx/sdk/CloudXInterstitialAd;", "context", "Landroid/content/Context;", "adUnitId", "", "adPosition", "Lcom/mathsolvenow/panda/app/ad/AdPosition;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/mathsolvenow/panda/app/ad/AdPosition;)V", "isAdReadyInternal", "", "createAndLoadInternal", "", "onLoadCallback", "Lkotlin/Function5;", "Lcom/mathsolvenow/panda/app/ad/AdStatus;", "", "", "onShowEventCallback", "Lcom/mathsolvenow/panda/app/ad/cloudx/CloudXShowEventCallback;", "showAdInternal", "activity", "Landroid/app/Activity;", "ad", "destroyAdInternal", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudXInterstitialAdManager extends CloudXBaseAdManager<CloudXInterstitialAd> {
    public CloudXInterstitialAdManager() {
        this(null, null, null, 7, null);
    }

    @Override // com.mathsolvenow.panda.app.ad.cloudx.CloudXBaseAdManager
    public void createAndLoadInternal(@NotNull Context context, @NotNull String adUnitId, @NotNull final Function5<? super AdStatus, ? super Integer, ? super String, ? super String, ? super Double, Unit> onLoadCallback, @NotNull final CloudXShowEventCallback onShowEventCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(onLoadCallback, "onLoadCallback");
        Intrinsics.checkNotNullParameter(onShowEventCallback, "onShowEventCallback");
        CloudXInterstitialAd cloudXInterstitialAdCreateInterstitial = CloudX.createInterstitial(context, adUnitId);
        setAd(cloudXInterstitialAdCreateInterstitial);
        cloudXInterstitialAdCreateInterstitial.setListener(new CloudXInterstitialListener() { // from class: com.mathsolvenow.panda.app.ad.cloudx.CloudXInterstitialAdManager.createAndLoadInternal.1
            public void onAdClicked(CloudXAd cloudXAd) {
                Intrinsics.checkNotNullParameter(cloudXAd, "cloudXAd");
                onShowEventCallback.onAdClicked();
            }

            public void onAdDisplayFailed(CloudXAd cloudXAd, CloudXError error) {
                Intrinsics.checkNotNullParameter(cloudXAd, "cloudXAd");
                Intrinsics.checkNotNullParameter(error, "error");
                onShowEventCallback.onAdShowFailed(Integer.valueOf(error.getCode().getCode()), error.getMessage());
            }

            public void onAdDisplayed(CloudXAd cloudXAd) {
                Intrinsics.checkNotNullParameter(cloudXAd, "cloudXAd");
                onShowEventCallback.onAdShown();
            }

            public void onAdHidden(CloudXAd cloudXAd) {
                Intrinsics.checkNotNullParameter(cloudXAd, "cloudXAd");
                onShowEventCallback.onAdHidden();
            }

            public void onAdLoadFailed(String adUnitId2, CloudXError error) {
                Intrinsics.checkNotNullParameter(adUnitId2, "adUnitId");
                Intrinsics.checkNotNullParameter(error, "error");
                onLoadCallback.invoke(AdStatus.FAIL, Integer.valueOf(error.getCode().getCode()), error.getMessage(), (Object) null, (Object) null);
            }

            public void onAdLoaded(CloudXAd cloudXAd) {
                Intrinsics.checkNotNullParameter(cloudXAd, "cloudXAd");
                LogUtils.INSTANCE.debugInfo("CloudXInterstitial", "onAdLoaded network=" + cloudXAd.getNetworkName() + ",revenue:" + cloudXAd.getRevenue() + " ，coutry:" + cloudXAd.getPlacement());
                onLoadCallback.invoke(AdStatus.SUCCESS, (Object) null, (Object) null, cloudXAd.getNetworkName(), Double.valueOf(cloudXAd.getRevenue()));
            }
        });
        cloudXInterstitialAdCreateInterstitial.setRevenueListener(new CloudXAdRevenueListener() { // from class: com.mathsolvenow.panda.app.ad.cloudx.CloudXInterstitialAdManager.createAndLoadInternal.2
            public void onAdRevenuePaid(CloudXAd cloudXAd) {
                Intrinsics.checkNotNullParameter(cloudXAd, "cloudXAd");
                onShowEventCallback.onAdRevenuePaid(cloudXAd.getRevenue(), cloudXAd.getNetworkName());
            }
        });
        cloudXInterstitialAdCreateInterstitial.load();
    }

    @Override // com.mathsolvenow.panda.app.ad.cloudx.CloudXBaseAdManager
    public boolean isAdReadyInternal() {
        CloudXInterstitialAd ad = getAd();
        return ad != null && ad.isAdReady();
    }

    public /* synthetic */ CloudXInterstitialAdManager(Context context, String str, AdPosition adPosition, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? KtxKt.getAppContext() : context, (i & 2) != 0 ? CloudXAdUnitIds.INSTANCE.getOCR_INTERSTITIAL() : str, (i & 4) != 0 ? AdPosition.Ocr : adPosition);
    }

    @Override // com.mathsolvenow.panda.app.ad.cloudx.CloudXBaseAdManager
    public void destroyAdInternal(@NotNull CloudXInterstitialAd ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ad.destroy();
    }

    @Override // com.mathsolvenow.panda.app.ad.cloudx.CloudXBaseAdManager
    public void showAdInternal(@NotNull Activity activity, @NotNull CloudXInterstitialAd ad) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ad, "ad");
        ad.show(activity);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudXInterstitialAdManager(@NotNull Context context, @NotNull String str, @NotNull AdPosition adPosition) {
        super(context, str, AdType.INTERSTITIAL, adPosition, new AdFirebaseEvents(FirebaseEvent.ads_int_load_success, FirebaseEvent.ads_int_load_fail, FirebaseEvent.ads_int_show_success, FirebaseEvent.ads_int_show_fail, FirebaseEvent.ads_int_show_reject, FirebaseEvent.ads_int_clicked, FirebaseEvent.ads_int_closed, FirebaseEvent.ads_int_request_sent, FirebaseEvent.Intmode_Int_request_to_close_time));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "adUnitId");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
    }
}
