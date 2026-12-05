package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.R;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    private TTAdDislikeToast bob;
    private final kq kq;
    private com.bytedance.sdk.openadsdk.common.sns oq;

    public bob(kq kqVar) {
        this.kq = kqVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bob() {
        return this.kq.wxb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fou() {
        TTAdDislikeToast tTAdDislikeToast = this.bob;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar) {
        com.bytedance.sdk.openadsdk.activity.syt sytVar;
        if (this.kq.yyl.isFinishing()) {
            return;
        }
        kq kqVar = this.kq;
        com.bytedance.sdk.openadsdk.activity.syt sytVar2 = kqVar.aq;
        boolean z2 = (sytVar2 instanceof com.bytedance.sdk.openadsdk.activity.csi) && ((com.bytedance.sdk.openadsdk.activity.csi) sytVar2).kq;
        if (kqVar.ubx.get() || !((sytVar = this.kq.aq) == null || !sytVar.tvh().ebt() || z2)) {
            if (this.bob == null) {
                this.bob = new TTAdDislikeToast(this.kq.yyl);
                ((FrameLayout) this.kq.yyl.findViewById(R.id.content)).addView(this.bob);
            }
            this.bob.show(TTAdDislikeToast.getDislikeTip());
            this.kq.ubx.set(true);
            return;
        }
        if (this.oq == null) {
            try {
                oq(oqVar);
            } catch (Throwable th) {
                ApmHelper.reportCustomError("initDislike error", "RewardFullDislikeManager", th);
            }
        }
        com.bytedance.sdk.openadsdk.common.sns snsVar = this.oq;
        if (snsVar != null) {
            snsVar.kq();
        }
    }

    public void oq() {
        TTAdDislikeToast tTAdDislikeToast = this.bob;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.onDestroy();
        }
    }

    private void oq(final com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar) {
        if (this.oq == null) {
            kq kqVar = this.kq;
            com.bytedance.sdk.openadsdk.common.sns snsVar = new com.bytedance.sdk.openadsdk.common.sns(kqVar.yyl, kqVar.oq);
            this.oq = snsVar;
            snsVar.setCallback(new com.bytedance.sdk.openadsdk.common.sns.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.bob.1
                @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                public void kq(View view) {
                    bob.this.kq.nn.set(true);
                    String str = "landing_page";
                    if (!fax.oq(bob.this.kq.oq) && !fax.fou(bob.this.kq.oq) && !fax.rhi(bob.this.kq.oq) && !fax.rjo(bob.this.kq.oq)) {
                        if (!bob.this.kq.dgq.get()) {
                            str = "video_player";
                        } else if (ha.oq(bob.this.kq.oq)) {
                            str = "playable";
                        } else if (!bob.this.kq.oq.iaf()) {
                            str = "endcard";
                        }
                    }
                    bob.this.oq.setDislikeSource(str);
                    if (bob.this.kq.mq.csi) {
                        if (bob.this.kq.nb != null) {
                            bob.this.kq.nb.kq(8, false);
                            return;
                        }
                        return;
                    }
                    oqVar.suf();
                    if (bob.this.kq.mq.rhi()) {
                        bob.this.kq.mq.mq();
                    }
                    if (bob.this.bob()) {
                        bob.this.kq.aq.tvh().oq(bob.this.kq.aq, 2);
                    }
                    com.bytedance.sdk.openadsdk.ou.kq.bob.kq(bob.this.kq.oq, 8);
                    bob.this.kq.uml.rhi();
                    bob.this.kq.uml.syt();
                    if (bob.this.kq.uaj != null) {
                        bob.this.kq.uaj.oq();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                public void oq(View view) {
                    bob.this.kq.nn.set(false);
                    if (bob.this.kq.mq.csi) {
                        if (bob.this.kq.nb != null) {
                            bob.this.kq.nb.kq(0, true);
                            return;
                        }
                        return;
                    }
                    bob.this.kq.mq.kq(oqVar);
                    if (bob.this.kq.mq.dgq()) {
                        bob.this.kq.mq.fax();
                    }
                    if (bob.this.bob()) {
                        bob.this.kq.aq.tvh().oq(bob.this.kq.aq, 1);
                    }
                    com.bytedance.sdk.openadsdk.ou.kq.bob.kq(bob.this.kq.oq, 4);
                    bob.this.kq.uml.kq(0);
                    bob.this.kq.uml.csi();
                    if (bob.this.kq.uaj != null) {
                        bob.this.kq.uaj.kq();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                public void kq(FilterWord filterWord) {
                    if (bob.this.kq.ubx.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    bob.this.kq.ubx.set(true);
                    if (bob.this.kq.aq != null) {
                        bob.this.kq.aq.tvh().oq(true);
                    }
                    bob.this.fou();
                }
            });
            ((FrameLayout) this.kq.yyl.findViewById(R.id.content)).addView(this.oq);
        }
        if (this.bob == null) {
            this.bob = new TTAdDislikeToast(this.kq.yyl);
            ((FrameLayout) this.kq.yyl.findViewById(R.id.content)).addView(this.bob);
        }
    }

    public void kq() {
        TTAdDislikeToast tTAdDislikeToast = this.bob;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.hide();
        }
    }
}
