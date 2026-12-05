package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.mxq;
import com.bytedance.sdk.openadsdk.component.reward.view.ubx;
import com.bytedance.sdk.openadsdk.core.ibd;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.fou.csi.oq.nze;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo extends kq {
    private static String jhe;
    private static String mq;
    private static String nb;
    private static String ou;
    private static String uml;
    private int ebt;

    public rjo(oq oqVar, uml umlVar, int i, int i2, boolean z2) {
        super(oqVar, umlVar, i, i2, z2);
        this.ebt = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x008a  */
    public void uaj() {
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        this.dgq.mq.fgm();
        nze.kq kqVar = new nze.kq();
        kqVar.oq(this.dgq.mq.vvw());
        kqVar.fou(this.dgq.mq.ou());
        kqVar.bob(this.dgq.mq.mxq());
        kqVar.bob(3);
        kqVar.fou(this.dgq.mq.nb());
        kqVar.kq(this.dgq.mq.oq());
        com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(this.dgq.mq.syt(), kqVar, this.dgq.mq.csi());
        ibd.bob(this.dgq.rhi);
        this.dgq.mq.kq("skip", false);
        if (this.dgq.bob) {
            kq(true, 4);
            if (fax.kq(this.dgq.oq) && !this.dgq.wki.get()) {
                syw();
            }
        } else {
            syw();
        }
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = this.dgq.oq.ovs();
        if (fouVarOvs != null && (fouVarKq = fouVarOvs.kq()) != null) {
            long jVvw = this.dgq.mq.vvw();
            fouVarKq.rhi(jVvw);
            fouVarKq.csi(jVvw);
        }
        com.bytedance.sdk.openadsdk.ou.oq.csi.kq(this.dgq.oq, 5);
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
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.rjo.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (rjo.this.dgq.fgm.fax() && rjo.this.dgq.dgq.get()) {
                        boolean zWki = rjo.this.dgq.zfx.wki();
                        rjo.this.dgq.fgm.rhi(zWki);
                        rjo.this.dgq.xn.rhi(8);
                        rjo.this.dgq.wee.sendEmptyMessageDelayed(600, 5000L);
                        if (!uml.bob(rjo.this.dgq.oq)) {
                            return;
                        }
                        if (uml.bob(rjo.this.dgq.oq) && zWki) {
                            return;
                        }
                    }
                    rjo.this.dgq.fgm.mq();
                    rjo.this.dgq.zfx.ubx();
                    rjo.this.dgq.ebt.rhi();
                    if (ha.fou(rjo.this.dgq.oq)) {
                        rjo.this.kq(true, true, (Runnable) null);
                    } else {
                        rjo.this.syw();
                    }
                }
            };
            viewNn.setOnClickListener(onClickListener);
            viewNn.setTag(viewNn.getId(), onClickListener);
        }
        this.dgq.ktb.kq(new com.bytedance.sdk.openadsdk.component.reward.top.oq() { // from class: com.bytedance.sdk.openadsdk.activity.rjo.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void bob(View view) {
                View view2 = viewNn;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void fou(View view) {
                rjo rjoVar = rjo.this;
                rjoVar.oq(rjoVar.dgq);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void kq(View view) {
                rjo rjoVar = rjo.this;
                rjoVar.kq(ha.bob(rjoVar.dgq.oq), false, (Runnable) null);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void oq(View view) {
                rjo.this.e_();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void kq(View view, String str) {
                rjo.this.kq(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public boolean c_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public String d_() {
        return "rewarded_video";
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void e_() {
        this.dgq.rs.kq(((kq) this).oq);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public boolean f_() {
        return this.dgq.syw;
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

    @Override // com.bytedance.sdk.openadsdk.activity.kq, com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void sns() {
        oxe();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void yyl() {
        super.yyl();
        this.csi = false;
        this.dgq.nb.oq(false);
        this.dgq.mq.tvh();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.kq
    public void oq() {
        this.dgq.ktb.kq(null, TTAdDislikeToast.getSkipText());
        this.dgq.ktb.csi(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.kq, com.bytedance.sdk.openadsdk.activity.syt
    public void kq(Activity activity, oq.csi csiVar) {
        oq oqVar;
        super.kq(activity, csiVar);
        if (com.bytedance.sdk.component.utils.oq.kq(activity)) {
            return;
        }
        Intent intent = activity.getIntent();
        this.nze = intent.getStringExtra("media_extra");
        this.suf = intent.getStringExtra("user_id");
        try {
            if (nb == null) {
                nb = com.bytedance.sdk.component.utils.uml.kq(this.dgq.bss, "tt_reward_msg");
                mq = com.bytedance.sdk.component.utils.uml.kq(this.dgq.bss, "tt_msgPlayable");
                uml = com.bytedance.sdk.component.utils.uml.kq(this.dgq.bss, "tt_negtiveBtnBtnText");
                ou = com.bytedance.sdk.component.utils.uml.kq(this.dgq.bss, "tt_postiveBtnText");
                jhe = com.bytedance.sdk.component.utils.uml.kq(this.dgq.bss, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.bob("TTAD.RewardAdScene", th.getMessage());
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        if (kqVar == null || (oqVar = this.rjo) == null) {
            return;
        }
        kqVar.fm = oqVar.kq;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt, com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void oq(int i) {
        if (i == 10000) {
            oxe();
        }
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
        StringBuilder sb = new StringBuilder("will set is Mute ");
        sb.append(this.dgq.syw);
        sb.append(" mLastVolume=");
        sb.append(this.dgq.ha.kq());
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

    /* JADX INFO: Access modifiers changed from: private */
    public boolean kq(final boolean z2, boolean z3, final Runnable runnable) {
        if (!z3 && this.rjo.vvw().getBoolean("user_has_give_up_reward", false) && runnable != null) {
            return false;
        }
        if (!sns.fou().syt(String.valueOf(this.dgq.rhi))) {
            if (runnable == null) {
                if (z2) {
                    syw();
                    return false;
                }
                uaj();
            }
            return false;
        }
        if (this.rjo.vvw().getBoolean("reward_verify", false)) {
            if (runnable == null) {
                if (z2) {
                    syw();
                    return false;
                }
                uaj();
            }
            return false;
        }
        this.dgq.sns.set(true);
        this.dgq.mq.mq();
        if (z2) {
            this.dgq.uml.rhi();
        }
        final com.bytedance.sdk.openadsdk.core.widget.oq oqVar = new com.bytedance.sdk.openadsdk.core.widget.oq(wbn());
        ((kq) this).oq.vvw = oqVar;
        if (z2) {
            oqVar.kq(mq).oq(jhe).bob(uml);
        } else {
            oqVar.kq(nb).oq(ou).bob(uml);
        }
        ((kq) this).oq.vvw.kq(new com.bytedance.sdk.openadsdk.core.widget.oq.InterfaceC0082oq() { // from class: com.bytedance.sdk.openadsdk.activity.rjo.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.oq.InterfaceC0082oq
            public void kq() {
                rjo.this.dgq.mq.fax();
                if (z2) {
                    rjo.this.dgq.uml.kq(1000);
                }
                oqVar.dismiss();
                rjo.this.dgq.sns.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.oq.InterfaceC0082oq
            public void oq() {
                oqVar.dismiss();
                rjo.this.rjo.vvw().putBoolean("user_has_give_up_reward", true);
                rjo.this.dgq.sns.set(false);
                rjo.this.dgq.uml.oq(Integer.MAX_VALUE);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                } else if (!z2) {
                    rjo.this.uaj();
                } else {
                    rjo.this.dgq.ebt.rhi();
                    rjo.this.syw();
                }
            }
        }).show();
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.kq, com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(final String str, final JSONObject jSONObject) {
        if ("skipToNextAd".equals(str) && this.dgq.aq != null && this.rjo.nb() == null) {
            oq oqVar = this.rjo;
            if (oqVar != null && oqVar.bob()) {
                mxq mxqVar = this.fax;
                if (mxqVar != null && mxqVar.kq(ha.bob(this.dgq.oq), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.rjo.4
                    @Override // java.lang.Runnable
                    public void run() {
                        rjo.super.kq(str, jSONObject);
                    }
                })) {
                    return;
                }
            } else if (kq(ha.bob(this.dgq.oq), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.rjo.5
                @Override // java.lang.Runnable
                public void run() {
                    rjo.super.kq(str, jSONObject);
                }
            })) {
                return;
            }
        }
        super.kq(str, jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        if (kqVar.bob) {
            kq(true, 4);
            if (fax.kq(kqVar.oq) && !kqVar.wki.get()) {
                syw();
            }
        } else {
            syw();
        }
        com.bytedance.sdk.openadsdk.common.kq.oq(kqVar);
    }
}
