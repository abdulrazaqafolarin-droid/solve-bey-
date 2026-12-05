package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.oq.suf;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardFullExpressAdListenerProxy;
import com.bytedance.sdk.openadsdk.core.dgq.fax;
import com.bytedance.sdk.openadsdk.core.dgq.nb;
import com.bytedance.sdk.openadsdk.core.dgq.nze;
import com.bytedance.sdk.openadsdk.core.dgq.sns;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.nz;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends fax {
    public static float kq = 100.0f;
    sns bob;
    private final com.bytedance.sdk.openadsdk.component.reward.kq.kq csi;
    public int fou;
    nze oq;
    private float rhi;
    private com.bytedance.sdk.openadsdk.mq.kq.kq rjo;

    public bob(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar, AdSlot adSlot, String str) {
        super(kqVar.yyl, kqVar.oq, adSlot, str, kqVar.syw, !kqVar.hlh);
        this.fou = 1;
        this.rhi = -1.0f;
        this.csi = kqVar;
        setVideoBusiness(kqVar.wol);
    }

    private void bob(suf sufVar) {
        FrameLayout frameLayoutMxq;
        boolean z2;
        boolean z3;
        try {
            if (!(sufVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.oq) || (frameLayoutMxq = ((com.bytedance.sdk.openadsdk.core.ubx.rhi.oq) sufVar).mxq()) == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.activity.syt sytVar = this.csi.aq;
            boolean z4 = true;
            if (sytVar == null || sytVar.tvh() == null) {
                z2 = true;
                z3 = false;
            } else {
                com.bytedance.sdk.openadsdk.activity.syt sytVarUbx = this.csi.aq.tvh().ubx();
                com.bytedance.sdk.openadsdk.activity.syt sytVar2 = this.csi.aq;
                z3 = sytVarUbx == sytVar2;
                if (!sytVar2.tvh().jhe() && z3) {
                    z4 = false;
                }
                z2 = z4;
            }
            com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = new com.bytedance.sdk.openadsdk.mq.kq.kq(this.dgq, this.vvw, this.csi.oxe, z2, frameLayoutMxq);
            this.rjo = kqVar;
            kqVar.kq(this.csi.wol);
            this.rjo.kq(false, (com.bytedance.sdk.openadsdk.wki.rhi) null);
            this.rjo.kq();
            com.bytedance.sdk.component.utils.fax.kq("TTAD.FRExpressView", "initPlayable success mute = " + this.csi.syw + ",isCurrentScene->" + z3 + ",isMute = " + z2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fou(suf sufVar) {
        if (sufVar == null) {
            return;
        }
        double dCsi = sufVar.csi();
        double dRhi = sufVar.rhi();
        double dRjo = sufVar.rjo();
        double dSyt = sufVar.syt();
        int iOq = bss.oq(this.dgq, (float) dCsi);
        int iOq2 = bss.oq(this.dgq, (float) dRhi);
        int iOq3 = bss.oq(this.dgq, (float) dRjo);
        int iOq4 = bss.oq(this.dgq, (float) dSyt);
        if ((dSyt != 0.0d && dRjo != 0.0d) || this.rs.bob() == 7 || this.rs.bob() == 10 || (this.rs instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.fou)) {
            if ((this.rs instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) && (sufVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.oq)) {
                FrameLayout frameLayoutNze = ((com.bytedance.sdk.openadsdk.core.ubx.rhi.oq) sufVar).nze();
                if (frameLayoutNze != null) {
                    if (this.wki.getParent() != null) {
                        ((ViewGroup) this.wki.getParent()).removeView(this.wki);
                    }
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    frameLayoutNze.addView(this.wki, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.wki.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(iOq3, iOq4);
            }
            layoutParams2.width = iOq3;
            layoutParams2.height = iOq4;
            layoutParams2.topMargin = iOq2;
            layoutParams2.leftMargin = iOq;
            layoutParams2.setMarginStart(iOq);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.wki.setLayoutParams(layoutParams2);
        }
    }

    private void wki() {
        setBackupListener(new com.bytedance.sdk.component.adexpress.oq.bob() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.bob.2
            @Override // com.bytedance.sdk.component.adexpress.oq.bob
            public boolean kq(ViewGroup viewGroup, int i) {
                try {
                    ((fax) viewGroup).fax();
                    bob.this.bob = new sns(viewGroup.getContext());
                    bob bobVar = bob.this;
                    bobVar.bob.kq(((fax) bobVar).vvw, (fax) viewGroup, bob.this.csi.nz);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public int csi() {
        nze nzeVar = this.oq;
        if (nzeVar == null) {
            return 0;
        }
        int iCsi = nzeVar.csi();
        rjo(iCsi);
        return iCsi;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax
    public boolean dgq() {
        com.bytedance.sdk.openadsdk.activity.syt sytVar = this.csi.aq;
        return sytVar == null || !sytVar.tvh().ou();
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.model.fax faxVar;
        ubx ubxVar = this.csi.xn;
        if (ubxVar != null && (faxVar = ubxVar.nze) != null && faxVar.dgq()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.rhi = motionEvent.getY();
            } else if (action == 1) {
            }
            if (bss.kq(this.rhi, motionEvent.getY(), this.dgq)) {
                faxVar.oq(5);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public View getBackupContainerBackgroundView() {
        if (mq()) {
            return this.bob.getBackupContainerBackgroundView();
        }
        return null;
    }

    public FrameLayout getVideoFrameLayout() {
        return mq() ? this.bob.getVideoContainer() : this.wki;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax
    public void nn() {
        super.nn();
        if (this.rjo != null) {
            com.bytedance.sdk.openadsdk.activity.syt sytVar = this.csi.aq;
            if (sytVar != null && sytVar.tvh() != null) {
                this.rjo.kq(this.csi.aq.tvh().jhe());
            }
            this.rjo.oq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void rhi() {
        nze nzeVar = this.oq;
        if (nzeVar != null) {
            nzeVar.rhi();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax
    public void rjo() {
        this.nze = true;
        this.wki = new FrameLayout(this.dgq);
        if (!com.bytedance.sdk.openadsdk.core.ubx.csi.kq(this.vvw) && !com.bytedance.sdk.openadsdk.core.ubx.csi.oq(this.vvw)) {
            addView(this.wki, new FrameLayout.LayoutParams(-1, -1));
        }
        super.rjo();
        com.bytedance.sdk.component.dgq.rhi webView = getWebView();
        if (webView != null) {
            webView.setBackgroundColor(0);
        }
        wki();
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.wki.rjo() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.bob.1
            @Override // com.bytedance.sdk.openadsdk.wki.rjo
            public void kq(suf sufVar) {
                bob.this.kq(sufVar);
            }
        });
    }

    public void setExpressVideoListenerProxy(nze nzeVar) {
        this.oq = nzeVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.component.adexpress.dynamic.fou
    public void setSoundMute(boolean z2) {
        super.setSoundMute(z2);
        com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = this.rjo;
        if (kqVar != null) {
            kqVar.kq(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax
    public boolean syt() {
        com.bytedance.sdk.openadsdk.activity.syt sytVar = this.csi.aq;
        if (sytVar == null || !sytVar.tvh().ou()) {
            return true;
        }
        return this.csi.ls;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax
    public void ubx() {
        super.ubx();
        if (this.rjo != null) {
            com.bytedance.sdk.openadsdk.activity.syt sytVar = this.csi.aq;
            if (sytVar != null && sytVar.tvh() != null) {
                this.rjo.kq(true);
            }
            this.rjo.bob();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax
    public void vvw() {
        try {
            com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = this.rjo;
            if (kqVar != null) {
                kqVar.fou();
            }
        } catch (Throwable unused) {
        }
        if (!uml() && (getExpressInteractionListener() instanceof PAGRewardFullExpressAdListenerProxy)) {
            ((PAGRewardFullExpressAdListenerProxy) getExpressInteractionListener()).triggerUnfinishedFail(this);
        }
        super.vvw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public boolean oq(JSONObject jSONObject) {
        return com.bytedance.sdk.openadsdk.component.reward.oq.kq(this.csi);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.component.adexpress.oq.nze
    public void kq(com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar, suf sufVar) {
        this.rs = fouVar;
        uml umlVar = this.vvw;
        if (umlVar != null && umlVar.wk()) {
            super.kq(fouVar, sufVar);
            return;
        }
        if (fouVar instanceof nb) {
            nb nbVar = (nb) fouVar;
            if (nbVar.mxq() != null) {
                nbVar.mxq().kq((nze) this);
            }
        }
        if (sufVar != null && sufVar.oq()) {
            kq(sufVar);
            this.fou = fouVar.bob();
            if ((this.rs instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) && ha.bob(this.vvw)) {
                bob(sufVar);
            }
            if (fouVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.fou) {
                this.csi.mq.csi(true);
            }
        }
        super.kq(fouVar, sufVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void oq() {
        nze nzeVar = this.oq;
        if (nzeVar != null) {
            nzeVar.oq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void oq(int i) {
        nze nzeVar = this.oq;
        if (nzeVar != null) {
            nzeVar.oq(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public long bob() {
        nze nzeVar = this.oq;
        if (nzeVar != null) {
            return nzeVar.bob();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax
    public com.bytedance.sdk.openadsdk.ou.oq.csi.kq bob(int i) {
        com.bytedance.sdk.openadsdk.activity.syt sytVar;
        com.bytedance.sdk.openadsdk.ou.oq.csi.kq kqVarBob = super.bob(i);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.csi;
        if (kqVar.hlh && (sytVar = kqVar.aq) != null) {
            kqVarBob.oq = sytVar.ubx;
        }
        return kqVarBob;
    }

    public void kq(final suf sufVar) {
        if (sufVar == null) {
            return;
        }
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.bob.3
            @Override // java.lang.Runnable
            public void run() {
                bob.this.fou(sufVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(String str, JSONObject jSONObject) {
        super.kq(str, jSONObject);
        nze nzeVar = this.oq;
        if (nzeVar != null) {
            nzeVar.kq(str, jSONObject);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(boolean z2, String str) {
        nze nzeVar = this.oq;
        if (nzeVar != null) {
            nzeVar.kq(z2, str);
        }
        setSoundMute(z2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public boolean kq(JSONObject jSONObject) {
        Objects.toString(jSONObject);
        nze nzeVar = this.oq;
        if (nzeVar != null) {
            return nzeVar.kq(jSONObject);
        }
        return super.kq(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public long fou() {
        nze nzeVar = this.oq;
        if (nzeVar != null) {
            return nzeVar.fou();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq() {
        nze nzeVar = this.oq;
        if (nzeVar != null) {
            nzeVar.kq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(int i) {
        nze nzeVar = this.oq;
        if (nzeVar != null) {
            nzeVar.kq(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(int i, suf sufVar) {
        nze nzeVar = this.oq;
        if (nzeVar != null) {
            nzeVar.kq(i, sufVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.component.adexpress.oq.syt
    public void kq(View view, int i, com.bytedance.sdk.component.adexpress.bob bobVar) {
        if (i != -1 && bobVar != null && i == 3) {
            rhi();
        } else {
            super.kq(view, i, bobVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(int i, String str) {
        nze nzeVar = this.oq;
        if (nzeVar != null) {
            nzeVar.kq(i, str);
        }
    }

    public void kq(long j, long j2) {
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        if (fouVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) {
            ((com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) fouVar).kq(j, j2);
        }
    }
}
