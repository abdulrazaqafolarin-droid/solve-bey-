package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.ebt;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.core.widget.wcx;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq {
    private boolean bob;
    protected final Activity dgq;
    protected AtomicBoolean gm = new AtomicBoolean(false);
    private wcx kq;
    protected boolean mxq;

    @NonNull
    protected final uml nn;
    protected boolean nze;
    private com.bytedance.sdk.openadsdk.activity.fou.rhi oq;
    protected FrameLayout sns;
    protected boolean suf;
    protected volatile boolean syt;
    protected final String ubx;
    protected final kq vvw;
    protected com.bytedance.sdk.openadsdk.mq.kq.kq wcx;
    protected boolean wki;

    public dgq(kq kqVar) {
        this.vvw = kqVar;
        this.dgq = kqVar.yyl;
        this.ubx = kqVar.csi;
        uml umlVar = kqVar.oq;
        this.nn = umlVar;
        this.suf = ha.csi(umlVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fou(boolean z2) {
        com.bytedance.sdk.openadsdk.activity.oq oqVarTvh;
        kq kqVar = this.vvw;
        if (!kqVar.hlh) {
            if (this instanceof rjo) {
                kq(0L);
            } else {
                com.bytedance.sdk.openadsdk.activity.fou.rhi rhiVar = this.oq;
                if (rhiVar != null) {
                    rhiVar.bob();
                }
            }
            this.bob = false;
            return;
        }
        com.bytedance.sdk.openadsdk.activity.syt sytVar = kqVar.aq;
        if (sytVar == null || (oqVarTvh = sytVar.tvh()) == null) {
            return;
        }
        if (z2) {
            oqVarTvh.ha();
        }
        oqVarTvh.kq(1);
    }

    private void mxq() {
        if (this.vvw.oq.vfe()) {
            wcx wcxVar = new wcx(this.vvw, new wcx.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.dgq.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.wcx.kq
                public void bob() {
                    com.bytedance.sdk.openadsdk.activity.syt sytVar;
                    com.bytedance.sdk.openadsdk.activity.oq oqVarTvh;
                    wf wfVarRjo = dgq.this.wcx.rjo();
                    if (wfVarRjo != null) {
                        wfVarRjo.kq("popupDidShow", (JSONObject) null);
                    }
                    kq kqVar = dgq.this.vvw;
                    if (!kqVar.hlh || (sytVar = kqVar.aq) == null || (oqVarTvh = sytVar.tvh()) == null) {
                        return;
                    }
                    oqVarTvh.fgm();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.wcx.kq
                public void csi() {
                    dgq.this.sns();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.wcx.kq
                public int fou() {
                    dgq dgqVar = dgq.this;
                    return dgqVar.vvw.hlh ? dgqVar.vvw() : dgqVar.syt();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.wcx.kq
                public void kq() {
                    dgq.this.vvw.wol.kq("skipToNextAd", (JSONObject) null);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.wcx.kq
                public void oq() {
                    wf wfVarRjo = dgq.this.wcx.rjo();
                    if (wfVarRjo != null) {
                        wfVarRjo.kq("popupDidDismiss", (JSONObject) null);
                    }
                    dgq.this.fou(true);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.wcx.kq
                public void rhi() {
                    dgq.this.fou(false);
                }
            });
            this.kq = wcxVar;
            wcxVar.kq(this.vvw.nz);
            wf wfVarRjo = this.wcx.rjo();
            if (wfVarRjo != null) {
                wfVarRjo.kq(new ebt() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.dgq.2
                    @Override // com.bytedance.sdk.openadsdk.core.ebt
                    public void m_() {
                        if (dgq.this.kq != null) {
                            dgq.this.kq.kq(dgq.this.vvw.yyl);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.ebt
                    public void n_() {
                        if (dgq.this.kq != null) {
                            dgq.this.kq.n_();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.ebt
                    public int o_() {
                        dgq dgqVar = dgq.this;
                        return dgqVar.vvw.hlh ? dgqVar.vvw() : dgqVar.syt();
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.ebt
                    public void p_() {
                        dgq.this.sns();
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.ebt
                    public void q_() {
                        dgq.this.fou(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.ebt
                    public void r_() {
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sns() {
        com.bytedance.sdk.openadsdk.activity.oq oqVarTvh;
        kq kqVar = this.vvw;
        if (kqVar.hlh) {
            com.bytedance.sdk.openadsdk.activity.syt sytVar = kqVar.aq;
            if (sytVar == null || (oqVarTvh = sytVar.tvh()) == null) {
                return;
            }
            oqVarTvh.kq(2);
            return;
        }
        if (this instanceof rjo) {
            dgq();
        } else {
            com.bytedance.sdk.openadsdk.activity.fou.rhi rhiVar = this.oq;
            if (rhiVar != null) {
                rhiVar.oq();
            }
        }
        this.bob = true;
    }

    private void wcx() {
        int iCvt = this.nn.cvt();
        if (iCvt == -1) {
            if (ha.rjo(this.nn)) {
                com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = this.wcx;
                if (kqVar == null || !kqVar.csi()) {
                    this.vvw.xk.mq();
                    return;
                } else {
                    this.vvw.mxq.set(true);
                    this.vvw.xk.wki();
                }
            } else {
                this.vvw.mxq.set(true);
                this.vvw.xk.wki();
            }
        } else {
            if (iCvt < 0) {
                return;
            }
            this.vvw.ktb.fou(false);
            if (ha.rjo(this.nn)) {
                com.bytedance.sdk.openadsdk.mq.kq.kq kqVar2 = this.wcx;
                if (kqVar2 == null || !kqVar2.csi()) {
                    com.bytedance.sdk.openadsdk.activity.fou.rhi rhiVar = new com.bytedance.sdk.openadsdk.activity.fou.rhi(iCvt) { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.dgq.5
                        @Override // com.bytedance.sdk.openadsdk.activity.fou.rhi
                        public void kq() {
                            dgq.this.vvw.wee.sendEmptyMessage(1);
                        }
                    };
                    this.oq = rhiVar;
                    rhiVar.csi();
                    return;
                } else {
                    com.bytedance.sdk.openadsdk.activity.fou.rhi rhiVar2 = new com.bytedance.sdk.openadsdk.activity.fou.rhi(iCvt) { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.dgq.4
                        @Override // com.bytedance.sdk.openadsdk.activity.fou.rhi
                        public void kq() {
                            dgq.this.vvw.wee.sendEmptyMessage(600);
                        }
                    };
                    this.oq = rhiVar2;
                    rhiVar2.csi();
                }
            } else {
                com.bytedance.sdk.openadsdk.activity.fou.rhi rhiVar3 = new com.bytedance.sdk.openadsdk.activity.fou.rhi(iCvt) { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.dgq.6
                    @Override // com.bytedance.sdk.openadsdk.activity.fou.rhi
                    public void kq() {
                        dgq.this.vvw.wee.sendEmptyMessage(600);
                    }
                };
                this.oq = rhiVar3;
                rhiVar3.csi();
            }
        }
        kq kqVar3 = this.vvw;
        if (kqVar3.uaj == null || !kqVar3.rjo()) {
            return;
        }
        this.vvw.uaj.kq(iCvt);
    }

    public void bob() {
        if (this.suf) {
            this.syt = true;
            bob(this.vvw.syw);
            this.wcx.kq();
            wcx();
            if (ha.syt(this.nn)) {
                this.vvw.fgm.rhi();
            }
        }
    }

    public void csi() {
        if (!this.suf || this.gm.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = this.wcx;
        if (kqVar != null) {
            kqVar.bob();
        }
        com.bytedance.sdk.openadsdk.activity.fou.rhi rhiVar = this.oq;
        if (rhiVar != null) {
            rhiVar.oq();
        }
    }

    public void dgq() {
        com.bytedance.sdk.openadsdk.activity.fou.rhi rhiVar = this.oq;
        if (rhiVar != null) {
            rhiVar.oq();
        }
    }

    public void kq(int i) {
    }

    public boolean nn() {
        return false;
    }

    public boolean nze() {
        wcx wcxVar = this.kq;
        if (wcxVar != null) {
            return wcxVar.dgq();
        }
        return false;
    }

    public void rhi() {
        if (this.suf && !this.mxq) {
            this.mxq = true;
            com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = this.wcx;
            if (kqVar != null) {
                kqVar.fou();
            }
            FrameLayout frameLayout = this.sns;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            wcx wcxVar = this.kq;
            if (wcxVar != null) {
                wcxVar.syt();
                this.kq = null;
            }
            com.bytedance.sdk.openadsdk.activity.fou.rhi rhiVar = this.oq;
            if (rhiVar != null) {
                rhiVar.fou();
                this.oq = null;
            }
        }
    }

    public int rjo() {
        return 0;
    }

    public void suf() {
        if (!this.gm.compareAndSet(false, true)) {
            this.vvw.fgm.rjo();
            return;
        }
        com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = this.wcx;
        if (kqVar != null) {
            kqVar.kq(true);
        }
        this.vvw.fgm.rjo(true);
        kq kqVar2 = this.vvw;
        kqVar2.wf.kq(true, kqVar2.xk);
        if (this.vvw.wf.csi()) {
            kq kqVar3 = this.vvw;
            kqVar3.uaj.kq(kqVar3.rjo);
            return;
        }
        kq kqVar4 = this.vvw;
        kqVar4.fgm.kq(kqVar4.syw, true);
        this.vvw.fgm.bob(true);
        this.vvw.fgm.oq(true);
        this.vvw.wee.removeMessages(600);
    }

    public int syt() {
        com.bytedance.sdk.openadsdk.activity.fou.rhi rhiVar = this.oq;
        if (rhiVar != null) {
            return (int) (rhiVar.rhi() / 1000);
        }
        return 0;
    }

    public boolean ubx() {
        return !this.bob;
    }

    public int vvw() {
        com.bytedance.sdk.openadsdk.activity.oq oqVarTvh;
        com.bytedance.sdk.openadsdk.activity.syt sytVar = this.vvw.aq;
        if (sytVar == null || (oqVarTvh = sytVar.tvh()) == null) {
            return 0;
        }
        return oqVarTvh.zfx();
    }

    public boolean wki() {
        return this.syt;
    }

    public void oq(boolean z2) {
        if (this.suf) {
            kq kqVar = this.vvw;
            if (kqVar.tvh) {
                this.sns = (FrameLayout) kqVar.nz.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.cvt);
                kq(z2);
                mxq();
            }
        }
    }

    public void kq() {
        if (this.suf && !this.wki) {
            this.wki = true;
        }
    }

    public com.bytedance.sdk.openadsdk.wki.rhi oq() {
        return new com.bytedance.sdk.openadsdk.wki.rhi() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.dgq.3
            @Override // com.bytedance.sdk.openadsdk.wki.rhi
            public void kq() {
                dgq.this.vvw.wol.oq(false);
            }
        };
    }

    public void kq(boolean z2) {
        FrameLayout frameLayout = this.sns;
        if (frameLayout != null) {
            kq kqVar = this.vvw;
            Context context = kqVar.bss;
            uml umlVar = this.nn;
            int i = kqVar.oxe;
            com.bytedance.sdk.openadsdk.activity.syt sytVar = kqVar.aq;
            com.bytedance.sdk.openadsdk.mq.kq.kq kqVar2 = new com.bytedance.sdk.openadsdk.mq.kq.kq(context, umlVar, i, z2, frameLayout, false, sytVar != null ? sytVar.wee() : 0);
            this.wcx = kqVar2;
            kqVar2.kq(this.vvw.wol);
            this.wcx.kq(true, oq());
        }
    }

    public void bob(boolean z2) {
        if (this.suf && this.wcx != null && this.syt) {
            this.wcx.kq(z2);
        }
    }

    public void fou() {
        if (!this.suf || this.gm.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = this.wcx;
        if (kqVar != null) {
            kqVar.oq();
        }
        if (this.oq == null || !ubx()) {
            return;
        }
        this.oq.bob();
    }

    public void kq(long j) {
        com.bytedance.sdk.openadsdk.activity.fou.rhi rhiVar = this.oq;
        if (rhiVar != null) {
            rhiVar.bob();
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.core.bob.csi csiVar) {
        com.bytedance.sdk.openadsdk.mq.kq.kq kqVar;
        if (this.suf && (kqVar = this.wcx) != null) {
            kqVar.kq(csiVar);
        }
    }
}
