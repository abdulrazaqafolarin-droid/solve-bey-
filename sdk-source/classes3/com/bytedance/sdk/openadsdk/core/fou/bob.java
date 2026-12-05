package com.bytedance.sdk.openadsdk.core.fou;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.dgq.fax;
import com.bytedance.sdk.openadsdk.core.dgq.gm;
import com.bytedance.sdk.openadsdk.core.model.uml;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends fou {
    private int dgq;
    private int nn;
    private com.bytedance.sdk.openadsdk.kq.kq.oq syt;

    public bob(@NonNull Context context, uml umlVar, AdSlot adSlot, boolean z2) {
        super(context, umlVar, adSlot, z2);
        this.dgq = 1;
        this.nn = -1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.fou.fou
    public void bob() {
        gm gmVar = new gm(this.kq, this.bob, this.fou, this.rhi, this.rjo) { // from class: com.bytedance.sdk.openadsdk.core.fou.bob.1
            @Override // com.bytedance.sdk.openadsdk.core.dgq.fax
            public com.bytedance.sdk.openadsdk.ou.oq.csi.kq bob(int i) {
                return bob.this.kq(super.bob(i));
            }
        };
        this.oq = gmVar;
        com.bytedance.sdk.openadsdk.core.wki.oq.bob videoController = gmVar.getVideoController();
        if (videoController != null) {
            videoController.fou(this.dgq);
        }
        addView(this.oq, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.csi;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
        fax faxVar = this.oq;
        if (faxVar != null) {
            ((gm) faxVar).setVideoAdListener(new com.bytedance.sdk.openadsdk.kq.oq.bob() { // from class: com.bytedance.sdk.openadsdk.core.fou.bob.2
                @Override // com.bytedance.sdk.openadsdk.kq.oq.bob
                public void bob(PAGNativeAd pAGNativeAd) {
                    if (bob.this.syt != null) {
                        bob.this.syt.kq();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.kq.oq.bob
                public void kq(int i, int i2) {
                }

                @Override // com.bytedance.sdk.openadsdk.kq.oq.bob
                public void kq(PAGNativeAd pAGNativeAd) {
                    if (bob.this.nn == 3) {
                        bob bobVar = bob.this;
                        bobVar.kq(bobVar.syt);
                    } else if (bob.this.nn == 2) {
                        bob.this.kq();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.kq.oq.bob
                public void oq(PAGNativeAd pAGNativeAd) {
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.fou.fou
    public void fou() {
        com.bytedance.sdk.openadsdk.core.wki.oq.bob videoController;
        fax faxVar = this.oq;
        if ((faxVar instanceof gm) && (videoController = ((gm) faxVar).getVideoController()) != null) {
            this.dgq = videoController.bss();
        }
        super.fou();
    }

    public com.bytedance.sdk.openadsdk.multipro.oq.kq getVideoModel() {
        fax faxVar = this.oq;
        if (faxVar != null) {
            return ((gm) faxVar).getVideoModel();
        }
        return null;
    }

    public void kq(com.bytedance.sdk.openadsdk.kq.kq.oq oqVar) {
        fax faxVar = this.oq;
        if (faxVar != null) {
            ((gm) faxVar).mxq();
            this.syt = oqVar;
            this.nn = 3;
        }
    }

    public void oq() {
        fax faxVar = this.oq;
        if (faxVar != null) {
            ((gm) faxVar).sns();
        }
    }

    public void kq() {
        fax faxVar = this.oq;
        if (faxVar != null) {
            ((gm) faxVar).nze();
            this.nn = 2;
        }
    }
}
