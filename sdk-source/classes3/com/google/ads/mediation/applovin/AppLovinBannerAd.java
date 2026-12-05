package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class AppLovinBannerAd implements MediationBannerAd, AppLovinAdLoadListener, AppLovinAdDisplayListener, AppLovinAdClickListener, AppLovinAdViewEventListener {
    public static final String h = "AppLovinBannerAd";
    public AppLovinAdViewWrapper a;
    public AppLovinSdk b;
    public String c;
    public final AppLovinInitializer d;
    public final AppLovinAdFactory e;
    public final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> f;
    public MediationBannerAdCallback g;

    public AppLovinBannerAd(@NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback, @NonNull AppLovinInitializer appLovinInitializer, @NonNull AppLovinAdFactory appLovinAdFactory) {
        this.f = mediationAdLoadCallback;
        this.d = appLovinInitializer;
        this.e = appLovinAdFactory;
    }

    public static AppLovinBannerAd newInstance(@NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback, @NonNull AppLovinInitializer appLovinInitializer, @NonNull AppLovinAdFactory appLovinAdFactory) {
        return new AppLovinBannerAd(mediationAdLoadCallback, appLovinInitializer, appLovinAdFactory);
    }

    public void adClicked(AppLovinAd appLovinAd) {
        Log.d(h, "Banner clicked.");
        MediationBannerAdCallback mediationBannerAdCallback = this.g;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdClicked();
        }
    }

    public void adClosedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        Log.d(h, "Banner closed fullscreen.");
        MediationBannerAdCallback mediationBannerAdCallback = this.g;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdClosed();
        }
    }

    public void adDisplayed(AppLovinAd appLovinAd) {
        Log.d(h, "Banner displayed.");
        MediationBannerAdCallback mediationBannerAdCallback = this.g;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdOpened();
        }
    }

    public void adFailedToDisplay(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
        Log.w(h, "Banner failed to display: " + appLovinAdViewDisplayErrorCode);
    }

    public void adHidden(AppLovinAd appLovinAd) {
        Log.d(h, "Banner dismissed.");
    }

    public void adLeftApplication(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        Log.d(h, "Banner left application.");
        MediationBannerAdCallback mediationBannerAdCallback = this.g;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdLeftApplication();
        }
    }

    public void adOpenedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        Log.d(h, "Banner opened fullscreen.");
        MediationBannerAdCallback mediationBannerAdCallback = this.g;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdOpened();
        }
    }

    public void adReceived(AppLovinAd appLovinAd) {
        Log.d(h, "Banner did load ad for zone: " + this.c);
        this.a.renderAd(appLovinAd);
        this.g = (MediationBannerAdCallback) this.f.onSuccess(this);
    }

    public void failedToReceiveAd(int i) {
        AdError adError = AppLovinUtils.getAdError(i);
        Log.w(h, "Failed to load banner ad with error: " + i);
        this.f.onFailure(adError);
    }

    @NonNull
    public View getView() {
        return this.a.getAppLovinAdView();
    }

    public void loadAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration) {
        final Context context = mediationBannerAdConfiguration.getContext();
        final Bundle serverParameters = mediationBannerAdConfiguration.getServerParameters();
        final AdSize adSize = mediationBannerAdConfiguration.getAdSize();
        String string = serverParameters.getString("sdkKey");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(110, "Missing or invalid SDK Key.", AppLovinMediationAdapter.ERROR_DOMAIN);
            Log.e(h, adError.getMessage());
            this.f.onFailure(adError);
            return;
        }
        final AppLovinAdSize appLovinAdSizeAppLovinAdSizeFromAdMobAdSize = AppLovinUtils.appLovinAdSizeFromAdMobAdSize(context, adSize);
        if (appLovinAdSizeAppLovinAdSizeFromAdMobAdSize != null) {
            this.d.initialize(context, string, new AppLovinInitializer.OnInitializeSuccessListener() { // from class: com.google.ads.mediation.applovin.AppLovinBannerAd.1
                @Override // com.google.ads.mediation.applovin.AppLovinInitializer.OnInitializeSuccessListener
                public void onInitializeSuccess() {
                    AppLovinBannerAd appLovinBannerAd = AppLovinBannerAd.this;
                    appLovinBannerAd.b = appLovinBannerAd.d.retrieveSdk(context);
                    AppLovinBannerAd.this.c = AppLovinUtils.retrieveZoneId(serverParameters);
                    Log.d(AppLovinBannerAd.h, "Requesting banner of size " + appLovinAdSizeAppLovinAdSizeFromAdMobAdSize + " for zone: " + AppLovinBannerAd.this.c);
                    AppLovinBannerAd appLovinBannerAd2 = AppLovinBannerAd.this;
                    appLovinBannerAd2.a = appLovinBannerAd2.e.a(AppLovinBannerAd.this.b, appLovinAdSizeAppLovinAdSizeFromAdMobAdSize, adSize, context);
                    AppLovinBannerAd.this.a.setAdDisplayListener(AppLovinBannerAd.this);
                    AppLovinBannerAd.this.a.setAdClickListener(AppLovinBannerAd.this);
                    AppLovinBannerAd.this.a.setAdViewEventListener(AppLovinBannerAd.this);
                    if (TextUtils.isEmpty(AppLovinBannerAd.this.c)) {
                        AppLovinBannerAd.this.b.getAdService().loadNextAd(appLovinAdSizeAppLovinAdSizeFromAdMobAdSize, AppLovinBannerAd.this);
                    } else {
                        AppLovinBannerAd.this.b.getAdService().loadNextAdForZoneId(AppLovinBannerAd.this.c, AppLovinBannerAd.this);
                    }
                }
            });
            return;
        }
        AdError adError2 = new AdError(101, "Failed to request banner with unsupported size.", AppLovinMediationAdapter.ERROR_DOMAIN);
        Log.e(h, adError2.getMessage());
        this.f.onFailure(adError2);
    }
}
