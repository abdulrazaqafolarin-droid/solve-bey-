package com.bytedance.sdk.openadsdk.activity;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.view.ubx;
import com.bytedance.sdk.openadsdk.core.ibd;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.fou.csi.oq.nze;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi extends kq {
    private boolean mq;

    public rhi(oq oqVar, uml umlVar, int i, int i2, boolean z2) {
        super(oqVar, umlVar, i, i2, z2);
    }

    private boolean kq(uml umlVar) {
        return umlVar == null || umlVar.tqu() == 100.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void a_() {
        oq oqVar = this.rjo;
        if (oqVar != null && oqVar.bob()) {
            super.a_();
            return;
        }
        final View viewNn = this.dgq.xn.nn();
        if (viewNn != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.rhi.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (rhi.this.dgq.fgm.fax() && rhi.this.dgq.dgq.get()) {
                        boolean zWki = rhi.this.dgq.zfx.wki();
                        rhi.this.dgq.fgm.rhi(zWki);
                        rhi.this.dgq.xn.rhi(8);
                        rhi.this.dgq.wee.sendEmptyMessageDelayed(600, 5000L);
                        if (!uml.bob(rhi.this.dgq.oq)) {
                            return;
                        }
                        if (uml.bob(rhi.this.dgq.oq) && zWki) {
                            return;
                        }
                    }
                    rhi.this.dgq.fgm.mq();
                    rhi.this.dgq.zfx.ubx();
                    rhi.this.dgq.ebt.rhi();
                    rhi.this.syw();
                }
            };
            viewNn.setOnClickListener(onClickListener);
            viewNn.setTag(viewNn.getId(), onClickListener);
        }
        this.dgq.ktb.kq(new com.bytedance.sdk.openadsdk.component.reward.top.oq() { // from class: com.bytedance.sdk.openadsdk.activity.rhi.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void bob(View view) {
                View view2 = viewNn;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void fou(View view) {
                rhi rhiVar = rhi.this;
                rhiVar.oq(rhiVar.dgq);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void kq(View view) {
                com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
                if (fax.kq(rhi.this.dgq.oq) && !rhi.this.dgq.wki.get()) {
                    rhi.this.syw();
                    return;
                }
                rhi.this.dgq.mq.fgm();
                nze.kq kqVar = new nze.kq();
                kqVar.oq(rhi.this.dgq.mq.vvw());
                kqVar.fou(rhi.this.dgq.mq.ou());
                kqVar.bob(rhi.this.dgq.mq.mxq());
                kqVar.bob(3);
                kqVar.fou(rhi.this.dgq.mq.nb());
                kqVar.kq(rhi.this.dgq.mq.oq());
                com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(rhi.this.dgq.mq.syt(), kqVar, rhi.this.dgq.mq.csi());
                ibd.bob(rhi.this.dgq.rhi);
                rhi.this.dgq.mq.kq("skip", false);
                rhi.this.dgq.ktb.fou(false);
                rhi rhiVar = rhi.this;
                if (rhiVar.dgq.bob) {
                    rhiVar.kq(true, 4);
                } else {
                    rhiVar.syw();
                }
                uml umlVar = rhi.this.dgq.oq;
                if (umlVar != null && umlVar.ovs() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = rhi.this.dgq;
                    if (kqVar2.mq != null && (fouVarKq = kqVar2.oq.ovs().kq()) != null) {
                        fouVarKq.rhi(rhi.this.dgq.mq.vvw());
                        fouVarKq.csi(rhi.this.dgq.mq.vvw());
                    }
                }
                com.bytedance.sdk.openadsdk.ou.oq.csi.kq(rhi.this.dgq.oq, 5);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void oq(View view) {
                rhi.this.e_();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void kq(View view, String str) {
                rhi.this.kq(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public boolean b_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public boolean c_() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public String d_() {
        return "fullscreen_interstitial_ad";
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void e_() {
        this.dgq.rs.kq(((kq) this).oq);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public boolean f_() {
        return this.dgq.syw;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.kq, com.bytedance.sdk.openadsdk.activity.syt
    public void fou() {
        super.fou();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        if (kqVar == null || !oq(kqVar.oq) || kq(this.dgq.oq)) {
            return;
        }
        if (this.mq) {
            this.mq = false;
            syw();
        } else if (this.dgq.fgm.ibd()) {
            syw();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.bytedance.sdk.openadsdk.activity.kq
    public void oq() {
        if (uml.csi(this.dgq.oq)) {
            this.dgq.ktb.kq(null, TTAdDislikeToast.getSkipText());
        } else {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
            if (kqVar.bob) {
                this.dgq.ktb.kq(null, TTAdDislikeToast.getSkipText());
            } else {
                kqVar.ktb.kq(null, "X");
            }
        }
        this.dgq.ktb.csi(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.kq
    public FrameLayout rjo() {
        ubx ubxVar;
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar;
        if (this.rhi.rhi()) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
            if (kqVar == null || (dgqVar = kqVar.nb) == null) {
                return null;
            }
            return dgqVar.oq();
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.dgq;
        if (kqVar2 == null || (ubxVar = kqVar2.xn) == null) {
            return null;
        }
        return ubxVar.rhi();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt, com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void xn() {
        if (this.dgq.oq.tqu() != 100.0f) {
            this.mq = true;
        }
        super.xn();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void yyl() {
        super.yyl();
        this.csi = false;
        this.dgq.nb.oq(false);
        this.dgq.mq.tvh();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void kq(String str) {
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs;
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        kqVar.syw = !kqVar.syw;
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar = kqVar.nb;
        if (dgqVar != null && dgqVar.kq() != null) {
            this.dgq.nb.kq().setSoundMute(this.dgq.syw);
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.dgq;
        kqVar2.mq.kq(kqVar2.syw, str);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.dgq;
        kqVar3.fgm.csi(kqVar3.syw);
        uml umlVar = this.dgq.oq;
        if (umlVar == null || (fouVarOvs = umlVar.ovs()) == null || (fouVarKq = fouVarOvs.kq()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar4 = this.dgq;
        if (kqVar4.syw) {
            fouVarKq.syt(kqVar4.mq.vvw());
        } else {
            fouVarKq.dgq(kqVar4.mq.vvw());
        }
    }

    private boolean oq(uml umlVar) {
        if (umlVar == null) {
            return false;
        }
        return sns.fou().fax(String.valueOf(this.dgq.rhi));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt, com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void nz() {
    }
}
