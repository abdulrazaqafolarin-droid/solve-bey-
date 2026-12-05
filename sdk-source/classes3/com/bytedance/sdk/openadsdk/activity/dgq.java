package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.nb;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.settings.ubx;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.suf;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq extends bob {
    private com.bytedance.sdk.openadsdk.nze.kq dgq;
    private syt mxq;
    private com.bytedance.sdk.openadsdk.core.rhi.bob nn;
    private csi nze;
    public suf rhi;
    private final List<syt> rjo;
    private int sns;
    private int suf;
    private com.bytedance.sdk.openadsdk.component.reward.top.bob syt;
    private com.bytedance.sdk.openadsdk.core.rhi.bob ubx;
    private com.bytedance.sdk.openadsdk.core.rhi.syt vvw;
    private boolean wcx;
    private oq.AbstractC0052oq wki;

    public dgq(Activity activity, uml umlVar, oq oqVar) {
        super(activity, umlVar, oqVar);
        this.rjo = new ArrayList();
        this.wcx = false;
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(activity);
        this.nn = bobVar;
        if (Build.VERSION.SDK_INT >= 35) {
            bobVar.setFitsSystemWindows(true);
        }
        activity.setContentView(this.nn);
    }

    private void bob(syt sytVar) {
        try {
            this.vvw.setText(this.kq.getString(com.bytedance.sdk.component.utils.uml.oq(sns.kq(), "tt_multiple_ad_indicator"), Integer.valueOf(sytVar.ubx + 1), Integer.valueOf(this.suf)));
            this.vvw.setVisibility(0);
        } catch (Throwable th) {
            fax.kq("SeqSwitchLayoutManager", "updateCurrentAdIndex: ", th);
        }
    }

    private void fou(syt sytVar) {
        com.bytedance.sdk.openadsdk.nze.kq kqVar = this.dgq;
        if (kqVar != null) {
            bss.rjo(kqVar);
            this.dgq = null;
        }
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar = this.syt;
        if (bobVar != null) {
            bss.rjo(bobVar);
            bss.rjo(this.syt.getITopLayout());
            this.syt = null;
        }
        oq.AbstractC0052oq abstractC0052oq = this.wki;
        if (abstractC0052oq != null) {
            abstractC0052oq.bob();
        }
        if (sytVar instanceof rjo) {
            ((rjo) sytVar).oxe();
        }
        suf sufVar = this.rhi;
        if (sufVar != null) {
            sufVar.bob();
        }
    }

    private void jhe() {
        this.rhi = com.bytedance.sdk.openadsdk.utils.dgq.kq(this.kq, new com.bytedance.sdk.openadsdk.utils.dgq.kq() { // from class: com.bytedance.sdk.openadsdk.activity.dgq.1
            @Override // com.bytedance.sdk.openadsdk.utils.dgq.kq
            public View kq() {
                if (dgq.this.syt != null) {
                    return dgq.this.syt.getCloseButton();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.utils.dgq.kq
            public void oq() {
                if (dgq.this.syt != null) {
                    dgq.this.syt.setSkipInvisiable();
                }
            }
        });
    }

    private void mq() {
        boolean zSuf = ubx.bob().suf(String.valueOf(this.oq.tt()));
        int iOq = this.fou.rhi() ? oq(0, zSuf) : 0;
        if (this.rjo.isEmpty() && !ha.bob(this.oq)) {
            int i = iOq + 1;
            this.rjo.add(kq(this.fou, this.oq, iOq, i, true));
            iOq = i;
        }
        kq(iOq, zSuf);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0160 A[PHI: r11
  0x0160: PHI (r11v5 int) = (r11v4 int), (r11v6 int), (r11v4 int), (r11v4 int) binds: [B:26:0x00ed, B:40:0x0146, B:30:0x00fd, B:31:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    private int oq(int i, boolean z2) {
        List<uml> list;
        boolean z3;
        int i2;
        uml umlVar;
        int i3;
        List<uml> listPcz = this.oq.pcz();
        if (listPcz.isEmpty()) {
            return i;
        }
        int size = listPcz.size();
        this.suf = size;
        int i4 = i;
        int i5 = 0;
        while (i5 < size) {
            boolean z4 = i5 == size + (-1);
            uml umlVar2 = listPcz.get(i5);
            if (umlVar2 != null) {
                umlVar2.nz(this.csi);
            }
            if (!ha.oq(umlVar2)) {
                list = listPcz;
                z3 = z4;
                i2 = i5;
                if (com.bytedance.sdk.openadsdk.core.model.fax.csi(umlVar2)) {
                    this.rjo.add(kq(this.fou, umlVar2, i4, i2, z3));
                    i3 = i4 + 1;
                    umlVar = umlVar2;
                } else if (com.bytedance.sdk.openadsdk.core.model.fax.rhi(umlVar2)) {
                    this.rjo.add(kq(this.fou, umlVar2, i4, i2, z3));
                    umlVar = umlVar2;
                    this.rjo.add(new csi(this.fou, umlVar2, i4 + 1, i2, false, z3, false));
                    i3 = i4 + 2;
                } else {
                    umlVar = umlVar2;
                    this.rjo.add(kq(this.fou, umlVar, i4, i2, z3));
                    i3 = i4 + 1;
                }
            } else if (ha.bob(umlVar2)) {
                this.rjo.add(new csi(this.fou, umlVar2, i4, i5, true, z4, false));
                umlVar = umlVar2;
                z3 = z4;
                i3 = i4 + 1;
                list = listPcz;
                i2 = i5;
            } else {
                this.rjo.add(kq(this.fou, umlVar2, i4, i5, z4));
                z3 = z4;
                list = listPcz;
                i2 = i5;
                this.rjo.add(new csi(this.fou, umlVar2, i4 + 1, i5, true, z4, false));
                i3 = i4 + 2;
                umlVar = umlVar2;
            }
            if (z2) {
                boolean zKq = this.fou.kq(umlVar);
                if (z3) {
                    if (this.fou.fou() && zKq && !ha.oq(umlVar)) {
                        this.rjo.add(new csi(this.fou, umlVar, i3, i2, false, z3, false));
                        i3++;
                    }
                    if (TextUtils.isEmpty(this.oq.syt())) {
                        i4 = i3;
                    } else {
                        csi csiVar = new csi(this.fou, umlVar, i3, i2, false, z3, true);
                        this.nze = csiVar;
                        this.rjo.add(csiVar);
                        i4 = i3 + 1;
                    }
                } else if (this.fou.csi() && zKq) {
                    this.rjo.add(new csi(this.fou, umlVar, i3, i2, false, z3, false));
                    i4 = i3 + 1;
                } else {
                    i4 = i3;
                }
            } else {
                i4 = i3;
            }
            i5 = i2 + 1;
            listPcz = list;
            size = size;
        }
        return i4;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void dgq() {
        super.dgq();
        syt sytVar = this.mxq;
        if (sytVar != null) {
            sytVar.fax();
        }
    }

    public int fax() {
        syt sytVar = this.mxq;
        if (sytVar != null) {
            return sytVar.nn;
        }
        return -1;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void gm() {
        oq.AbstractC0052oq abstractC0052oq = this.wki;
        if (abstractC0052oq != null) {
            abstractC0052oq.dgq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public int nn() {
        return this.sns;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public List<uml> nze() {
        return this.oq.pcz();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void rhi() {
        super.rhi();
        syt sytVar = this.mxq;
        if (sytVar != null) {
            sytVar.wki();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void rjo() {
        super.rjo();
        syt sytVar = this.mxq;
        if (sytVar != null) {
            sytVar.fou();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public csi suf() {
        csi csiVar = this.nze;
        if (csiVar != null) {
            return csiVar;
        }
        syt sytVar = this.mxq;
        int i = sytVar != null ? sytVar.nn : -1;
        for (int size = this.rjo.size() - 1; size > i; size--) {
            syt sytVar2 = this.rjo.get(size);
            if (sytVar2 instanceof csi) {
                csi csiVar2 = (csi) sytVar2;
                if (csiVar2.kq) {
                    this.nze = csiVar2;
                    break;
                }
            }
        }
        return this.nze;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public int syt() {
        oq.AbstractC0052oq abstractC0052oq = this.wki;
        if (abstractC0052oq != null) {
            return abstractC0052oq.kq();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public syt ubx() {
        return this.mxq;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public com.bytedance.sdk.openadsdk.component.reward.top.bob vvw() {
        return this.syt;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void wcx() {
        oq.AbstractC0052oq abstractC0052oq = this.wki;
        if (abstractC0052oq != null) {
            abstractC0052oq.syt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public syt wki() {
        syt sytVar = this.mxq;
        if (sytVar == null) {
            return null;
        }
        int i = sytVar.nn;
        while (true) {
            i++;
            if (i >= this.rjo.size()) {
                return null;
            }
            syt sytVar2 = this.rjo.get(i);
            if (sytVar2 instanceof kq) {
                return sytVar2;
            }
            if ((sytVar2 instanceof csi) && ha.bob(sytVar2.rhi) && sytVar2.mxq) {
                return sytVar2;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq() {
        super.kq();
        mq();
    }

    private static syt kq(oq oqVar, uml umlVar, int i, int i2, boolean z2) {
        boolean zAa = umlVar.aa();
        AdSlot adSlotClh = umlVar.clh();
        if (adSlotClh != null) {
            zAa = adSlotClh.getDurationSlotType() == 7;
        }
        if (zAa) {
            return new rjo(oqVar, umlVar, i, i2, z2);
        }
        return new rhi(oqVar, umlVar, i, i2, z2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void bob() {
        super.bob();
        syt sytVar = this.mxq;
        if (sytVar != null) {
            sytVar.suf();
        }
        oq.AbstractC0052oq abstractC0052oq = this.wki;
        if (abstractC0052oq != null) {
            abstractC0052oq.kq(-1);
        }
        suf sufVar = this.rhi;
        if (sufVar != null) {
            sufVar.oq();
        }
    }

    private void kq(int i, boolean z2) {
        if (suf() == null && this.fou.rhi()) {
            jhe();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(Bundle bundle) {
        super.kq(bundle);
        this.ubx = new com.bytedance.sdk.openadsdk.core.rhi.bob(this.kq);
        this.nn.addView(this.ubx, new FrameLayout.LayoutParams(-1, -1));
        this.dgq = new com.bytedance.sdk.openadsdk.nze.kq(this.kq);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bss.oq(this.kq, 2.0f));
        layoutParams.gravity = 80;
        this.nn.addView(this.dgq, layoutParams);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(this.kq);
        this.vvw = sytVar;
        sytVar.setTextColor(-1);
        this.vvw.setTextSize(15.0f);
        this.vvw.setShadowLayer(1.0f, 0.0f, 1.0f, -16777216);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = bss.oq(this.kq, 60.0f);
        layoutParams2.rightMargin = bss.oq(this.kq, 16.0f);
        layoutParams2.gravity = 8388661;
        this.nn.addView(this.vvw, layoutParams2);
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar = new com.bytedance.sdk.openadsdk.component.reward.top.bob(this.kq);
        this.syt = bobVar;
        this.nn.addView(bobVar, new FrameLayout.LayoutParams(-1, -2));
        this.syt.kq(this.oq);
        this.syt.setShowDislike(true);
        kq(null, null, new oq.csi(1, null));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public boolean fou() {
        if (this.rjo.isEmpty()) {
            return false;
        }
        List<syt> list = this.rjo;
        syt sytVar = list.get(list.size() - 1);
        return (sytVar instanceof csi) && ((csi) sytVar).kq;
    }

    private void oq(syt sytVar, syt sytVar2, oq.csi csiVar) {
        uml umlVar;
        if (this.wki == null) {
            if (sytVar2 != null && sytVar2.c_()) {
                this.wki = new oq.fou(this.fou, this.oq, this.syt);
            } else {
                this.wki = new oq.kq(this.fou, this.oq, this.syt);
            }
        }
        this.wki.oq();
        int iOq = oq(sytVar2);
        boolean z2 = sytVar2 instanceof csi;
        if (z2 && !((csi) sytVar2).kq && !sytVar2.mxq && (umlVar = sytVar2.rhi) != null && umlVar.db()) {
            this.wki.fou();
        } else {
            this.wki.kq(iOq, sytVar2.rhi);
            boolean z3 = sytVar2 instanceof csi;
            if (z3 && ((csi) sytVar2).kq) {
                fou(sytVar);
            } else if (sytVar2.rhi.vfe()) {
                boolean z4 = false;
                boolean z5 = (sytVar2 instanceof kq) && com.bytedance.sdk.openadsdk.core.model.fax.csi(sytVar2.rhi);
                if (z3 && (sytVar2.mxq || com.bytedance.sdk.openadsdk.core.model.fax.rhi(sytVar2.rhi))) {
                    z4 = true;
                }
                if (z5 || z4) {
                    this.wki.kq(sytVar2);
                }
            } else if (sytVar2.mxq) {
                this.wki.kq(sytVar2.rhi, sytVar2.sns);
            } else if (z3) {
                this.wki.bob(sytVar2.rhi.oqf().fou());
            }
        }
        suf sufVar = this.rhi;
        if (sufVar != null && sytVar == null) {
            sufVar.kq(iOq * 1000);
        }
        if (sytVar2 instanceof kq) {
            this.sns++;
            kq(0.0f);
            if (com.bytedance.sdk.openadsdk.core.model.fax.csi(sytVar2.rhi)) {
                this.vvw.setVisibility(8);
                return;
            } else {
                bob(sytVar2);
                return;
            }
        }
        if (z2) {
            if (((csi) sytVar2).kq) {
                this.vvw.setVisibility(8);
                return;
            }
            if (sytVar2.mxq && ha.bob(sytVar2.rhi)) {
                this.sns++;
            }
            if (!sytVar2.mxq && !com.bytedance.sdk.openadsdk.core.model.fax.rhi(sytVar2.rhi)) {
                bob(sytVar2);
            } else {
                this.vvw.setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(syt sytVar, syt sytVar2, oq.csi csiVar) {
        syt sytVar3 = this.mxq;
        if ((sytVar3 == null || sytVar3 == sytVar) && !com.bytedance.sdk.component.utils.oq.kq(this.kq)) {
            fax();
            if (sytVar2 == null) {
                syt sytVar4 = this.mxq;
                int i = sytVar4 != null ? sytVar4.nn + 1 : 0;
                if (i < this.rjo.size()) {
                    sytVar2 = this.rjo.get(i);
                }
                if (sytVar2 == null) {
                    this.fou.rjo();
                    return;
                }
            }
            syt sytVar5 = this.mxq;
            if (sytVar5 != null) {
                if (sytVar5 == sytVar2) {
                    return;
                }
                sytVar5.suf();
                this.mxq.fou();
                com.bytedance.sdk.openadsdk.component.reward.view.syt sytVarKq = this.mxq.kq();
                if (sytVarKq != null) {
                    this.ubx.removeView(sytVarKq);
                }
                this.mxq.gm();
                this.mxq.vvw = false;
                if (this.fou.csi()) {
                    syt sytVar6 = this.mxq;
                    if (sytVar6 instanceof kq) {
                        int i2 = sytVar6.nn + 1;
                        syt sytVar7 = i2 < this.rjo.size() ? this.rjo.get(i2) : null;
                        if ((sytVar7 instanceof csi) && sytVar7 != sytVar2) {
                            com.bytedance.sdk.openadsdk.component.reward.view.syt sytVarKq2 = sytVar7.kq();
                            if (sytVarKq2 != null && sytVarKq2.getParent() != null && (sytVarKq2.getParent() instanceof ViewGroup)) {
                                ((ViewGroup) sytVarKq2.getParent()).removeView(sytVarKq2);
                            }
                            sytVar7.gm();
                        }
                    }
                }
            }
            if (com.bytedance.sdk.component.utils.oq.kq(this.kq)) {
                return;
            }
            sytVar2.vvw = true;
            syt sytVar8 = this.mxq;
            this.mxq = sytVar2;
            oq(sytVar8, sytVar2, csiVar);
            sytVar2.oq(this.kq, csiVar);
            com.bytedance.sdk.openadsdk.component.reward.view.syt sytVarKq3 = sytVar2.kq();
            if (sytVarKq3 != null) {
                ViewParent parent = sytVarKq3.getParent();
                if (parent != null) {
                    if (parent == this.ubx) {
                        sytVarKq3.setVisibility(0);
                    } else if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(sytVarKq3);
                    }
                }
                if (sytVarKq3.getParent() == null) {
                    this.ubx.addView(sytVarKq3, new ViewGroup.LayoutParams(-1, -1));
                }
            }
            for (int i3 = sytVar8 != null ? sytVar8.nn : 0; i3 < this.rjo.size(); i3++) {
                this.rjo.get(i3).kq(sytVar8, this.mxq, csiVar);
            }
            this.fou.oq(this.mxq);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    private int oq(syt sytVar) {
        uml umlVar;
        int iFou = 0;
        for (int i = sytVar.nn; i < this.rjo.size(); i++) {
            syt sytVar2 = this.rjo.get(i);
            if ((sytVar2 instanceof csi) && ((csi) sytVar2).kq) {
                break;
            }
            boolean z2 = sytVar2.mxq;
            boolean zRhi = com.bytedance.sdk.openadsdk.core.model.fax.rhi(sytVar2.rhi);
            boolean zCsi = com.bytedance.sdk.openadsdk.core.model.fax.csi(sytVar2.rhi);
            nb nbVarKq = sytVar2.rhi.kq();
            int iBob = nbVarKq != null ? nbVarKq.bob() : 10;
            if (sytVar2 instanceof kq) {
                if (zCsi) {
                    iFou += iBob;
                } else {
                    com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVarJob = sytVar2.rhi.job();
                    iFou = oqVarJob != null ? (int) (((double) iFou) + oqVarJob.rhi()) : (int) (((long) iFou) + 10);
                }
            } else if (sytVar2 instanceof csi) {
                if (zRhi) {
                    iFou += iBob;
                } else if (z2) {
                    if (sytVar2.rhi.vfe()) {
                        iFou += iBob;
                    } else {
                        iFou += ha.mq(sytVar2.rhi) + ha.ou(sytVar2.rhi);
                    }
                } else if (this.fou.csi() && (umlVar = sytVar2.rhi) != null && !umlVar.db()) {
                    iFou += sytVar2.rhi.oqf().fou();
                }
            }
        }
        return iFou;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(int i, int i2) {
        super.kq(i, i2);
        if (i >= 0) {
            if (TextUtils.isEmpty(this.bob)) {
                this.vvw.setText(this.kq.getString(com.bytedance.sdk.component.utils.uml.oq(sns.kq(), "tt_multiple_playable_wait_tips"), Integer.valueOf(i)));
            } else {
                this.vvw.setText(String.format(this.bob, Integer.valueOf(i)));
            }
            this.vvw.setVisibility(0);
            return;
        }
        this.vvw.setVisibility(8);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void oq() {
        super.oq();
        syt sytVar = this.mxq;
        if (sytVar != null) {
            sytVar.bob();
        }
        oq.AbstractC0052oq abstractC0052oq = this.wki;
        if (abstractC0052oq != null) {
            abstractC0052oq.oq(-1);
        }
        suf sufVar = this.rhi;
        if (sufVar != null) {
            sufVar.kq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(Activity activity) {
        super.kq(activity);
        syt sytVar = this.mxq;
        if (sytVar != null) {
            sytVar.oq(activity);
        }
        int iFax = fax();
        for (syt sytVar2 : this.rjo) {
            if (sytVar2.nn >= iFax) {
                sytVar2.gm();
            }
        }
        oq.AbstractC0052oq abstractC0052oq = this.wki;
        if (abstractC0052oq != null) {
            abstractC0052oq.bob();
        }
        suf sufVar = this.rhi;
        if (sufVar != null) {
            sufVar.bob();
        }
        syt sytVar3 = this.mxq;
        if (sytVar3 != null && !sytVar3.jhe() && !this.oq.fhf()) {
            com.bytedance.sdk.openadsdk.core.suf.oq().post(new oq.bob(this.oq));
        }
        this.mxq = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void oq(syt sytVar, int i) {
        oq.AbstractC0052oq abstractC0052oq = this.wki;
        if (abstractC0052oq == null) {
            return;
        }
        if (i == 2) {
            abstractC0052oq.kq(i);
            suf sufVar = this.rhi;
            if (sufVar != null) {
                sufVar.oq();
                return;
            }
            return;
        }
        if (i == 1) {
            abstractC0052oq.oq(i);
            suf sufVar2 = this.rhi;
            if (sufVar2 != null) {
                sufVar2.kq();
                return;
            }
            return;
        }
        if (i == 3 || i == 4) {
            try {
                this.mxq.ou().mq.fgm();
            } catch (Throwable th) {
                fax.bob("SeqSwitchLayoutManager", th);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void oq(Activity activity) {
        super.oq(activity);
        syt sytVar = this.mxq;
        if (sytVar != null) {
            sytVar.kq(activity);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(float f) {
        com.bytedance.sdk.openadsdk.nze.kq kqVar = this.dgq;
        if (kqVar == null) {
            return;
        }
        kqVar.setProgress(f);
        if (f == 0.0f && this.dgq.getVisibility() == 0) {
            this.dgq.setVisibility(4);
        } else {
            if (f <= 0.0f || this.dgq.getVisibility() == 0) {
                return;
            }
            this.dgq.setVisibility(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(int i) {
        oq.AbstractC0052oq abstractC0052oq = this.wki;
        if (abstractC0052oq != null) {
            if (i == 2) {
                abstractC0052oq.kq(2);
            } else if (i == 1) {
                abstractC0052oq.oq(1);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(syt sytVar, oq.csi csiVar) {
        syt sytVar2 = this.mxq;
        if (sytVar2 == null || sytVar2 == sytVar) {
            if (sytVar2 != null && (sytVar2 instanceof kq)) {
                final long jWki = (sytVar2.ou() == null || this.mxq.ou().mq == null) ? 0L : this.mxq.ou().mq.wki();
                final int i = this.mxq.ubx + 1;
                long jCurrentTimeMillis = System.currentTimeMillis();
                syt sytVar3 = this.mxq;
                com.bytedance.sdk.openadsdk.fou.bob.kq(jCurrentTimeMillis, sytVar3.rhi, sytVar3.d_(), "dislike_skip", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.activity.dgq.2
                    @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                    public JSONObject kq() {
                        return com.bytedance.sdk.openadsdk.fou.bob.kq(i);
                    }

                    @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                    public JSONObject oq() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("duration", jWki);
                        } catch (Throwable unused) {
                        }
                        return jSONObject;
                    }
                });
            }
            syt sytVarWki = wki();
            if (sytVarWki == null) {
                sytVarWki = suf();
            }
            kq(this.mxq, sytVarWki, csiVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(syt sytVar, boolean z2, boolean z3, boolean z4, int i) {
        csi csiVarSuf;
        syt sytVar2 = this.mxq;
        if ((sytVar2 == null || sytVar2 == sytVar) && (csiVarSuf = suf()) != null) {
            oq.csi csiVar = new oq.csi(i, sytVar != null ? sytVar.ou() : null);
            csiVar.kq.putBoolean("isSkip", z2);
            csiVar.kq.putBoolean("force", z3);
            csiVar.kq.putBoolean("isFromLandingPage", z4);
            kq(this.mxq, csiVarSuf, csiVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(kq kqVar, boolean z2) {
        oq.AbstractC0052oq abstractC0052oq;
        super.kq(kqVar, z2);
        if (kqVar == null || kqVar != this.mxq || (abstractC0052oq = this.wki) == null) {
            return;
        }
        abstractC0052oq.oq(z2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(syt sytVar) {
        oq.AbstractC0052oq abstractC0052oq;
        super.kq(sytVar);
        if (sytVar == null) {
            return;
        }
        sytVar.toString();
        if (sytVar.vvw && (abstractC0052oq = this.wki) != null) {
            abstractC0052oq.rhi();
        }
        syt sytVarWki = wki();
        if (sytVarWki instanceof kq) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVarOu = sytVarWki.ou();
            if (kqVarOu == null || !com.bytedance.sdk.openadsdk.core.model.fax.csi(kqVarOu.oq)) {
                ((kq) sytVarWki).mq();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(syt sytVar, boolean z2) {
        oq.AbstractC0052oq abstractC0052oq;
        super.kq(sytVar, z2);
        if (sytVar == null) {
            return;
        }
        sytVar.toString();
        if (!sytVar.vvw || (abstractC0052oq = this.wki) == null) {
            return;
        }
        abstractC0052oq.kq(z2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(View view) {
        super.kq(view);
        if (view.getParent() != null) {
            return;
        }
        view.setVisibility(4);
        this.ubx.addView(view, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(View view, boolean z2) {
        super.kq(view, z2);
        if (view.getParent() == null && this.ubx != null) {
            view.setVisibility(4);
            int childCount = this.ubx.getChildCount();
            if (z2) {
                this.ubx.addView(view, 0);
            } else {
                this.ubx.addView(view, childCount - 1);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public boolean kq(syt sytVar, int i) {
        return i == this.rjo.size() - 1 && this.rjo.get(i) != null && (this.rjo.get(i) instanceof csi);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.bob
    public void kq(boolean z2) {
        super.kq(z2);
        syt sytVar = this.mxq;
        if (sytVar != null) {
            sytVar.bob(z2);
        }
    }
}
