package com.google.ads.mediation.pangle.renderer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.google.ads.mediation.pangle.PangleConstants;
import com.google.ads.mediation.pangle.PangleFactory;
import com.google.ads.mediation.pangle.PangleInitializer;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.ads.mediation.pangle.PangleRequestHelper;
import com.google.ads.mediation.pangle.PangleSdkWrapper;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class PangleAppOpenAd implements MediationAppOpenAd {
    public final MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> a;
    public final PangleInitializer b;
    public final PangleSdkWrapper c;
    public final PangleFactory d;
    public MediationAppOpenAdCallback e;
    public PAGAppOpenAd f;

    public PangleAppOpenAd(@NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback, @NonNull PangleInitializer pangleInitializer, @NonNull PangleSdkWrapper pangleSdkWrapper, @NonNull PangleFactory pangleFactory) {
        this.a = mediationAdLoadCallback;
        this.b = pangleInitializer;
        this.c = pangleSdkWrapper;
        this.d = pangleFactory;
    }

    public void render(@NonNull final MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration) {
        Bundle serverParameters = mediationAppOpenAdConfiguration.getServerParameters();
        final String string = serverParameters.getString(PangleConstants.PLACEMENT_ID);
        if (TextUtils.isEmpty(string)) {
            AdError adErrorCreateAdapterError = PangleConstants.createAdapterError(101, "Failed to load app open ad from Pangle. Missing or invalid Placement ID.");
            Log.e(PangleMediationAdapter.TAG, adErrorCreateAdapterError.toString());
            this.a.onFailure(adErrorCreateAdapterError);
        } else {
            final String bidResponse = mediationAppOpenAdConfiguration.getBidResponse();
            this.b.initialize(mediationAppOpenAdConfiguration.getContext(), serverParameters.getString("appid"), new PangleInitializer.Listener() { // from class: com.google.ads.mediation.pangle.renderer.PangleAppOpenAd.1
                @Override // com.google.ads.mediation.pangle.PangleInitializer.Listener
                public void onInitializeError(@NonNull AdError adError) {
                    Log.w(PangleMediationAdapter.TAG, adError.toString());
                    PangleAppOpenAd.this.a.onFailure(adError);
                }

                @Override // com.google.ads.mediation.pangle.PangleInitializer.Listener
                public void onInitializeSuccess() {
                    PAGAppOpenRequest pAGAppOpenRequestCreatePagAppOpenRequest = PangleAppOpenAd.this.d.createPagAppOpenRequest();
                    pAGAppOpenRequestCreatePagAppOpenRequest.setAdString(bidResponse);
                    PangleRequestHelper.setWatermarkString(pAGAppOpenRequestCreatePagAppOpenRequest, bidResponse, mediationAppOpenAdConfiguration);
                    PangleAppOpenAd.this.c.loadAppOpenAd(string, pAGAppOpenRequestCreatePagAppOpenRequest, new PAGAppOpenAdLoadListener() { // from class: com.google.ads.mediation.pangle.renderer.PangleAppOpenAd.1.1
                        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.rjo
                        public void onError(int i, String str) {
                            AdError adErrorCreateSdkError = PangleConstants.createSdkError(i, str);
                            Log.w(PangleMediationAdapter.TAG, adErrorCreateSdkError.toString());
                            PangleAppOpenAd.this.a.onFailure(adErrorCreateSdkError);
                        }

                        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
                        public void onAdLoaded(PAGAppOpenAd pAGAppOpenAd) {
                            PangleAppOpenAd pangleAppOpenAd = PangleAppOpenAd.this;
                            pangleAppOpenAd.e = (MediationAppOpenAdCallback) pangleAppOpenAd.a.onSuccess(PangleAppOpenAd.this);
                            PangleAppOpenAd.this.f = pAGAppOpenAd;
                        }
                    });
                }
            });
        }
    }

    public void showAd(@NonNull Context context) {
        this.f.setAdInteractionListener(new PAGAppOpenAdInteractionListener() { // from class: com.google.ads.mediation.pangle.renderer.PangleAppOpenAd.2
            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdClicked() {
                if (PangleAppOpenAd.this.e != null) {
                    PangleAppOpenAd.this.e.reportAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdDismissed() {
                if (PangleAppOpenAd.this.e != null) {
                    PangleAppOpenAd.this.e.onAdClosed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdShowed() {
                if (PangleAppOpenAd.this.e != null) {
                    PangleAppOpenAd.this.e.onAdOpened();
                    PangleAppOpenAd.this.e.reportAdImpression();
                }
            }
        });
        if (context instanceof Activity) {
            this.f.show((Activity) context);
        } else {
            this.f.show(null);
        }
    }
}
