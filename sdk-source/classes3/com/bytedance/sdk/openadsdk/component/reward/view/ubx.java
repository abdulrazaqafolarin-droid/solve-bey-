package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.kq.suf;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.nze;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.mxq;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ubx {
    protected final com.bytedance.sdk.openadsdk.component.reward.kq.kq bob;
    ImageView csi;
    PAGLogoView dgq;
    private int fax;
    final uml fou;
    private final String gm;
    private fou jhe;
    private boolean mq;
    com.bytedance.sdk.openadsdk.core.rhi.rhi mxq;
    ImageView nn;
    public fax nze;
    final Activity oq;
    FrameLayout rhi;
    View rjo;
    View syt;
    RelativeLayout ubx;

    @Nullable
    private com.bytedance.sdk.openadsdk.core.widget.ubx uml;
    suf vvw;
    private final boolean wcx;
    int kq = 3;
    protected int wki = 0;
    protected final AtomicBoolean suf = new AtomicBoolean(false);
    Runnable sns = new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ubx.2
        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView;
            try {
                uml umlVar = ubx.this.fou;
                if ((umlVar == null || !umlVar.wk()) && (imageView = ubx.this.csi) != null) {
                    int[] iArr = new int[2];
                    imageView.getLocationOnScreen(iArr);
                    ubx.this.bob.ktb.kq(iArr[0]);
                }
            } catch (Exception unused) {
            }
        }
    };

    public ubx(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        this.bob = kqVar;
        this.oq = kqVar.yyl;
        this.fou = kqVar.oq;
        this.gm = kqVar.csi;
        this.wcx = kqVar.fou;
    }

    private void wcx() {
        RelativeLayout relativeLayout;
        fou fouVar = (fou) this.bob.nz.findViewById(mxq.suf);
        this.jhe = fouVar;
        fouVar.kq(this.bob);
        com.bytedance.sdk.openadsdk.core.widget.ubx ubxVar = (com.bytedance.sdk.openadsdk.core.widget.ubx) this.bob.nz.findViewById(mxq.pw);
        this.uml = ubxVar;
        if (ubxVar != null) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.bob;
            ubxVar.kq(kqVar.oq, kqVar.csi, null);
        }
        this.dgq = (PAGLogoView) this.bob.nz.findViewById(520093757);
        this.nn = (ImageView) this.bob.nz.findViewById(mxq.ne);
        this.csi = (ImageView) this.bob.nz.findViewById(520093708);
        this.rhi = (FrameLayout) this.bob.nz.findViewById(mxq.wki);
        this.rjo = this.bob.nz.findViewById(mxq.wcx);
        this.syt = this.bob.nz.findViewById(mxq.vd);
        this.ubx = (RelativeLayout) this.bob.nz.findViewById(mxq.xo);
        suf sufVar = this.vvw;
        if (sufVar == null || sufVar.fou() == null || (relativeLayout = this.ubx) == null) {
            return;
        }
        relativeLayout.addView(this.vvw.fou(), new LinearLayout.LayoutParams(-1, -1));
        this.vvw.oq();
    }

    public void bob() {
        this.rhi.removeAllViews();
    }

    public void csi() {
        int iUl = this.fou.ul();
        this.kq = iUl;
        if (iUl == -200) {
            this.kq = sns.fou().nze(String.valueOf(this.fou.tt()));
        }
        if (this.kq != -1 || kq()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.bob.xk;
        if ((oqVar instanceof com.bytedance.sdk.openadsdk.component.reward.oq.fou) || (oqVar instanceof com.bytedance.sdk.openadsdk.component.reward.oq.bob)) {
            return;
        }
        oq(0);
    }

    public boolean dgq() {
        ImageView imageView = this.csi;
        return imageView != null && imageView.getVisibility() == 0;
    }

    public void fou() {
        if (this.bob.oq.mv() && ha.bob(this.bob.oq)) {
            return;
        }
        bss.kq((View) this.rhi, 8);
        bss.kq((View) this.uml, 8);
        bss.kq(this.rjo, 8);
        bss.kq(this.syt, 8);
        oq(8);
        bss.kq((View) this.csi, 8);
        bss.kq((View) this.dgq, 8);
        bss.kq((View) this.ubx, 8);
        bss.kq((View) this.nn, 8);
    }

    public boolean kq() {
        return true;
    }

    public void mxq() {
        fax faxVar = this.nze;
        if (faxVar != null) {
            faxVar.syt();
        }
    }

    public View nn() {
        return this.csi;
    }

    public void nze() {
        fax faxVar = this.nze;
        if (faxVar != null) {
            faxVar.rjo();
        }
    }

    public void oq() {
        if (this.mq) {
            return;
        }
        this.mq = true;
        this.fax = this.bob.oxe;
        if (kq()) {
            suf sufVar = new suf(this.bob);
            this.vvw = sufVar;
            sufVar.kq();
        }
        wcx();
        Activity activity = this.oq;
        uml umlVar = this.fou;
        String str = this.gm;
        FrameLayout frameLayout = this.rhi;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.bob;
        fax faxVar = new fax(activity, umlVar, str, frameLayout, kqVar.wol, kqVar.nz);
        this.nze = faxVar;
        faxVar.kq();
    }

    public FrameLayout rhi() {
        return this.rhi;
    }

    public void rjo() {
        if (this.nn.getVisibility() == 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.nn.getLayoutParams();
            marginLayoutParams.setMargins(0, 0, 11, 16);
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(11);
            this.nn.setLayoutParams(marginLayoutParams);
        }
    }

    public void sns() {
        com.bytedance.sdk.openadsdk.core.bob.csi csiVarCsi = this.bob.ebt.csi();
        View view = this.jhe;
        if (view == null) {
            view = this.bob.nz;
        }
        csiVarCsi.onClick(view);
    }

    public void suf() {
        fax faxVar = this.nze;
        if (faxVar != null) {
            faxVar.rhi();
        }
        ImageView imageView = this.csi;
        if (imageView != null) {
            imageView.removeCallbacks(this.sns);
        }
    }

    public void syt() {
        fou fouVar = this.jhe;
        if (fouVar == null) {
            return;
        }
        fouVar.kq();
    }

    public View ubx() {
        return this.jhe;
    }

    public void vvw() {
        try {
            suf sufVar = this.vvw;
            if (sufVar != null) {
                sufVar.bob();
            }
            RelativeLayout relativeLayout = this.ubx;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
        } catch (Throwable unused) {
            RelativeLayout relativeLayout2 = this.ubx;
            if (relativeLayout2 != null) {
                relativeLayout2.setAlpha(0.0f);
            }
        }
    }

    public void wki() {
        try {
            Activity activity = this.bob.yyl;
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(activity, com.bytedance.sdk.component.utils.uml.dgq(activity, "tt_fade_out"));
            if (animationLoadAnimation == null) {
                this.bob.xn.vvw();
            } else {
                animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ubx.3
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        ubx.this.bob.xn.vvw();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                this.bob.xn.kq(animationLoadAnimation);
            }
        } catch (Throwable unused) {
            this.bob.xn.vvw();
        }
    }

    public void bob(int i) {
        uml umlVar = this.fou;
        if (umlVar != null && umlVar.mv() && ha.bob(this.fou)) {
            bss.kq((View) this.uml, i);
        }
    }

    public void rhi(int i) {
        bss.kq((View) this.csi, i);
    }

    public void kq(boolean z2) {
        bss.kq((View) this.dgq, ha.bob(this.fou) ? 8 : 0);
        bss.kq((View) this.nn, (this.fou.bns() && this.fou.uml()) ? 0 : 8);
        oq(z2);
        if (this.wcx) {
            csi();
        }
    }

    public void csi(int i) {
        int i2 = this.kq;
        if (i2 == -1 || i != i2 || this.suf.get()) {
            return;
        }
        oq(0);
        this.suf.set(true);
        syt();
    }

    public void kq(int i) {
        if (this.mxq == null) {
            this.mxq = new com.bytedance.sdk.openadsdk.core.rhi.rhi(this.bob.yyl);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(120, 120);
            layoutParams.gravity = 17;
            this.mxq.setLayoutParams(layoutParams);
            this.mxq.setIndeterminateDrawable(com.bytedance.sdk.openadsdk.utils.ubx.kq(this.bob.yyl, "tt_video_loading_progress_bar"));
            this.bob.xn.rhi().addView(this.mxq);
        }
        this.mxq.setVisibility(i);
    }

    public void oq(boolean z2) {
        ImageView imageView;
        int iKq;
        if (this.fax != 1 && (imageView = this.csi) != null && z2) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (iKq = kq("navigation_bar_height")) > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (iKq > marginLayoutParams.rightMargin) {
                    marginLayoutParams.rightMargin = iKq;
                }
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.bob.xk;
        if ((oqVar instanceof com.bytedance.sdk.openadsdk.component.reward.oq.fou) || (oqVar instanceof com.bytedance.sdk.openadsdk.component.reward.oq.bob)) {
            return;
        }
        oq(0);
    }

    public void fou(int i) {
        bss.kq((View) this.dgq, i);
    }

    public void kq(int i, int i2) {
        FrameLayout frameLayout;
        if (this.fou.vd() == 1 && (frameLayout = this.rhi) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            int iBob = bss.bob((Context) this.oq);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.rhi.getLayoutParams();
            layoutParams.width = iBob;
            int i3 = (iBob * 9) / 16;
            layoutParams.height = i3;
            this.rhi.setLayoutParams(layoutParams);
            this.wki = (bss.csi(this.oq) - i3) / 2;
        }
    }

    public void oq(int i) {
        uml umlVar = this.fou;
        if (umlVar != null && umlVar.bns() && nze.kq(this.fou)) {
            bss.kq((View) this.jhe, 8);
        } else {
            bss.kq((View) this.jhe, i);
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.core.bob.bob bobVar, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        View view;
        View view2;
        uml umlVar;
        if (this.rhi != null && (umlVar = this.fou) != null && umlVar.evn() != null) {
            if (this.fou.evn().rhi && !fax.oq(this.fou)) {
                kq((View.OnClickListener) bobVar);
                kq(bobVar);
            } else {
                kq(onClickListener);
            }
        }
        uml umlVar2 = this.fou;
        if (umlVar2 != null && umlVar2.vd() == 1) {
            if (this.fou.evn() != null && (view2 = this.rjo) != null) {
                bss.kq(view2, 0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.rjo.getLayoutParams();
                layoutParams.height = this.wki;
                this.rjo.setLayoutParams(layoutParams);
                if (this.fou.evn().oq) {
                    this.rjo.setOnClickListener(bobVar);
                    this.rjo.setOnTouchListener(onTouchListener);
                } else {
                    this.rjo.setOnClickListener(onClickListener);
                }
            }
            if (this.fou.evn() != null && (view = this.syt) != null) {
                bss.kq(view, 0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.syt.getLayoutParams();
                layoutParams2.height = this.wki;
                this.syt.setLayoutParams(layoutParams2);
                if (this.fou.evn().fou) {
                    this.syt.setOnClickListener(bobVar);
                    this.syt.setOnTouchListener(onTouchListener);
                } else {
                    this.syt.setOnClickListener(onClickListener);
                }
            }
        }
        PAGLogoView pAGLogoView = this.dgq;
        if (pAGLogoView != null) {
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ubx.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    try {
                        ubx ubxVar = ubx.this;
                        TTWebsiteActivity.kq(ubxVar.oq, ubxVar.fou, ubxVar.gm);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.fax.bob("TTAD.RFullVideoLayout", th.getMessage());
                    }
                }
            });
        }
        ImageView imageView = this.nn;
        if (imageView != null) {
            imageView.setClickable(true);
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq((int) bss.kq(sns.kq(), 14.0f, true), this.nn, this.bob.oq);
        }
    }

    private int kq(String str) {
        Resources resources = this.oq.getResources();
        if (resources != null) {
            return resources.getDimensionPixelSize(resources.getIdentifier(str, "dimen", "android"));
        }
        return 0;
    }

    public void kq(View.OnClickListener onClickListener) {
        bss.kq(this.rhi, onClickListener, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    private void kq(com.bytedance.sdk.openadsdk.core.bob.bob bobVar) {
        bss.kq((View) this.rhi, (View.OnTouchListener) bobVar, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    public void kq(float f) {
        bss.kq(this.csi, f);
    }

    public void kq(Animation animation) {
        RelativeLayout relativeLayout = this.ubx;
        if (relativeLayout != null) {
            relativeLayout.startAnimation(animation);
        }
    }

    public void kq(int i, com.bytedance.sdk.component.adexpress.oq.suf sufVar) {
        fax faxVar = this.nze;
        if (faxVar != null) {
            faxVar.kq(i, sufVar);
        }
    }
}
