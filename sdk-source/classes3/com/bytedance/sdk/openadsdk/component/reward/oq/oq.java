package com.bytedance.sdk.openadsdk.component.reward.oq;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.blankj.utilcode.util.NotificationUtils;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.component.utils.uml;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.component.reward.kq.nze;
import com.bytedance.sdk.openadsdk.component.reward.kq.syt;
import com.bytedance.sdk.openadsdk.component.reward.kq.vvw;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.dgq;
import com.bytedance.sdk.openadsdk.component.reward.view.ubx;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.wcx;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.fou.nn;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.mxq;
import com.bytedance.sdk.openadsdk.utils.suf;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class oq extends kq {
    protected com.bytedance.sdk.openadsdk.core.bob.csi ubx;
    public com.bytedance.sdk.openadsdk.core.widget.oq vvw;
    private com.bytedance.sdk.openadsdk.wki.rhi wki;

    public oq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        super(kqVar);
    }

    private void bob(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        ubx ubxVar = kqVar.xn;
        if (ubxVar == null || ubxVar.nn() == null) {
            return;
        }
        kqVar.xn.nn().performClick();
    }

    private void fou(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        vvw vvwVar = kqVar.ktb;
        if (vvwVar != null) {
            vvwVar.fou();
        }
    }

    public abstract boolean csi();

    public View dgq() {
        com.bytedance.sdk.openadsdk.core.rhi.rjo rjoVar;
        if (this.oq.vd() != 5) {
            rjoVar = new com.bytedance.sdk.openadsdk.core.rhi.rjo(this.kq.yyl);
            rjoVar.setId(mxq.xo);
        } else {
            rjoVar = null;
        }
        Objects.toString(rjoVar);
        return rjoVar;
    }

    public boolean ebt() {
        return true;
    }

    public void fax() {
        if (!this.kq.uml.ubx() && sns.fou().mq(String.valueOf(this.kq.rhi)) == 1) {
            int iKq = kq(this.kq);
            if (oq(this.kq)) {
                bob(this.kq);
            } else if (kq(this.kq, iKq)) {
                fou(this.kq);
            }
        }
    }

    public abstract boolean fou();

    public void gm() {
        oq(false);
    }

    public void jhe() {
        this.ubx = this.kq.ebt.bob();
    }

    public abstract void kq(FrameLayout frameLayout);

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.kq
    public void kq(com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar, rs rsVar) {
        super.kq(oqVar, rsVar);
        if (this.kq.oq.rhi()) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
            if (kqVar.ui) {
                kqVar.fgm.kq(false);
            }
        }
    }

    public void mq() {
        this.kq.ktb.bob();
        this.kq.ktb.csi(true);
    }

    public void mxq() {
        int i;
        if (this.kq.dgq.get() && this.kq.wcx.getAndSet(false) && ((i = this.kq.rjo) >= 0 || i == -1)) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 700;
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
            messageObtain.arg1 = kqVar.rjo;
            kqVar.wee.sendMessage(messageObtain);
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.kq;
        if (kqVar2.syt <= 0 || !kqVar2.gm.getAndSet(false)) {
            return;
        }
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = 900;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.kq;
        messageObtain2.arg1 = kqVar3.syt;
        kqVar3.wee.sendMessage(messageObtain2);
    }

    public void nb() {
        bob();
        if (!this.kq.oq.bns() && ebt()) {
            ou();
        }
        if (ebt()) {
            this.kq.wf.oq();
        }
        if (fax.fou(this.kq.oq) || fax.rjo(this.kq.oq)) {
            this.nn.sendEmptyMessageDelayed(500, 100L);
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        kqVar.xn.kq(kqVar.ye == 100.0f);
        jhe();
        rhi();
    }

    public void nn() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        kqVar.ou.kq(kqVar.fou);
        this.kq.xn.oq();
        this.kq.wf.kq();
        if (!this.kq.oq.bns()) {
            this.kq.fgm.kq();
            this.kq.zfx.kq();
        }
        this.kq.uml.rjo();
        this.kq.ktb.kq();
        if (ha.rhi(this.kq.oq)) {
            this.kq.xn.fou();
            bss.kq((View) this.kq.fgm.syt(), 4);
        }
        if (fax.fou(this.kq.oq) || fax.oq(this.kq.oq) || fax.rjo(this.kq.oq)) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.kq;
        ubx ubxVar = kqVar2.xn;
        int iOq = bss.oq(kqVar2.bss, kqVar2.jq);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.kq;
        ubxVar.kq(iOq, bss.oq(kqVar3.bss, kqVar3.pms));
        this.kq.jhe.kq();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar4 = this.kq;
        if (kqVar4.ysx) {
            kqVar4.xn.kq(0);
        }
    }

    public void nze() {
        if (this.kq.aq != null || ((!ha.oq(this.oq) && !ha.bob(this.oq)) || (ha.syt(this.oq) && this.kq.fgm.ha() && !this.kq.fgm.ktb()))) {
            mxq();
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        if (kqVar == null) {
            return;
        }
        suf sufVar = kqVar.uaj;
        if (sufVar != null) {
            sufVar.kq();
        }
        this.kq.fou();
    }

    public void oq(boolean z2) {
        try {
            dgq dgqVar = this.kq.nb;
            if (dgqVar != null && !z2) {
                dgqVar.rhi();
            }
            ubx ubxVar = this.kq.xn;
            if (ubxVar != null) {
                ubxVar.suf();
            }
            this.kq.mq.ktb();
            if (!fou()) {
                this.kq.dgq.get();
            }
            com.bytedance.sdk.openadsdk.component.reward.kq.mxq mxqVar = this.kq.fgm;
            if (mxqVar != null) {
                mxqVar.ubx();
            }
            syt sytVar = this.kq.uml;
            if (sytVar != null) {
                sytVar.bob(syt.kq);
            }
            ubx ubxVar2 = this.kq.xn;
            if (ubxVar2 != null) {
                ubxVar2.vvw();
            }
            com.bytedance.sdk.openadsdk.component.reward.kq.csi csiVar = this.kq.wf;
            if (csiVar != null) {
                csiVar.bob();
            }
            suf sufVar = this.kq.uaj;
            if (sufVar != null) {
                sufVar.bob();
            }
        } catch (Throwable unused) {
        }
    }

    public final void ou() {
        if (this.kq.yyl.isFinishing()) {
            return;
        }
        this.kq.fgm.nn();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        String str = kqVar.fou ? "reward_endcard" : "fullscreen_endcard";
        kqVar.fgm.kq(this.wki, str, kqVar.wol);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.kq;
        if (kqVar2.rhg) {
            kqVar2.uml.kq(kqVar2.syw);
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.kq;
        kqVar3.fgm.kq(str, kqVar3.wol);
        this.kq.fgm.csi();
    }

    public abstract void rhi();

    public RFEndCardBackUpLayout rjo() {
        return new RFEndCardBackUpLayout(this.kq.bss);
    }

    public void sns() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        if (kqVar == null) {
            return;
        }
        try {
            kqVar.ls = false;
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.kq;
            boolean z2 = kqVar2.ls;
            boolean z3 = kqVar2.syw;
            if (!kqVar2.nn.get()) {
                this.kq.mq.nze();
            }
            suf();
            this.kq.fgm.mxq();
            this.kq.uml.syt();
            this.kq.gm.set(true);
            if (this.kq.dgq.get()) {
                this.kq.wcx.set(true);
            }
            suf sufVar = this.kq.uaj;
            if (sufVar != null) {
                sufVar.oq();
            }
            this.kq.csi();
        } catch (Throwable unused) {
        }
    }

    public void suf() {
        rs rsVar = this.nn;
        if (rsVar != null) {
            rsVar.removeMessages(300);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00f3  */
    public View syt() {
        View viewCreatePAGLogoViewByMaterial;
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(this.kq.yyl);
        bobVar.setId(mxq.czb);
        View viewOq = com.bytedance.sdk.openadsdk.core.widget.rhi.oq(this.kq.yyl);
        viewOq.setId(520093708);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        layoutParams.topMargin = bss.oq(this.kq.yyl, 20.0f);
        layoutParams.rightMargin = bss.oq(this.kq.yyl, 16.0f);
        viewOq.setLayoutParams(layoutParams);
        viewOq.setContentDescription(uml.kq(this.kq.yyl, "tt_ad_close_text"));
        viewOq.setVisibility(8);
        com.bytedance.sdk.openadsdk.activity.syt sytVar = this.kq.aq;
        if (sytVar == null || !sytVar.tvh().ou()) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
            viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(kqVar.yyl, kqVar.oq);
            viewCreatePAGLogoViewByMaterial.setId(520093757);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, bss.oq(this.kq.yyl, 14.0f));
            layoutParams2.gravity = 8388691;
            viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams2);
        } else {
            viewCreatePAGLogoViewByMaterial = null;
        }
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar = new com.bytedance.sdk.openadsdk.core.rhi.fou(this.kq.yyl);
        fouVar.setId(mxq.ne);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(bss.oq(this.kq.yyl, 32.0f), bss.oq(this.kq.yyl, 14.0f));
        layoutParams3.gravity = 8388693;
        fouVar.setLayoutParams(layoutParams3);
        fouVar.setPadding(bss.oq(this.kq.yyl, 9.0f), 0, bss.oq(this.kq.yyl, 9.0f), 0);
        fouVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (viewCreatePAGLogoViewByMaterial != null) {
            bobVar.addView(viewCreatePAGLogoViewByMaterial);
        }
        bobVar.addView(fouVar);
        if (this.kq.oq.ls()) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.kq;
            if (!kqVar2.hlh || kqVar2.kq != 1) {
                View bobVar2 = new com.bytedance.sdk.openadsdk.component.reward.top.bob(this.kq.yyl);
                bobVar2.setId(mxq.pcj);
                bobVar2.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                bobVar.addView(bobVar2);
            }
        } else {
            View bobVar3 = new com.bytedance.sdk.openadsdk.component.reward.top.bob(this.kq.yyl);
            bobVar3.setId(mxq.pcj);
            bobVar3.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            bobVar.addView(bobVar3);
        }
        bobVar.addView(viewOq);
        return bobVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    public void uml() {
        com.bytedance.sdk.openadsdk.core.model.uml umlVar;
        if (!csi() && (this instanceof rjo)) {
            this.kq.ebt.oq();
            return;
        }
        if (!this.dgq.kq(this.csi.suf(), false)) {
            this.nn.removeMessages(300);
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
            if (kqVar.hlh) {
                com.bytedance.sdk.openadsdk.activity.syt sytVar = kqVar.aq;
                if (sytVar instanceof com.bytedance.sdk.openadsdk.activity.kq) {
                    ((com.bytedance.sdk.openadsdk.activity.kq) sytVar).nb();
                } else {
                    kq(com.bytedance.sdk.openadsdk.fou.oq.C0093oq.kq);
                    nze nzeVar = this.csi;
                    nzeVar.kq(!nzeVar.xn() ? 1 : 0, 4);
                }
            } else {
                kq(com.bytedance.sdk.openadsdk.fou.oq.C0093oq.kq);
                nze nzeVar2 = this.csi;
                nzeVar2.kq(!nzeVar2.xn() ? 1 : 0, 4);
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.kq;
        if (kqVar2 == null || (umlVar = kqVar2.oq) == null || kqVar2.uaj == null || !umlVar.wk()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.kq;
        kqVar3.uaj.kq(kqVar3.mq.ebt());
    }

    public void vvw() {
        com.bytedance.sdk.openadsdk.core.widget.oq oqVar = this.vvw;
        if (oqVar == null || !oqVar.isShowing()) {
            return;
        }
        this.vvw.dismiss();
    }

    public void wcx() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        if (kqVar == null) {
            return;
        }
        ubx ubxVar = kqVar.xn;
        if (ubxVar != null) {
            ubxVar.mxq();
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.kq;
        boolean z2 = kqVar2.syw;
        kqVar2.ha.kq();
        DeviceUtils.rjo();
        this.kq.fgm.nze();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.kq;
        if (kqVar3.syw) {
            kqVar3.yyl.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.oq.oq.1
                @Override // java.lang.Runnable
                public void run() {
                    if (oq.this.kq.ha.kq() > 0) {
                        oq.this.kq.ha.kq(false);
                    }
                }
            });
        }
    }

    public void wki() {
        if (this.kq.rjo()) {
            this.kq.ktb.csi();
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
            if (kqVar.hlh && (kqVar.aq instanceof com.bytedance.sdk.openadsdk.activity.kq)) {
                return;
            }
            kqVar.xn.rhi(0);
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.component.reward.view.syt sytVar) {
        kq(sytVar, this.kq);
    }

    public void kq(boolean z2, boolean z3, boolean z4, int i) {
        this.kq.wf.kq(z2, z3, z4, this, i);
    }

    private int kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        if (ha.bob(kqVar.oq)) {
            return kqVar.oq.jc();
        }
        if (kqVar.fou) {
            return kqVar.oq.hxh();
        }
        return kqVar.oq.fxn();
    }

    private boolean kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar, int i) {
        if (i == -1) {
            return false;
        }
        boolean z2 = !kqVar.dgq.get() || ha.bob(kqVar.oq);
        nze nzeVar = kqVar.mq;
        boolean z3 = nzeVar != null && nzeVar.wki() >= ((long) i) * 1000;
        syt sytVar = kqVar.uml;
        return z2 && (z3 || (sytVar != null && sytVar.fou()));
    }

    private boolean oq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        ubx ubxVar = kqVar.xn;
        return ubxVar != null && ubxVar.dgq();
    }

    public void kq(int i) {
        this.csi.gm();
        kq(false, true, false, i);
        if (this.kq.fou) {
            this.dgq.oq(10000);
        }
    }

    public void ubx() {
    }

    /* JADX WARN: Code duplicated, block: B:93:0x020e  */
    public void kq(Message message) {
        fax faxVar;
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        int i = message.what;
        if (i == 1) {
            mq();
            return;
        }
        if (i == 300) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
            if (kqVar.hlh) {
                com.bytedance.sdk.openadsdk.activity.syt sytVar = kqVar.aq;
                if (sytVar instanceof com.bytedance.sdk.openadsdk.activity.kq) {
                    ((com.bytedance.sdk.openadsdk.activity.kq) sytVar).nb();
                } else {
                    kq(com.bytedance.sdk.openadsdk.fou.oq.C0093oq.oq);
                    nze nzeVar = this.kq.mq;
                    nzeVar.kq(!nzeVar.xn() ? 1 : 0, 1 ^ (this.kq.mq.xn() ? 1 : 0));
                }
            } else {
                kq(com.bytedance.sdk.openadsdk.fou.oq.C0093oq.oq);
                nze nzeVar2 = this.kq.mq;
                nzeVar2.kq(!nzeVar2.xn() ? 1 : 0, 1 ^ (this.kq.mq.xn() ? 1 : 0));
            }
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.kq;
            nn.kq(kqVar2.oq, "play_video_time_out", kqVar2.csi, (String) null);
            com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = this.kq.oq.ovs();
            if (fouVarOvs != null && (fouVarKq = fouVarOvs.kq()) != null) {
                fouVarKq.kq(com.bytedance.sdk.openadsdk.core.vvw.kq.kq.GENERAL_LINEAR_AD_ERROR);
            }
            ubx ubxVar = this.kq.xn;
            if (ubxVar == null || (faxVar = ubxVar.nze) == null) {
                return;
            }
            faxVar.nn();
            return;
        }
        if (i == 400) {
            this.kq.mq.gm();
            kq(false, true, false, 3);
            return;
        }
        if (i == 500) {
            if (!ha.csi(this.kq.oq)) {
                this.kq.ktb.bob(false);
            }
            com.bytedance.sdk.component.dgq.rhi rhiVarSyt = this.kq.fgm.syt();
            if (rhiVarSyt != null && rhiVarSyt.getWebView() != null) {
                rhiVarSyt.wki();
                rhiVarSyt.getWebView().resumeTimers();
            }
            if (this.kq.fgm.syt() != null) {
                this.kq.fgm.kq(1.0f);
                this.kq.xn.kq(1.0f);
            }
            if (!this.kq.oq.aa() && this.kq.mq.rhi() && this.kq.nze.get()) {
                this.kq.mq.gm();
                return;
            }
            return;
        }
        if (i == 600) {
            wki();
            return;
        }
        if (i == 700) {
            int i2 = message.arg1;
            if (this.kq.wcx.get()) {
                return;
            }
            if (i2 > 0) {
                this.kq.ktb.oq();
                this.kq.ktb.kq((CharSequence) ((i2 / 1000) + "s"));
                this.kq.ktb.csi(false);
                Message messageObtain = Message.obtain();
                messageObtain.what = 700;
                messageObtain.arg1 = i2 + NotificationUtils.IMPORTANCE_UNSPECIFIED;
                this.kq.rjo += NotificationUtils.IMPORTANCE_UNSPECIFIED;
                this.nn.sendMessageDelayed(messageObtain, 1000L);
                return;
            }
            this.nn.removeMessages(700);
            if (ha.rjo(this.oq)) {
                if (!this.kq.uml.oq() && this.kq.fgm.wki()) {
                    mq();
                    return;
                } else {
                    wki();
                    return;
                }
            }
            wki();
            return;
        }
        if (i != 800) {
            if (i == 900 && !this.kq.gm.get()) {
                int i3 = message.arg1;
                double dNz = this.kq.mq.nz();
                kq(i3, (long) (1000.0d * dNz));
                if (i3 > 0) {
                    this.kq.ktb.oq();
                    this.kq.ktb.kq((CharSequence) ((i3 / 1000) + "s"));
                    this.kq.ktb.csi(false);
                    Message messageObtain2 = Message.obtain();
                    messageObtain2.what = 900;
                    int i4 = i3 + NotificationUtils.IMPORTANCE_UNSPECIFIED;
                    messageObtain2.arg1 = i4;
                    this.kq.syt = i4;
                    this.nn.sendMessageDelayed(messageObtain2, 1000L);
                    com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.kq;
                    if (kqVar3.hlh) {
                        com.bytedance.sdk.openadsdk.activity.syt sytVar2 = kqVar3.aq;
                        if (!(sytVar2 instanceof com.bytedance.sdk.openadsdk.activity.kq) || dNz <= 0.0d) {
                            return;
                        }
                        ((com.bytedance.sdk.openadsdk.activity.kq) sytVar2).kq((float) (1.0d - (((double) (i3 / 1000.0f)) / dNz)));
                        return;
                    }
                    return;
                }
                this.nn.removeMessages(900);
                wki();
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar4 = this.kq;
                com.bytedance.sdk.openadsdk.activity.syt sytVar3 = kqVar4.aq;
                if (kqVar4.hlh && (sytVar3 instanceof com.bytedance.sdk.openadsdk.activity.kq)) {
                    sytVar3.tvh().kq(sytVar3, new com.bytedance.sdk.openadsdk.activity.oq.csi(5, this.kq));
                    return;
                }
                return;
            }
            return;
        }
        if (!ha.oq(this.kq.oq)) {
            this.kq.ktb.bob(false);
        }
        this.kq.xn.kq(1.0f);
        if (!this.kq.oq.aa() && this.kq.mq.rhi() && this.kq.nze.get()) {
            this.kq.mq.gm();
        }
    }

    private void kq(long j, long j2) {
        long j3 = j2 - j;
        Activity activity = this.kq.yyl;
        if (activity instanceof TTRewardVideoActivity) {
            ((TTRewardVideoActivity) activity).bob(j3, j2);
        }
    }

    public static void kq(FrameLayout frameLayout, final com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        final com.bytedance.sdk.openadsdk.core.rhi.fou fouVar;
        Context context = frameLayout.getContext();
        if (kqVar.ui) {
            com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
            bobVar.setId(mxq.vvw);
            frameLayout.addView(bobVar, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout frameLayoutKq = kq(context);
            String strKq = "";
            if (com.bytedance.sdk.openadsdk.core.model.uml.csi(kqVar.oq)) {
                com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVarJob = kqVar.oq.job();
                if (oqVarJob != null) {
                    strKq = oqVarJob.nn();
                }
            } else {
                List<wcx> listKiq = kqVar.oq.kiq();
                if (listKiq != null && !listKiq.isEmpty()) {
                    strKq = listKiq.get(0).kq();
                }
            }
            if (TextUtils.isEmpty(strKq)) {
                fouVar = null;
            } else {
                fouVar = new com.bytedance.sdk.openadsdk.core.rhi.fou(context);
                int i = mxq.vu;
                fouVar.setId(i);
                fouVar.setTag(i, strKq);
                fouVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
                frameLayoutKq.addView(fouVar);
            }
            bobVar.addView(frameLayoutKq);
            bobVar.addView(new com.bytedance.sdk.openadsdk.core.widget.ubx(context), new FrameLayout.LayoutParams(-1, -1));
            View fouVar2 = new com.bytedance.sdk.openadsdk.component.reward.view.fou(context);
            fouVar2.setId(mxq.suf);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            frameLayout.addView(fouVar2, layoutParams);
            fouVar2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.oq.oq.2
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    int height = view.getHeight();
                    if (height <= 0) {
                        return;
                    }
                    View viewFindViewById = kqVar.nz.findViewById(520093757);
                    if (viewFindViewById != null) {
                        ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams2).bottomMargin = height;
                        }
                    }
                    View viewFindViewById2 = kqVar.nz.findViewById(mxq.ne);
                    if (viewFindViewById2 != null) {
                        ViewGroup.LayoutParams layoutParams3 = viewFindViewById2.getLayoutParams();
                        if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams3).bottomMargin = height;
                        }
                    }
                    View viewFindViewById3 = kqVar.nz.findViewById(mxq.uv);
                    if (viewFindViewById3 != null) {
                        ViewGroup.LayoutParams layoutParams4 = viewFindViewById3.getLayoutParams();
                        if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams4).bottomMargin = height;
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.rhi.fou fouVar3 = fouVar;
                    if (fouVar3 != null) {
                        ViewGroup.LayoutParams layoutParams5 = fouVar3.getLayoutParams();
                        if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                            ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = height;
                            fouVar.setLayoutParams(layoutParams5);
                        }
                    }
                }
            });
            com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
            csiVar.setId(mxq.nze);
            csiVar.setOrientation(1);
            csiVar.setVisibility(8);
            frameLayout.addView(csiVar, new FrameLayout.LayoutParams(-1, -1));
        }
        if (kqVar.tvh) {
            View rhiVar = new com.bytedance.sdk.component.dgq.rhi(context, true, com.bytedance.sdk.component.dgq.rhi.bob.ENDCARD);
            rhiVar.setId(mxq.mxq);
            rhiVar.setLayerType(2, null);
            rhiVar.setVisibility(4);
            boolean zRhi = fax.rhi(kqVar.oq);
            boolean zVvw = fax.vvw(kqVar.oq);
            if (!kqVar.rao && (zRhi || zVvw)) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                layoutParams2.topMargin = bss.oq(kqVar.bss, 58.0f);
                frameLayout.addView(rhiVar, layoutParams2);
            } else {
                frameLayout.addView(rhiVar, new FrameLayout.LayoutParams(-1, -1));
            }
            View frameLayout2 = new FrameLayout(context);
            frameLayout2.setId(mxq.sns);
            frameLayout2.setVisibility(4);
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            if (ha.oq(kqVar.oq)) {
                View bobVar2 = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
                bobVar2.setId(mxq.cvt);
                bobVar2.setVisibility(4);
                frameLayout.addView(bobVar2, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    public static FrameLayout kq(Context context) {
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        bobVar.setId(mxq.wki);
        bobVar.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        bobVar.setLayoutParams(layoutParams);
        return bobVar;
    }
}
