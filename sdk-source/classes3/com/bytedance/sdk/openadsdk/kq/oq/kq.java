package com.bytedance.sdk.openadsdk.kq.oq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.request.target.Target;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.dgq.dgq;
import com.bytedance.sdk.openadsdk.core.dgq.fax;
import com.bytedance.sdk.openadsdk.core.dgq.gm;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.model.wcx;
import com.bytedance.sdk.openadsdk.core.settings.ubx;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.bss;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private final String bob;
    private WeakReference<com.bytedance.sdk.openadsdk.core.wki.oq.rhi> csi;
    private fax dgq;
    private boolean fou;
    protected final uml kq;
    private PAGMediaView nn;
    private final Context oq;
    private oq rhi;
    private com.bytedance.sdk.openadsdk.kq.oq.kq.bob rjo;
    private WeakReference<com.bytedance.sdk.openadsdk.core.vvw.rhi> suf;
    private PAGMediaView syt;
    private com.bytedance.sdk.openadsdk.core.bob.kq ubx;
    private com.bytedance.sdk.openadsdk.core.bob.oq vvw;
    private boolean wki = false;

    public kq(Context context, uml umlVar, String str) {
        this.oq = context;
        this.kq = umlVar;
        this.bob = str;
    }

    private PAGMediaView suf() {
        if (!uml.csi(this.kq)) {
            com.bytedance.sdk.openadsdk.kq.oq.kq.bob bobVar = this.rjo;
            if (bobVar == null) {
                return null;
            }
            fax faxVarFou = bobVar.fou();
            faxVarFou.setTag(520093762, Boolean.TRUE);
            if (!this.wki) {
                this.rjo.csi();
            }
            this.wki = true;
            return kq(faxVarFou);
        }
        com.bytedance.sdk.openadsdk.kq.oq.kq.bob bobVar2 = this.rjo;
        if (bobVar2 == null || !(bobVar2 instanceof com.bytedance.sdk.openadsdk.kq.oq.kq.oq)) {
            return null;
        }
        gm gmVar = (gm) bobVar2.fou();
        gmVar.setTag(520093762, Boolean.TRUE);
        if (!this.wki) {
            this.rjo.csi();
        }
        this.wki = true;
        return kq(gmVar);
    }

    public PAGImageItem bob() {
        uml umlVar = this.kq;
        if (umlVar == null || umlVar.qvq() == null) {
            return null;
        }
        return new PAGImageItem(this.kq.qvq().bob(), this.kq.qvq().oq(), this.kq.qvq().kq(), (float) this.kq.qvq().fou());
    }

    public String csi() {
        uml umlVar = this.kq;
        if (umlVar != null) {
            return oq(umlVar);
        }
        return null;
    }

    public PAGMediaView dgq() {
        if (!uml.csi(this.kq)) {
            List<wcx> listKiq = this.kq.kiq();
            if (listKiq == null || listKiq.isEmpty()) {
                ApmHelper.reportCustomError("images empty", "getMediaView return null", new RuntimeException());
                return null;
            }
            ImageView imageView = new ImageView(this.oq);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            wcx wcxVar = listKiq.get(0);
            if (wcxVar != null) {
                com.bytedance.sdk.openadsdk.nn.fou.kq(wcxVar).bob(1).kq(com.bytedance.sdk.openadsdk.nn.bob.kq(this.kq, wcxVar.kq(), imageView));
            }
            PAGMediaView pAGMediaViewKq = kq(imageView);
            if (this.ubx == null || !ubx.bob().fou(String.valueOf(this.kq.tt()))) {
                pAGMediaViewKq.setOnClickListener(null);
                pAGMediaViewKq.setOnTouchListener(null);
            } else {
                pAGMediaViewKq.setOnClickListener(this.ubx);
                pAGMediaViewKq.setOnTouchListener(this.ubx);
            }
            pAGMediaViewKq.setTag(520093762, Boolean.TRUE);
            PAGMediaView pAGMediaView = this.syt;
            if (pAGMediaView != null) {
                pAGMediaView.setOnClickListener(null);
                this.syt.setOnTouchListener(null);
            }
            this.syt = pAGMediaViewKq;
            return pAGMediaViewKq;
        }
        oq oqVar = this.rhi;
        if (oqVar == null) {
            ApmHelper.reportCustomError("mPAGFeedVideoAdImpl null", "getMediaView return null", new RuntimeException());
            return null;
        }
        View viewCsi = oqVar.csi();
        if (viewCsi == null) {
            ApmHelper.reportCustomError("adVideoView null", "getMediaView return null", new RuntimeException());
            return null;
        }
        if (viewCsi.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewCsi.getParent()).removeView(viewCsi);
        }
        PAGMediaView pAGMediaView2 = this.syt;
        if (pAGMediaView2 != null) {
            pAGMediaView2.setOnClickListener(null);
            this.syt.setOnTouchListener(null);
        }
        PAGVideoMediaView pAGVideoMediaView = new PAGVideoMediaView(this.oq, viewCsi, this);
        pAGVideoMediaView.setTag(520093762, Boolean.TRUE);
        if (this.ubx == null || !ubx.bob().fou(String.valueOf(this.kq.tt()))) {
            com.bytedance.sdk.openadsdk.core.bob.bob bobVar = new com.bytedance.sdk.openadsdk.core.bob.bob() { // from class: com.bytedance.sdk.openadsdk.kq.oq.kq.2
                @Override // com.bytedance.sdk.openadsdk.core.bob.bob
                public void kq(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray, boolean z2) {
                    try {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    } catch (Exception unused) {
                    }
                }
            };
            pAGVideoMediaView.setOnClickListener(bobVar);
            pAGVideoMediaView.setOnTouchListener(bobVar);
        } else {
            pAGVideoMediaView.setOnClickListener(this.ubx);
            pAGVideoMediaView.setOnTouchListener(this.ubx);
        }
        this.syt = pAGVideoMediaView;
        pAGVideoMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return pAGVideoMediaView;
    }

    public String fou() {
        uml umlVar = this.kq;
        if (umlVar != null) {
            return kq(umlVar);
        }
        return null;
    }

    public void kq(oq oqVar) {
        this.rhi = oqVar;
    }

    public View nn() {
        if (sns.kq() == null) {
            return null;
        }
        PAGLogoView pAGLogoView = new PAGLogoView(sns.kq()) { // from class: com.bytedance.sdk.openadsdk.kq.oq.kq.4
            int kq = 0;
            int oq = 0;

            @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
            public void onLayout(boolean z2, int i, int i2, int i3, int i4) {
                super.onLayout(z2, i, i2, i3, i4);
                try {
                    Object parent = getParent();
                    if (parent == null || this.kq == 0 || this.oq == 0) {
                        return;
                    }
                    int width = ((View) parent).getWidth();
                    int height = ((View) parent).getHeight();
                    int i5 = this.kq;
                    if (width < i5 || height < this.oq) {
                        float fMin = Math.min(height / this.oq, width / i5);
                        int i6 = (width - this.kq) / 2;
                        if (fMin != 1.0f) {
                            setScaleX(fMin);
                            setScaleY(fMin);
                            setTranslationX(i6);
                        }
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.PAGLogoView, android.widget.LinearLayout, android.view.View
            public void onMeasure(int i, int i2) {
                if (this.kq == 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(1073741823, Target.SIZE_ORIGINAL), i2);
                    this.kq = getMeasuredWidth();
                    this.oq = this.containerHeight;
                }
                setMeasuredDimension(this.kq, this.oq);
            }
        };
        pAGLogoView.initData(this.kq);
        pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.kq.oq.kq.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                kq.this.vvw();
            }
        });
        return pAGLogoView;
    }

    public fax oq() {
        return this.dgq;
    }

    public String rhi() {
        uml umlVar = this.kq;
        if (umlVar != null) {
            return umlVar.jqv();
        }
        return null;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public PAGMediaView rjo() {
        PAGMediaView pAGMediaViewDgq;
        com.bytedance.sdk.openadsdk.utils.oq.kq(this.kq);
        if (this.kq.fm() == 2) {
            pAGMediaViewDgq = suf();
            kq(pAGMediaViewDgq);
        } else {
            pAGMediaViewDgq = dgq();
        }
        if (pAGMediaViewDgq != null) {
            pAGMediaViewDgq.setMrcTrackerKey(com.bytedance.sdk.openadsdk.ou.oq.csi.oq(this.kq));
        } else {
            pAGMediaViewDgq = new PAGMediaView(this.oq) { // from class: com.bytedance.sdk.openadsdk.kq.oq.kq.1
                @Override // android.view.ViewGroup, android.view.View
                public void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    com.bytedance.sdk.openadsdk.utils.fou.kq(this, kq.this.kq);
                }
            };
        }
        if (pAGMediaViewDgq instanceof PAGVideoMediaView) {
            ((PAGVideoMediaView) pAGMediaViewDgq).setMaterialMeta(this.kq);
        }
        this.nn = pAGMediaViewDgq;
        return pAGMediaViewDgq;
    }

    public PAGMediaView syt() {
        return this.nn;
    }

    public View ubx() {
        uml umlVar;
        if (sns.kq() == null || (umlVar = this.kq) == null || !umlVar.bns() || !this.kq.uml()) {
            return null;
        }
        ImageView imageView = new ImageView(sns.kq());
        com.bytedance.sdk.openadsdk.gm.oq.oq().kq((int) bss.kq(sns.kq(), 14.0f, true), imageView, this.kq);
        return imageView;
    }

    public void vvw() {
        Context context = this.oq;
        if (context != null) {
            TTWebsiteActivity.kq(context, this.kq, this.bob);
        }
    }

    public void wki() {
        com.bytedance.sdk.openadsdk.core.vvw.rhi rhiVar;
        WeakReference<com.bytedance.sdk.openadsdk.core.vvw.rhi> weakReference = this.suf;
        if (weakReference == null || (rhiVar = weakReference.get()) == null) {
            return;
        }
        rhiVar.kq(13);
    }

    private String oq(uml umlVar) {
        if (TextUtils.isEmpty(umlVar.gg())) {
            return !TextUtils.isEmpty(umlVar.be()) ? umlVar.be() : "";
        }
        return umlVar.gg();
    }

    public void kq(com.bytedance.sdk.openadsdk.kq.oq.kq.bob bobVar) {
        this.rjo = bobVar;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar) {
        this.csi = new WeakReference<>(rhiVar);
    }

    public void kq(boolean z2) {
        this.fou = z2;
    }

    public PAGMediaView kq() {
        return this.syt;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.bob.kq kqVar) {
        this.ubx = kqVar;
    }

    private String kq(uml umlVar) {
        if (umlVar.xo() != null && !TextUtils.isEmpty(umlVar.xo().oq())) {
            return umlVar.xo().oq();
        }
        if (!TextUtils.isEmpty(umlVar.fsp())) {
            return umlVar.fsp();
        }
        if (!TextUtils.isEmpty(umlVar.gg())) {
            return umlVar.gg();
        }
        return "";
    }

    private bob oq(final PAGVideoAdListener pAGVideoAdListener) {
        return new bob() { // from class: com.bytedance.sdk.openadsdk.kq.oq.kq.6
            @Override // com.bytedance.sdk.openadsdk.kq.oq.bob
            public void bob(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.kq.oq.bob
            public void kq(int i, int i2) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.kq.oq.bob
            public void oq(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.kq.oq.bob
            public void kq(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }
        };
    }

    public void kq(com.bytedance.sdk.openadsdk.core.bob.oq oqVar) {
        this.vvw = oqVar;
    }

    private void kq(PAGMediaView pAGMediaView) {
        if (pAGMediaView == null) {
            return;
        }
        try {
            pAGMediaView.setBackgroundColor(-16777216);
        } catch (Exception unused) {
        }
    }

    private PAGMediaView kq(final View view) {
        int i;
        if (view == null) {
            return null;
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        fax faxVar = this.dgq;
        if (faxVar != null) {
            faxVar.setClickListener(null);
            this.dgq.setClickCreativeListener(null);
        }
        com.bytedance.sdk.openadsdk.core.bob.oq oqVar = this.vvw;
        if (oqVar != null && (oqVar instanceof dgq) && (view instanceof fax)) {
            ((fax) view).setClickListener((dgq) oqVar);
        }
        com.bytedance.sdk.openadsdk.core.bob.kq kqVar = this.ubx;
        if (kqVar != null && (kqVar instanceof com.bytedance.sdk.openadsdk.core.dgq.syt) && (view instanceof fax)) {
            ((fax) view).setClickCreativeListener((com.bytedance.sdk.openadsdk.core.dgq.syt) kqVar);
        }
        PAGMediaView pAGMediaView = new PAGMediaView(this.oq) { // from class: com.bytedance.sdk.openadsdk.kq.oq.kq.3
            private void kq(boolean z2) {
                Integer num = this.kq;
                if (num != null) {
                    com.bytedance.sdk.openadsdk.ou.oq.csi.kq(com.bytedance.sdk.openadsdk.ou.oq.csi.kq(num), z2 ? 4 : 8);
                }
                uml umlVar = kq.this.kq;
                if (umlVar != null) {
                    com.bytedance.sdk.openadsdk.ou.kq.bob.kq(umlVar, z2);
                }
            }

            @Override // android.view.ViewGroup, android.view.View
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                com.bytedance.sdk.openadsdk.utils.fou.kq(this, kq.this.kq);
            }

            @Override // android.view.View
            public void onWindowFocusChanged(boolean z2) {
                super.onWindowFocusChanged(z2);
                if (view instanceof fax) {
                    return;
                }
                kq(z2);
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
            public void setVideoAdListener(PAGVideoAdListener pAGVideoAdListener) {
                super.setVideoAdListener(pAGVideoAdListener);
                kq.this.kq(pAGVideoAdListener);
            }
        };
        int i2 = -1;
        pAGMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i2 = layoutParams.width;
            i = layoutParams.height;
        } else {
            i = -1;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i);
        layoutParams2.gravity = 17;
        pAGMediaView.addView(view, layoutParams2);
        if (view instanceof fax) {
            this.dgq = (fax) view;
        }
        return pAGMediaView;
    }

    public void kq(PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.kq.oq.kq.bob bobVar;
        if (this.kq.fm() == 2 && uml.csi(this.kq) && (bobVar = this.rjo) != null && (bobVar instanceof com.bytedance.sdk.openadsdk.kq.oq.kq.oq)) {
            gm gmVar = (gm) bobVar.fou();
            if (gmVar != null) {
                gmVar.setVideoAdListener(oq(pAGVideoAdListener));
                return;
            }
            return;
        }
        oq oqVar = this.rhi;
        if (oqVar != null) {
            oqVar.kq(oq(pAGVideoAdListener));
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.core.vvw.rhi rhiVar) {
        this.suf = new WeakReference<>(rhiVar);
    }
}
