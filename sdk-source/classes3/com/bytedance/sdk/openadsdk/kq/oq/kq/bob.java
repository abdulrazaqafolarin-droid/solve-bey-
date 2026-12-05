package com.bytedance.sdk.openadsdk.kq.oq.kq;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.core.dgq.fax;
import com.bytedance.sdk.openadsdk.core.dgq.gm;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.ubx.csi;
import com.bytedance.sdk.openadsdk.kq.oq.syt;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends syt {
    protected AdSlot dgq;
    protected fax nn;
    protected final Context syt;
    protected String ubx;
    private boolean vvw;

    public bob(@NonNull Context context, uml umlVar, AdSlot adSlot) {
        super(context, umlVar, 5, true);
        this.ubx = "embeded_ad";
        this.vvw = false;
        this.oq.gm(1);
        this.fou.kq(this);
        this.syt = context;
        this.dgq = adSlot;
        kq();
        oq();
    }

    private void oq() {
        fax faxVar = this.nn;
        if (faxVar != null) {
            faxVar.setBackupListener(new com.bytedance.sdk.component.adexpress.oq.bob() { // from class: com.bytedance.sdk.openadsdk.kq.oq.kq.bob.1
                @Override // com.bytedance.sdk.component.adexpress.oq.bob
                public boolean kq(ViewGroup viewGroup, int i) {
                    kq kqVar = new kq(bob.this.nn.getContext());
                    kqVar.setExtraFuncationHelper(((syt) bob.this).fou);
                    kqVar.kq(bob.this.nn);
                    return true;
                }
            });
        }
    }

    public void bob() {
        fax faxVar = this.nn;
        if (faxVar != null) {
            faxVar.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.kq.oq.kq.bob.2
                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f, float f2) {
                    if (!bob.this.nn.mq()) {
                        bob.this.kq(f, f2);
                        if (bob.this.vvw) {
                            bob.this.nn.wcx();
                            return;
                        }
                        return;
                    }
                    bob bobVar = bob.this;
                    Context context = bobVar.syt;
                    uml umlVar = ((syt) bobVar).oq;
                    bob bobVar2 = bob.this;
                    com.bytedance.sdk.openadsdk.kq.oq.oq oqVar = new com.bytedance.sdk.openadsdk.kq.oq.oq(context, umlVar, 5, bobVar2.dgq, ((syt) bobVar2).fou, ((syt) bob.this).kq);
                    bob bobVar3 = bob.this;
                    if (bobVar3 instanceof oq) {
                        oqVar.kq(((gm) bobVar3.fou()).getVideoAdListener());
                    }
                    ((syt) bob.this).fou.kq((com.bytedance.sdk.openadsdk.core.bob.kq) bob.this.nn.getClickCreativeListener());
                    PAGMediaView pAGMediaViewDgq = ((syt) bob.this).fou.dgq();
                    if (pAGMediaViewDgq == null) {
                        pAGMediaViewDgq = new PAGMediaView(bob.this.syt);
                    }
                    bob.this.nn.addView(pAGMediaViewDgq);
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
                public void onAdClicked() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdShow(View view, int i) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i) {
                }
            });
        }
    }

    public void csi() {
        fax faxVar = this.nn;
        if (faxVar != null) {
            faxVar.gm();
        }
    }

    public fax fou() {
        return this.nn;
    }

    public void kq() {
        this.nn = new fax(this.syt, this.oq, this.dgq, this.ubx);
        bob();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(float f, float f2) {
        fax faxVar = this.nn;
        if (faxVar != null && csi.kq(faxVar.getDynamicShowType())) {
            ViewGroup.LayoutParams layoutParams = this.nn.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            } else {
                layoutParams.width = -1;
                layoutParams.height = -1;
            }
            this.nn.setLayoutParams(layoutParams);
            return;
        }
        int iOq = bss.oq(this.syt, f);
        int iOq2 = bss.oq(this.syt, f2);
        ViewGroup.LayoutParams layoutParams2 = this.nn.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(iOq, iOq2);
        } else {
            layoutParams2.width = iOq;
            layoutParams2.height = iOq2;
        }
        this.nn.setLayoutParams(layoutParams2);
    }

    public void kq(boolean z2) {
        this.vvw = z2;
    }
}
