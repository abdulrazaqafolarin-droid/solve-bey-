package com.applovin.mediation.rtb;

import android.content.Context;
import androidx.annotation.NonNull;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.mediation.AppLovinExtras;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinSdk;
import com.google.ads.mediation.applovin.AppLovinAdFactory;
import com.google.ads.mediation.applovin.AppLovinInitializer;
import com.google.ads.mediation.applovin.AppLovinRewardedRenderer;
import com.google.ads.mediation.applovin.AppLovinSdkUtilsWrapper;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class AppLovinRtbRewardedRenderer extends AppLovinRewardedRenderer {
    private AppLovinAd appLovinAd;

    public AppLovinRtbRewardedRenderer(@NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback, @NonNull AppLovinInitializer appLovinInitializer, @NonNull AppLovinAdFactory appLovinAdFactory, @NonNull AppLovinSdkUtilsWrapper appLovinSdkUtilsWrapper) {
        super(mediationAdLoadCallback, appLovinInitializer, appLovinAdFactory, appLovinSdkUtilsWrapper);
    }

    public void adReceived(@NonNull AppLovinAd appLovinAd) {
        this.appLovinAd = appLovinAd;
        super.adReceived(appLovinAd);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void loadAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration) {
        AppLovinSdk appLovinSdkRetrieveSdk = ((AppLovinRewardedRenderer) this).appLovinInitializer.retrieveSdk(mediationRewardedAdConfiguration.getContext());
        ((AppLovinRewardedRenderer) this).appLovinSdk = appLovinSdkRetrieveSdk;
        AppLovinIncentivizedInterstitial appLovinIncentivizedInterstitialCreateIncentivizedInterstitial = ((AppLovinRewardedRenderer) this).appLovinAdFactory.createIncentivizedInterstitial(appLovinSdkRetrieveSdk);
        ((AppLovinRewardedRenderer) this).incentivizedInterstitial = appLovinIncentivizedInterstitialCreateIncentivizedInterstitial;
        appLovinIncentivizedInterstitialCreateIncentivizedInterstitial.setExtraInfo(AppLovinExtras.Keys.KEY_WATERMARK, mediationRewardedAdConfiguration.getWatermark());
        ((AppLovinRewardedRenderer) this).networkExtras = mediationRewardedAdConfiguration.getMediationExtras();
        ((AppLovinRewardedRenderer) this).appLovinSdk.getAdService().loadNextAdForAdToken(mediationRewardedAdConfiguration.getBidResponse(), this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showAd(@NonNull Context context) {
        ((AppLovinRewardedRenderer) this).appLovinSdk.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(((AppLovinRewardedRenderer) this).networkExtras));
        ((AppLovinRewardedRenderer) this).incentivizedInterstitial.show(this.appLovinAd, context, this, this, this, this);
    }
}
