package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class sns extends kq<PAGRewardedAdLoadListener, TTClientBidding> {
    public sns(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    public int oq() {
        return 7;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    public int rhi() {
        return 6;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    /* JADX INFO: renamed from: oq, reason: merged with bridge method [inline-methods] */
    public TTClientBidding kq(Context context, com.bytedance.sdk.openadsdk.core.model.kq kqVar, AdSlot adSlot) {
        return new gm(context, kqVar, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    public void oq(TTClientBidding tTClientBidding) {
        if (tTClientBidding instanceof gm) {
            ((gm) tTClientBidding).oq();
        }
    }

    public static sns kq(Context context) {
        return (sns) fax.kq(context, 7);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    public suf kq() {
        return suf.kq(this.kq, suf.kq.REWARD_VIDEO);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    public Object kq(TTClientBidding tTClientBidding) {
        if (tTClientBidding instanceof gm) {
            return ((gm) tTClientBidding).kq();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    public void kq(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, int i, String str) {
        pAGRewardedAdLoadListener.onError(i, str);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq
    public void kq(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, Object obj) {
        if (pAGRewardedAdLoadListener == null || obj == null || !(obj instanceof PAGRewardedAd)) {
            return;
        }
        pAGRewardedAdLoadListener.onAdLoaded((PAGRewardedAd) obj);
    }
}
