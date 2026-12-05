package com.bytedance.sdk.openadsdk.component;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.drawable.a;
import com.bumptech.glide.load.resource.drawable.b;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdTransActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.model.wcx;
import com.bytedance.sdk.openadsdk.core.rhi.syt;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.mxq;
import com.bytedance.sdk.openadsdk.core.widget.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    protected final boolean bob;
    protected final com.bytedance.sdk.openadsdk.component.kq csi;
    protected View dgq;
    private com.bytedance.sdk.openadsdk.core.rhi.fou ebt;
    private syt fax;
    protected final FrameLayout fou;
    private syt gm;
    private mxq ibd;
    private float jhe;
    protected final Activity kq;
    private float mq;
    private syt mxq;
    private com.bytedance.sdk.openadsdk.component.syt.bob nb;
    protected com.bytedance.sdk.openadsdk.core.rhi.fou nn;
    private PAGLogoView nze;
    protected final uml oq;
    private syt ou;
    protected final int rhi;
    protected int rjo;
    private View rs;
    private ImageView sns;
    private ImageView suf;
    protected FrameLayout syt;
    protected syt ubx;

    @NonNull
    private final com.bytedance.sdk.openadsdk.component.dgq.syt uml = new com.bytedance.sdk.openadsdk.component.dgq.syt();
    protected final com.bytedance.sdk.openadsdk.component.syt.kq vvw;
    private sns wcx;
    private RelativeLayout wki;

    public static class kq implements rhi.bob {
        WeakReference<Activity> kq;
        private final WeakReference<bob> oq;

        public kq(Activity activity, bob bobVar) {
            this.kq = new WeakReference<>(activity);
            this.oq = new WeakReference<>(bobVar);
        }

        @Override // com.bytedance.sdk.openadsdk.component.rhi.bob
        public void kq(Object obj) {
            bob bobVar;
            if (this.kq.get() == null || this.kq.get().isFinishing() || (bobVar = this.oq.get()) == null) {
                return;
            }
            bobVar.kq(obj);
        }
    }

    public static class oq implements com.bytedance.sdk.openadsdk.utils.sns.kq {
        private final WeakReference<bob> kq;

        public oq(bob bobVar) {
            this.kq = new WeakReference<>(bobVar);
        }

        @Override // com.bytedance.sdk.openadsdk.utils.sns.kq
        public void kq() {
        }

        @Override // com.bytedance.sdk.openadsdk.utils.sns.kq
        public void kq(com.bytedance.sdk.openadsdk.gm.kq.oq oqVar) {
            bob bobVar;
            if (!oqVar.csi() || (bobVar = this.kq.get()) == null) {
                return;
            }
            bobVar.kq(oqVar);
            if (oqVar.oq() != null) {
                bobVar.kq(oqVar.kq());
            }
        }
    }

    public bob(Activity activity, uml umlVar, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.kq kqVar, int i, boolean z2, com.bytedance.sdk.openadsdk.component.syt.kq kqVar2) {
        this.kq = activity;
        this.oq = umlVar;
        this.fou = frameLayout;
        this.rjo = i;
        this.bob = z2;
        this.csi = kqVar;
        this.rhi = umlVar.tt();
        this.vvw = kqVar2;
    }

    private void dgq() {
        if (this.gm != null) {
            if (this.oq.xo() != null && !TextUtils.isEmpty(this.oq.xo().oq())) {
                this.gm.setText(this.oq.xo().oq());
            } else if (TextUtils.isEmpty(this.oq.fsp())) {
                this.gm.setVisibility(8);
            } else {
                this.gm.setText(this.oq.fsp());
            }
        }
        if (this.fax != null) {
            if (TextUtils.isEmpty(this.oq.gg())) {
                this.fax.setVisibility(8);
            } else {
                this.fax.setText(this.oq.gg());
            }
        }
        if (this.wcx != null && this.oq.qvq() != null && !TextUtils.isEmpty(this.oq.qvq().kq())) {
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.oq.qvq().kq(), this.oq.qvq().oq(), this.oq.qvq().bob(), this.wcx, this.oq);
        }
        this.csi.bob();
    }

    private void nn() {
        wcx wcxVar = this.oq.kiq().get(0);
        com.bytedance.sdk.openadsdk.utils.sns.kq(new com.bytedance.sdk.openadsdk.gm.kq(wcxVar.kq(), wcxVar.rjo()), wcxVar.oq(), wcxVar.bob(), new oq(this), com.bytedance.sdk.openadsdk.component.rjo.kq.oq(TextUtils.isEmpty(wcxVar.rjo()) ? com.bytedance.sdk.component.utils.csi.kq(wcxVar.kq()) : wcxVar.rjo()).getParent(), 25);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008f  */
    private void syt() {
        boolean z2;
        this.uml.kq();
        this.mxq.setText(this.oq.jqv());
        if (this.oq.fgm()) {
            dgq();
            return;
        }
        if (this.bob) {
            oq(0);
            kq(8);
            if (kq(this.syt)) {
                this.csi.bob();
            } else {
                this.csi.fou();
            }
            rhi.kq(this.oq, new kq(this.kq, this), 25);
        } else {
            oq(8);
            kq(0);
            nn();
            this.csi.bob();
        }
        boolean z3 = true;
        if (this.ou == null) {
            z2 = false;
        } else {
            if (!TextUtils.isEmpty(this.oq.fsp())) {
                this.ou.setText(this.oq.fsp());
            } else if (this.oq.xo() != null) {
                this.ou.setText(this.oq.xo().oq());
            } else {
                z2 = false;
            }
            z2 = true;
        }
        if (this.ebt != null) {
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.oq.qvq(), this.ebt, this.oq);
        }
        mxq mxqVar = this.ibd;
        if (mxqVar != null) {
            bss.kq((TextView) null, mxqVar, this.oq);
            if (this.oq.xo() == null || this.oq.xo().fou() < 0.0d) {
                this.ibd.setVisibility(8);
                z3 = z2;
            }
        } else {
            z3 = z2;
        }
        View view = this.rs;
        if (view != null) {
            view.setVisibility(z3 ? 0 : 8);
        }
    }

    public void bob() {
        com.bytedance.sdk.openadsdk.component.syt.bob bobVar = this.nb;
        if (bobVar != null) {
            bobVar.vvw();
        }
    }

    public int fou() {
        return -1;
    }

    public JSONObject kq(JSONObject jSONObject) {
        return null;
    }

    public void oq() {
        Window window;
        if (this.oq.rn()) {
            this.csi.bob();
        } else {
            syt();
        }
        Activity activity = this.kq;
        if (!(activity instanceof TTAppOpenAdTransActivity) || (window = activity.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#1E1E1E")));
    }

    public void rhi() {
        View view = this.dgq;
        if (view == null || this.nn == null) {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.bob.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                com.bytedance.sdk.openadsdk.component.kq kqVar = bob.this.csi;
                if (kqVar != null) {
                    kqVar.oq(view2);
                }
            }
        });
        this.nn.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.bob.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                com.bytedance.sdk.openadsdk.component.kq kqVar = bob.this.csi;
                if (kqVar != null) {
                    kqVar.kq(view2);
                }
            }
        });
    }

    public com.bytedance.sdk.openadsdk.component.syt.bob rjo() {
        return this.nb;
    }

    public void kq(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.component.dgq.bob fouVar = new com.bytedance.sdk.openadsdk.component.dgq.fou(this.kq, this.oq);
        int iQip = this.oq.qip();
        if (iQip == 5) {
            fouVar = new com.bytedance.sdk.openadsdk.component.dgq.rhi(this.kq, this.oq);
        } else if (iQip == 4) {
            fouVar = new com.bytedance.sdk.openadsdk.component.dgq.csi(this.kq, this.oq);
        }
        this.wki = fouVar;
        viewGroup.addView(fouVar);
        this.sns = fouVar.getBackImage();
        this.syt = fouVar.getVideoContainer();
        this.suf = fouVar.getImageView();
        this.mxq = fouVar.getClickButton();
        this.nze = fouVar.getAdLogo();
        this.ou = fouVar.getAdTitleTextView();
        this.ebt = fouVar.getAdIconView();
        this.ibd = fouVar.getScoreBar();
        this.rs = fouVar.getOverlayLayout();
        if (this.oq.fgm()) {
            this.wcx = fouVar.getIconOnlyView();
            this.gm = fouVar.getTitle();
            this.fax = fouVar.getContent();
        }
        if (fouVar.getDspAdChoice() != null) {
            fouVar.getDspAdChoice().kq(14, this.oq);
        }
        if (!this.oq.rn()) {
            this.uml.kq(fouVar, this.oq, this.jhe, this.mq, this.bob);
        }
        this.dgq = fouVar.getTopDisLike();
        this.nn = fouVar.getTopSkip();
        this.ubx = fouVar.getTopCountDown();
        if (fouVar instanceof com.bytedance.sdk.openadsdk.component.dgq.csi) {
            ((com.bytedance.sdk.openadsdk.component.dgq.csi) fouVar).setRenderListener(new com.bytedance.sdk.openadsdk.component.dgq.csi.kq() { // from class: com.bytedance.sdk.openadsdk.component.bob.1
                @Override // com.bytedance.sdk.openadsdk.component.dgq.csi.kq
                public void kq(View view, int i) {
                    bob.this.csi.csi();
                }
            });
        }
    }

    private void oq(int i) {
        bss.kq((View) this.syt, i);
    }

    public void csi() {
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void kq() {
        this.nze.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.bob.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    bob bobVar = bob.this;
                    TTWebsiteActivity.kq(bobVar.kq, bobVar.oq, "open_ad");
                } catch (Throwable th) {
                    fax.bob("AppOpenAdNativeManager", th.getMessage());
                }
            }
        });
        rhi();
        if (this.oq.rn()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.kq.kq kqVarKq = com.bytedance.sdk.openadsdk.component.kq.oq.kq(this.oq, this.kq, this.vvw);
        kqVarKq.kq(new com.bytedance.sdk.openadsdk.core.bob.oq.kq() { // from class: com.bytedance.sdk.openadsdk.component.bob.3
            @Override // com.bytedance.sdk.openadsdk.core.bob.oq.kq
            public void kq(View view, int i) {
                bob.this.csi.csi();
            }
        });
        kqVarKq.kq(this.nb);
        if (this.oq.ea() == 1) {
            this.wki.setOnClickListener(kqVarKq);
            this.wki.setOnTouchListener(kqVarKq);
        }
        this.mxq.setOnClickListener(kqVarKq);
        this.mxq.setOnTouchListener(kqVarKq);
    }

    public boolean kq(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.syt.bob bobVar = new com.bytedance.sdk.openadsdk.component.syt.bob(this.kq);
        this.nb = bobVar;
        return bobVar.kq(frameLayout, this.csi, this.oq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(Object obj) {
        try {
            if (obj instanceof Bitmap) {
                this.sns.setImageDrawable(new BitmapDrawable(com.bytedance.sdk.openadsdk.core.sns.kq().getResources(), (Bitmap) obj));
            }
        } catch (Throwable unused) {
            fax.bob("AppOpenAdNativeManager", "open_ad", "bindBackGroundImage error");
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.gm.kq.oq oqVar) {
        if (this.suf == null) {
            return;
        }
        if (oqVar.oq() != null) {
            this.suf.setImageBitmap(oqVar.oq());
            return;
        }
        Drawable drawableFou = oqVar.fou();
        if (drawableFou != null) {
            this.suf.setScaleType(ImageView.ScaleType.FIT_CENTER);
            if (Build.VERSION.SDK_INT >= 28 && a.a(drawableFou)) {
                b.a(drawableFou).start();
            }
            this.suf.setImageDrawable(drawableFou);
            return;
        }
        if (this.oq.kiq() == null || this.oq.kiq().get(0) == null) {
            return;
        }
        Drawable drawableKq = com.bytedance.sdk.openadsdk.utils.sns.kq(oqVar.bob(), this.oq.kiq().get(0).oq());
        this.suf.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.suf.setImageDrawable(drawableKq);
    }

    public void kq(int i) {
        bss.kq((View) this.suf, i);
    }

    public void kq(float f, float f2) {
        this.jhe = f;
        this.mq = f2;
    }

    public void kq(int i, boolean z2) {
        syt sytVar;
        if (this.nn == null || (sytVar = this.ubx) == null) {
            return;
        }
        if (z2) {
            if (sytVar.getVisibility() != 8) {
                this.ubx.setVisibility(8);
            }
            if (this.nn.getVisibility() != 0) {
                this.nn.setVisibility(0);
                return;
            }
            return;
        }
        this.ubx.setText(i + "s");
        if (this.ubx.getVisibility() != 0) {
            this.ubx.setVisibility(0);
        }
    }
}
