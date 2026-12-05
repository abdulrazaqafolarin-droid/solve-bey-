package com.google.ads.mediation.unity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.metadata.MetaData;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class UnityRewardedAd implements MediationRewardedAd {
    public final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> a;
    public final UnityInitializer b;
    public final UnityAdsLoader c;

    @Nullable
    public MediationRewardedAdCallback d;

    @Nullable
    public String e;

    @Nullable
    public String f;
    public final String g;

    @VisibleForTesting
    public final IUnityAdsLoadListener h = new IUnityAdsLoadListener() { // from class: com.google.ads.mediation.unity.UnityRewardedAd.1
        public void onUnityAdsAdLoaded(String str) {
            Log.d(UnityMediationAdapter.TAG, String.format("Unity Ads rewarded ad successfully loaded placement ID: %s", str));
            UnityRewardedAd.this.e = str;
            UnityRewardedAd unityRewardedAd = UnityRewardedAd.this;
            unityRewardedAd.d = (MediationRewardedAdCallback) unityRewardedAd.a.onSuccess(UnityRewardedAd.this);
        }

        public void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
            UnityRewardedAd.this.e = str;
            AdError adErrorC = UnityAdsAdapterUtils.c(unityAdsLoadError, str2);
            Log.w(UnityMediationAdapter.TAG, adErrorC.toString());
            UnityRewardedAd.this.a.onFailure(adErrorC);
        }
    };

    @VisibleForTesting
    public final IUnityAdsShowListener i = new IUnityAdsShowListener() { // from class: com.google.ads.mediation.unity.UnityRewardedAd.2
        public void onUnityAdsShowClick(String str) {
            if (UnityRewardedAd.this.d != null) {
                UnityRewardedAd.this.d.reportAdClicked();
            }
        }

        public void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
            if (UnityRewardedAd.this.d == null) {
                return;
            }
            if (unityAdsShowCompletionState == UnityAds.UnityAdsShowCompletionState.COMPLETED) {
                UnityRewardedAd.this.d.onVideoComplete();
                UnityRewardedAd.this.d.onUserEarnedReward();
            }
            UnityRewardedAd.this.d.onAdClosed();
        }

        public void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
            if (UnityRewardedAd.this.d != null) {
                UnityRewardedAd.this.d.onAdFailedToShow(UnityAdsAdapterUtils.d(unityAdsShowError, str2));
            }
        }

        public void onUnityAdsShowStart(String str) {
            if (UnityRewardedAd.this.d == null) {
                return;
            }
            UnityRewardedAd.this.d.onAdOpened();
            UnityRewardedAd.this.d.reportAdImpression();
            UnityRewardedAd.this.d.onVideoStart();
        }
    };

    public class UnityAdsInitializationListener implements IUnityAdsInitializationListener {
        public final Context a;
        public final String b;
        public final String c;

        @Nullable
        public final String d;

        public UnityAdsInitializationListener(Context context, String str, @Nullable String str2, String str3) {
            this.a = context;
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        public void onInitializationComplete() {
            Log.d(UnityMediationAdapter.TAG, String.format("Unity Ads is initialized for game ID '%s' and can now load rewarded ad with placement ID: %s", this.b, this.c));
            UnityAdsAdapterUtils.setUnityAdsPrivacy(MobileAds.getRequestConfiguration(), new MetaData(this.a));
            UnityRewardedAd.this.f = UUID.randomUUID().toString();
            UnityAdsLoadOptions unityAdsLoadOptionsCreateUnityAdsLoadOptionsWithId = UnityRewardedAd.this.c.createUnityAdsLoadOptionsWithId(UnityRewardedAd.this.f);
            String str = this.d;
            if (str != null) {
                unityAdsLoadOptionsCreateUnityAdsLoadOptionsWithId.setAdMarkup(str);
            }
            UnityRewardedAd.this.c.load(this.c, unityAdsLoadOptionsCreateUnityAdsLoadOptionsWithId, UnityRewardedAd.this.h);
        }

        public void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
            AdError adErrorB = UnityAdsAdapterUtils.b(unityAdsInitializationError, String.format("Unity Ads initialization failed for game ID '%s' with error message: %s", this.b, str));
            Log.w(UnityMediationAdapter.TAG, adErrorB.toString());
            UnityRewardedAd.this.a.onFailure(adErrorB);
        }
    }

    public UnityRewardedAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback, @NonNull UnityInitializer unityInitializer, @NonNull UnityAdsLoader unityAdsLoader) {
        this.g = mediationRewardedAdConfiguration.getWatermark();
        this.a = mediationAdLoadCallback;
        this.b = unityInitializer;
        this.c = unityAdsLoader;
    }

    public void loadAd(MediationRewardedAdConfiguration mediationRewardedAdConfiguration) {
        Context context = mediationRewardedAdConfiguration.getContext();
        Bundle serverParameters = mediationRewardedAdConfiguration.getServerParameters();
        String string = serverParameters.getString("gameId");
        String string2 = serverParameters.getString("zoneId");
        if (UnityAdsAdapterUtils.areValidIds(string, string2)) {
            this.b.initializeUnityAds(context, string, new UnityAdsInitializationListener(context, string, string2, mediationRewardedAdConfiguration.getBidResponse()));
        } else {
            AdError adError = new AdError(101, "Missing or invalid server parameters.", "com.google.ads.mediation.unity");
            Log.w(UnityMediationAdapter.TAG, adError.toString());
            this.a.onFailure(adError);
        }
    }

    public void showAd(@NonNull Context context) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (this.e == null) {
                Log.w(UnityMediationAdapter.TAG, "Unity Ads received call to show before successfully loading an ad.");
            }
            UnityAdsShowOptions unityAdsShowOptionsCreateUnityAdsShowOptionsWithId = this.c.createUnityAdsShowOptionsWithId(this.f);
            unityAdsShowOptionsCreateUnityAdsShowOptionsWithId.set("watermark", this.g);
            this.c.show(activity, this.e, unityAdsShowOptionsCreateUnityAdsShowOptionsWithId, this.i);
            return;
        }
        AdError adError = new AdError(105, "Unity Ads requires an Activity context to load ads.", "com.google.ads.mediation.unity");
        Log.e(UnityMediationAdapter.TAG, adError.toString());
        MediationRewardedAdCallback mediationRewardedAdCallback = this.d;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdFailedToShow(adError);
        }
    }
}
