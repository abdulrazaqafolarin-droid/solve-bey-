package com.bytedance.sdk.openadsdk.csi;

import android.text.TextUtils;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.component.reward.dgq;
import com.bytedance.sdk.openadsdk.component.reward.mxq;
import com.bytedance.sdk.openadsdk.component.reward.rhi;
import com.bytedance.sdk.openadsdk.core.dgq.rjo;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.kq.oq.csi;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.oq;
import com.bytedance.sdk.openadsdk.utils.wol;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq implements IADTypeLoaderFactory {
    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGBannerRequest, PAGBannerAdLoadListener> createBannerAdLoader() {
        return new IADLoader<PAGBannerRequest, PAGBannerAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.csi.kq.2
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, final PAGBannerRequest pAGBannerRequest, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.kq.kq.kq(str, pAGBannerRequest, pAGBannerAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                com.bytedance.sdk.openadsdk.kq.kq.kq(codeId, pAGBannerRequest);
                if (!TextUtils.isEmpty(pAGBannerRequest.getAdString())) {
                    codeId.withBid(pAGBannerRequest.getAdString());
                }
                final PAGBannerSize adSize = pAGBannerRequest.getAdSize();
                if (adSize != null) {
                    if (adSize.getType() == 3) {
                        codeId.setExpressViewAcceptedSize(adSize.getWidth(), adSize.getMaxHeight());
                    } else {
                        codeId.setExpressViewAcceptedSize(adSize.getWidth(), adSize.getHeight());
                    }
                    codeId.setBannerType(adSize.getType());
                }
                final AdSlot adSlotBuild = codeId.setRequestExtraMap(pAGBannerRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.kq.kq.kq kqVar = new com.bytedance.sdk.openadsdk.kq.kq.kq(pAGBannerAdLoadListener);
                com.bytedance.sdk.openadsdk.kq.kq.kq(new syt("loadBannerExpressAd") { // from class: com.bytedance.sdk.openadsdk.csi.kq.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!sns.fou().sns() && wol.ibd()) {
                            kqVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.kq.kq.kq(kqVar)) {
                            return;
                        }
                        PAGBannerSize pAGBannerSize = adSize;
                        if (pAGBannerSize != null && ((pAGBannerSize.getType() == 2 || adSize.getType() == 3) && TextUtils.isEmpty(pAGBannerRequest.getAdString()))) {
                            int iFou = bss.fou(sns.kq());
                            int iRjo = bss.rjo(sns.kq());
                            int height = adSize.getType() == 2 ? adSize.getHeight() : adSize.getMaxHeight();
                            if (adSize.getWidth() > iFou || adSize.getWidth() <= 0 || height > iRjo || height < 0) {
                                kqVar.onError(-19, "The banner size invalid width=" + adSize.getWidth() + ",height=" + height);
                                return;
                            }
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            kqVar.onError(-4, "adslot is null");
                        } else {
                            adSlot.setDurationSlotType(1);
                            rjo.kq(sns.kq()).kq(adSlotBuild, 1, kqVar);
                        }
                    }
                }, kqVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener> createInterstitialAdLoader() {
        return new IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.csi.kq.5
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGInterstitialRequest pAGInterstitialRequest, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.kq.kq.kq(str, pAGInterstitialRequest, pAGInterstitialAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setRequestExtraMap(pAGInterstitialRequest.getExtraInfo()).setCodeId(str);
                com.bytedance.sdk.openadsdk.kq.kq.kq(codeId, pAGInterstitialRequest);
                if (!TextUtils.isEmpty(pAGInterstitialRequest.getAdString())) {
                    codeId.withBid(pAGInterstitialRequest.getAdString());
                }
                final AdSlot adSlotBuild = codeId.build();
                final com.bytedance.sdk.openadsdk.kq.bob.kq kqVar = new com.bytedance.sdk.openadsdk.kq.bob.kq(pAGInterstitialAdLoadListener);
                com.bytedance.sdk.openadsdk.kq.kq.kq(new syt("loadInterstitialAd") { // from class: com.bytedance.sdk.openadsdk.csi.kq.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!sns.fou().sns() && wol.ibd()) {
                            kqVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.kq.kq.kq(kqVar)) {
                            return;
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            kqVar.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            adSlot.setDurationSlotType(8);
                            if (oq.oq()) {
                                com.bytedance.sdk.openadsdk.component.reward.rjo.kq(sns.kq()).kq(adSlotBuild, new com.bytedance.sdk.openadsdk.component.bob.oq(kqVar));
                            } else {
                                rhi.kq(sns.kq()).kq(adSlotBuild, new com.bytedance.sdk.openadsdk.component.bob.oq(kqVar));
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }, kqVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGNativeRequest, PAGNativeAdLoadListener> createNativeAdLoader() {
        return new IADLoader<PAGNativeRequest, PAGNativeAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.csi.kq.3
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGNativeRequest pAGNativeRequest, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.kq.kq.kq(str, pAGNativeRequest, pAGNativeAdLoadListener)) {
                    return;
                }
                final csi csiVar = new csi(pAGNativeAdLoadListener);
                AdSlot.Builder builderWithBid = new AdSlot.Builder().setCodeId(str).withBid(pAGNativeRequest != null ? pAGNativeRequest.getAdString() : null);
                com.bytedance.sdk.openadsdk.kq.kq.kq(builderWithBid, pAGNativeRequest);
                final AdSlot adSlotBuild = builderWithBid.setRequestExtraMap(pAGNativeRequest.getExtraInfo()).build();
                com.bytedance.sdk.openadsdk.kq.kq.kq(new syt("loadFeedAd") { // from class: com.bytedance.sdk.openadsdk.csi.kq.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!sns.fou().sns() && wol.ibd()) {
                            csiVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.kq.kq.kq(csiVar)) {
                            return;
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            csiVar.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            adSlot.setDurationSlotType(5);
                            com.bytedance.sdk.openadsdk.component.oq.kq.kq().kq(sns.kq(), adSlotBuild, csiVar);
                        } catch (Throwable unused) {
                        }
                    }
                }, csiVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener> createOpenAdLoader() {
        return new IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.csi.kq.1
            private int oq;

            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGAppOpenRequest pAGAppOpenRequest, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.kq.kq.kq(str, pAGAppOpenRequest, pAGAppOpenAdLoadListener)) {
                    return;
                }
                AdSlot.Builder builder = new AdSlot.Builder();
                com.bytedance.sdk.openadsdk.kq.kq.kq(builder, pAGAppOpenRequest);
                if (!TextUtils.isEmpty(pAGAppOpenRequest.getAdString())) {
                    builder.withBid(pAGAppOpenRequest.getAdString());
                }
                final AdSlot adSlotBuild = builder.setCodeId(str).setRequestExtraMap(pAGAppOpenRequest.getExtraInfo()).build();
                this.oq = pAGAppOpenRequest.getTimeout();
                final com.bytedance.sdk.openadsdk.kq.fou.kq kqVar = new com.bytedance.sdk.openadsdk.kq.fou.kq(pAGAppOpenAdLoadListener);
                com.bytedance.sdk.openadsdk.kq.kq.kq(new syt("loadSplashAd") { // from class: com.bytedance.sdk.openadsdk.csi.kq.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (!sns.fou().sns() && wol.ibd()) {
                                kqVar.onError(-18, "Blind mode does not allow requesting ads");
                                return;
                            }
                            if (com.bytedance.sdk.openadsdk.kq.kq.kq(kqVar)) {
                                return;
                            }
                            AdSlot adSlot = adSlotBuild;
                            if (adSlot == null) {
                                kqVar.onError(-4, "adslot is null");
                            } else {
                                adSlot.setDurationSlotType(3);
                                com.bytedance.sdk.openadsdk.component.rjo.kq(sns.kq()).kq(adSlotBuild, kqVar, AnonymousClass1.this.oq);
                            }
                        } catch (Throwable th) {
                            fax.kq("ADNFactory", "open component maybe not exist, please check", th);
                        }
                    }
                }, kqVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener> createRewardAdLoader() {
        return new IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.csi.kq.4
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGRewardedRequest pAGRewardedRequest, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.kq.kq.kq(str, pAGRewardedRequest, pAGRewardedAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                if (!TextUtils.isEmpty(pAGRewardedRequest.getAdString())) {
                    codeId.withBid(pAGRewardedRequest.getAdString());
                }
                com.bytedance.sdk.openadsdk.kq.kq.kq(codeId, pAGRewardedRequest);
                final AdSlot adSlotBuild = codeId.setRequestExtraMap(pAGRewardedRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.kq.csi.oq oqVar = new com.bytedance.sdk.openadsdk.kq.csi.oq(pAGRewardedAdLoadListener);
                com.bytedance.sdk.openadsdk.kq.kq.kq(new syt("loadRewardVideoAd") { // from class: com.bytedance.sdk.openadsdk.csi.kq.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!sns.fou().sns() && wol.ibd()) {
                            oqVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.kq.kq.kq(oqVar)) {
                            return;
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            oqVar.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            adSlot.setDurationSlotType(7);
                            if (oq.oq()) {
                                com.bytedance.sdk.openadsdk.component.reward.sns.kq(sns.kq()).kq(adSlotBuild, new dgq(oqVar));
                            } else {
                                mxq.kq(sns.kq()).kq(adSlotBuild, new dgq(oqVar));
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }, oqVar, adSlotBuild);
            }
        };
    }
}
