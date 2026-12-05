package com.bytedance.sdk.openadsdk.common;

import com.bytedance.sdk.component.utils.uml;
import com.bytedance.sdk.openadsdk.core.model.ha;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class mxq {
    protected String bob;
    protected String csi;
    protected String fou;
    protected String oq;
    protected String rhi;
    protected final com.bytedance.sdk.openadsdk.component.reward.kq.kq rjo;

    public mxq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        this.rjo = kqVar;
        csi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bob(boolean z2) {
        this.rjo.mq.fax();
        if (z2) {
            this.rjo.uml.kq(1000);
        }
        this.rjo.sns.set(false);
    }

    private void csi() {
        if (this.oq != null) {
            return;
        }
        try {
            this.oq = uml.kq(this.rjo.bss, "tt_reward_msg");
            this.bob = uml.kq(this.rjo.bss, "tt_msgPlayable");
            this.rhi = uml.kq(this.rjo.bss, "tt_negtiveBtnBtnText");
            this.fou = uml.kq(this.rjo.bss, "tt_postiveBtnText");
            this.csi = uml.kq(this.rjo.bss, "tt_postiveBtnTextPlayable");
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.bob("RewardTipDialogHelper", "init res text failed：" + th.getMessage());
        }
    }

    private boolean dgq() {
        return !this.rjo.oq.ls() && ha.syt(this.rjo.oq) && this.rjo.fgm.syt().getVisibility() == 0;
    }

    private boolean oq(boolean z2, boolean z3, Runnable runnable) {
        if ((z2 || !rhi() || !syt()) && runnable == null) {
            if (z3) {
                bob();
                return true;
            }
            fou();
        }
        return false;
    }

    private boolean rhi() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.rjo;
        return !kqVar.hlh && kqVar.dgq.get();
    }

    private boolean rjo() {
        return com.bytedance.sdk.openadsdk.core.sns.fou().syt(String.valueOf(this.rjo.rhi));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean syt() {
        if (!ha.syt(this.rjo.oq)) {
            return false;
        }
        this.rjo.uml.dgq();
        return true;
    }

    public abstract void bob();

    public void fou() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.rjo;
        if (kqVar == null) {
            com.bytedance.sdk.component.utils.fax.bob("execSkipTaskBaseImpl adContext is null", new Object[0]);
            return;
        }
        com.bytedance.sdk.openadsdk.activity.syt sytVar = kqVar.aq;
        if (sytVar == null || !(sytVar instanceof com.bytedance.sdk.openadsdk.activity.csi)) {
            kqVar.mq.fgm();
            kq.kq(this.rjo);
            kq(this.rjo);
        } else {
            if (((com.bytedance.sdk.openadsdk.activity.csi) sytVar).syt()) {
                return;
            }
            bob();
        }
    }

    public abstract void kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar);

    public abstract void kq(boolean z2);

    public abstract boolean kq();

    public abstract boolean oq();

    public final boolean kq(boolean z2, boolean z3, Runnable runnable) {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.rjo;
        if (kqVar.aq instanceof com.bytedance.sdk.openadsdk.activity.csi) {
            if (!kqVar.fou || oq() || (this.rjo.aq.tvh() != null && this.rjo.aq.tvh().mxq())) {
                return false;
            }
            if (!z3 && kq()) {
                return false;
            }
            if (!rjo()) {
                if (!z3) {
                    return false;
                }
                if (runnable == null && z2) {
                    bob();
                    return true;
                }
            }
        } else {
            if (kq(z3, runnable)) {
                return false;
            }
            if (!rjo()) {
                return oq(z3, z2, runnable);
            }
            if (oq()) {
                oq(z2, runnable);
                return false;
            }
            if (dgq()) {
                this.rjo.uml.dgq();
                return false;
            }
        }
        bob(z2, runnable);
        return true;
    }

    private void bob(final boolean z2, final Runnable runnable) {
        oq(z2);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.rjo;
        if (kqVar != null && !kqVar.yyl.isFinishing() && !this.rjo.yyl.isDestroyed()) {
            final com.bytedance.sdk.openadsdk.core.widget.oq oqVar = new com.bytedance.sdk.openadsdk.core.widget.oq(this.rjo.yyl);
            com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar2 = this.rjo.xk;
            if (oqVar2 == null) {
                com.bytedance.sdk.component.utils.fax.bob("RewardTipDialogHelper", "adContext or  adType == null");
                return;
            }
            oqVar2.vvw = oqVar;
            if (z2) {
                oqVar.kq(this.bob).oq(this.csi).bob(this.rhi);
            } else {
                oqVar.kq(this.oq).oq(this.fou).bob(this.rhi);
            }
            oqVar.kq(new com.bytedance.sdk.openadsdk.core.widget.oq.InterfaceC0082oq() { // from class: com.bytedance.sdk.openadsdk.common.mxq.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.oq.InterfaceC0082oq
                public void kq() {
                    mxq.this.bob(z2);
                    oqVar.dismiss();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.oq.InterfaceC0082oq
                public void oq() {
                    oqVar.dismiss();
                    mxq.this.kq(true);
                    mxq.this.rjo.sns.set(false);
                    mxq.this.rjo.uml.oq(Integer.MAX_VALUE);
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    if (!z2) {
                        mxq.this.fou();
                        return;
                    }
                    mxq mxqVar = mxq.this;
                    if (mxqVar.rjo.hlh || !mxqVar.syt()) {
                        mxq.this.rjo.ebt.rhi();
                        mxq.this.bob();
                    }
                }
            }).show();
            return;
        }
        com.bytedance.sdk.component.utils.fax.bob("RewardTipDialogHelper", "adContext or activity is null");
    }

    private void oq(boolean z2, Runnable runnable) {
        if (!(rhi() && syt()) && runnable == null) {
            if (z2) {
                bob();
            } else {
                fou();
            }
        }
    }

    private void oq(boolean z2) {
        this.rjo.mq.mq();
        if (z2) {
            this.rjo.uml.rhi();
        }
        this.rjo.sns.set(true);
    }

    private boolean kq(boolean z2, Runnable runnable) {
        if (z2 || !kq()) {
            return false;
        }
        if (!this.rjo.hlh) {
            if (rhi()) {
                return syt();
            }
            return false;
        }
        if (runnable != null) {
            return true;
        }
        fou();
        return true;
    }
}
