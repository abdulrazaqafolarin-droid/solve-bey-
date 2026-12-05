package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.wf;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi {
    private kq bob;
    private final com.bytedance.sdk.openadsdk.component.reward.kq.kq kq;
    private final com.bytedance.sdk.openadsdk.component.reward.view.rjo oq;

    public interface kq {
        void kq(boolean z2, boolean z3, boolean z4, com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar, int i);
    }

    public csi(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        this.kq = kqVar;
        this.oq = new com.bytedance.sdk.openadsdk.component.reward.view.rjo(kqVar);
    }

    private boolean kq(int i) {
        return i < 0 || i > 20000;
    }

    private int rhi() {
        uml umlVar;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        if (kqVar != null && (umlVar = kqVar.oq) != null) {
            int iLol = umlVar.lol();
            if (com.bytedance.sdk.openadsdk.core.sns.fou() == null) {
                return -1;
            }
            int iKq = com.bytedance.sdk.openadsdk.core.sns.fou().kq(this.kq.oq.tt());
            if (!kq(iLol) && !kq(iKq)) {
                return Math.min(oq(iLol), oq(iKq));
            }
        }
        return -1;
    }

    public void bob() {
        this.oq.fou();
    }

    public boolean csi() {
        return this.oq.csi();
    }

    public void fou() {
        kq(true);
    }

    public void oq() {
        this.oq.bob();
    }

    public void kq() {
        this.oq.kq();
    }

    public boolean oq(com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar) {
        boolean z2;
        this.kq.rjo = rhi();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        int i = kqVar.rjo;
        if (kqVar.oq.fax()) {
            return false;
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.kq;
        int i2 = kqVar2.rjo;
        if (i2 != -1) {
            if (i2 >= 0) {
                kqVar2.wcx.set(false);
                Message messageObtain = Message.obtain();
                messageObtain.what = 700;
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.kq;
                messageObtain.arg1 = kqVar3.rjo;
                kqVar3.wee.sendMessage(messageObtain);
                if (!ha.rjo(this.kq.oq)) {
                    z2 = true;
                }
            }
            z2 = false;
        } else if (kqVar2.aq == null && ha.syt(kqVar2.oq) && this.kq.fgm.wki()) {
            oqVar.mq();
            z2 = false;
        } else {
            oqVar.wki();
            z2 = true;
        }
        if (this.kq.fgm.fax() ? false : z2) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar4 = this.kq;
            if (kqVar4.uaj == null || !kqVar4.rjo()) {
                return true;
            }
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar5 = this.kq;
            kqVar5.uaj.kq(kqVar5.rjo);
        }
        return true;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.bob.csi csiVar) {
        this.oq.kq(csiVar);
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0130  */
    public void kq(boolean z2, boolean z3, boolean z4, com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar, int i) {
        if (this.kq != null) {
            com.bytedance.sdk.openadsdk.rhi.oq.kq().kq("videoForceBreak", this.kq.oq);
            com.bytedance.sdk.openadsdk.ou.kq.bob.oq(this.kq.oq);
        }
        Objects.toString(oqVar);
        if (this.kq.yyl.isFinishing() || oqVar == null) {
            return;
        }
        this.kq.xn.vvw();
        if (z3) {
            this.kq.vvw.set(true);
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        if (kqVar.ui && !kqVar.wki.get() && !fax.wki(this.kq.oq) && !fax.ubx(this.kq.oq) && (!fax.oq(this.kq.oq) || !this.kq.vvw.get() || !this.kq.suf.get())) {
            if ((fax.oq(this.kq.oq) && z4) || !oq(z3)) {
                return;
            }
            if (fax.oq(this.kq.oq) || fax.fou(this.kq.oq) || fax.rjo(this.kq.oq)) {
                this.kq.ktb.bob(false);
                oqVar.wki();
                return;
            }
        }
        if (this.kq.yyl.isDestroyed() || this.kq.yyl.isFinishing()) {
            return;
        }
        if (this.kq.oq.wk()) {
            com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar = this.kq.nb;
            com.bytedance.sdk.openadsdk.core.dgq.bob brandBannerController = (dgqVar == null || dgqVar.kq() == null) ? null : dgqVar.kq().getBrandBannerController();
            if (brandBannerController != null) {
                brandBannerController.oq();
            }
            this.kq.yyl.finish();
            return;
        }
        kq kqVar2 = this.bob;
        if (kqVar2 != null) {
            kqVar2.kq(z2, z3, z4, oqVar, i);
            return;
        }
        this.kq.mq.gm();
        this.kq.fgm.jhe();
        this.kq.nn.set(false);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.kq;
        if (kqVar3.qdf) {
            com.bytedance.sdk.openadsdk.activity.syt sytVar = kqVar3.aq;
            if (!(sytVar instanceof com.bytedance.sdk.openadsdk.activity.csi) || sytVar.wol()) {
                this.kq.ubx.set(false);
            }
        } else {
            this.kq.ubx.set(false);
        }
        this.kq.rs.kq();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar4 = this.kq;
        kqVar4.ktb.kq(kqVar4.oq.bnx());
        if (this.kq.dgq.getAndSet(true)) {
            return;
        }
        if (ha.oq(this.kq.oq) && this.kq.rhg) {
            kq(z2, z3, z4, i);
            this.kq.xn.fou(8);
            this.kq.ktb.bob(true);
            this.kq.xn.bob();
            com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar2 = this.kq.nb;
            if (dgqVar2 != null) {
                dgqVar2.rhi();
            }
            this.kq.uml.nn();
            return;
        }
        kq(z2, oqVar);
    }

    private int oq(int i) {
        if (i <= 1000) {
            return 1000;
        }
        return (i / 1000) * 1000;
    }

    private boolean oq(boolean z2) {
        com.bytedance.sdk.openadsdk.component.reward.view.bob bobVarKq;
        if (!fax.bob(this.kq.oq) || (bobVarKq = this.kq.nb.kq()) == null || bobVarKq.fou != 0 || z2) {
            return true;
        }
        this.kq.ktb.bob(false);
        return false;
    }

    private void kq(boolean z2, boolean z3, boolean z4, int i) {
        int i2;
        HashMap map = new HashMap();
        if (this.kq.fgm.rs()) {
            i2 = 1;
        } else {
            i2 = !this.kq.fgm.suf() ? -1 : 2;
        }
        map.put("webview_state", Integer.valueOf(i2));
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        com.bytedance.sdk.openadsdk.fou.bob.kq(kqVar.oq, kqVar.csi, z2, z3, z4, kqVar.yyl.isFinishing(), i, map);
    }

    public void kq(boolean z2, com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar) {
        wki wkiVar;
        this.kq.nze.set(z2);
        oqVar.vvw();
        this.kq.oq.bns();
        this.kq.ktb.fou(false);
        this.kq.ktb.bob(false);
        this.kq.fgm.uml();
        fax faxVar = this.kq.xn.nze;
        if (faxVar != null) {
            faxVar.csi();
        }
        this.kq.xn.bob();
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar = this.kq.nb;
        if (dgqVar != null) {
            dgqVar.rhi();
        }
        syt sytVar = this.kq.uml;
        if (sytVar != null) {
            sytVar.bob(syt.oq);
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        if (!TextUtils.isEmpty(uml.kq(kqVar.bss, kqVar.oq))) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.kq;
            com.bytedance.sdk.openadsdk.utils.uml.kq(kqVar2.yyl, ha.vvw(kqVar2.oq), this.kq.oq, com.bytedance.sdk.openadsdk.fou.oq.kq.bob, true);
            return;
        }
        if (uml.bob(this.kq.oq) && (wkiVar = this.kq.zfx) != null) {
            wkiVar.rhi();
        }
        if (!uml.kq(this.kq.oq) && (uml.bob(this.kq.oq) || !this.kq.fgm.fgm())) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.kq;
            if (uml.kq(kqVar3.oq, kqVar3.fgm.wki(), this.kq.fgm.wf(), this.kq.zfx.vvw(), this.kq.fgm.nb())) {
                if (!uml.fou(this.kq.oq) && !uml.bob(this.kq.oq)) {
                    this.kq.fgm.kq(true, 0, (String) null);
                }
                oq(oqVar);
                kq(oqVar);
                return;
            }
        }
        fou();
    }

    public void kq(com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar) {
        if (!uml.bob(this.kq.oq)) {
            this.kq.zfx.kq(8);
            this.kq.fgm.kq(0);
            this.kq.fgm.zfx();
        } else {
            this.kq.fgm.kq(8);
            this.kq.zfx.kq(0);
            this.kq.zfx.rjo();
        }
        this.kq.xn.fou(8);
        this.kq.xn.rjo();
        if (uml.bob(this.kq.oq)) {
            this.kq.wee.sendEmptyMessageDelayed(800, 100L);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        kqVar.fgm.kq(kqVar.syw, true);
        this.kq.fgm.bob(true);
        this.kq.fgm.oq(true);
        wf wfVarDgq = this.kq.fgm.dgq();
        if (wfVarDgq != null) {
            wfVarDgq.kq("prerender_page_show", (JSONObject) null);
        }
        if (!ha.oq(this.kq.oq)) {
            this.kq.ktb.bob(false);
        }
        com.bytedance.sdk.component.dgq.rhi rhiVarSyt = this.kq.fgm.syt();
        if (rhiVarSyt == null || rhiVarSyt.getWebView() == null) {
            return;
        }
        rhiVarSyt.wki();
        rhiVarSyt.getWebView().resumeTimers();
    }

    public void kq(boolean z2) {
        if (!uml.fou(this.kq.oq)) {
            this.kq.fgm.kq(false, TTAdConstant.DOWNLOAD_URL_CODE, "end_card_timeout");
        }
        this.kq.fgm.ou();
        this.kq.fgm.kq(8);
        this.kq.zfx.kq(8);
        this.kq.xn.fou(8);
        if (this.kq.oq.bns()) {
            if (!this.oq.kq(this.kq.mq)) {
                this.kq.yyl.finish();
            }
        } else {
            com.bytedance.sdk.openadsdk.activity.syt sytVar = this.kq.aq;
            if (sytVar != null) {
                this.oq.kq(sytVar.tvh().nn());
            }
            this.oq.oq();
        }
        this.kq.xn.rjo();
        if (z2) {
            oq(this.kq.xk);
        }
        this.kq.ktb.bob(false);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        kqVar.ebt.kq(kqVar.oq.aa());
    }

    public void kq(kq kqVar) {
        this.bob = kqVar;
    }
}
