package com.bytedance.sdk.openadsdk.component.dgq;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.oq.suf;
import com.bytedance.sdk.component.adexpress.oq.wki;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.dgq.fax;
import com.bytedance.sdk.openadsdk.core.dgq.nb;
import com.bytedance.sdk.openadsdk.core.dgq.nze;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.nz;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends fax {
    int bob;
    private final com.bytedance.sdk.openadsdk.component.kq csi;
    private FrameLayout fgm;
    float fou;
    private com.bytedance.sdk.openadsdk.component.rhi.kq ha;
    boolean kq;
    boolean oq;
    private final com.bytedance.sdk.openadsdk.component.rhi.oq rhi;
    private final com.bytedance.sdk.openadsdk.component.syt.kq rjo;
    private com.bytedance.sdk.openadsdk.component.syt.bob syt;
    private com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq zfx;

    public oq(@NonNull Context context, uml umlVar, AdSlot adSlot, String str, com.bytedance.sdk.openadsdk.component.kq kqVar, com.bytedance.sdk.openadsdk.component.rhi.oq oqVar, com.bytedance.sdk.openadsdk.component.syt.kq kqVar2) {
        super(context, umlVar, adSlot, str, true, true);
        this.kq = true;
        this.oq = false;
        this.bob = 0;
        this.fou = 1.0f;
        this.csi = kqVar;
        this.rhi = oqVar;
        this.rjo = kqVar2;
        if (umlVar == null || umlVar.ygi() == null) {
            return;
        }
        this.bob = umlVar.ygi().oq();
        this.fou = umlVar.ygi().kq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bob(suf sufVar) {
        if (sufVar == null) {
            return;
        }
        if (sufVar.kq() != null) {
            if (this.kq) {
                sufVar.kq().setTag(com.bytedance.sdk.component.adexpress.dynamic.kq.rhi, 1);
                ((FrameLayout) sufVar.kq()).removeAllViews();
                FrameLayout frameLayout = (FrameLayout) sufVar.kq();
                this.fgm = frameLayout;
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).gravity = 17;
                this.kq = false;
                return;
            }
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
        if ((dSyt != 0.0d && dRjo != 0.0d) || this.rs.bob() == 7 || this.rs.bob() == 10) {
            if ((this.rs.bob() == 7 || this.rs.bob() == 10) && (sufVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.oq)) {
                FrameLayout frameLayoutNze = ((com.bytedance.sdk.openadsdk.core.ubx.rhi.oq) sufVar).nze();
                if (frameLayoutNze != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    frameLayoutNze.addView(this.fgm, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.fgm.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(iOq3, iOq4);
            }
            layoutParams2.width = iOq3;
            layoutParams2.height = iOq4;
            layoutParams2.topMargin = iOq2;
            layoutParams2.leftMargin = iOq;
            layoutParams2.setMarginStart(iOq);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.fgm.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public int csi() {
        com.bytedance.sdk.openadsdk.component.syt.bob bobVar = this.syt;
        if (bobVar != null && bobVar.rjo()) {
            return 1;
        }
        com.bytedance.sdk.openadsdk.component.syt.bob bobVar2 = this.syt;
        if (bobVar2 != null && bobVar2.rhi()) {
            return 3;
        }
        com.bytedance.sdk.openadsdk.component.syt.bob bobVar3 = this.syt;
        if (bobVar3 != null && bobVar3.csi()) {
            return 2;
        }
        com.bytedance.sdk.openadsdk.component.syt.bob bobVar4 = this.syt;
        if (bobVar4 == null || !bobVar4.bob()) {
            com.bytedance.sdk.openadsdk.component.syt.bob bobVar5 = this.syt;
            return (bobVar5 == null || !bobVar5.fou()) ? 3 : 5;
        }
        rjo(4);
        return 4;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public long fou() {
        return this.rjo.bob();
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax
    public int getDynamicShowType() {
        if (this.rs == null) {
            return 1;
        }
        return super.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax
    public int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.component.rjo.kq.kq(this.vvw, sns.fou().rjo(String.valueOf(this.vvw.tt())));
    }

    public FrameLayout getVideoFrameLayout() {
        return this.fgm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(int i, String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void oq() {
        super.oq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void rhi() {
        com.bytedance.sdk.openadsdk.component.rhi.kq kqVar = this.ha;
        if (kqVar != null) {
            kqVar.oq(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax
    public void rjo() {
        this.nze = true;
        this.fgm = new FrameLayout(this.dgq);
        if (!com.bytedance.sdk.openadsdk.core.ubx.csi.kq(this.vvw) && !com.bytedance.sdk.openadsdk.core.ubx.csi.oq(this.vvw)) {
            addView(this.fgm, new FrameLayout.LayoutParams(-1, -1));
        }
        super.rjo();
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.wki.rjo() { // from class: com.bytedance.sdk.openadsdk.component.dgq.oq.1
            @Override // com.bytedance.sdk.openadsdk.wki.rjo
            public void kq(suf sufVar) {
                oq.this.kq(sufVar);
            }
        });
    }

    public void setExpressVideoListenerProxy(com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq kqVar) {
        this.zfx = kqVar;
    }

    public void setTopListener(com.bytedance.sdk.openadsdk.component.rhi.kq kqVar) {
        this.ha = kqVar;
    }

    public void setVideoManager(com.bytedance.sdk.openadsdk.component.syt.bob bobVar) {
        this.syt = bobVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.component.adexpress.oq.nze
    public void kq(com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar, suf sufVar) {
        this.rs = fouVar;
        if (fouVar instanceof nb) {
            nb nbVar = (nb) fouVar;
            if (nbVar.mxq() != null) {
                nbVar.mxq().kq((nze) this);
            }
        }
        if (sufVar != null && sufVar.oq()) {
            kq(sufVar);
        }
        super.kq(fouVar, sufVar);
    }

    public void kq(final suf sufVar) {
        if (sufVar == null) {
            return;
        }
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.dgq.oq.2
            @Override // java.lang.Runnable
            public void run() {
                oq.this.bob(sufVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq() {
        com.bytedance.sdk.openadsdk.component.rhi.kq kqVar = this.ha;
        if (kqVar != null) {
            kqVar.kq(this);
        }
    }

    public void kq(long j, long j2) {
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        if (fouVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) {
            ((com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) fouVar).kq(j, j2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public boolean kq(JSONObject jSONObject) {
        uml umlVar;
        if (jSONObject == null) {
            this.oq = false;
            return false;
        }
        int i = this.bob;
        if (i != 1 && i != 2) {
            this.oq = false;
            return false;
        }
        int iOptInt = jSONObject.optInt("switch", 0);
        float fOptDouble = (float) jSONObject.optDouble("speed", 0.0d);
        this.fou = fOptDouble;
        if (fOptDouble <= 0.0f && (umlVar = this.vvw) != null && umlVar.ygi() != null) {
            this.fou = this.vvw.ygi().kq();
        }
        boolean z2 = iOptInt == 1;
        this.oq = z2;
        com.bytedance.sdk.openadsdk.component.rhi.oq oqVar = this.rhi;
        if (oqVar != null) {
            oqVar.kq(this.bob, this.fou, z2);
            com.bytedance.sdk.openadsdk.component.syt.bob bobVar = this.syt;
            if (bobVar != null && bobVar.oq() != null && this.rjo != null) {
                this.syt.oq().kq(this.rjo.kq());
                com.bytedance.sdk.component.utils.fax.kq("PAGAppOpenAdExpressView", "isAccelerate =" + this.oq + ",total duration = " + this.syt.oq().sns());
            }
        }
        if (this.bob == 1) {
            return true;
        }
        if (!this.oq) {
            this.fou = 1.0f;
        }
        com.bytedance.sdk.openadsdk.component.syt.bob bobVar2 = this.syt;
        if (bobVar2 != null) {
            return bobVar2.kq(this.fou);
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public long bob() {
        return this.rjo.bob();
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax
    public void bob(JSONObject jSONObject) {
        uml umlVar = this.vvw;
        boolean z2 = umlVar != null && umlVar.mz() == 0;
        uml umlVar2 = this.vvw;
        com.bytedance.sdk.openadsdk.component.rjo.kq.kq(jSONObject, umlVar2 != null ? umlVar2.tt() : 0, z2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(int i) {
        com.bytedance.sdk.openadsdk.component.syt.bob bobVar = this.syt;
        if (bobVar == null) {
            return;
        }
        if (i != 1) {
            if (i == 2) {
                bobVar.syt();
                this.rhi.fou();
                return;
            } else if (i == 3) {
                bobVar.dgq();
                this.rhi.bob();
                return;
            } else if (i == 4) {
                bobVar.nn();
                return;
            } else if (i != 5) {
                return;
            }
        }
        if (bobVar.csi() || this.syt.rhi()) {
            return;
        }
        this.syt.kq(getVideoFrameLayout(), this.csi, this.vvw);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.component.adexpress.oq.syt
    public void kq(View view, int i, com.bytedance.sdk.component.adexpress.bob bobVar) {
        if (i != -1 && bobVar != null && i == 3) {
            rhi();
        } else {
            super.kq(view, i, bobVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax
    public void kq(wki.kq kqVar) {
        kqVar.csi(com.bytedance.sdk.openadsdk.component.rjo.kq.kq());
    }
}
