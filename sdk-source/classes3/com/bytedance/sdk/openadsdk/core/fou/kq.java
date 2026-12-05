package com.bytedance.sdk.openadsdk.core.fou;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.dgq.fax;
import com.bytedance.sdk.openadsdk.core.dgq.gm;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.ebt;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wee;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private PAGBannerAdWrapperListener csi;
    private boolean dgq;
    private uml fou;
    private long gm;
    protected fou kq;
    private com.bytedance.sdk.openadsdk.fax.kq.kq.bob nn;
    protected AdSlot oq;
    private final Context rhi;
    private boolean suf;
    private final boolean syt;
    private fax ubx;
    private rjo vvw;
    private String bob = "banner_ad";
    private long rjo = 0;
    private final AtomicBoolean wki = new AtomicBoolean(false);
    private final int nze = 1;
    private final int mxq = 0;
    private int sns = -1;
    private final View.OnAttachStateChangeListener wcx = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.fou.kq.1
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (kq.this.sns == 0 || kq.this.dgq) {
                return;
            }
            kq kqVar = kq.this;
            kqVar.kq(kqVar.kq.getCurView(), kq.this.fou);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (kq.this.suf) {
                kq.this.sns = 0;
            } else {
                kq.this.rhi();
            }
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.fou.kq$kq, reason: collision with other inner class name */
    public static class C0060kq extends com.bytedance.sdk.component.syt.syt {
        WeakReference<kq> bob;
        boolean kq;
        uml oq;

        public C0060kq(boolean z2, uml umlVar, kq kqVar) {
            super("ReportWindowFocusChangedAdShow");
            this.kq = z2;
            this.oq = umlVar;
            this.bob = new WeakReference<>(kqVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<kq> weakReference = this.bob;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.bob.get().oq(this.kq, this.oq);
        }
    }

    public kq(Context context, uml umlVar, AdSlot adSlot, rjo rjoVar, boolean z2) {
        this.suf = false;
        this.rhi = context;
        this.fou = umlVar;
        this.oq = adSlot;
        this.vvw = rjoVar;
        this.suf = z2;
        kq(context, umlVar, adSlot);
        this.syt = false;
        this.dgq = false;
    }

    private void vvw() {
        this.fou.kq(SystemClock.elapsedRealtime());
        this.kq.csi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nn() {
        vvw();
    }

    private rjo.kq ubx() {
        return new rjo.kq() { // from class: com.bytedance.sdk.openadsdk.core.fou.kq.7
            @Override // com.bytedance.sdk.openadsdk.core.fou.rjo.kq
            public void kq() {
                int width = kq.this.ubx.getWidth();
                int height = kq.this.ubx.getHeight();
                View viewKq = kq(((double) height) >= Math.floor((((double) width) * 450.0d) / 600.0d));
                kq.this.ubx.jhe();
                kq.this.ubx.removeAllViews();
                kq.this.ubx.addView(viewKq, new ViewGroup.LayoutParams(width, height));
                kq.this.ubx.setClickCreativeListener(null);
                kq.this.ubx.setClickListener(null);
                if (kq.this.csi != null) {
                    kq.this.csi.onAdDismissed();
                }
                kq.this.dgq = true;
            }

            private View kq(boolean z2) {
                com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(kq.this.rhi);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                bobVar.setBackgroundColor(-1);
                bobVar.setLayoutParams(layoutParams);
                View view = new View(kq.this.rhi);
                ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                view.setAlpha(0.3f);
                view.setBackgroundColor(Color.parseColor("#F3F7F8"));
                bobVar.addView(view, layoutParams2);
                com.bytedance.sdk.openadsdk.core.rhi.bob bobVar2 = new com.bytedance.sdk.openadsdk.core.rhi.bob(kq.this.rhi);
                ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                if (z2) {
                    bobVar2.setBackground(com.bytedance.sdk.component.utils.uml.bob(kq.this.rhi, "tt_ad_closed_background_300_250"));
                } else {
                    bobVar2.setBackground(com.bytedance.sdk.component.utils.uml.bob(kq.this.rhi, "tt_ad_closed_background_320_50"));
                }
                bobVar.addView(bobVar2, layoutParams3);
                PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(kq.this.rhi, kq.this.fou);
                pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093739);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                if (z2) {
                    int iOq = bss.oq(kq.this.rhi, 16.0f);
                    layoutParams4.width = bss.oq(kq.this.rhi, 77.0f);
                    layoutParams4.height = bss.oq(kq.this.rhi, 14.0f);
                    layoutParams4.leftMargin = iOq;
                    layoutParams4.topMargin = iOq;
                } else {
                    int iOq2 = bss.oq(kq.this.rhi, 8.0f);
                    layoutParams4.width = bss.oq(kq.this.rhi, 45.0f);
                    layoutParams4.height = bss.oq(kq.this.rhi, 8.18f);
                    layoutParams4.leftMargin = iOq2;
                    layoutParams4.topMargin = iOq2;
                }
                bobVar2.addView(pAGLogoViewCreatePAGLogoViewByMaterial, layoutParams4);
                com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(kq.this.rhi);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams5.gravity = 17;
                sytVar.setAlpha(0.5f);
                sytVar.setLines(1);
                sytVar.setText(com.bytedance.sdk.component.utils.uml.kq(kq.this.rhi, "tt_ad_is_closed"));
                if (z2) {
                    sytVar.setTextSize(18.0f);
                } else {
                    sytVar.setTextSize(12.0f);
                }
                bobVar2.addView(sytVar, layoutParams5);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.fou.kq.7.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.kq(kq.this.rhi, kq.this.fou, kq.this.bob);
                    }
                };
                pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(onClickListener);
                sytVar.setOnClickListener(onClickListener);
                return bobVar;
            }
        };
    }

    public com.bytedance.sdk.openadsdk.multipro.oq.kq bob() {
        fou fouVar = this.kq;
        if (fouVar instanceof bob) {
            return ((bob) fouVar).getVideoModel();
        }
        return null;
    }

    public void csi() {
        this.rjo = System.currentTimeMillis();
    }

    public void dgq() {
        fou fouVar = this.kq;
        if (fouVar instanceof bob) {
            ((bob) fouVar).kq();
        }
    }

    public void fou() {
        oq(this.fou);
        this.rjo = 0L;
    }

    public void rhi() {
        this.sns = 1;
        this.kq.fou();
    }

    public void rjo() {
        if (this.kq != null) {
            try {
                rhi();
                this.kq.removeOnAttachStateChangeListener(this.wcx);
            } catch (Throwable unused) {
            }
        }
    }

    public void syt() {
        fou fouVar = this.kq;
        if (fouVar instanceof bob) {
            ((bob) fouVar).oq();
        }
    }

    public boolean oq() {
        return this.kq instanceof bob;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(boolean z2, uml umlVar) {
        try {
            if (z2) {
                this.rjo = System.currentTimeMillis();
            } else {
                if (this.rjo <= 0 || this.ubx == null) {
                    return;
                }
                String strValueOf = String.valueOf(System.currentTimeMillis() - this.rjo);
                this.rjo = 0L;
                com.bytedance.sdk.openadsdk.fou.bob.kq(strValueOf, umlVar, this.bob, this.ubx.getAdShowTime());
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.fax.bob("PAGBannerAdImpl", e.getMessage());
        }
    }

    public void kq(int i) {
        fou fouVar = this.kq;
        if (fouVar != null) {
            fouVar.setCurrentIndex(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(uml umlVar) {
        if (this.rjo <= 0 || umlVar == null) {
            return;
        }
        try {
            if (this.ubx != null) {
                String strValueOf = String.valueOf(System.currentTimeMillis() - this.rjo);
                this.rjo = 0L;
                com.bytedance.sdk.openadsdk.fou.bob.kq(strValueOf, umlVar, this.bob, this.ubx.getAdShowTime());
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.fax.bob("PAGBannerAdImpl", e.getMessage());
        }
    }

    public void kq(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        syt sytVar = new syt(pAGBannerAdInteractionCallback);
        this.csi = sytVar;
        this.kq.setExpressInteractionListener(sytVar);
    }

    public void kq(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        syt sytVar = new syt(pAGBannerAdInteractionListener);
        this.csi = sytVar;
        this.kq.setExpressInteractionListener(sytVar);
    }

    public View kq() {
        com.bytedance.sdk.openadsdk.utils.oq.kq(this.fou);
        IPBroadcastReceiver.oq(this.rhi, this.fou);
        return this.kq;
    }

    private void kq(Context context, uml umlVar, AdSlot adSlot) {
        if (umlVar.job() != null) {
            bob bobVar = new bob(context, umlVar, adSlot, this.suf);
            this.kq = bobVar;
            bobVar.addOnAttachStateChangeListener(this.wcx);
        } else {
            fou fouVar = new fou(context, umlVar, adSlot, this.suf);
            this.kq = fouVar;
            fouVar.addOnAttachStateChangeListener(this.wcx);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(boolean z2, uml umlVar) {
        if (z2 && this.fou.bz() && !this.fou.ibd()) {
            this.fou.rhi(true);
            uml umlVar2 = this.fou;
            com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar2, this.bob, umlVar2.blz());
        }
        nz.oq(new C0060kq(z2, umlVar, this), 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(View view, fax faxVar, uml umlVar, String str, rjo.kq kqVar) {
        com.bytedance.sdk.openadsdk.core.dgq.oq().kq(str, kqVar);
        this.rjo = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            if (faxVar != null) {
                jSONObject.put("dynamic_show_type", faxVar.getDynamicShowType());
                faxVar.kq(jSONObject, umlVar);
            }
            if (view != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, view.getWidth());
                    jSONObject2.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, view.getHeight());
                    jSONObject2.put("alpha", view.getAlpha());
                } catch (Throwable unused) {
                }
                jSONObject.put("root_view", jSONObject2.toString());
            }
            com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, this.bob, jSONObject, (JSONObject) null);
            com.bytedance.sdk.openadsdk.ou.kq.bob.kq(umlVar);
        } catch (JSONException unused2) {
            com.bytedance.sdk.component.utils.fax.bob("PAGBannerAdImpl", "onShowFun json error");
        }
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.csi;
        if (pAGBannerAdWrapperListener != null) {
            pAGBannerAdWrapperListener.onAdShow(view, umlVar.wqw());
        }
        if (umlVar.ngf()) {
            wol.kq(umlVar, view);
        }
    }

    private com.bytedance.sdk.openadsdk.fax.kq.kq.bob kq(uml umlVar) {
        if (umlVar.wqw() == 4) {
            return com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(this.rhi, this.bob);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void kq(@NonNull final fax faxVar, @NonNull final uml umlVar) {
        com.bytedance.sdk.openadsdk.core.rjo rjoVar;
        if (faxVar == null || umlVar == null) {
            return;
        }
        this.fou = umlVar;
        this.nn = kq(umlVar);
        this.ubx = faxVar;
        final String strKq = ebt.kq();
        final rjo.kq kqVarUbx = ubx();
        faxVar.setClosedListenerKey(strKq);
        faxVar.setBannerClickClosedListener(kqVarUbx);
        faxVar.setBackupListener(new com.bytedance.sdk.component.adexpress.oq.bob() { // from class: com.bytedance.sdk.openadsdk.core.fou.kq.2
            @Override // com.bytedance.sdk.component.adexpress.oq.bob
            public boolean kq(ViewGroup viewGroup, int i) {
                try {
                    faxVar.fax();
                    if (!kq.this.fou.bns()) {
                        oq oqVar = new oq(faxVar.getContext());
                        oqVar.setClosedListenerKey(strKq);
                        oqVar.kq(kq.this.fou, faxVar, kq.this.nn);
                        oqVar.setAdInteractionListener(kq.this.csi);
                        return true;
                    }
                    dgq dgqVar = new dgq(faxVar.getContext());
                    dgqVar.setClosedListenerKey(strKq);
                    dgqVar.kq(kq.this.fou, faxVar, kq.this.nn);
                    dgqVar.setAdInteractionListener(kq.this.csi);
                    faxVar.setVastVideoHelper(dgqVar);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
        if (!this.syt) {
            com.bytedance.sdk.openadsdk.core.rjo rjoVarKq = kq(faxVar);
            if (rjoVarKq == null) {
                rjoVarKq = new com.bytedance.sdk.openadsdk.core.rjo(this.rhi, faxVar, this.vvw.kq());
                faxVar.addView(rjoVarKq);
            }
            rjoVar = rjoVarKq;
            rjoVar.setAdType(1);
            rjoVar.setCallback(new com.bytedance.sdk.openadsdk.core.rjo.kq() { // from class: com.bytedance.sdk.openadsdk.core.fou.kq.3
                @Override // com.bytedance.sdk.openadsdk.core.rjo.kq
                public void kq(boolean z2) {
                    kq.this.kq(z2, umlVar);
                }

                @Override // com.bytedance.sdk.openadsdk.core.rjo.kq
                public void oq() {
                    kq kqVar = kq.this;
                    kqVar.oq(kqVar.fou);
                }

                @Override // com.bytedance.sdk.openadsdk.core.rjo.kq
                public void kq() {
                    if (kq.this.sns != 0) {
                        kq.this.nn();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.rjo.kq
                public void kq(View view) {
                    if (kq.this.wki.compareAndSet(false, true)) {
                        kq.this.kq(view, faxVar, umlVar, strKq, kqVarUbx);
                    }
                    fou fouVar = kq.this.kq;
                    if (fouVar == null || fouVar.getCurView() == null) {
                        return;
                    }
                    kq.this.kq.getCurView().nn();
                    kq.this.kq.getCurView().wcx();
                    kq.this.kq.setIsShow(true);
                }
            });
        } else {
            wee.kq(faxVar, true, 1, this.vvw.kq(), new wee.oq() { // from class: com.bytedance.sdk.openadsdk.core.fou.kq.4
                @Override // com.bytedance.sdk.openadsdk.utils.wee.oq
                public void kq(boolean z2) {
                    kq.this.kq(z2, umlVar);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.wee.oq
                public void oq() {
                    kq kqVar = kq.this;
                    kqVar.oq(kqVar.fou);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.wee.oq
                public void kq() {
                    if (kq.this.sns != 0) {
                        kq.this.nn();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.utils.wee.oq
                public void kq(View view, boolean z2) {
                    if (!z2) {
                        com.bytedance.sdk.openadsdk.ou.kq.bob.kq(kq.this.fou, 8);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.ou.kq.bob.kq(kq.this.fou, 4);
                    if (kq.this.wki.compareAndSet(false, true)) {
                        kq.this.kq(view, faxVar, umlVar, strKq, kqVarUbx);
                    }
                    fou fouVar = kq.this.kq;
                    if (fouVar == null || fouVar.getCurView() == null) {
                        return;
                    }
                    kq.this.kq.getCurView().nn();
                    kq.this.kq.getCurView().wcx();
                    kq.this.kq.setIsShow(true);
                }
            }, null);
            rjoVar = null;
        }
        Context contextKq = com.bytedance.sdk.component.utils.oq.kq(faxVar);
        if (contextKq == null) {
            contextKq = this.rhi;
        }
        com.bytedance.sdk.openadsdk.core.dgq.dgq dgqVar = new com.bytedance.sdk.openadsdk.core.dgq.dgq(contextKq, umlVar, this.bob, 2);
        dgqVar.kq(faxVar);
        dgqVar.kq(this);
        dgqVar.kq(this.nn);
        dgqVar.kq(new com.bytedance.sdk.openadsdk.core.bob.oq.kq() { // from class: com.bytedance.sdk.openadsdk.core.fou.kq.5
            @Override // com.bytedance.sdk.openadsdk.core.bob.oq.kq
            public void kq(View view, int i) {
                if (kq.this.csi != null) {
                    kq.this.csi.onAdClicked();
                }
            }
        });
        faxVar.setClickListener(dgqVar);
        com.bytedance.sdk.openadsdk.core.dgq.syt sytVar = new com.bytedance.sdk.openadsdk.core.dgq.syt(this.rhi, umlVar, this.bob, 2);
        sytVar.kq((View) faxVar);
        sytVar.kq(this);
        sytVar.kq(new com.bytedance.sdk.openadsdk.core.bob.oq.kq() { // from class: com.bytedance.sdk.openadsdk.core.fou.kq.6
            @Override // com.bytedance.sdk.openadsdk.core.bob.oq.kq
            public void kq(View view, int i) {
                if (kq.this.csi != null) {
                    kq.this.csi.onAdClicked();
                }
            }
        });
        fax faxVar2 = this.ubx;
        if (faxVar2 instanceof gm) {
            sytVar.kq(((gm) faxVar2).getVideoController());
        }
        sytVar.kq(this.nn);
        faxVar.setClickCreativeListener(sytVar);
        if (this.syt) {
            return;
        }
        rjoVar.setNeedCheckingShow(true);
    }

    private com.bytedance.sdk.openadsdk.core.rjo kq(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            try {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof com.bytedance.sdk.openadsdk.core.rjo) {
                    return (com.bytedance.sdk.openadsdk.core.rjo) childAt;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void kq(final com.bytedance.sdk.openadsdk.kq.kq.oq oqVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.gm > 500) {
            this.gm = jCurrentTimeMillis;
            fou fouVar = this.kq;
            if (fouVar instanceof bob) {
                fouVar.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.fou.kq.8
                    @Override // java.lang.Runnable
                    public void run() {
                        ((bob) kq.this.kq).kq(oqVar);
                    }
                }, 500L);
            }
        }
    }
}
