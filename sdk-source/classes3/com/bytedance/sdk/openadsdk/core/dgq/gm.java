package com.bytedance.sdk.openadsdk.core.dgq;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class gm extends fax implements com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob, com.bykv.vk.openvk.kq.kq.kq.fou.bob.fou {
    boolean bob;
    int csi;
    private long fgm;
    boolean fou;
    private com.bytedance.sdk.openadsdk.multipro.oq.kq ha;
    private mxq kq;
    private com.bytedance.sdk.openadsdk.kq.oq.bob ktb;
    int oq;
    boolean rhi;
    boolean rjo;
    int syt;
    private boolean wf;
    private com.bytedance.sdk.openadsdk.core.wki.oq.rhi xn;
    private long zfx;

    public gm(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.uml umlVar, AdSlot adSlot, String str, boolean z2) {
        super(context, umlVar, adSlot, str, false, true);
        this.oq = 1;
        this.bob = false;
        this.fou = true;
        this.rhi = true;
        this.rjo = true;
        this.syt = -1;
        this.wf = z2;
        suf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bob(@NonNull com.bytedance.sdk.component.adexpress.oq.suf sufVar) {
        com.bytedance.sdk.openadsdk.core.wki.oq.bob videoController;
        if (kq(sufVar, false)) {
            this.wki.removeAllViews();
            if (this.kq != null) {
                if ((this.rs instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) && (sufVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.oq)) {
                    FrameLayout frameLayoutNze = ((com.bytedance.sdk.openadsdk.core.ubx.rhi.oq) sufVar).nze();
                    if (frameLayoutNze != null) {
                        frameLayoutNze.removeAllViews();
                        if (this.syt == 10) {
                            this.kq.setClickable(false);
                        }
                        frameLayoutNze.addView(this.kq, new FrameLayout.LayoutParams(-1, -1));
                    }
                    if ((this.rs instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.fou) && (videoController = getVideoController()) != null) {
                        videoController.rhi(false);
                    }
                } else if (sufVar.kq() == null) {
                    this.wki.addView(this.kq);
                } else if (this.rjo) {
                    sufVar.kq().setTag(com.bytedance.sdk.component.adexpress.dynamic.kq.rhi, 1);
                    ((FrameLayout) sufVar.kq()).removeAllViews();
                    ((FrameLayout) sufVar.kq()).addView(this.kq, new FrameLayout.LayoutParams(-1, -1));
                    this.rjo = false;
                }
                this.kq.kq(0L, true, false);
                fou(this.csi);
                if (!com.bytedance.sdk.component.utils.wcx.fou(this.dgq) && !this.fou && this.rhi) {
                    this.kq.csi();
                }
                if (TextUtils.equals("embeded_ad", this.nn)) {
                    return;
                }
                setShowAdInteractionView(false);
            }
        }
    }

    private void ou() {
        try {
            this.ha = new com.bytedance.sdk.openadsdk.multipro.oq.kq();
            mxq mxqVar = new mxq(this.dgq, this.vvw, this.nn, this.ou, this.wf);
            this.kq = mxqVar;
            mxqVar.setShouldCheckNetChange(false);
            this.kq.setControllerStatusCallBack(new com.bytedance.sdk.openadsdk.core.wki.oq.rhi.oq() { // from class: com.bytedance.sdk.openadsdk.core.dgq.gm.2
                @Override // com.bytedance.sdk.openadsdk.core.wki.oq.rhi.oq
                public void kq(boolean z2, long j, long j2, long j3, boolean z3) {
                    gm.this.ha.kq = z2;
                    gm.this.ha.csi = j;
                    gm.this.ha.rhi = j2;
                    gm.this.ha.rjo = j3;
                    gm.this.ha.fou = z3;
                }
            });
            this.kq.setVideoAdLoadListener(this);
            this.kq.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.nn)) {
                this.kq.setIsAutoPlay(this.bob ? this.ubx.isAutoPlay() : this.fou);
            } else if ("open_ad".equals(this.nn)) {
                this.kq.setIsAutoPlay(true);
            } else {
                this.kq.setIsAutoPlay(this.fou);
            }
            if ("open_ad".equals(this.nn)) {
                this.kq.kq(true, "initVideo");
            } else {
                boolean zBob = com.bytedance.sdk.openadsdk.core.sns.fou().bob(String.valueOf(this.csi));
                this.jhe = zBob;
                this.kq.kq(zBob, "initVideo");
            }
            this.kq.fou();
        } catch (Exception unused) {
            this.kq = null;
        }
    }

    private void setShowAdInteractionView(boolean z2) {
        mxq mxqVar = this.kq;
        if (mxqVar != null) {
            mxqVar.setShowAdInteractionView(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public int csi() {
        mxq mxqVar;
        if (this.oq == 3 && (mxqVar = this.kq) != null) {
            mxqVar.fou();
        }
        mxq mxqVar2 = this.kq;
        if (mxqVar2 != null && mxqVar2.getNativeVideoController().suf()) {
            this.oq = 1;
        }
        rjo(this.oq);
        return this.oq;
    }

    public void fou(int i) {
        int iOq = com.bytedance.sdk.openadsdk.core.sns.fou().oq(i);
        if (3 == iOq) {
            this.bob = false;
            this.fou = false;
        } else if (4 == iOq) {
            this.bob = true;
        } else {
            int iBob = com.bytedance.sdk.component.utils.wcx.bob(com.bytedance.sdk.openadsdk.core.sns.kq());
            if (1 == iOq) {
                this.bob = false;
                this.fou = wol.fou(iBob);
            } else if (2 == iOq) {
                if (wol.csi(iBob) || wol.fou(iBob) || wol.rhi(iBob)) {
                    this.bob = false;
                    this.fou = true;
                }
            } else if (5 == iOq && (wol.fou(iBob) || wol.rhi(iBob))) {
                this.bob = false;
                this.fou = true;
            }
        }
        if (this.fou) {
            return;
        }
        this.oq = 3;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void g_() {
        this.rhi = false;
        this.oq = 2;
        com.bytedance.sdk.openadsdk.kq.oq.bob bobVar = this.ktb;
        if (bobVar != null) {
            bobVar.kq(null);
        }
    }

    public mxq getExpressVideoView() {
        return this.kq;
    }

    public com.bytedance.sdk.openadsdk.kq.oq.bob getVideoAdListener() {
        return this.ktb;
    }

    @Nullable
    public com.bytedance.sdk.openadsdk.core.wki.oq.bob getVideoController() {
        mxq mxqVar = this.kq;
        if (mxqVar != null) {
            return mxqVar.getNativeVideoController();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.multipro.oq.kq getVideoModel() {
        return this.ha;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void h_() {
        this.rhi = false;
        this.suf = true;
        this.oq = 3;
        com.bytedance.sdk.openadsdk.kq.oq.bob bobVar = this.ktb;
        if (bobVar != null) {
            bobVar.oq(null);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void i_() {
        this.rhi = false;
        this.suf = false;
        this.oq = 2;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void j_() {
        this.rhi = false;
        this.oq = 5;
        com.bytedance.sdk.component.adexpress.oq.oq oqVar = this.ibd;
        if (oqVar != null && oqVar.oq() != null) {
            this.ibd.oq().onvideoComplate();
        }
        com.bytedance.sdk.openadsdk.kq.oq.bob bobVar = this.ktb;
        if (bobVar != null) {
            bobVar.bob(null);
        }
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        if (fouVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) {
            ((com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) fouVar).onvideoComplate();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq() {
    }

    public void mxq() {
        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar = this.xn;
        if (rhiVar != null) {
            rhiVar.nze();
            return;
        }
        mxq mxqVar = this.kq;
        if (mxqVar != null) {
            mxqVar.nze();
        }
    }

    public void nze() {
        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar = this.xn;
        if (rhiVar != null) {
            rhiVar.wki();
            return;
        }
        mxq mxqVar = this.kq;
        if (mxqVar != null) {
            mxqVar.wki();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void oq() {
    }

    public void setBackupVideoView(com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar) {
        this.xn = rhiVar;
    }

    public void setVideoAdListener(com.bytedance.sdk.openadsdk.kq.oq.bob bobVar) {
        this.ktb = bobVar;
    }

    public void sns() {
        com.bytedance.sdk.openadsdk.core.wki.oq.bob videoController = getVideoController();
        if (videoController != null) {
            videoController.kq(3, true);
        }
    }

    public void suf() {
        this.wki = new FrameLayout(this.dgq);
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.vvw;
        int iTt = umlVar != null ? umlVar.tt() : 0;
        this.csi = iTt;
        fou(iTt);
        ou();
        addView(this.wki, new FrameLayout.LayoutParams(-1, -1));
        if (getWebView() != null) {
            getWebView().setBackgroundColor(0);
        }
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.wki.rjo() { // from class: com.bytedance.sdk.openadsdk.core.dgq.gm.1
            @Override // com.bytedance.sdk.openadsdk.wki.rjo
            public void kq(final com.bytedance.sdk.component.adexpress.oq.suf sufVar) {
                nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.gm.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        gm.this.kq(sufVar, true);
                    }
                });
            }
        });
    }

    public boolean wki() {
        return this.wf;
    }

    private void oq(long j, long j2) {
        int iAbs = (int) Math.abs(((long) this.wcx) - j);
        int i = this.wcx;
        if (i < 0 || iAbs > 500 || i > j2 || iAbs >= 500 || this.fax.contains(this.gm)) {
            return;
        }
        if (this.wcx > j) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.gm.4
                @Override // java.lang.Runnable
                public void run() {
                    gm.this.kq.setCanInterruptVideoPlay(true);
                    gm.this.kq.performClick();
                    gm gmVar = gm.this;
                    gmVar.oq(gmVar.wcx, gmVar.gm);
                }
            }, iAbs);
        } else {
            this.kq.setCanInterruptVideoPlay(true);
            this.kq.performClick();
            oq(this.wcx, this.gm);
        }
        this.fax.add(this.gm);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.component.adexpress.oq.nze
    public void kq(com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar, com.bytedance.sdk.component.adexpress.oq.suf sufVar) {
        this.rs = fouVar;
        this.syt = fouVar.bob();
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar2 = this.rs;
        if ((fouVar2 instanceof nb) && ((nb) fouVar2).mxq() != null) {
            ((nb) this.rs).mxq().kq((nze) this);
        }
        if (sufVar != null && sufVar.oq()) {
            kq(sufVar);
        }
        super.kq(fouVar, sufVar);
    }

    private void kq(final com.bytedance.sdk.component.adexpress.oq.suf sufVar) {
        if (sufVar == null) {
            return;
        }
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.gm.3
            @Override // java.lang.Runnable
            public void run() {
                gm.this.bob(sufVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean kq(com.bytedance.sdk.component.adexpress.oq.suf sufVar, boolean z2) {
        int i;
        double dCsi = sufVar.csi();
        double dRhi = sufVar.rhi();
        double dRjo = sufVar.rjo();
        double dSyt = sufVar.syt();
        if ((dRjo == 0.0d || dSyt == 0.0d) && (i = this.syt) != 7 && i != 10 && i != 9 && !(this.rs instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.fou)) {
            return false;
        }
        int iOq = bss.oq(this.dgq, (float) dCsi);
        int iOq2 = bss.oq(this.dgq, (float) dRhi);
        int iOq3 = bss.oq(this.dgq, (float) dRjo);
        int iOq4 = bss.oq(this.dgq, (float) dSyt);
        float fMin = Math.min(Math.min(bss.oq(this.dgq, sufVar.ubx()), bss.oq(this.dgq, sufVar.vvw())), Math.min(bss.oq(this.dgq, sufVar.wki()), bss.oq(this.dgq, sufVar.suf())));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.wki.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(iOq3, iOq4);
        }
        layoutParams.width = iOq3;
        layoutParams.height = iOq4;
        layoutParams.topMargin = iOq2;
        layoutParams.leftMargin = iOq;
        layoutParams.setMarginStart(iOq);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        this.wki.setLayoutParams(layoutParams);
        bss.oq(this.wki, fMin);
        mxq mxqVar = this.kq;
        if (mxqVar == null || !z2) {
            return true;
        }
        mxqVar.kq(iOq3, iOq4);
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public long fou() {
        return this.fgm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void rhi() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public long bob() {
        return this.fgm;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(boolean z2, String str) {
        mxq mxqVar;
        if (this.vvw.wiy() || (mxqVar = this.kq) == null) {
            return;
        }
        mxqVar.kq(z2, str);
        setSoundMute(z2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(int i) {
        mxq mxqVar = this.kq;
        if (mxqVar == null) {
            return;
        }
        if (i == 1) {
            mxqVar.kq(0L, true, false);
            return;
        }
        if (i == 2 || i == 3) {
            mxqVar.setCanInterruptVideoPlay(true);
            this.kq.performClick();
        } else if (i == 4) {
            mxqVar.getNativeVideoController().csi();
        } else {
            if (i != 5) {
                return;
            }
            mxqVar.kq(0L, true, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.component.adexpress.oq.syt
    public void kq(View view, int i, com.bytedance.sdk.component.adexpress.bob bobVar) {
        if (i == -1 || bobVar == null) {
            return;
        }
        if (i == 11) {
            try {
                mxq mxqVar = this.kq;
                if (mxqVar != null) {
                    mxqVar.setCanInterruptVideoPlay(true);
                    this.kq.performClick();
                    if (this.suf) {
                        this.kq.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.fsp).setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.kq(view, i, bobVar);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void kq(long j, long j2) {
        this.rhi = false;
        int i = this.oq;
        if (i != 5 && i != 3 && j > this.fgm) {
            this.oq = 2;
        }
        this.fgm = j;
        this.zfx = j2;
        com.bytedance.sdk.component.adexpress.oq.oq oqVar = this.ibd;
        if (oqVar != null && oqVar.oq() != null) {
            this.ibd.oq().setTimeUpdate(((int) (j2 - j)) / 1000);
        }
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        if (fouVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) {
            ((com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) fouVar).setTimeUpdate(((int) (j2 - j)) / 1000);
            ((com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) this.rs).kq(j, j2);
        }
        oq(j, j2);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.fou
    public void kq(int i, int i2) {
        this.fgm = this.zfx;
        this.oq = 4;
        com.bytedance.sdk.openadsdk.kq.oq.bob bobVar = this.ktb;
        if (bobVar != null) {
            bobVar.kq(i, i2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.fax, com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(int i, String str) {
        this.wcx = i;
        this.gm = str;
    }
}
