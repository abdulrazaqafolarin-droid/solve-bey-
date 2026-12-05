package com.bytedance.sdk.openadsdk.core.fou;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.dgq.fax;
import com.bytedance.sdk.openadsdk.core.dgq.wcx;
import com.bytedance.sdk.openadsdk.core.model.mxq;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.vvw;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq extends com.bytedance.sdk.openadsdk.core.dgq.kq implements com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob, com.bykv.vk.openvk.kq.kq.kq.fou.bob.fou {
    public boolean kq;
    private long mxq;
    private String nze;
    private PAGBannerAdWrapperListener sns;
    private com.bytedance.sdk.openadsdk.core.wki.oq.rhi suf;
    private fax vvw;
    private com.bytedance.sdk.openadsdk.fax.kq.kq.bob wki;

    public static class kq {
        public com.bytedance.sdk.openadsdk.core.rhi.fou bob;
        public com.bytedance.sdk.openadsdk.core.rhi.fou csi;
        public PAGLogoView fou;
        public FrameLayout kq;
        public vvw oq;

        private kq() {
        }
    }

    public dgq(@NonNull Context context) {
        super(context);
        this.kq = true;
        this.oq = context;
    }

    private void csi() {
        wcx wcxVarKq = oq.kq(this.vvw.getExpectExpressWidth(), this.vvw.getExpectExpressHeight());
        if (this.vvw.getExpectExpressWidth() <= 0 || this.vvw.getExpectExpressHeight() <= 0) {
            int iBob = bss.bob(this.oq);
            this.rjo = iBob;
            this.syt = Float.valueOf(iBob / wcxVarKq.oq).intValue();
        } else {
            this.rjo = bss.oq(this.oq, this.vvw.getExpectExpressWidth());
            this.syt = bss.oq(this.oq, this.vvw.getExpectExpressHeight());
        }
        int i = this.rjo;
        if (i > 0 && i > bss.bob(this.oq)) {
            float fBob = bss.bob(this.oq) / this.rjo;
            this.rjo = bss.bob(this.oq);
            this.syt = Float.valueOf(this.syt * fBob).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.rjo, this.syt);
        }
        layoutParams.width = this.rjo;
        layoutParams.height = this.syt;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        kq(wcxVarKq);
    }

    public long getVideoProgress() {
        return this.mxq;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.fou
    public void kq(int i, int i2) {
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.sns = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.nze = str;
    }

    private kq oq(wcx wcxVar) {
        kq kqVar = new kq();
        kqVar.kq = new FrameLayout(this.oq);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.width = -1;
        layoutParams.height = -1;
        kqVar.kq.setLayoutParams(layoutParams);
        kqVar.oq = new vvw(this.oq);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        kqVar.oq.setLayoutParams(layoutParams2);
        kqVar.kq.addView(kqVar.oq);
        int iOq = bss.oq(this.oq, 5.0f);
        if (wcxVar == null || wcxVar.kq != 1) {
            kqVar.bob = com.bytedance.sdk.openadsdk.core.widget.rhi.oq(getContext());
        } else {
            kqVar.bob = com.bytedance.sdk.openadsdk.core.widget.rhi.kq(getContext());
        }
        kqVar.bob.setId(520093697);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 8388613;
        layoutParams3.setMargins(iOq, iOq, iOq, iOq);
        kqVar.bob.setLayoutParams(layoutParams3);
        kqVar.kq.addView(kqVar.bob);
        kqVar.fou = PAGLogoView.createPAGLogoViewByMaterial(this.oq, this.bob);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 8388691;
        layoutParams4.setMargins(iOq, iOq, iOq, iOq);
        kqVar.fou.setLayoutParams(layoutParams4);
        kqVar.kq.addView(kqVar.fou);
        kqVar.csi = new com.bytedance.sdk.openadsdk.core.rhi.fou(this.oq);
        int iOq2 = bss.oq(this.oq, 11.0f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(iOq2, iOq2);
        layoutParams5.gravity = 8388693;
        layoutParams5.rightMargin = iOq;
        layoutParams5.bottomMargin = iOq;
        kqVar.csi.setVisibility(8);
        kqVar.csi.setScaleType(ImageView.ScaleType.FIT_CENTER);
        kqVar.csi.setLayoutParams(layoutParams5);
        kqVar.kq.addView(kqVar.csi);
        return kqVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.kq
    public void kq(View view, int i, mxq mxqVar) {
        fax faxVar = this.vvw;
        if (faxVar != null) {
            faxVar.kq(view, i, mxqVar);
            com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar = this.suf;
            if (rhiVar == null || rhiVar.getNativeVideoController() == null) {
                return;
            }
            this.suf.getNativeVideoController().yyl();
        }
    }

    public void kq(uml umlVar, fax faxVar, com.bytedance.sdk.openadsdk.fax.kq.kq.bob bobVar) {
        setBackgroundColor(-16777216);
        this.bob = umlVar;
        this.vvw = faxVar;
        this.wki = bobVar;
        this.rhi = "banner_ad";
        faxVar.addView(this, new ViewGroup.LayoutParams(-2, -2));
        csi();
    }

    private void kq(wcx wcxVar) {
        View view;
        uml umlVar = this.bob;
        if (umlVar != null) {
            int iPcj = umlVar.pcj();
            kq kqVarOq = oq(wcxVar);
            if (kqVarOq == null || (view = kqVarOq.kq) == null) {
                return;
            }
            addView(view);
            com.bytedance.sdk.openadsdk.core.rhi.fou fouVar = kqVarOq.bob;
            PAGLogoView pAGLogoView = kqVarOq.fou;
            com.bytedance.sdk.openadsdk.core.rhi.fou fouVar2 = kqVarOq.csi;
            if (fouVar2 != null && this.bob.uml()) {
                bss.kq((View) fouVar2, 0);
                com.bytedance.sdk.openadsdk.gm.oq.oq().kq((int) bss.kq(sns.kq(), 11.0f, true), fouVar2, this.bob);
            }
            com.bytedance.sdk.openadsdk.core.wki.oq.rhi videoView = getVideoView();
            if (videoView != null) {
                this.suf = videoView;
                videoView.setVideoAdLoadListener(this);
                this.suf.setVideoAdInteractionListener(this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Pair(fouVar, FriendlyObstructionPurpose.CLOSE_AD));
                FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                arrayList.add(new Pair(pAGLogoView, friendlyObstructionPurpose));
                arrayList.add(new Pair(fouVar2, friendlyObstructionPurpose));
                this.suf.kq(arrayList);
                this.suf.setAdCreativeClickListener(new com.bytedance.sdk.openadsdk.core.wki.oq.rhi.kq() { // from class: com.bytedance.sdk.openadsdk.core.fou.dgq.1
                    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.rhi.kq
                    public void kq(View view2, int i) {
                        if (dgq.this.sns != null) {
                            dgq.this.sns.onAdClicked();
                        }
                    }
                });
            }
            if (pAGLogoView != null) {
                pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.fou.dgq.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.kq(((com.bytedance.sdk.openadsdk.core.dgq.kq) dgq.this).oq, ((com.bytedance.sdk.openadsdk.core.dgq.kq) dgq.this).bob, ((com.bytedance.sdk.openadsdk.core.dgq.kq) dgq.this).rhi);
                    }
                });
            }
            if (fouVar != null) {
                fouVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.fou.dgq.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        dgq.this.kq();
                    }
                });
            }
            vvw vvwVar = kqVarOq.oq;
            uml umlVar2 = this.bob;
            if (umlVar2 != null && umlVar2.hw() != null && vvwVar != null) {
                int iUbx = this.bob.hw().ubx();
                float fVvw = this.bob.hw().vvw();
                if (iUbx > 0 && fVvw > 0.0f) {
                    vvwVar.setRatio(iUbx / fVvw);
                } else if (iPcj == 15) {
                    vvwVar.setRatio(0.5625f);
                } else if (iPcj == 5) {
                    vvwVar.setRatio(1.7777778f);
                } else {
                    vvwVar.setRatio(1.0f);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (videoView != null && vvwVar != null) {
                vvwVar.addView(videoView, layoutParams);
                videoView.setTag(520093762, Boolean.TRUE);
            }
            kq((View) videoView, true);
            kq((View) this, true);
            kq(vvwVar);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void g_() {
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void h_() {
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void i_() {
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void j_() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.kq
    public void kq() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.csi;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.bob.bob bobVar = this.fou;
        if (bobVar != null) {
            bobVar.kq();
        } else {
            TTDelegateActivity.kq(this.bob, this.nze);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.InterfaceC0005bob
    public void kq(long j, long j2) {
        this.mxq = j;
    }
}
