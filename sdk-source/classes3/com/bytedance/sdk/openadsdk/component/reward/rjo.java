package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo extends kq<PAGInterstitialAdLoadListener, TTClientBidding> {
    public rjo(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    public int oq() {
        return 8;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    public int rhi() {
        return 5;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    /* JADX INFO: renamed from: oq, reason: merged with bridge method [inline-methods] */
    public TTClientBidding kq(Context context, com.bytedance.sdk.openadsdk.core.model.kq kqVar, AdSlot adSlot) {
        return new wcx(context, kqVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    public void oq(TTClientBidding tTClientBidding) {
        if (tTClientBidding instanceof wcx) {
            ((wcx) tTClientBidding).oq();
        }
    }

    public static rjo kq(Context context) {
        return (rjo) fax.kq(context, 8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    public suf kq() {
        return suf.kq(this.kq, suf.kq.FULL_SCREEN_VIDEO);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    public Object kq(TTClientBidding tTClientBidding) {
        if (tTClientBidding instanceof wcx) {
            return ((wcx) tTClientBidding).kq();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    public void kq(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, int i, String str) {
        pAGInterstitialAdLoadListener.onError(i, str);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    public void kq(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, Object obj) {
        if (pAGInterstitialAdLoadListener == null || obj == null || !(obj instanceof PAGInterstitialAd)) {
            return;
        }
        pAGInterstitialAdLoadListener.onAdLoaded((PAGInterstitialAd) obj);
    }
}
