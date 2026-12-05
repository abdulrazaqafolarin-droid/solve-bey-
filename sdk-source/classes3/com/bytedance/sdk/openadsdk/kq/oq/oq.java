package com.bytedance.sdk.openadsdk.kq.oq;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.wcx;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.mxq;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends syt implements com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob, com.bykv.vk.openvk.kq.kq.kq.fou.bob.fou, com.bytedance.sdk.openadsdk.multipro.oq.kq.InterfaceC0100kq {
    private final com.bytedance.sdk.openadsdk.multipro.oq.kq dgq;
    private boolean nn;
    private bob syt;
    private boolean ubx;
    private AdSlot vvw;
    private long wki;

    public oq(@NonNull Context context, @NonNull uml umlVar, int i, AdSlot adSlot) {
        super(context, umlVar, i, true);
        this.nn = false;
        this.ubx = true;
        this.csi = i;
        this.vvw = adSlot;
        this.dgq = new com.bytedance.sdk.openadsdk.multipro.oq.kq();
        kq(this.rhi);
        kq("embeded_ad");
        this.fou.kq(this);
    }

    public View csi() {
        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar;
        uml umlVar = this.oq;
        if (umlVar != null && this.bob != null) {
            if (uml.csi(umlVar)) {
                try {
                    rhiVar = new com.bytedance.sdk.openadsdk.core.wki.oq.rhi(this.bob, this.oq, this.kq.kq());
                    uml umlVar2 = this.oq;
                    if (umlVar2 != null && umlVar2.bns()) {
                        com.bytedance.sdk.openadsdk.core.vvw.rhi rhiVarKq = rhiVar.kq((List<Pair<View, FriendlyObstructionPurpose>>) null);
                        kq kqVar = this.fou;
                        if (kqVar != null) {
                            kqVar.kq(rhiVarKq);
                        }
                    }
                    this.kq.kq(rhiVar.getNativeVideoController());
                    kq kqVar2 = this.fou;
                    if (kqVar2 != null) {
                        kqVar2.kq(rhiVar);
                    }
                    rhiVar.setVideoAdClickListenerTTNativeAd(this);
                    rhiVar.setAdCreativeClickListener(new com.bytedance.sdk.openadsdk.core.wki.oq.rhi.kq() { // from class: com.bytedance.sdk.openadsdk.kq.oq.oq.1
                        @Override // com.bytedance.sdk.openadsdk.core.wki.oq.rhi.kq
                        public void kq(View view, int i) {
                            mxq mxqVar = oq.this.kq;
                            if (mxqVar != null) {
                                mxqVar.kq(view, i);
                            }
                        }
                    });
                    rhiVar.setControllerStatusCallBack(new com.bytedance.sdk.openadsdk.core.wki.oq.rhi.oq() { // from class: com.bytedance.sdk.openadsdk.kq.oq.oq.2
                        @Override // com.bytedance.sdk.openadsdk.core.wki.oq.rhi.oq
                        public void kq(boolean z2, long j, long j2, long j3, boolean z3) {
                            oq.this.dgq.kq = z2;
                            oq.this.dgq.csi = j;
                            oq.this.dgq.rhi = j2;
                            oq.this.dgq.rjo = j3;
                            oq.this.dgq.fou = z3;
                        }
                    });
                    rhiVar.setVideoAdLoadListener(this);
                    rhiVar.setVideoAdInteractionListener(this);
                    if (5 == this.csi) {
                        rhiVar.setIsAutoPlay(this.nn ? this.vvw.isAutoPlay() : this.ubx);
                    } else {
                        rhiVar.setIsAutoPlay(this.ubx);
                    }
                    rhiVar.kq(sns.fou().bob(String.valueOf(this.rhi)), "feedGetAdView");
                } catch (Exception e) {
                    ApmHelper.reportCustomError("", "getAdView null", e);
                    rhiVar = null;
                }
            } else {
                rhiVar = null;
            }
            if (uml.csi(this.oq) && rhiVar != null && rhiVar.kq(0L, true, false)) {
                return rhiVar;
            }
            ApmHelper.reportCustomError(this.oq.pcj() + "," + rhiVar, "getAdView null", new RuntimeException());
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void g_() {
        bob bobVar = this.syt;
        if (bobVar != null) {
            bobVar.kq(this);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void h_() {
        bob bobVar = this.syt;
        if (bobVar != null) {
            bobVar.oq(this);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void j_() {
        bob bobVar = this.syt;
        if (bobVar != null) {
            bobVar.bob(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.oq.kq.InterfaceC0100kq
    public com.bytedance.sdk.openadsdk.multipro.oq.kq rhi() {
        return this.dgq;
    }

    @Override // com.bytedance.sdk.openadsdk.kq.oq.syt, com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
        kq kqVar = this.fou;
        if (kqVar != null) {
            kqVar.vvw();
        }
    }

    private void kq(int i) {
        int iOq = sns.fou().oq(i);
        int iBob = wcx.bob(sns.kq());
        if (3 == iOq) {
            this.nn = false;
            this.ubx = false;
        } else {
            if (1 == iOq && wol.fou(iBob)) {
                this.nn = false;
            } else if (2 == iOq) {
                if (wol.csi(iBob) || wol.fou(iBob) || wol.rhi(iBob)) {
                    this.nn = false;
                }
            } else if (4 == iOq) {
                this.nn = true;
            } else if (5 == iOq && (wol.fou(iBob) || wol.rhi(iBob))) {
            }
            this.ubx = true;
        }
        kq kqVar = this.fou;
        if (kqVar != null) {
            kqVar.kq(this.nn);
        }
    }

    public oq(@NonNull Context context, @NonNull uml umlVar, int i, AdSlot adSlot, kq kqVar, mxq mxqVar) {
        super(context, umlVar, i, false);
        this.nn = false;
        this.ubx = true;
        this.fou = kqVar;
        this.kq = mxqVar;
        this.csi = i;
        this.vvw = adSlot;
        this.dgq = new com.bytedance.sdk.openadsdk.multipro.oq.kq();
        kq(this.rhi);
        kq("embeded_ad");
        kqVar.kq(this);
    }

    public void kq(bob bobVar) {
        this.syt = bobVar;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.fou
    public void kq(int i, int i2) {
        bob bobVar = this.syt;
        if (bobVar != null) {
            bobVar.kq(i, i2);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void kq(long j, long j2) {
        this.wki = j;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void i_() {
    }

    @Override // com.bytedance.sdk.openadsdk.kq.oq.syt
    public void kq(String str) {
        super.kq(str);
    }
}
