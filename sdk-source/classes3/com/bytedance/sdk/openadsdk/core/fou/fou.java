package com.bytedance.sdk.openadsdk.core.fou;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.dgq.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends com.bytedance.sdk.openadsdk.core.rhi.bob {
    protected uml bob;
    protected PAGBannerAdWrapperListener csi;
    private boolean dgq;
    protected AdSlot fou;
    protected final Context kq;
    protected fax oq;
    protected String rhi;
    protected boolean rjo;
    private int syt;

    public fou(@NonNull Context context, uml umlVar, AdSlot adSlot, boolean z2) {
        super(context);
        this.rhi = "banner_ad";
        this.rjo = false;
        this.syt = -1;
        this.dgq = false;
        if (umlVar != null && umlVar.fm() != 2) {
            umlVar.gm(1);
        }
        this.rjo = z2;
        this.kq = context;
        this.bob = umlVar;
        this.fou = adSlot;
        bob();
        AdSlot adSlot2 = this.fou;
        if (adSlot2 != null) {
            kq(adSlot2.getExpressViewAcceptedWidth(), this.fou.getExpressViewAcceptedHeight());
        }
    }

    public void bob() {
        fax faxVar = new fax(this.kq, this.bob, this.fou, this.rhi) { // from class: com.bytedance.sdk.openadsdk.core.fou.fou.1
            @Override // com.bytedance.sdk.openadsdk.core.dgq.fax
            public com.bytedance.sdk.openadsdk.ou.oq.csi.kq bob(int i) {
                return fou.this.kq(super.bob(i));
            }
        };
        this.oq = faxVar;
        addView(faxVar, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.csi;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
    }

    public void csi() {
        fax faxVar = this.oq;
        if (faxVar != null) {
            faxVar.gm();
        }
    }

    public void fou() {
        if (this.oq != null) {
            com.bytedance.sdk.openadsdk.core.dgq.oq().rhi(this.oq.getClosedListenerKey());
            removeView(this.oq);
            this.oq.vvw();
            this.oq = null;
        }
        com.bytedance.sdk.openadsdk.core.dgq.oq().mq();
    }

    public fax getCurView() {
        return this.oq;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.oq == null) {
            bob();
        }
        com.bytedance.sdk.openadsdk.utils.fou.kq(this, this.bob);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setCurrentIndex(int i) {
        this.syt = i;
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.csi = pAGBannerAdWrapperListener;
        fax faxVar = this.oq;
        if (faxVar != null) {
            faxVar.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.csi() { // from class: com.bytedance.sdk.openadsdk.core.fou.fou.2
                @Override // com.bytedance.sdk.openadsdk.core.widget.csi
                public void kq() {
                    fou.this.csi.onAdClicked();
                }
            });
            this.oq.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.core.fou.fou.3
                @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
                public void onAdClicked() {
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2;
                    uml umlVar = fou.this.bob;
                    if (umlVar == null || !umlVar.rn() || (pAGBannerAdWrapperListener2 = fou.this.csi) == null) {
                        return;
                    }
                    pAGBannerAdWrapperListener2.onAdClicked();
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i) {
                    fou fouVar = fou.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = fouVar.csi;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderFail(fouVar, str, i);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f, float f2) {
                    fax faxVar2 = fou.this.oq;
                    if (faxVar2 != null) {
                        faxVar2.setSoundMute(true);
                        if (com.bytedance.sdk.openadsdk.core.ubx.csi.kq(fou.this.oq.getDynamicShowType())) {
                            fou fouVar = fou.this;
                            AdSlot adSlot = fouVar.fou;
                            if (adSlot != null) {
                                fouVar.kq(adSlot.getExpressViewAcceptedWidth(), fou.this.fou.getExpressViewAcceptedHeight());
                            }
                        } else {
                            fou.this.kq(f, f2);
                        }
                    }
                    if (fou.this.dgq) {
                        fou.this.oq.wcx();
                    }
                    fou fouVar2 = fou.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = fouVar2.csi;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderSuccess(fouVar2, f, f2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdShow(View view, int i) {
                }
            });
        }
    }

    public void setIsShow(boolean z2) {
        this.dgq = z2;
    }

    public com.bytedance.sdk.openadsdk.ou.oq.csi.kq kq(com.bytedance.sdk.openadsdk.ou.oq.csi.kq kqVar) {
        int i;
        if (this.rjo && (i = this.syt) >= 0) {
            kqVar.oq = i;
        }
        return kqVar;
    }

    public void kq(float f, float f2) {
        int iOq = bss.oq(this.kq, f);
        int iOq2 = bss.oq(this.kq, f2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iOq, iOq2);
        }
        layoutParams.width = iOq;
        layoutParams.height = iOq2;
        setLayoutParams(layoutParams);
    }
}
