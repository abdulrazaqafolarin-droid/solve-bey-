package com.bytedance.sdk.openadsdk.core.dgq;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.ha;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    private kq bob;
    private fax csi;
    private int dgq;
    private com.bytedance.sdk.component.adexpress.oq.nze fou;
    com.bytedance.sdk.openadsdk.core.model.uml kq;
    private final Context oq;
    private int rhi;
    private int rjo;
    private ScheduledFuture<?> syt;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.dgq.bob$bob, reason: collision with other inner class name */
    public interface InterfaceC0057bob {
        void kq();

        void kq(int i, int i2);

        void kq(String str);

        void oq(String str);
    }

    public static class kq implements com.bytedance.sdk.component.adexpress.oq.fou<View>, csi.oq {
        private TTDislikeDialogAbstract bob;
        private final Context csi;
        private com.bytedance.sdk.openadsdk.core.model.uml dgq;
        private String fou;
        AtomicBoolean kq = new AtomicBoolean(false);
        private final int nn;
        private PAGExpressAdWrapperListener nze;
        private com.bytedance.sdk.openadsdk.bob.bob oq;
        private final int rhi;
        private final int rjo;
        private com.bytedance.sdk.component.adexpress.oq.rjo suf;
        private FrameLayout syt;
        private String ubx;
        private csi vvw;
        private int wki;

        public kq(Context context, com.bytedance.sdk.openadsdk.core.model.uml umlVar, int i, int i2, String str, int i3) {
            this.ubx = str;
            if (umlVar != null && umlVar.wk()) {
                this.ubx = "fullscreen_interstitial_ad";
            }
            this.csi = context;
            this.rhi = i;
            this.rjo = i2;
            this.dgq = umlVar;
            this.nn = bss.oq(context, 3.0f);
            this.wki = i3;
            rhi();
        }

        private void rhi() {
            FrameLayout frameLayout = new FrameLayout(this.csi);
            this.syt = frameLayout;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(this.rhi, this.rjo);
            }
            layoutParams.width = this.rhi;
            layoutParams.height = this.rjo;
            layoutParams.gravity = 17;
            this.syt.setLayoutParams(layoutParams);
            csi csiVarSyt = syt();
            this.syt.addView(csiVarSyt);
            View viewRjo = rjo();
            this.syt.addView(viewRjo);
            com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.dgq;
            if (umlVar != null && umlVar.wk()) {
                csiVarSyt.setBackgroundColor(-16777216);
                csiVarSyt.kq(((Activity) this.csi).findViewById(com.bytedance.sdk.openadsdk.utils.mxq.qy), FriendlyObstructionPurpose.OTHER);
            }
            FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
            csiVarSyt.kq(viewRjo, friendlyObstructionPurpose);
            Context context = this.csi;
            if (context == null || !(context instanceof Activity)) {
                return;
            }
            View viewFindViewById = ((Activity) context).findViewById(com.bytedance.sdk.openadsdk.utils.mxq.czb);
            if (viewFindViewById != null) {
                csiVarSyt.kq(viewFindViewById, friendlyObstructionPurpose);
            }
            View viewFindViewById2 = ((Activity) this.csi).findViewById(com.bytedance.sdk.openadsdk.utils.mxq.xo);
            if (viewFindViewById2 != null) {
                csiVarSyt.kq(viewFindViewById2, friendlyObstructionPurpose);
            }
        }

        private View rjo() {
            PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.csi, this.dgq);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.dgq;
            if (umlVar == null || !umlVar.wk()) {
                int i = this.nn;
                layoutParams.topMargin = i;
                layoutParams.leftMargin = i;
            } else {
                layoutParams.leftMargin = bss.oq(this.csi, 20.0f);
                layoutParams.bottomMargin = bss.oq(this.csi, 20.0f);
                layoutParams.gravity = 8388691;
            }
            pAGLogoViewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams);
            pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.dgq.bob.kq.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebsiteActivity.kq(kq.this.csi, kq.this.dgq, kq.this.ubx);
                }
            });
            return pAGLogoViewCreatePAGLogoViewByMaterial;
        }

        @SuppressLint({"ClickableViewAccessibility"})
        private csi syt() {
            csi csiVarOq = fou.kq().oq();
            this.vvw = csiVarOq;
            if (csiVarOq == null) {
                this.vvw = new csi(this.csi);
            }
            fou.kq().bob(this.vvw);
            this.vvw.kq(this.dgq, this, this.ubx);
            this.vvw.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return this.vvw;
        }

        @Override // com.bytedance.sdk.component.adexpress.oq.fou
        public int bob() {
            return 5;
        }

        @Override // com.bytedance.sdk.component.adexpress.oq.fou
        public View csi() {
            return this.syt;
        }

        public void fou() {
            this.syt = null;
            this.oq = null;
            this.bob = null;
            this.suf = null;
            this.dgq = null;
            csi csiVar = this.vvw;
            if (csiVar != null) {
                csiVar.mxq();
                fou.kq().kq(this.vvw);
            }
            this.kq.set(true);
        }

        @Override // com.bytedance.sdk.component.adexpress.oq.fou
        public void kq(com.bytedance.sdk.component.adexpress.oq.rjo rjoVar) {
            com.bytedance.sdk.openadsdk.core.model.uml umlVar;
            if (this.kq.get()) {
                return;
            }
            if (this.csi == null || (umlVar = this.dgq) == null) {
                rjoVar.kq(106, "material null");
                return;
            }
            this.suf = rjoVar;
            if (TextUtils.isEmpty(umlVar.dt())) {
                rjoVar.kq(106, "dsp data is null");
            } else {
                this.vvw.fax();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.dgq.csi.oq
        @SuppressLint({"ClickableViewAccessibility"})
        public void oq() {
            if (this.suf != null) {
                com.bytedance.sdk.component.adexpress.oq.suf sufVar = new com.bytedance.sdk.component.adexpress.oq.suf();
                sufVar.kq(true);
                sufVar.kq(bss.bob(this.csi, this.rhi));
                sufVar.oq(bss.bob(this.csi, this.rjo));
                this.suf.kq(this.syt, sufVar);
            }
        }

        public void kq(ha haVar) {
            if (haVar instanceof com.bytedance.sdk.openadsdk.bob.bob) {
                this.oq = (com.bytedance.sdk.openadsdk.bob.bob) haVar;
            }
        }

        public void kq(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
            com.bytedance.sdk.openadsdk.core.model.uml umlVar;
            if (tTDislikeDialogAbstract != null && (umlVar = this.dgq) != null) {
                tTDislikeDialogAbstract.setMaterialMeta(umlVar.jnr(), this.dgq.ok());
            }
            this.bob = tTDislikeDialogAbstract;
        }

        public void kq(String str) {
            this.fou = str;
        }

        @Override // com.bytedance.sdk.openadsdk.core.dgq.csi.oq
        public View kq() {
            FrameLayout frameLayout = this.syt;
            if (frameLayout == null) {
                return null;
            }
            return (View) frameLayout.getParent();
        }

        @Override // com.bytedance.sdk.openadsdk.core.dgq.csi.oq
        public void kq(View view, int i) {
            PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.nze;
            if (pAGExpressAdWrapperListener != null) {
                pAGExpressAdWrapperListener.onAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.dgq.csi.oq
        public void kq(int i, int i2) {
            com.bytedance.sdk.component.adexpress.oq.rjo rjoVar = this.suf;
            if (rjoVar != null) {
                rjoVar.kq(i, "render fail");
            }
        }

        public void kq(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
            this.nze = pAGExpressAdWrapperListener;
        }
    }

    public static class oq implements Runnable {
        InterfaceC0057bob kq;

        public oq(InterfaceC0057bob interfaceC0057bob) {
            this.kq = interfaceC0057bob;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC0057bob interfaceC0057bob = this.kq;
            if (interfaceC0057bob != null) {
                interfaceC0057bob.kq(107, 107);
            }
        }
    }

    public bob(Context context, fax faxVar, com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str) {
        this.kq = umlVar;
        this.oq = context;
        this.csi = faxVar;
        kq(faxVar);
        this.bob = new kq(context, umlVar, this.rhi, this.rjo, str, this.dgq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bob() {
        try {
            ScheduledFuture<?> scheduledFuture = this.syt;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.syt.cancel(false);
            this.syt = null;
        } catch (Throwable unused) {
        }
    }

    private void kq(fax faxVar) {
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.kq;
        if (umlVar != null && umlVar.wk()) {
            this.rhi = -1;
            this.rjo = -1;
            return;
        }
        wcx wcxVarKq = com.bytedance.sdk.openadsdk.core.fou.oq.kq(faxVar.getExpectExpressWidth(), faxVar.getExpectExpressHeight());
        this.dgq = wcxVarKq.kq;
        if (faxVar.getExpectExpressWidth() <= 0 || faxVar.getExpectExpressHeight() <= 0) {
            int iBob = bss.bob(this.oq);
            this.rhi = iBob;
            this.rjo = Float.valueOf(iBob / wcxVarKq.oq).intValue();
        } else {
            this.rhi = bss.oq(this.oq, faxVar.getExpectExpressWidth());
            this.rjo = bss.oq(this.oq, faxVar.getExpectExpressHeight());
        }
        int i = this.rhi;
        if (i <= 0 || i <= bss.bob(this.oq)) {
            return;
        }
        float fBob = bss.bob(this.oq) / this.rhi;
        this.rhi = bss.bob(this.oq);
        this.rjo = Float.valueOf(this.rjo * fBob).intValue();
    }

    public void oq() {
        kq kqVar = this.bob;
        if (kqVar != null) {
            kqVar.fou();
            this.bob = null;
        }
        bob();
        this.fou = null;
        this.csi = null;
    }

    public void kq(com.bytedance.sdk.component.adexpress.oq.nze nzeVar) {
        this.fou = nzeVar;
    }

    public void kq() {
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.kq;
        if (umlVar != null && umlVar.wk()) {
            this.syt = nz.kq().schedule(new oq(this.bob.vvw), com.bytedance.sdk.openadsdk.core.sns.fou().xn(), TimeUnit.MILLISECONDS);
        }
        kq kqVar = this.bob;
        if (kqVar != null) {
            kqVar.kq(new com.bytedance.sdk.component.adexpress.oq.rjo() { // from class: com.bytedance.sdk.openadsdk.core.dgq.bob.1
                @Override // com.bytedance.sdk.component.adexpress.oq.rjo
                public void kq(View view, com.bytedance.sdk.component.adexpress.oq.suf sufVar) {
                    if (bob.this.csi == null || view == null) {
                        if (bob.this.fou != null) {
                            bob.this.fou.a_(106);
                        }
                    } else if (bob.this.fou != null) {
                        bob.this.fou.kq(bob.this.bob, sufVar);
                    }
                    bob.this.bob();
                }

                @Override // com.bytedance.sdk.component.adexpress.oq.rjo
                public void kq(int i, String str) {
                    if (bob.this.fou != null) {
                        bob.this.fou.a_(106);
                    }
                    bob.this.bob();
                }
            });
            View viewCsi = this.bob.csi();
            this.csi.removeView(viewCsi);
            if (viewCsi.getParent() != null) {
                ((ViewGroup) viewCsi.getParent()).removeView(viewCsi);
            }
            this.csi.addView(viewCsi, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        com.bytedance.sdk.component.adexpress.oq.nze nzeVar = this.fou;
        if (nzeVar != null) {
            nzeVar.a_(106);
        }
    }

    public void kq(ha haVar) {
        kq kqVar = this.bob;
        if (kqVar != null) {
            kqVar.kq(haVar);
        }
    }

    public void kq(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        kq kqVar = this.bob;
        if (kqVar != null) {
            kqVar.kq(tTDislikeDialogAbstract);
        }
    }

    public void kq(String str) {
        kq kqVar = this.bob;
        if (kqVar != null) {
            kqVar.kq(str);
        }
    }

    public void kq(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        kq kqVar = this.bob;
        if (kqVar != null) {
            kqVar.kq(pAGExpressAdWrapperListener);
        }
    }
}
