package com.bytedance.sdk.openadsdk.component.bob;

import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.fou.nn;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq implements com.bytedance.sdk.openadsdk.kq.bob.oq {
    private final uml fou;
    private final PAGInterstitialAdInteractionListener kq;
    private final AtomicBoolean oq = new AtomicBoolean(false);
    private final AtomicBoolean bob = new AtomicBoolean(false);

    public kq(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        this.kq = pAGInterstitialAdInteractionListener;
        this.fou = kqVar != null ? kqVar.rhi() : null;
    }

    @Override // com.bytedance.sdk.openadsdk.kq.bob.oq
    public void kq() {
        nn.kq("show_callback", this.bob.get(), this.oq.get(), this.fou);
        if (this.oq.compareAndSet(false, true)) {
            fax.kq("BVA", "full video onAdShow");
            PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.kq;
            if (pAGInterstitialAdInteractionListener != null) {
                pAGInterstitialAdInteractionListener.onAdShowed();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.kq;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.kq.bob.oq
    public void oq() {
        nn.kq("close_callback", this.bob.get(), this.oq.get(), this.fou);
        if (this.bob.compareAndSet(false, true)) {
            fax.kq("BVA", "full video onAdClose");
            PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.kq;
            if (pAGInterstitialAdInteractionListener != null) {
                pAGInterstitialAdInteractionListener.onAdDismissed();
            }
        }
    }
}
