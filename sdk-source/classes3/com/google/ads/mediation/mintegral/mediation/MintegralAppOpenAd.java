package com.google.ads.mediation.mintegral.mediation;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.ads.mediation.mintegral.FlagValueGetter;
import com.google.ads.mediation.mintegral.MintegralConstants;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.ads.mediation.mintegral.MintegralSlotIdentifier;
import com.google.ads.mediation.mintegral.MintegralSplashAdWrapper;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.mbridge.msdk.out.MBSplashLoadWithCodeListener;
import com.mbridge.msdk.out.MBSplashShowListener;
import com.mbridge.msdk.out.MBridgeIds;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class MintegralAppOpenAd extends MBSplashLoadWithCodeListener implements MediationAppOpenAd, MBSplashShowListener {
    protected final MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> adLoadCallback;
    protected MediationAppOpenAdCallback appOpenAdCallback;
    protected final FlagValueGetter flagValueGetter;
    protected MintegralSlotIdentifier mintegralSlotIdentifier;
    protected MintegralSplashAdWrapper splashAdWrapper;

    public MintegralAppOpenAd(@NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback, FlagValueGetter flagValueGetter) {
        this.adLoadCallback = mediationAdLoadCallback;
        this.flagValueGetter = flagValueGetter;
    }

    public abstract void loadAd(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration);

    public void onAdClicked(MBridgeIds mBridgeIds) {
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.appOpenAdCallback;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.reportAdClicked();
        }
    }

    public void onDismiss(MBridgeIds mBridgeIds, int i) {
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.appOpenAdCallback;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.onAdClosed();
        }
        MintegralSplashAdWrapper mintegralSplashAdWrapper = this.splashAdWrapper;
        if (mintegralSplashAdWrapper != null) {
            mintegralSplashAdWrapper.onDestroy();
        }
    }

    public void onLoadFailedWithCode(MBridgeIds mBridgeIds, int i, String str, int i2) {
        MintegralSlotIdentifier mintegralSlotIdentifier;
        if (this.flagValueGetter.shouldRestrictMultipleAdLoads() && (mintegralSlotIdentifier = this.mintegralSlotIdentifier) != null) {
            MintegralMediationAdapter.loadedSlotIdentifiers.remove(mintegralSlotIdentifier);
        }
        AdError adErrorCreateSdkError = MintegralConstants.createSdkError(i, str);
        Log.d(MintegralMediationAdapter.TAG, adErrorCreateSdkError.toString());
        this.adLoadCallback.onFailure(adErrorCreateSdkError);
    }

    public void onLoadSuccessed(MBridgeIds mBridgeIds, int i) {
        this.appOpenAdCallback = (MediationAppOpenAdCallback) this.adLoadCallback.onSuccess(this);
    }

    public void onShowFailed(MBridgeIds mBridgeIds, String str) {
        MintegralSlotIdentifier mintegralSlotIdentifier;
        if (this.flagValueGetter.shouldRestrictMultipleAdLoads() && (mintegralSlotIdentifier = this.mintegralSlotIdentifier) != null) {
            MintegralMediationAdapter.loadedSlotIdentifiers.remove(mintegralSlotIdentifier);
        }
        if (this.appOpenAdCallback != null) {
            AdError adErrorCreateSdkError = MintegralConstants.createSdkError(100, str);
            Log.w(MintegralMediationAdapter.TAG, adErrorCreateSdkError.toString());
            this.appOpenAdCallback.onAdFailedToShow(adErrorCreateSdkError);
        }
    }

    public void onShowSuccessed(MBridgeIds mBridgeIds) {
        MintegralSlotIdentifier mintegralSlotIdentifier;
        if (this.flagValueGetter.shouldRestrictMultipleAdLoads() && (mintegralSlotIdentifier = this.mintegralSlotIdentifier) != null) {
            MintegralMediationAdapter.loadedSlotIdentifiers.remove(mintegralSlotIdentifier);
        }
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.appOpenAdCallback;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.onAdOpened();
            this.appOpenAdCallback.reportAdImpression();
        }
    }

    public void onZoomOutPlayFinish(MBridgeIds mBridgeIds) {
    }

    public void onZoomOutPlayStart(MBridgeIds mBridgeIds) {
    }

    public void isSupportZoomOut(MBridgeIds mBridgeIds, boolean z2) {
    }

    public void onAdTick(MBridgeIds mBridgeIds, long j) {
    }
}
