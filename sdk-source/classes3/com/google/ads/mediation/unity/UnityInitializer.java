package com.google.ads.mediation.unity;

import android.content.Context;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class UnityInitializer {
    public static UnityInitializer b;
    public final UnityAdsWrapper a = new UnityAdsWrapper();

    public static synchronized UnityInitializer a() {
        try {
            if (b == null) {
                b = new UnityInitializer();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public void initializeUnityAds(Context context, String str, IUnityAdsInitializationListener iUnityAdsInitializationListener) {
        if (this.a.isInitialized()) {
            iUnityAdsInitializationListener.onInitializationComplete();
            return;
        }
        MediationMetaData mediationMetaData = this.a.getMediationMetaData(context);
        mediationMetaData.setName("AdMob");
        mediationMetaData.setVersion(this.a.getVersion());
        mediationMetaData.set("adapter_version", BuildConfig.ADAPTER_VERSION);
        mediationMetaData.commit();
        this.a.initialize(context, str, iUnityAdsInitializationListener);
    }
}
