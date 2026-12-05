package com.google.ads.mediation.unity;

import androidx.annotation.NonNull;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.services.banners.BannerView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class UnityBannerViewWrapper {
    public final BannerView a;

    public UnityBannerViewWrapper(@NonNull BannerView bannerView) {
        this.a = bannerView;
    }

    public BannerView getBannerView() {
        return this.a;
    }

    public void load(UnityAdsLoadOptions unityAdsLoadOptions) {
        this.a.load(unityAdsLoadOptions);
    }

    public void setListener(BannerView.IListener iListener) {
        this.a.setListener(iListener);
    }
}
