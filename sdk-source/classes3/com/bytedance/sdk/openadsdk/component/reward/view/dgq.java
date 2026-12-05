package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardFullExpressAdListenerProxy;
import com.bytedance.sdk.openadsdk.core.dgq.nze;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq {
    private bob dgq;
    com.bytedance.sdk.openadsdk.fax.kq.kq.bob kq;

    @NonNull
    private com.bytedance.sdk.openadsdk.component.reward.kq.kq nn;
    Handler oq;
    private final Activity rhi;
    private final uml rjo;
    private final String syt;
    private boolean ubx;
    boolean bob = false;
    boolean fou = false;
    boolean csi = false;

    public dgq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        this.nn = kqVar;
        this.rhi = kqVar.yyl;
        this.rjo = kqVar.oq;
        this.syt = kqVar.csi;
    }

    public boolean bob() {
        return this.bob;
    }

    public Handler csi() {
        if (this.oq == null) {
            this.oq = new Handler(Looper.getMainLooper());
        }
        return this.oq;
    }

    public boolean dgq() {
        bob bobVar = this.dgq;
        if (bobVar == null) {
            return false;
        }
        return bobVar.mq();
    }

    public boolean fou() {
        return this.fou;
    }

    public void kq(AdSlot adSlot, fax faxVar) {
        if (this.csi) {
            return;
        }
        this.csi = true;
        bob bobVar = new bob(this.nn, adSlot, this.syt);
        this.dgq = bobVar;
        if (faxVar != null) {
            faxVar.kq(bobVar, bobVar.getVideoFrameLayout());
        }
    }

    public boolean nn() {
        bob bobVar = this.dgq;
        return bobVar != null && bobVar.uml();
    }

    public void nze() {
        if (uml.csi(this.rjo) && this.rjo.vho() == 3 && this.rjo.vd() == 0) {
            try {
                if (this.rjo.nvp() == 1) {
                    int iOq = bss.oq(sns.kq(), 90.0f);
                    FrameLayout frameLayout = (FrameLayout) this.dgq.getBackupContainerBackgroundView();
                    if (frameLayout != null) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                        layoutParams.bottomMargin = iOq;
                        frameLayout.setLayoutParams(layoutParams);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public FrameLayout oq() {
        bob bobVar = this.dgq;
        if (bobVar == null) {
            return null;
        }
        FrameLayout videoFrameLayout = bobVar.getVideoFrameLayout();
        if (this.dgq.mq()) {
            nze();
        }
        return videoFrameLayout;
    }

    public void rhi() {
        if (this.ubx) {
            return;
        }
        this.ubx = true;
        bob bobVar = this.dgq;
        if (bobVar != null) {
            bobVar.vvw();
        }
        Handler handler = this.oq;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public void rjo() {
        bob bobVar = this.dgq;
        if (bobVar != null) {
            bobVar.nn();
        }
    }

    public void suf() {
        bob bobVar = this.dgq;
        if (bobVar == null) {
            return;
        }
        bobVar.gm();
        this.dgq.nn();
    }

    public void syt() {
        bob bobVar = this.dgq;
        if (bobVar != null) {
            bobVar.ubx();
        }
    }

    public int ubx() {
        bob bobVar = this.dgq;
        if (bobVar != null) {
            return bobVar.getDynamicShowType();
        }
        return 0;
    }

    public boolean vvw() {
        bob bobVar = this.dgq;
        if (bobVar != null) {
            return bobVar.rs instanceof com.bytedance.sdk.component.adexpress.csi.kq;
        }
        return false;
    }

    public void wki() {
        bob bobVar = this.dgq;
        if (bobVar == null) {
            return;
        }
        bobVar.wcx();
    }

    public bob kq() {
        return this.dgq;
    }

    public void oq(boolean z2) {
        this.fou = z2;
    }

    private com.bytedance.sdk.openadsdk.fax.kq.kq.bob oq(uml umlVar) {
        if (umlVar.wqw() == 4) {
            return com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(this.rhi, this.syt);
        }
        return null;
    }

    public void kq(boolean z2) {
        this.bob = z2;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.dgq.dgq dgqVar, com.bytedance.sdk.openadsdk.core.dgq.syt sytVar) {
        uml umlVar;
        if (this.dgq == null || (umlVar = this.rjo) == null) {
            return;
        }
        this.kq = oq(umlVar);
        dgqVar.kq(this.dgq);
        dgqVar.kq(this.kq);
        this.dgq.setClickListener(dgqVar);
        sytVar.kq((View) this.dgq);
        sytVar.kq(this.kq);
        this.dgq.setClickCreativeListener(sytVar);
    }

    public void kq(nze nzeVar) {
        bob bobVar = this.dgq;
        if (bobVar == null) {
            return;
        }
        bobVar.setExpressVideoListenerProxy(nzeVar);
    }

    public void kq(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        if (this.dgq == null) {
            return;
        }
        this.dgq.setExpressInteractionListener(new PAGRewardFullExpressAdListenerProxy(pAGExpressAdWrapperListener));
    }

    public JSONObject kq(JSONObject jSONObject) {
        bob bobVar = this.dgq;
        if (bobVar != null) {
            return bobVar.kq(jSONObject, this.nn.oq);
        }
        return null;
    }

    public void kq(int i, boolean z2) {
        bob bobVar = this.dgq;
        if (bobVar != null) {
            bobVar.kq(i, z2, false);
        }
    }

    public void kq(int i, String str) {
        bob bobVar = this.dgq;
        if (bobVar != null) {
            bobVar.oq(i, str);
        }
    }

    public void kq(uml umlVar) {
        bob bobVar = this.dgq;
        if (bobVar != null) {
            AdSlot adSlotClh = umlVar.clh();
            String strCsi = umlVar.csi();
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.nn;
            bobVar.kq(umlVar, adSlotClh, strCsi, kqVar.syw, !kqVar.hlh);
        }
    }

    public void kq(@NonNull com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        this.nn = kqVar;
    }
}
