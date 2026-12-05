package com.bytedance.sdk.openadsdk.core.wki.oq;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.load.resource.drawable.a;
import com.bumptech.glide.load.resource.drawable.b;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.widget.fax;
import com.bytedance.sdk.openadsdk.core.widget.gm;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.mxq;
import com.bytedance.sdk.openadsdk.utils.ubx;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.internal.security.CertificateUtil;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi implements com.bykv.vk.openvk.kq.kq.kq.fou.oq<uml>, com.bykv.vk.openvk.kq.kq.kq.rhi.kq, rs.kq, com.bytedance.sdk.openadsdk.core.bob.kq.InterfaceC0055kq, fax.oq, gm.kq {
    ViewGroup bob;
    ImageView csi;
    View dgq;
    Context ebt;
    int fax;
    com.bytedance.sdk.openadsdk.fax.kq.kq.bob fgm;
    com.bykv.vk.openvk.kq.kq.kq.rhi.oq fou;
    int gm;
    boolean ha;
    fax ibd;
    boolean jhe;
    protected final int kq;
    com.bytedance.sdk.openadsdk.core.bob.kq ktb;
    boolean mq;
    TextView mxq;
    int nb;
    View nn;
    private rhi.kq nz;
    TextView nze;
    protected final int oq;
    uml ou;
    View rhi;
    View rjo;
    kq rs;
    int sns;
    TextView suf;
    ImageView syt;
    ImageView ubx;
    int uml;
    View vvw;
    int wcx;
    com.bytedance.sdk.openadsdk.core.bob.kq wf;
    com.bytedance.sdk.openadsdk.core.widget.kq wki;
    private final String wol;
    boolean xn;
    private long yyl;
    com.bykv.vk.openvk.kq.kq.kq.fou.bob zfx;

    public csi(Context context, ViewGroup viewGroup, boolean z2, int i, uml umlVar, com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar, boolean z3) {
        this.kq = 228;
        this.oq = 160;
        this.mq = true;
        this.ha = true;
        this.xn = true;
        this.wol = Build.MODEL;
        if (this instanceof fou) {
            return;
        }
        this.ebt = sns.kq().getApplicationContext();
        fou(z3);
        this.bob = viewGroup;
        this.mq = z2;
        this.nb = i;
        this.zfx = bobVar;
        this.ou = umlVar;
        fou(8);
        kq(context, this.bob);
        fou();
        vvw();
    }

    private boolean ou() {
        return uml.csi(this.ou) && (!com.bytedance.sdk.openadsdk.core.ubx.csi.kq(this.ou.mz()) ? this.ou.zp() == null : this.ou.yo() == null) && this.ou.rrl() == 1;
    }

    public void bob(boolean z2) {
    }

    public void csi() {
    }

    public void dgq() {
        fou(8);
        if (nb()) {
            this.fou.setVisibility(8);
        }
        ImageView imageView = this.syt;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        fou(8);
        bss.kq(this.nn, 8);
        bss.kq((View) this.ubx, 8);
        bss.kq(this.vvw, 8);
        bss.kq((View) this.wki, 8);
        bss.kq((View) this.suf, 8);
        bss.kq((View) this.nze, 8);
        fax faxVar = this.ibd;
        if (faxVar != null) {
            faxVar.kq(true);
        }
    }

    public void fax() {
        ImageView imageView = this.ubx;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        com.bytedance.sdk.openadsdk.core.widget.kq kqVar = this.wki;
        if (kqVar != null) {
            kqVar.setImageBitmap(null);
        }
    }

    public void fou() {
        this.fou.kq(this);
        this.csi.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.csi.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (csi.this.mxq()) {
                    TextView textView = csi.this.mxq;
                    if (textView == null || textView.getVisibility() != 0) {
                        csi csiVar = csi.this;
                        csiVar.rs.kq(csiVar, view);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.bob.kq.InterfaceC0055kq
    public long getVideoProgress() {
        if (this.yyl <= 0) {
            uml umlVar = this.ou;
            if (umlVar != null && umlVar.job() != null) {
                this.yyl = (long) (this.ou.job().rhi() * 1000.0d);
            }
            com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.zfx;
            if (bobVar != null) {
                this.yyl = bobVar.dgq();
            }
        }
        return this.yyl;
    }

    public void gm() {
        try {
            bss.kq(this.nn, 8);
            bss.kq((View) this.ubx, 8);
            bss.kq(this.vvw, 8);
            bss.kq((View) this.wki, 8);
            bss.kq((View) this.suf, 8);
            bss.kq((View) this.nze, 8);
            bss.kq((View) this.mxq, 8);
        } catch (Exception unused) {
        }
    }

    public boolean jhe() {
        return this.jhe;
    }

    public void kq(int i) {
    }

    public boolean mq() {
        return this.mq;
    }

    public boolean mxq() {
        return this.rs != null;
    }

    public boolean nb() {
        return (this.nb & 4) != 4 || this.mq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.fax.oq
    public boolean nn() {
        return false;
    }

    public void nze() {
        fax faxVar = this.ibd;
        if (faxVar != null) {
            faxVar.kq(false);
        }
    }

    public void oq(@Nullable ViewGroup viewGroup) {
    }

    public void rhi() {
    }

    public void rjo() {
        uml umlVar;
        bss.rhi(this.rhi);
        bss.rhi(this.rjo);
        if (this.syt != null && (umlVar = this.ou) != null && umlVar.job() != null && this.ou.job().nn() != null) {
            bss.rhi(this.syt);
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.ou.job().nn(), this.ou.job().bob(), this.ou.job().oq(), this.syt, this.ou);
        }
        if (this.csi.getVisibility() == 0) {
            bss.kq((View) this.csi, 8);
        }
    }

    public void sns() {
        bss.rhi(this.rhi);
        bss.rhi(this.rjo);
        if (this.csi.getVisibility() == 0) {
            bss.kq((View) this.csi, 8);
        }
    }

    public void suf() {
        if (this.rs == null || this.ibd != null) {
            return;
        }
        System.currentTimeMillis();
        fax faxVar = new fax();
        this.ibd = faxVar;
        faxVar.kq(this.ebt, this.bob);
        this.ibd.kq(this.rs, this);
        System.currentTimeMillis();
    }

    public void syt() {
        bss.csi(this.rhi);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.fax.oq
    public void ubx() {
        kq(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.gm.kq
    public boolean uml() {
        fax faxVar = this.ibd;
        return faxVar != null && faxVar.kq();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    public void vvw() {
        String str;
        int i;
        String str2;
        int i2;
        com.bytedance.sdk.openadsdk.fax.kq.kq.bob bobVar;
        com.bytedance.sdk.openadsdk.fax.kq.kq.bob bobVar2;
        com.bytedance.sdk.openadsdk.core.bob.kq kqVar;
        String str3 = this.ha ? "embeded_ad" : "embeded_ad_landingpage";
        if (this.ou.aa()) {
            str2 = "rewarded_video";
            i2 = 7;
        } else {
            if (!this.ou.bxi()) {
                if (this.ou.wiy()) {
                    str2 = "banner_ad";
                    i2 = 2;
                } else {
                    str = str3;
                    i = 1;
                }
                if (this.ou.wqw() == 4) {
                    this.fgm = com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(this.ebt, str);
                }
                com.bytedance.sdk.openadsdk.core.bob.kq kqVar2 = new com.bytedance.sdk.openadsdk.core.bob.kq(this.ebt, this.ou, str, i);
                this.ktb = kqVar2;
                kqVar2.kq(this);
                this.ktb.oq(true);
                if (this.ha) {
                    this.ktb.kq(true);
                } else {
                    this.ktb.kq(false);
                    this.ktb.bob(true);
                }
                this.ktb.kq(this.zfx);
                this.ktb.csi(true);
                this.ktb.kq(new com.bytedance.sdk.openadsdk.core.bob.oq.kq() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.csi.1
                    @Override // com.bytedance.sdk.openadsdk.core.bob.oq.kq
                    public void kq(View view, int i3) {
                        if (csi.this.nz != null) {
                            csi.this.nz.kq(view, i3);
                        }
                    }
                });
                bobVar = this.fgm;
                if (bobVar != null && (kqVar = this.ktb) != null) {
                    kqVar.kq(bobVar);
                }
                if (ou()) {
                    com.bytedance.sdk.openadsdk.core.bob.kq kqVar3 = new com.bytedance.sdk.openadsdk.core.bob.kq(this.ebt, this.ou, str, i) { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.csi.2
                        @Override // com.bytedance.sdk.openadsdk.core.bob.kq
                        public boolean bob() {
                            View view = csi.this.nn;
                            if (view != null && view.getVisibility() == 0) {
                                return true;
                            }
                            View view2 = csi.this.vvw;
                            if (view2 != null && view2.getVisibility() == 0) {
                                return true;
                            }
                            com.bytedance.sdk.openadsdk.core.widget.kq kqVar4 = csi.this.wki;
                            if (kqVar4 != null && kqVar4.getVisibility() == 0) {
                                return true;
                            }
                            TextView textView = csi.this.suf;
                            return textView != null && textView.getVisibility() == 0;
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.bob.kq
                        public boolean oq() {
                            fax faxVar = csi.this.ibd;
                            boolean zKq = faxVar != null ? faxVar.kq() : false;
                            csi.this.csi.getVisibility();
                            return zKq || csi.this.csi.getVisibility() == 0;
                        }
                    };
                    this.wf = kqVar3;
                    kqVar3.kq(new com.bytedance.sdk.openadsdk.core.bob.oq.kq() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.csi.3
                        @Override // com.bytedance.sdk.openadsdk.core.bob.oq.kq
                        public void kq(View view, int i3) {
                            if (csi.this.nz != null) {
                                csi.this.nz.kq(view, i3);
                            }
                        }
                    });
                    this.wf.oq(true);
                    this.wf.kq(this.ha);
                    this.wf.kq(this.zfx);
                    this.wf.csi(true);
                    bobVar2 = this.fgm;
                    if (bobVar2 != null) {
                        this.wf.kq(bobVar2);
                    }
                    this.wf.kq(this);
                }
            }
            str2 = "fullscreen_interstitial_ad";
            i2 = 5;
        }
        str = str2;
        i = i2;
        if (this.ou.wqw() == 4) {
            this.fgm = com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(this.ebt, str);
        }
        com.bytedance.sdk.openadsdk.core.bob.kq kqVar4 = new com.bytedance.sdk.openadsdk.core.bob.kq(this.ebt, this.ou, str, i);
        this.ktb = kqVar4;
        kqVar4.kq(this);
        this.ktb.oq(true);
        if (this.ha) {
            this.ktb.kq(true);
        } else {
            this.ktb.kq(false);
            this.ktb.bob(true);
        }
        this.ktb.kq(this.zfx);
        this.ktb.csi(true);
        this.ktb.kq(new com.bytedance.sdk.openadsdk.core.bob.oq.kq() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.csi.1
            @Override // com.bytedance.sdk.openadsdk.core.bob.oq.kq
            public void kq(View view, int i3) {
                if (csi.this.nz != null) {
                    csi.this.nz.kq(view, i3);
                }
            }
        });
        bobVar = this.fgm;
        if (bobVar != null) {
            kqVar.kq(bobVar);
        }
        if (ou()) {
            com.bytedance.sdk.openadsdk.core.bob.kq kqVar5 = new com.bytedance.sdk.openadsdk.core.bob.kq(this.ebt, this.ou, str, i) { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.csi.2
                @Override // com.bytedance.sdk.openadsdk.core.bob.kq
                public boolean bob() {
                    View view = csi.this.nn;
                    if (view != null && view.getVisibility() == 0) {
                        return true;
                    }
                    View view2 = csi.this.vvw;
                    if (view2 != null && view2.getVisibility() == 0) {
                        return true;
                    }
                    com.bytedance.sdk.openadsdk.core.widget.kq kqVar6 = csi.this.wki;
                    if (kqVar6 != null && kqVar6.getVisibility() == 0) {
                        return true;
                    }
                    TextView textView = csi.this.suf;
                    return textView != null && textView.getVisibility() == 0;
                }

                @Override // com.bytedance.sdk.openadsdk.core.bob.kq
                public boolean oq() {
                    fax faxVar = csi.this.ibd;
                    boolean zKq = faxVar != null ? faxVar.kq() : false;
                    csi.this.csi.getVisibility();
                    return zKq || csi.this.csi.getVisibility() == 0;
                }
            };
            this.wf = kqVar5;
            kqVar5.kq(new com.bytedance.sdk.openadsdk.core.bob.oq.kq() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.csi.3
                @Override // com.bytedance.sdk.openadsdk.core.bob.oq.kq
                public void kq(View view, int i3) {
                    if (csi.this.nz != null) {
                        csi.this.nz.kq(view, i3);
                    }
                }
            });
            this.wf.oq(true);
            this.wf.kq(this.ha);
            this.wf.kq(this.zfx);
            this.wf.csi(true);
            bobVar2 = this.fgm;
            if (bobVar2 != null) {
                this.wf.kq(bobVar2);
            }
            this.wf.kq(this);
        }
    }

    @TargetApi(14)
    public void wcx() {
        bss.kq((View) this.bob, 0);
        com.bykv.vk.openvk.kq.kq.kq.rhi.oq oqVar = this.fou;
        if (oqVar != null) {
            bss.kq(oqVar.getView(), 0);
        }
    }

    public com.bykv.vk.openvk.kq.kq.kq.rhi.oq wki() {
        return this.fou;
    }

    private int csi(int i) {
        if (this.gm <= 0 || this.fax <= 0) {
            return 0;
        }
        int iOq = bss.oq(this.ebt, 228.0f);
        int iOq2 = bss.oq(this.ebt, 160.0f);
        int i2 = (int) (this.fax * ((i * 1.0f) / this.gm));
        if (i2 > iOq) {
            return iOq;
        }
        return i2 < iOq2 ? iOq2 : i2;
    }

    private void rhi(int i) {
        bss.kq(this.vvw, i);
    }

    public void bob(int i) {
        bss.kq((View) this.bob, 0);
        com.bykv.vk.openvk.kq.kq.kq.rhi.oq oqVar = this.fou;
        if (oqVar != null) {
            oqVar.setVisibility(i);
        }
    }

    public void kq(long j) {
    }

    public void oq(boolean z2) {
    }

    public void fou(boolean z2) {
        this.ha = z2;
        if (z2) {
            com.bytedance.sdk.openadsdk.core.bob.kq kqVar = this.ktb;
            if (kqVar != null) {
                kqVar.kq(true);
            }
            com.bytedance.sdk.openadsdk.core.bob.kq kqVar2 = this.wf;
            if (kqVar2 != null) {
                kqVar2.kq(true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.bob.kq kqVar3 = this.ktb;
        if (kqVar3 != null) {
            kqVar3.kq(false);
        }
        com.bytedance.sdk.openadsdk.core.bob.kq kqVar4 = this.wf;
        if (kqVar4 != null) {
            kqVar4.kq(false);
        }
    }

    public void kq(long j, long j2) {
    }

    public boolean oq(int i) {
        return false;
    }

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
    }

    public void oq(boolean z2, boolean z3) {
        ImageView imageView = this.csi;
        if (imageView != null) {
            if (z2) {
                imageView.setImageDrawable(ubx.kq(this.ebt, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageDrawable(ubx.kq(this.ebt, "tt_stop_movebar_textpage"));
            }
        }
    }

    public void bob(int i, int i2) {
        this.gm = i;
        this.fax = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.gm.kq
    public void kq(View view, boolean z2) {
    }

    public void kq(@Nullable ViewGroup viewGroup) {
    }

    public void bob(@Nullable ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.bob.getParent() == null) {
            viewGroup.addView(this.bob);
        }
        fou(0);
    }

    public void kq(String str) {
    }

    public void oq(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.bob.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (i == -1 || i == -2 || i > 0) {
            layoutParams.width = i;
        }
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.height = i2;
        }
        this.bob.setLayoutParams(layoutParams);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.oq
    public View bob() {
        return this.bob;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.oq
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void kq(uml umlVar, WeakReference weakReference, boolean z2) {
        kq2(umlVar, (WeakReference<Context>) weakReference, z2);
    }

    public void kq(rhi.kq kqVar) {
        this.nz = kqVar;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.oq
    public void oq() {
        bss.csi(this.rhi);
        bss.csi(this.rjo);
        ImageView imageView = this.syt;
        if (imageView != null) {
            bss.csi(imageView);
        }
    }

    public void fou(int i) {
        this.uml = i;
        bss.kq((View) this.bob, i);
    }

    public void kq(PAGNativeAd pAGNativeAd) {
        com.bytedance.sdk.openadsdk.core.bob.kq kqVar = this.ktb;
        if (kqVar != null) {
            kqVar.kq(pAGNativeAd);
        }
        com.bytedance.sdk.openadsdk.core.bob.kq kqVar2 = this.wf;
        if (kqVar2 != null) {
            kqVar2.kq(pAGNativeAd);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.rhi.kq
    public void oq(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.fou.getHolder()) {
            return;
        }
        this.jhe = false;
        if (mxq()) {
            this.rs.oq(this, surfaceHolder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.ViewGroup, android.widget.RelativeLayout] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View, com.bykv.vk.openvk.kq.kq.kq.rhi.oq] */
    public void kq(Context context, View view) {
        ?? bobVar;
        System.currentTimeMillis();
        uml umlVar = this.ou;
        if ((umlVar == null || ((!umlVar.iad() && !this.ou.wiy()) || com.bytedance.sdk.openadsdk.core.settings.ubx.bob().jwr())) && view != null) {
            view.setKeepScreenOn(true);
        }
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar2 = this.zfx;
        if (bobVar2 != null && bobVar2.nze()) {
            bobVar = new com.bykv.vk.openvk.kq.kq.kq.rhi.fou(this.ebt);
        } else {
            bobVar = new com.bykv.vk.openvk.kq.kq.kq.rhi.bob(this.ebt);
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(bobVar, 0, layoutParams);
        }
        bss.kq((View) bobVar, 8);
        this.fou = bobVar;
        this.csi = (ImageView) view.findViewById(mxq.fsp);
        this.rhi = view.findViewById(mxq.aed);
        this.rjo = view.findViewById(mxq.job);
        this.syt = (ImageView) view.findViewById(mxq.ju);
        this.dgq = view.findViewById(mxq.kfr);
        System.currentTimeMillis();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.rhi.kq
    public void oq(SurfaceTexture surfaceTexture) {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.zfx;
        if (bobVar != null) {
            bobVar.kq(surfaceTexture);
        }
    }

    public csi(Context context, ViewGroup viewGroup, boolean z2, int i, uml umlVar, com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar) {
        this(context, viewGroup, z2, i, umlVar, bobVar, true);
    }

    public void kq(View view, Context context) {
        View view2;
        if (view == null || context == null || (view2 = this.dgq) == null || view2.getParent() == null || this.nn != null) {
            return;
        }
        this.nn = this.dgq;
        this.ubx = (ImageView) view.findViewById(mxq.yo);
        this.vvw = view.findViewById(mxq.vt);
        this.wki = (com.bytedance.sdk.openadsdk.core.widget.kq) view.findViewById(mxq.tvh);
        this.suf = (TextView) view.findViewById(mxq.wbn);
        this.nze = (TextView) view.findViewById(mxq.syw);
        this.mxq = (TextView) view.findViewById(mxq.ls);
    }

    public boolean kq(int i, com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVar, boolean z2) {
        fax faxVar = this.ibd;
        return faxVar == null || faxVar.kq(i, oqVar, z2);
    }

    public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.kq kqVar) {
        if (kqVar instanceof kq) {
            this.rs = (kq) kqVar;
            suf();
        }
    }

    public void kq(int i, int i2) {
        if (i == -1) {
            i = bss.bob(this.ebt);
        }
        if (i <= 0) {
            return;
        }
        this.sns = i;
        if (!mq() && !nn() && (this.nb & 8) != 8) {
            this.wcx = csi(i);
        } else {
            this.wcx = i2;
        }
        oq(this.sns, this.wcx);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.oq
    public void kq() {
        kq(false, this.mq);
        gm();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.oq
    public void kq(boolean z2) {
        this.xn = z2;
    }

    /* JADX WARN: Code duplicated, block: B:92:0x0218  */
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: kq, reason: avoid collision after fix types in other method */
    public void kq2(final uml umlVar, WeakReference<Context> weakReference, boolean z2) {
        String strBe;
        uml umlVar2;
        uml umlVar3;
        if (umlVar == null) {
            return;
        }
        kq(false, this.mq);
        kq(this.bob, sns.kq());
        View view = this.nn;
        if (view != null) {
            bss.kq(view, 0);
        }
        ImageView imageView = this.ubx;
        if (imageView != null) {
            bss.kq((View) imageView, 0);
        }
        bss.kq(this.vvw, 0);
        if (this.ubx != null && (umlVar3 = this.ou) != null && umlVar3.job() != null && this.ou.job().nn() != null) {
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.ou.job().nn(), this.ou.job().bob(), this.ou.job().oq(), this.ubx, umlVar);
        }
        if (!TextUtils.isEmpty(umlVar.fsp())) {
            strBe = umlVar.fsp();
        } else if (!TextUtils.isEmpty(umlVar.gg())) {
            strBe = umlVar.gg();
        } else if (!TextUtils.isEmpty(umlVar.be())) {
            strBe = umlVar.be();
        } else {
            strBe = "";
        }
        if (this.wki != null && (umlVar2 = this.ou) != null && umlVar2.qvq() != null && this.ou.qvq().kq() != null) {
            bss.kq((View) this.wki, 0);
            bss.kq((View) this.suf, 4);
            uml umlVar4 = this.ou;
            if (umlVar4 != null && umlVar4.bns()) {
                com.bytedance.sdk.openadsdk.nn.fou.kq(this.ou.qvq()).bob(1).kq(new com.bytedance.sdk.openadsdk.nn.oq(umlVar, this.ou.qvq().kq(), new com.bytedance.sdk.component.csi.mxq() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.csi.5
                    @Override // com.bytedance.sdk.component.csi.mxq
                    public void kq(com.bytedance.sdk.component.csi.ubx ubxVar) {
                        Object objOq = ubxVar.oq();
                        if (objOq != null) {
                            if (objOq instanceof Bitmap) {
                                com.bytedance.sdk.openadsdk.core.widget.kq kqVar = csi.this.wki;
                                if (kqVar != null) {
                                    kqVar.setImageBitmap((Bitmap) objOq);
                                }
                            } else if ((objOq instanceof Drawable) && csi.this.wki != null) {
                                if (Build.VERSION.SDK_INT >= 28 && a.a(objOq)) {
                                    b.a(objOq).start();
                                }
                                csi.this.wki.setImageDrawable((Drawable) objOq);
                            }
                            com.bytedance.sdk.openadsdk.fou.bob.oq(csi.this.ou, csi.this.ou != null ? wol.bob(umlVar.ain()) : null, "load_vast_icon_success", (JSONObject) null);
                        }
                    }

                    @Override // com.bytedance.sdk.component.csi.mxq
                    public void kq(int i, String str, @Nullable Throwable th) {
                        csi.this.kq(i, str, umlVar);
                    }
                }));
                if (this.ou.hw() != null && this.ou.hw().oq() != null) {
                    this.ou.hw().oq().oq(0L);
                }
            } else {
                com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.ou.qvq(), this.wki, umlVar);
            }
            uml umlVar5 = this.ou;
            if (umlVar5 != null && umlVar5.bns()) {
                try {
                    this.wki.setTag(570425345, "VAST_ICON");
                } catch (Throwable unused) {
                }
            }
            uml umlVar6 = this.ou;
            if (umlVar6 != null && umlVar6.hw() != null && this.ou.hw().oq() != null) {
                final com.bytedance.sdk.openadsdk.core.vvw.oq oqVarOq = this.ou.hw().oq();
                com.bytedance.sdk.openadsdk.core.widget.kq kqVar = this.wki;
                if (kqVar != null) {
                    kqVar.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.csi.6
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.openadsdk.core.vvw.oq oqVar;
                            com.bytedance.sdk.openadsdk.core.widget.kq kqVar2 = csi.this.wki;
                            if (kqVar2 == null || !kqVar2.isShown() || (oqVar = oqVarOq) == null) {
                                return;
                            }
                            oqVar.oq(csi.this.getVideoProgress());
                        }
                    });
                }
            }
            if (ou()) {
                this.wki.setOnClickListener(this.wf);
                this.wki.setOnTouchListener(this.wf);
            } else {
                this.wki.setOnClickListener(this.ktb);
                this.wki.setOnTouchListener(this.ktb);
            }
        } else if (!TextUtils.isEmpty(strBe)) {
            bss.kq((View) this.wki, 4);
            bss.kq((View) this.suf, 0);
            TextView textView = this.suf;
            if (textView != null) {
                textView.setText(strBe.substring(0, 1));
                if (ou()) {
                    this.suf.setOnClickListener(this.wf);
                    this.suf.setOnTouchListener(this.wf);
                } else {
                    this.suf.setOnClickListener(this.ktb);
                    this.suf.setOnTouchListener(this.ktb);
                }
            }
        }
        if (this.nze != null && !TextUtils.isEmpty(strBe)) {
            this.nze.setText(strBe);
            this.nze.setTag(570425345, "VAST_TITLE");
        }
        bss.kq((View) this.nze, 0);
        bss.kq((View) this.mxq, 0);
        String strJqv = umlVar.jqv();
        if (TextUtils.isEmpty(strJqv)) {
            int iWqw = umlVar.wqw();
            if (iWqw == 2 || iWqw == 3) {
                strJqv = com.bytedance.sdk.component.utils.uml.kq(this.ebt, "tt_video_mobile_go_detail");
            } else if (iWqw == 4) {
                strJqv = com.bytedance.sdk.component.utils.uml.kq(this.ebt, "tt_video_download_apk");
            } else if (iWqw == 5) {
                strJqv = com.bytedance.sdk.component.utils.uml.kq(this.ebt, "tt_video_dial_phone");
            } else if (iWqw != 8) {
                strJqv = com.bytedance.sdk.component.utils.uml.kq(this.ebt, "tt_video_mobile_go_detail");
            } else {
                strJqv = com.bytedance.sdk.component.utils.uml.kq(this.ebt, "tt_video_mobile_go_detail");
            }
        }
        TextView textView2 = this.mxq;
        if (textView2 != null) {
            textView2.setText(strJqv);
            this.mxq.setOnClickListener(this.ktb);
            this.mxq.setOnTouchListener(this.ktb);
        }
        if (this.xn) {
            return;
        }
        rhi(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(final int i, final String str, final uml umlVar) {
        com.bytedance.sdk.openadsdk.fou.bob.kq(new syt("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.csi.7
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i);
                    jSONObject.put("description", i + CertificateUtil.DELIMITER + str);
                    jSONObject.put("url", csi.this.ou.qvq().kq());
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.fou.bob.oq(csi.this.ou, csi.this.ou != null ? wol.bob(umlVar.ain()) : null, "load_vast_icon_fail", jSONObject);
            }
        });
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.rhi.kq
    public void kq(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.fou.getHolder()) {
            return;
        }
        this.jhe = true;
        if (mxq()) {
            this.rs.kq(this, surfaceHolder);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.rhi.kq
    public void kq(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder != this.fou.getHolder()) {
            return;
        }
        mxq();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.rhi.kq
    public void kq(SurfaceTexture surfaceTexture, int i, int i2) {
        this.jhe = true;
        if (mxq()) {
            this.rs.kq(this, surfaceTexture);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.rhi.kq
    public boolean kq(SurfaceTexture surfaceTexture) {
        this.jhe = false;
        if (!mxq()) {
            return true;
        }
        this.rs.oq(this, surfaceTexture);
        return true;
    }

    public void kq(boolean z2, boolean z3, boolean z4) {
        bss.kq((View) this.csi, (!z2 || this.rhi.getVisibility() == 0) ? 8 : 0);
    }

    public void kq(boolean z2, boolean z3) {
        bss.kq((View) this.csi, 8);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.oq
    public void kq(Drawable drawable) {
        ViewGroup viewGroup = this.bob;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }
}
