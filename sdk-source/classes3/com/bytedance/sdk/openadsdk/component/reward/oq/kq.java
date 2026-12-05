package com.bytedance.sdk.openadsdk.component.reward.oq;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.openadsdk.component.reward.kq.mxq;
import com.bytedance.sdk.openadsdk.component.reward.kq.nze;
import com.bytedance.sdk.openadsdk.component.reward.kq.vvw;
import com.bytedance.sdk.openadsdk.component.reward.view.ubx;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    protected int bob;
    protected final nze csi;
    protected com.bytedance.sdk.openadsdk.core.wki.fou.oq dgq;
    protected int fou;
    protected com.bytedance.sdk.openadsdk.component.reward.kq.kq kq;
    protected rs nn;
    protected uml oq;
    protected final ubx rhi;
    protected final mxq rjo;
    protected final vvw syt;

    public kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        this.kq = kqVar;
        this.oq = kqVar.oq;
        this.bob = kqVar.jq;
        this.fou = kqVar.pms;
        this.csi = kqVar.mq;
        this.rhi = kqVar.xn;
        this.rjo = kqVar.fgm;
        this.syt = kqVar.ktb;
    }

    public void bob() {
        if (ha.oq(this.kq.oq) && DeviceUtils.rjo() == 0) {
            this.kq.syw = true;
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        kqVar.ktb.oq(kqVar.syw);
    }

    public void kq(com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar, rs rsVar) {
        this.dgq = oqVar;
        this.nn = rsVar;
    }

    public boolean oq() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
        boolean z2 = kqVar.aq == null;
        boolean zRjo = kqVar.mq.rjo();
        boolean z3 = fax.bob(this.kq.oq) || !uml.csi(this.kq.oq);
        if (z2 && zRjo && z3) {
            return false;
        }
        boolean zOq = fax.oq(this.kq.oq);
        boolean z4 = this.kq.mxq.get();
        if (!zOq || !z4) {
            return (this.kq.dgq.get() || this.kq.nn.get() || !this.kq.mq.dgq()) ? false : true;
        }
        FrameLayout frameLayoutRhi = this.kq.xn.rhi();
        frameLayoutRhi.setVisibility(4);
        frameLayoutRhi.setVisibility(0);
        return false;
    }

    public boolean kq() {
        return this.kq.oq.bns() || this.kq.oq.pcj() == 15 || this.kq.oq.pcj() == 5 || this.kq.oq.pcj() == 50;
    }

    public void kq(boolean z2) {
        if (this.kq.dgq.get()) {
            return;
        }
        uml umlVar = this.oq;
        if (umlVar != null && umlVar.wk()) {
            this.syt.bob(false);
            this.syt.kq(true);
            this.kq.xn.oq(8);
            this.kq.xn.fou(8);
            return;
        }
        if (!z2) {
            this.syt.bob(false);
            this.syt.kq(false);
            this.syt.fou(false);
            this.kq.xn.rhi(8);
        } else {
            this.syt.kq(this.kq.oq.bnx());
            if (kq()) {
                this.syt.bob(true);
            }
            if (!kq() && (!(this instanceof rjo) || !this.kq.oq.rhi())) {
                this.syt.csi();
                this.kq.xn.rhi(0);
            } else {
                this.syt.fou(true);
            }
        }
        if (z2) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
            if (kqVar.ye != com.bytedance.sdk.openadsdk.component.reward.view.bob.kq) {
                kqVar.xn.oq(8);
                this.kq.xn.fou(8);
                return;
            } else {
                kqVar.xn.oq(0);
                this.kq.xn.bob(0);
                this.kq.xn.fou(0);
                return;
            }
        }
        this.kq.xn.oq(4);
        this.kq.xn.bob(8);
        this.kq.xn.fou(8);
    }
}
