package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.uml;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ubx implements com.bytedance.sdk.openadsdk.kq.csi.kq {
    private final AtomicBoolean bob;
    private final AtomicBoolean csi;
    private final AtomicBoolean fou;
    private final PAGRewardedAdInteractionListener kq;
    private final PAGRewardedAdInteractionCallback oq;
    private final uml rhi;

    public ubx(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        this.bob = new AtomicBoolean(false);
        this.fou = new AtomicBoolean(false);
        this.csi = new AtomicBoolean(false);
        this.kq = pAGRewardedAdInteractionListener;
        this.oq = null;
        this.rhi = kqVar != null ? kqVar.rhi() : null;
    }

    @Override // com.bytedance.sdk.openadsdk.kq.csi.kq
    public void kq() {
        this.bob.get();
        com.bytedance.sdk.openadsdk.fou.nn.kq("show_callback", this.fou.get(), this.bob.get(), this.rhi);
        if (this.bob.compareAndSet(false, true)) {
            com.bytedance.sdk.component.utils.fax.kq("BVA", "reward video onAdShow");
            PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.kq;
            if (pAGRewardedAdInteractionListener != null) {
                pAGRewardedAdInteractionListener.onAdShowed();
                return;
            }
            PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.oq;
            if (pAGRewardedAdInteractionCallback != null) {
                pAGRewardedAdInteractionCallback.onAdShowed();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.kq;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdClicked();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.oq;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.kq.csi.kq
    public void oq() {
        this.fou.get();
        com.bytedance.sdk.openadsdk.fou.nn.kq("close_callback", this.fou.get(), this.bob.get(), this.rhi);
        if (this.fou.compareAndSet(false, true)) {
            com.bytedance.sdk.component.utils.fax.kq("BVA", "reward video onAdClose");
            PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.kq;
            if (pAGRewardedAdInteractionListener != null) {
                pAGRewardedAdInteractionListener.onAdDismissed();
                return;
            }
            PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.oq;
            if (pAGRewardedAdInteractionCallback != null) {
                pAGRewardedAdInteractionCallback.onAdDismissed();
            }
        }
    }

    public ubx(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        this.bob = new AtomicBoolean(false);
        this.fou = new AtomicBoolean(false);
        this.csi = new AtomicBoolean(false);
        this.oq = pAGRewardedAdInteractionCallback;
        this.kq = null;
        this.rhi = kqVar != null ? kqVar.rhi() : null;
    }

    @Override // com.bytedance.sdk.openadsdk.kq.csi.kq
    public void kq(boolean z2, int i, String str, int i2, String str2) {
        if (this.csi.compareAndSet(false, true)) {
            com.bytedance.sdk.component.utils.fax.kq("BVA", "reward video onRewardVerify");
            PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.kq;
            if (pAGRewardedAdInteractionListener != null) {
                if (z2) {
                    pAGRewardedAdInteractionListener.onUserEarnedReward(new PAGRewardItem(i, str));
                    return;
                } else {
                    pAGRewardedAdInteractionListener.onUserEarnedRewardFail(i2, str2);
                    return;
                }
            }
            PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.oq;
            if (pAGRewardedAdInteractionCallback != null) {
                if (z2) {
                    pAGRewardedAdInteractionCallback.onUserEarnedReward(new PAGRewardItem(i, str));
                } else {
                    pAGRewardedAdInteractionCallback.onUserEarnedRewardFail(new PAGErrorModel(i2, str2));
                }
            }
        }
    }
}
