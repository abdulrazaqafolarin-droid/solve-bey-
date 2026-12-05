package com.bytedance.sdk.openadsdk.core.model;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.resource.drawable.a;
import com.bumptech.glide.load.resource.drawable.b;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fax implements Handler.Callback {
    private ValueAnimator aq;
    TextView bob;
    private boolean bss;
    View csi;
    ObjectAnimator dgq;
    private com.bytedance.sdk.openadsdk.core.dgq.fax ea;
    private View ebt;
    private com.bytedance.sdk.openadsdk.core.widget.sns fax;
    FrameLayout fou;
    private TextView gm;
    private long ha;
    private LinearLayout.LayoutParams hlh;
    private oq hn;
    private ImageView ibd;
    private com.bytedance.sdk.openadsdk.core.wf jhe;
    private int jq;
    ImageView kq;
    private String ktb;
    private ILoader ls;
    private TextView mq;
    private View mxq;
    private FrameLayout nb;
    ValueAnimator nn;
    private final boolean noa;
    private int nz;
    private Handler nze;
    FrameLayout oq;
    private com.bytedance.sdk.openadsdk.common.vvw ou;
    private com.bytedance.sdk.openadsdk.common.csi pms;
    private FrameLayout qip;
    RelativeLayout rhi;
    final uml rjo;
    private View rs;
    private View sns;
    com.bytedance.sdk.openadsdk.core.bob.oq suf;
    FrameLayout syt;
    private String syw;
    private boolean tvh;
    private com.bytedance.sdk.openadsdk.core.rhi.syt uaj;
    ObjectAnimator ubx;
    private com.bytedance.sdk.openadsdk.core.widget.sns ui;
    private com.bytedance.sdk.component.dgq.rhi uml;
    com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq vvw;
    private com.bytedance.sdk.openadsdk.core.widget.kq.csi wbn;
    private TextView wcx;
    private final com.bytedance.sdk.openadsdk.core.wki.fou.oq wf;
    com.bytedance.sdk.openadsdk.core.bob.kq wki;
    private com.bytedance.sdk.openadsdk.fou.wki wol;
    private AtomicBoolean xk;
    private final View xn;
    private com.bytedance.sdk.openadsdk.core.rhi.fou xp;
    private int ye;
    private com.bytedance.sdk.openadsdk.fax.kq.kq.bob yyl;
    private final Activity zfx;
    private final AtomicBoolean fgm = new AtomicBoolean(false);
    private final AtomicBoolean wee = new AtomicBoolean(false);
    private volatile int rz = 0;
    private volatile int pfu = 0;
    private volatile int oxe = 0;
    private float ysx = -1.0f;
    private final AtomicBoolean qdf = new AtomicBoolean(false);
    private long wj = -1;
    private final AtomicBoolean fm = new AtomicBoolean(false);
    private long rhg = 0;

    public static class kq implements com.bytedance.sdk.component.csi.syt {
        @Override // com.bytedance.sdk.component.csi.syt
        public Bitmap kq(Bitmap bitmap) {
            return com.bytedance.sdk.component.adexpress.fou.kq.kq(com.bytedance.sdk.openadsdk.core.sns.kq(), bitmap, 25);
        }
    }

    public static class oq implements com.bytedance.sdk.openadsdk.fou.vvw {
        private final String bob;
        private final WeakReference<fax> fou;
        private final int kq;
        private final uml oq;

        public oq(int i, uml umlVar, String str, fax faxVar) {
            this.kq = i;
            this.oq = umlVar;
            this.bob = str;
            this.fou = new WeakReference<>(faxVar);
        }

        @Override // com.bytedance.sdk.openadsdk.fou.vvw
        public void kq(int i) {
            fax faxVar = this.fou.get();
            if (faxVar != null) {
                com.bytedance.sdk.openadsdk.fou.bob.kq.kq(this.kq, faxVar.oxe, faxVar.pfu, faxVar.rz - faxVar.pfu, this.oq, this.bob, i);
            }
        }
    }

    public fax(Activity activity, final uml umlVar, String str, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar, View view) {
        this.zfx = activity;
        this.rjo = umlVar;
        this.ktb = str;
        this.wf = oqVar;
        this.xn = view;
        this.nz = wol.kq(str);
        if (umlVar != null) {
            this.syw = umlVar.ugp();
        }
        this.noa = umlVar.ls() && csi(umlVar);
        if (!TextUtils.isEmpty(this.syw)) {
            this.ls = com.bytedance.sdk.openadsdk.rjo.oq.kq().oq();
            int iKq = com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(this.ls, this.syw);
            this.ye = iKq;
            this.jq = iKq > 0 ? 2 : 0;
        }
        boolean zFou = fou(umlVar);
        boolean zRjo = rjo(umlVar);
        boolean zOq = oq(umlVar);
        if (zOq) {
            this.ktb = "landingpage_split_screen";
        } else if (zFou) {
            this.ktb = "landingpage_direct";
        } else if (zRjo) {
            this.ktb = "aggregate_page";
        } else if (bob(umlVar)) {
            this.ktb = "landingpage_split_ceiling";
        }
        this.wki = new com.bytedance.sdk.openadsdk.core.bob.kq(com.bytedance.sdk.openadsdk.core.sns.kq(), umlVar, this.ktb, wol.kq(str));
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        this.wki.kq(map);
        View viewFindViewById = activity.findViewById(R.id.content);
        this.wki.kq(viewFindViewById);
        com.bytedance.sdk.openadsdk.core.bob.oq oqVar2 = new com.bytedance.sdk.openadsdk.core.bob.oq(activity, umlVar, this.ktb, wol.kq(str), true) { // from class: com.bytedance.sdk.openadsdk.core.model.fax.1
            @Override // com.bytedance.sdk.openadsdk.core.bob.oq
            public boolean kq(vvw vvwVar, Map<String, Object> map2) {
                if (fax.nn(umlVar) && fax.this.wbn != null) {
                    fax.this.wbn.kq(vvwVar);
                    fax.this.wbn.kq(map2);
                    if (fax.dgq(fax.this.rjo) || fax.this.tvh) {
                        return true;
                    }
                }
                return super.kq(vvwVar, map2);
            }
        };
        this.suf = oqVar2;
        oqVar2.kq(map);
        this.suf.kq(viewFindViewById);
        this.syt = frameLayout;
        if (zOq || zFou || zRjo) {
            try {
                this.nze = new Handler(Looper.getMainLooper(), this);
            } catch (Exception e) {
                Log.e("LandingPageModel", "LandingPageModel: ", e);
                return;
            }
        }
        if (umlVar.ls()) {
            return;
        }
        if (zFou || zRjo) {
            Handler handler = this.nze;
            handler.sendMessage(handler.obtainMessage(100, 0, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bob(int i) {
        return i == 1 || i == 2 || i == 4 || i == 5;
    }

    public static /* synthetic */ int nze(fax faxVar) {
        int i = faxVar.oxe;
        faxVar.oxe = i + 1;
        return i;
    }

    public static /* synthetic */ int suf(fax faxVar) {
        int i = faxVar.pfu;
        faxVar.pfu = i + 1;
        return i;
    }

    public static /* synthetic */ int vvw(fax faxVar) {
        int i = faxVar.rz;
        faxVar.rz = i + 1;
        return i;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        long jFou;
        uml umlVar;
        uml umlVar2;
        int i = message.what;
        if (i == 100) {
            int i2 = message.arg1;
            if (!fou(this.rjo) || (umlVar2 = this.rjo) == null || umlVar2.nb() == null) {
                jFou = (!rjo(this.rjo) || (umlVar = this.rjo) == null || umlVar.nb() == null) ? 20L : this.rjo.nb().fou();
            } else {
                jFou = this.rjo.nb().oq();
            }
            com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq kqVar = this.vvw;
            if (kqVar != null) {
                kqVar.kq(((long) i2) * 1000, jFou * 1000);
            }
            long j = i2;
            if (j >= jFou) {
                com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq kqVar2 = this.vvw;
                if (kqVar2 != null) {
                    kqVar2.kq(jFou * 1000, 100);
                }
            } else if (j < jFou && this.nze != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 100;
                messageObtain.arg1 = i2 + 1;
                this.nze.sendMessageDelayed(messageObtain, 1000L);
            }
        } else if (i == 101) {
            nn();
        }
        return true;
    }

    public static boolean csi(uml umlVar) {
        ebt ebtVarOqf;
        return umlVar != null && umlVar.wqw() == 3 && !ha.oq(umlVar) && (umlVar.tqu() == 0.0f || umlVar.tqu() == 100.0f) && (ebtVarOqf = umlVar.oqf()) != null && ebtVarOqf.kq() == 1;
    }

    public static boolean dgq(uml umlVar) {
        return (umlVar == null || umlVar.bj() == 1 || !nn(umlVar)) ? false : true;
    }

    private void fax() {
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.uml;
        if (rhiVar == null || rhiVar.getWebView() == null) {
            return;
        }
        this.rz = this.uml.kq;
        this.pfu = this.uml.oq;
        this.oxe = this.uml.bob;
        if (this.uml.oq()) {
            this.wf.ui();
            this.ha = System.currentTimeMillis();
        }
        if (this.uml.fou()) {
            wki();
        }
        if (this.uml.bob()) {
            wki();
            int iKq = wol.kq(this.uml.getWebView());
            oq oqVar = this.hn;
            if (oqVar != null) {
                oqVar.kq(iKq != 1 ? 0 : 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean gm() {
        return uml.csi(this.rjo);
    }

    private void mxq() {
        if ((fou(this.rjo) || rjo(this.rjo)) && (this.zfx instanceof com.bytedance.sdk.openadsdk.core.wki.fou.oq)) {
            this.wf.ui();
            this.wf.sns();
        }
    }

    public static boolean nn(uml umlVar) {
        if (umlVar != null) {
            return umlVar.ui() == 19 || umlVar.ui() == 20;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void nze() {
        LinearLayout.LayoutParams layoutParams;
        if (this.fgm.get()) {
            return;
        }
        mxq();
        this.wee.set(true);
        kq(-1);
        this.wf.vvw();
        com.bytedance.sdk.openadsdk.common.vvw vvwVar = this.ou;
        if (vvwVar != null) {
            vvwVar.oq();
        }
        if (rjo(this.rjo)) {
            com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), this.rjo, this.ktb, "show_agg_backup");
            View view = this.sns;
            if (view != null) {
                view.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.sns.getLayoutParams();
                layoutParams2.addRule(13);
                layoutParams2.addRule(10, 0);
                this.sns.setLayoutParams(layoutParams2);
                RelativeLayout relativeLayout = this.rhi;
                if (relativeLayout != null) {
                    relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        this.mxq.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.mxq.getLayoutParams();
        layoutParams3.addRule(13);
        layoutParams3.addRule(10, 0);
        this.mxq.setLayoutParams(layoutParams3);
        if (this.rjo.qvq() != null && !TextUtils.isEmpty(this.rjo.qvq().kq())) {
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.rjo.qvq().kq(), this.rjo.qvq().oq(), this.rjo.qvq().bob(), this.fax, this.rjo);
        }
        this.wcx.setText(this.rjo.fsp());
        this.gm.setText(this.rjo.be());
        if (this.mq != null) {
            oq();
            this.mq.setClickable(true);
            this.mq.setOnClickListener(this.wki);
            this.mq.setOnTouchListener(this.wki);
        }
        if (!bob(this.rjo) || (layoutParams = this.hlh) == null) {
            return;
        }
        if (layoutParams.weight < 30.0f) {
            fou(8);
        } else {
            fou(0);
        }
    }

    public static boolean rhi(uml umlVar) {
        ebt ebtVarOqf;
        return (umlVar == null || (ebtVarOqf = umlVar.oqf()) == null || ebtVarOqf.kq() != 2) ? false : true;
    }

    public static boolean rjo(uml umlVar) {
        return umlVar != null && umlVar.ui() == 33;
    }

    private void sns() {
        com.bytedance.sdk.openadsdk.common.ubx loadingStyle;
        com.bytedance.sdk.openadsdk.common.vvw vvwVar = this.ou;
        if (vvwVar != null && (loadingStyle = vvwVar.getLoadingStyle()) != null) {
            this.ui = loadingStyle.oq();
            this.uaj = loadingStyle.bob();
        }
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar = this.xp;
        if (fouVar != null) {
            fouVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (fax.this.xp.getTag() != null) {
                        if (fax.this.xp.getTag().equals(1)) {
                            fax.this.oq(3);
                        } else if (fax.this.xp.getTag().equals(2)) {
                            fax.this.oq(4);
                        }
                    }
                }
            });
        }
    }

    private void suf() {
        this.rhi.setVisibility(8);
        if (fou(this.rjo) || rjo(this.rjo) || !fou() || bob(this.rjo)) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "timeVisible", 0.0f, 1.0f);
        this.ubx = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(100L);
        this.ubx.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.18
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) fax.this.nb.getLayoutParams();
                layoutParams.weight = (float) (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.25d);
                fax.this.kq((float) (1.0d - (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.2d)));
                fax.this.nb.setLayoutParams(layoutParams);
            }
        });
        this.ubx.start();
    }

    public static boolean syt(uml umlVar) {
        return fou(umlVar) && !ubx(umlVar);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void ubx() {
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.uml;
        if (rhiVar != null && rhiVar.getWebView() != null) {
            com.bytedance.sdk.openadsdk.core.widget.kq.bob.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).kq(false).oq(false).kq(this.uml.getWebView());
            com.bytedance.sdk.component.dgq.rhi rhiVar2 = this.uml;
            if (rhiVar2 != null && rhiVar2.getWebView() != null) {
                this.hn = new oq(this.ye, this.rjo, this.ktb, this);
                if (this.uml.k_() && (this.uml.getWebViewClient() instanceof com.bytedance.sdk.openadsdk.core.widget.kq.csi)) {
                    com.bytedance.sdk.openadsdk.fou.wki wkiVarOq = ((com.bytedance.sdk.openadsdk.core.widget.kq.csi) this.uml.getWebViewClient()).oq();
                    this.wol = wkiVarOq;
                    if (wkiVarOq != null) {
                        wkiVarOq.kq(this.hn);
                        this.wol.oq(true);
                    }
                } else {
                    this.wol = new com.bytedance.sdk.openadsdk.fou.wki(this.rjo, this.uml.getWebView(), this.hn, this.jq).oq(true);
                }
                this.wol.kq(this.ktb);
                com.bytedance.sdk.openadsdk.common.csi csiVarKq = wol.kq(this.rjo, this.uml, this.zfx, this.ktb);
                this.pms = csiVarKq;
                if (csiVarKq != null) {
                    csiVarKq.kq(this.ktb);
                }
                wol.kq(this.rjo, this.uml);
            }
            vvw();
            if (this.uml.k_()) {
                fax();
            }
            this.uml.setLandingPage(true);
            this.uml.setTag(this.ktb);
            this.uml.setMaterialMeta(this.rjo.sv());
            com.bytedance.sdk.openadsdk.core.widget.kq.csi csiVar = new com.bytedance.sdk.openadsdk.core.widget.kq.csi(com.bytedance.sdk.openadsdk.core.sns.kq(), this.jhe, this.rjo.dra(), this.pms, this.wol, true) { // from class: com.bytedance.sdk.openadsdk.core.model.fax.12
                @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    fax.this.wki();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    fax.this.wf.ui();
                    fax.this.ha = System.currentTimeMillis();
                    if (!fax.oq(fax.this.rjo) || fax.this.nze == null || uml.csi(fax.this.rjo)) {
                        return;
                    }
                    fax.this.nze.sendEmptyMessageDelayed(101, 2000L);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    super.onReceivedError(webView, i, str, str2);
                    String strFou = com.bytedance.sdk.openadsdk.core.widget.kq.csi.fou(str2);
                    boolean z2 = false;
                    if (this.rhi != null) {
                        this.rhi.kq(webView, i, str, str2, com.bytedance.sdk.openadsdk.core.widget.kq.csi.fou(str2), (webView == null || str2 == null || !str2.equals(webView.getUrl())) ? false : true);
                    }
                    boolean z3 = strFou != null && strFou.startsWith("image");
                    if (strFou != null && strFou.startsWith("mp4")) {
                        z2 = true;
                    }
                    if (z3 || z2 || fax.this.fgm.get()) {
                        return;
                    }
                    fax.this.nze();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (sslErrorHandler != null) {
                        fax.this.nze();
                    }
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(fax.this.syw)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        fax.vvw(fax.this);
                        WebResourceResponseModel webResourceResponseModelKq = com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(fax.this.ls, fax.this.syw, str);
                        if (webResourceResponseModelKq != null && webResourceResponseModelKq.getWebResourceResponse() != null) {
                            fax.suf(fax.this);
                            return webResourceResponseModelKq.getWebResourceResponse();
                        }
                        if (webResourceResponseModelKq != null && webResourceResponseModelKq.getMsg() == 2) {
                            fax.nze(fax.this);
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.fax.kq("LandingPageModel", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    if (!fax.bob(fax.this.rjo) || wol.kq(webView) != 1) {
                        return super.shouldOverrideUrlLoading(webView, str);
                    }
                    Intent intent = new Intent(fax.this.zfx, (Class<?>) TTCeilingLandingPageActivity.class);
                    fax.this.rjo.csi(str);
                    intent.putExtra("meta_index", com.bytedance.sdk.openadsdk.core.rs.kq().kq(fax.this.rjo));
                    com.bytedance.sdk.component.utils.oq.kq(this.fou, intent, null);
                    return true;
                }
            };
            this.wbn = csiVar;
            this.uml.setWebViewClient(csiVar);
            this.wbn.kq(this.rjo);
            this.wbn.kq(this.ktb);
            this.wbn.kq(this.wf);
            this.uml.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.kq.fou(this.jhe, this.wol, this.pms) { // from class: com.bytedance.sdk.openadsdk.core.model.fax.13
                @Override // com.bytedance.sdk.openadsdk.core.widget.kq.fou, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    super.onProgressChanged(webView, i);
                    if (fax.this.zfx != null && !fax.this.zfx.isFinishing() && i == 100) {
                        fax.this.wki();
                    }
                    if (fax.this.ou != null) {
                        fax.this.ou.kq(i);
                    }
                }
            });
            if (this.yyl == null) {
                this.yyl = com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(com.bytedance.sdk.openadsdk.core.sns.kq(), this.ktb);
            }
            this.uml.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.14
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    if (fax.this.yyl != null) {
                        fax.this.yyl.kq(fax.this.rjo);
                    }
                }
            });
            com.bytedance.sdk.component.dgq.rhi rhiVar3 = this.uml;
            rhiVar3.setUserAgentString(com.bytedance.sdk.openadsdk.utils.gm.kq(rhiVar3.getWebView(), BuildConfig.VERSION_CODE));
            this.uml.setMixedContentMode(0);
            this.uml.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.15
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    if (fax.this.wol != null) {
                        fax.this.wol.oq(i2);
                    }
                }
            });
            this.uml.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.16
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (fax.this.dgq()) {
                        int action = motionEvent.getAction();
                        if (action == 0) {
                            fax.this.ysx = motionEvent.getY();
                        } else if (action == 1) {
                            if (bss.kq(fax.this.ysx, motionEvent.getY(), fax.this.zfx)) {
                                fax.this.oq(5);
                            }
                        } else if (action == 2) {
                            motionEvent.setAction(3);
                        }
                    }
                    if (fax.this.noa && motionEvent.getAction() == 1 && fax.this.wf != null) {
                        fax.this.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.16.1
                            @Override // java.lang.Runnable
                            public void run() {
                                fax.this.wf.ea();
                            }
                        });
                    }
                    if ((!fax.this.tvh || fax.nn(fax.this.rjo)) && !fax.rjo(fax.this.rjo)) {
                        fax.this.suf.onTouch(view, motionEvent);
                    }
                    if ((!fax.this.tvh || fax.nn(fax.this.rjo)) && !fax.rjo(fax.this.rjo) && motionEvent.getAction() == 1 && fax.this.suf.rhi()) {
                        fax.this.uml.getWebView().performClick();
                        fax.this.tvh = true;
                    }
                    if (fax.this.wol != null) {
                        fax.this.wol.kq(motionEvent);
                    }
                    if (fax.this.pms == null) {
                        return false;
                    }
                    fax.this.pms.kq(motionEvent);
                    return false;
                }
            });
            this.uml.getWebView().setOnClickListener(this.suf);
            com.bytedance.sdk.openadsdk.fou.bob.kq(this.rjo, this.ktb, this.jq);
            if (!this.uml.k_()) {
                com.bytedance.sdk.component.utils.fax.kq("LandingPageModel", "loadUrlWithRefer url  = " + this.rjo.ze());
                com.bytedance.sdk.openadsdk.utils.jhe.kq(this.uml, this.rjo.ze());
            }
            this.bss = true;
        }
        com.bytedance.sdk.component.dgq.rhi rhiVar4 = this.uml;
        if (rhiVar4 == null || this.ou == null || rhiVar4.bob()) {
            return;
        }
        this.ou.kq();
    }

    private void vvw() {
        com.bytedance.sdk.openadsdk.core.wf wfVar = new com.bytedance.sdk.openadsdk.core.wf(this.zfx);
        this.jhe = wfVar;
        wfVar.kq(this.wf);
        this.jhe.oq(this.uml).kq(com.bytedance.sdk.openadsdk.core.dgq.kq.oq.kq(this.rjo)).bob(this.rjo.dra()).fou(this.rjo.jnr()).kq(this.rjo).oq(rjo(this.rjo) ? this.nz : -1).kq(this.rjo.oz()).oq(this.ktb).csi(this.rjo.ci()).kq(this.uml).kq(new com.bytedance.sdk.openadsdk.core.widget.csi() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.17
            @Override // com.bytedance.sdk.openadsdk.core.widget.csi
            public void kq() {
                if (fax.rjo(fax.this.rjo) && (fax.this.zfx instanceof com.bytedance.sdk.openadsdk.core.wki.fou.oq)) {
                    ((com.bytedance.sdk.openadsdk.core.wki.fou.oq) fax.this.zfx).xn();
                } else if (fax.this.wbn != null) {
                    fax.this.wbn.bob();
                }
            }
        });
    }

    private void wcx() {
        if (fou()) {
            this.ebt.setVisibility(0);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.ibd, "translationY", 16.0f, 0.0f).setDuration(500L);
            this.dgq = duration;
            duration.setRepeatMode(2);
            this.dgq.setRepeatCount(-1);
            this.dgq.start();
            this.ebt.setClickable(true);
            this.ebt.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.5
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!fax.this.tvh) {
                        fax.this.suf.onTouch(view, motionEvent);
                    }
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
                        return false;
                    }
                    fax.this.nn = ObjectAnimator.ofFloat(this, "timeSlide", 0.0f, 1.0f);
                    fax.this.nn.setDuration(200L);
                    fax.this.nn.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.5.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) fax.this.nb.getLayoutParams();
                            layoutParams.weight = (float) (((double) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f)) + 0.25d);
                            fax.this.kq((float) (0.800000011920929d - (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.5d)));
                            fax.this.nb.setLayoutParams(layoutParams);
                        }
                    });
                    if (fax.this.suf.rhi()) {
                        fax.this.ebt.performClick();
                        fax.this.tvh = true;
                    }
                    fax.this.nn.start();
                    fax.this.ebt.setVisibility(8);
                    return true;
                }
            });
            this.ebt.setOnClickListener(this.suf);
        }
        if (!gm()) {
            this.syt.setVisibility(8);
            this.oq.setVisibility(0);
            this.kq.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.kq.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    fax faxVar = fax.this;
                    com.bytedance.sdk.openadsdk.fou.bob.oq(faxVar.rjo, faxVar.ktb);
                }
            });
            uml umlVar = this.rjo;
            if (umlVar != null && umlVar.kiq() != null && this.rjo.kiq().size() > 0 && this.rjo.kiq().get(0) != null && !TextUtils.isEmpty(this.rjo.kiq().get(0).kq())) {
                com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.rjo.kiq().get(0), this.kq, this.rjo, new com.bytedance.sdk.component.csi.mxq() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.7
                    @Override // com.bytedance.sdk.component.csi.mxq
                    public void kq(com.bytedance.sdk.component.csi.ubx ubxVar) {
                        if (fax.this.nze != null) {
                            fax.this.nze.removeMessages(101);
                        }
                    }

                    @Override // com.bytedance.sdk.component.csi.mxq
                    public void kq(int i, String str, @Nullable Throwable th) {
                        if (fax.this.nze != null) {
                            fax.this.nze.removeMessages(101);
                        }
                        fax.this.nn();
                    }
                });
            }
        }
        try {
            String strKq = this.rjo.kiq().get(0).kq();
            com.bytedance.sdk.openadsdk.nn.fou.kq().kq(strKq).kq(this.rjo.kiq().get(0).oq()).oq(this.rjo.kiq().get(0).bob()).csi(bss.csi(com.bytedance.sdk.openadsdk.core.sns.kq())).fou(bss.bob(com.bytedance.sdk.openadsdk.core.sns.kq())).bob(1).kq(new kq()).kq(new com.bytedance.sdk.openadsdk.nn.oq(this.rjo, strKq, new com.bytedance.sdk.component.csi.mxq() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.8
                @Override // com.bytedance.sdk.component.csi.mxq
                public void kq(int i, String str, @Nullable Throwable th) {
                }

                @Override // com.bytedance.sdk.component.csi.mxq
                public void kq(com.bytedance.sdk.component.csi.ubx ubxVar) {
                    Drawable bitmapDrawable;
                    try {
                        Object objOq = ubxVar.oq();
                        if (objOq != null && ubxVar.bob() != null) {
                            if (objOq instanceof Bitmap) {
                                bitmapDrawable = new BitmapDrawable(com.bytedance.sdk.openadsdk.core.sns.kq().getResources(), (Bitmap) objOq);
                            } else if (objOq instanceof Drawable) {
                                if (Build.VERSION.SDK_INT >= 28 && a.a(objOq)) {
                                    b.a(objOq).start();
                                }
                                bitmapDrawable = (Drawable) objOq;
                            } else {
                                bitmapDrawable = null;
                            }
                            if (!fax.this.gm()) {
                                fax.this.oq.setBackground(bitmapDrawable);
                                return;
                            }
                            fax.this.fou.setBackground(bitmapDrawable);
                            View viewMxq = fax.this.wf.mxq();
                            if (viewMxq == null || !(viewMxq.getParent() instanceof View)) {
                                return;
                            }
                            ((View) viewMxq.getParent()).setBackground(bitmapDrawable);
                        }
                    } catch (Exception unused) {
                    }
                }
            }));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wki() {
        this.fgm.get();
        this.wee.get();
        if (this.fgm.get() || this.wee.get()) {
            return;
        }
        this.fgm.set(true);
        kq(0);
        long jElapsedRealtime = this.wj == -1 ? 0L : SystemClock.elapsedRealtime() - this.wj;
        if (bob(this.rjo)) {
            com.bytedance.sdk.openadsdk.fou.bob.bob(this.rjo, this.ktb, jElapsedRealtime);
        }
        com.bytedance.sdk.openadsdk.fou.bob.kq(this.rjo, this.ktb, System.currentTimeMillis() - this.ha, true);
        suf();
    }

    public boolean fou() {
        return this.rjo.pcj() == 15 || this.rjo.pcj() == 16;
    }

    public void bob() {
        if (gm()) {
            try {
                String strNn = this.rjo.job().nn();
                com.bytedance.sdk.openadsdk.nn.fou.kq().kq(strNn).kq(this.rjo.job().bob()).oq(this.rjo.job().oq()).csi(bss.csi(com.bytedance.sdk.openadsdk.core.sns.kq())).fou(bss.bob(com.bytedance.sdk.openadsdk.core.sns.kq())).bob(2).kq(new kq()).kq(new com.bytedance.sdk.openadsdk.nn.oq(this.rjo, strNn, new com.bytedance.sdk.component.csi.mxq() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.4
                    @Override // com.bytedance.sdk.component.csi.mxq
                    public void kq(int i, String str, @Nullable Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.csi.mxq
                    public void kq(com.bytedance.sdk.component.csi.ubx ubxVar) {
                        try {
                            Object objOq = ubxVar.oq();
                            if (objOq != null && ubxVar.bob() != null) {
                                BitmapDrawable bitmapDrawable = objOq instanceof Bitmap ? new BitmapDrawable(com.bytedance.sdk.openadsdk.core.sns.kq().getResources(), (Bitmap) objOq) : null;
                                View viewMxq = fax.this.wf.mxq();
                                if (bitmapDrawable == null || viewMxq == null || !(viewMxq.getParent() instanceof View)) {
                                    return;
                                }
                                ((View) viewMxq.getParent()).setBackground(bitmapDrawable);
                            }
                        } catch (Throwable th) {
                            com.bytedance.sdk.component.utils.fax.bob("LandingPageModel", th.getMessage());
                        }
                    }
                }));
            } catch (Exception unused) {
            }
        }
    }

    public void oq() {
        uml umlVar = this.rjo;
        if (umlVar == null || TextUtils.isEmpty(umlVar.jqv())) {
            return;
        }
        this.mq.setText(this.rjo.jqv());
    }

    public void rjo() {
        com.bytedance.sdk.openadsdk.core.wf wfVar = this.jhe;
        if (wfVar != null) {
            wfVar.ubx();
        }
        com.bytedance.sdk.openadsdk.fou.wki wkiVar = this.wol;
        if (wkiVar != null) {
            wkiVar.rjo();
        }
    }

    public void syt() {
        com.bytedance.sdk.openadsdk.fou.wki wkiVar = this.wol;
        if (wkiVar != null) {
            wkiVar.syt();
        }
    }

    public static boolean fou(uml umlVar) {
        if (umlVar == null) {
            return false;
        }
        if (ubx(umlVar)) {
            return true;
        }
        return umlVar.wqw() == 3 && (umlVar.ui() == 5 || csi(umlVar)) && !ha.oq(umlVar) && (umlVar.tqu() == 0.0f || umlVar.tqu() == 100.0f);
    }

    public boolean dgq() {
        AtomicBoolean atomicBoolean;
        return (!bob(this.rjo) || (atomicBoolean = this.xk) == null || atomicBoolean.get()) ? false : true;
    }

    public void nn() {
        if ("landingpage_split_screen".equals(this.ktb) && com.bytedance.sdk.openadsdk.jhe.kq.kq("default_split_style", false) && this.fm.compareAndSet(false, true)) {
            nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.10
                @Override // java.lang.Runnable
                public void run() {
                    fax.this.aq = ValueAnimator.ofFloat(1.0f, 0.0f);
                    fax.this.aq.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.10.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            if (fax.this.rs != null) {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) fax.this.rs.getLayoutParams();
                                layoutParams.weight = fFloatValue;
                                fax.this.rs.setLayoutParams(layoutParams);
                            }
                        }
                    });
                    fax.this.aq.setDuration(500L);
                    fax.this.aq.start();
                    if (fax.this.ebt != null) {
                        fax.this.ebt.setVisibility(8);
                    }
                }
            });
        }
    }

    public void rhi() {
        com.bytedance.sdk.component.dgq.rhi rhiVar;
        com.bytedance.sdk.openadsdk.fou.wki wkiVar = this.wol;
        if (wkiVar != null && (rhiVar = this.uml) != null) {
            wkiVar.kq(rhiVar);
        }
        Handler handler = this.nze;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ValueAnimator valueAnimator = this.aq;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.aq.cancel();
        }
        ValueAnimator valueAnimator2 = this.nn;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.nn.cancel();
        }
        ObjectAnimator objectAnimator = this.ubx;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.ubx.cancel();
        }
        com.bytedance.sdk.openadsdk.common.vvw vvwVar = this.ou;
        if (vvwVar != null) {
            vvwVar.oq();
        }
        ObjectAnimator objectAnimator2 = this.dgq;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        com.bytedance.sdk.component.dgq.rhi rhiVar2 = this.uml;
        if (rhiVar2 != null) {
            com.bytedance.sdk.openadsdk.core.wol.kq(rhiVar2.getWebView());
        }
        this.uml = null;
        com.bytedance.sdk.openadsdk.core.wf wfVar = this.jhe;
        if (wfVar != null) {
            wfVar.vvw();
        }
        com.bytedance.sdk.openadsdk.fou.wki wkiVar2 = this.wol;
        if (wkiVar2 != null) {
            wkiVar2.fou(true);
        }
        if (!TextUtils.isEmpty(this.syw) && this.bss) {
            com.bytedance.sdk.openadsdk.fou.bob.kq.kq(this.pfu, this.rz, this.rjo);
        }
        com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(this.ls);
    }

    public static boolean oq(uml umlVar) {
        return umlVar != null && umlVar.wqw() == 3 && umlVar.ui() == 6 && !ha.oq(umlVar) && umlVar.nvp() == 1 && (umlVar.tqu() == 0.0f || umlVar.tqu() == 100.0f);
    }

    public void csi() {
        FrameLayout frameLayout = this.nb;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            View view = this.rs;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fou(int i) {
        bss.kq((View) this.ui, i);
        bss.kq((View) this.uaj, i);
        if (this.wee.get()) {
            bss.kq((View) this.wcx, i);
            bss.kq((View) this.gm, i);
            bss.kq((View) this.fax, i);
            bss.kq((View) this.mq, 0);
        }
    }

    public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq kqVar) {
        this.vvw = kqVar;
    }

    public void kq() {
        long jKq;
        View view;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.dgq.rhi rhiVar = (com.bytedance.sdk.component.dgq.rhi) this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.jhe);
        this.uml = rhiVar;
        if (rhiVar != null && !uml.kq(this.rjo)) {
            if (!this.uml.k_()) {
                this.uml.csi();
            }
        } else {
            bss.kq((View) this.uml, 8);
        }
        this.nb = (FrameLayout) this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.mq);
        this.ou = (com.bytedance.sdk.openadsdk.common.vvw) this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.ebt);
        this.ebt = this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.uml);
        this.ibd = (ImageView) this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.nb);
        this.rs = this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.xn);
        this.oq = (FrameLayout) this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.gm);
        this.kq = (ImageView) this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.fax);
        this.rhi = (RelativeLayout) this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.ou);
        this.bob = (TextView) this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.nvp);
        this.fou = (FrameLayout) this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.vvw);
        View viewFindViewById = this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.ibd);
        this.mxq = viewFindViewById;
        if (viewFindViewById == null) {
            this.mxq = this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.yyl);
        }
        this.sns = this.zfx.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.rs);
        this.wcx = (TextView) this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.fgm);
        this.gm = (TextView) this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.zfx);
        this.fax = (com.bytedance.sdk.openadsdk.core.widget.sns) this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.ha);
        this.mq = (TextView) this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.ktb);
        if (this.bob != null && this.rjo.nb() != null) {
            this.bob.setText(this.rjo.nb().csi());
        }
        this.csi = this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.wf);
        this.xp = (com.bytedance.sdk.openadsdk.core.rhi.fou) this.xn.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.lol);
        if ((fou(this.rjo) || oq(this.rjo) || rjo(this.rjo) || bob(this.rjo)) && this.rjo.nb() != null) {
            View view2 = this.csi;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (rjo(this.rjo)) {
                jKq = this.rjo.nb().bob();
            } else {
                jKq = this.rjo.nb().kq();
            }
            com.bytedance.sdk.openadsdk.core.suf.bob().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.11
                @Override // java.lang.Runnable
                public void run() {
                    if (fax.this.fgm.get()) {
                        return;
                    }
                    fax faxVar = fax.this;
                    com.bytedance.sdk.openadsdk.fou.bob.kq(faxVar.rjo, faxVar.ktb, System.currentTimeMillis() - fax.this.ha, false);
                    fax.this.nze();
                }
            }, jKq * 1000);
        }
        ubx();
        if (oq(this.rjo)) {
            wcx();
            if (!fou()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.nb.getLayoutParams();
                layoutParams.weight = 2.33f;
                this.nb.setLayoutParams(layoutParams);
            }
        }
        if ((fou(this.rjo) || rjo(this.rjo)) && (view = this.rs) != null) {
            view.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.common.vvw vvwVar = this.ou;
        if (vvwVar != null) {
            vvwVar.kq(this.rjo);
        }
        if (bob(this.rjo)) {
            sns();
        }
        com.bytedance.sdk.openadsdk.fou.bob.kq.kq(SystemClock.elapsedRealtime() - jElapsedRealtime, this.rjo, this.ktb, this.ls, this.syw);
    }

    public void oq(int i) {
        com.bytedance.sdk.openadsdk.core.dgq.fax faxVar = this.ea;
        if (faxVar != null) {
            faxVar.csi(i);
        }
    }

    public static boolean bob(uml umlVar) {
        return umlVar != null && umlVar.wqw() == 3 && umlVar.uaj() == 38 && umlVar.nvp() == 1;
    }

    public static boolean wki(uml umlVar) {
        if (umlVar != null) {
            return csi(umlVar) || rhi(umlVar);
        }
        return false;
    }

    public static boolean vvw(uml umlVar) {
        return umlVar != null && umlVar.ui() == 8 && umlVar.hlh() == 1;
    }

    public static boolean ubx(uml umlVar) {
        return umlVar != null && umlVar.ui() == 19;
    }

    public static boolean kq(uml umlVar) {
        if (umlVar == null || ubx(umlVar) || rhi(umlVar) || csi(umlVar)) {
            return false;
        }
        return fou(umlVar) || oq(umlVar) || rjo(umlVar);
    }

    public void kq(int i) {
        com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar = this.wf;
        if (oqVar != null) {
            oqVar.csi();
        }
    }

    public void kq(float f) {
        try {
            this.wf.nze();
        } catch (Throwable unused) {
        }
    }

    public void kq(@NonNull com.bytedance.sdk.openadsdk.core.dgq.fax faxVar, FrameLayout frameLayout) {
        this.ea = faxVar;
        this.qip = frameLayout;
    }

    public void kq(final int i, com.bytedance.sdk.component.adexpress.oq.suf sufVar) {
        float f;
        int iRhi;
        if (i == 3 || bob(i)) {
            if (this.qip == null || sufVar == null) {
                return;
            }
            AtomicBoolean atomicBoolean = this.xk;
            if (atomicBoolean != null) {
                if (i == 1) {
                    return;
                }
                if (i == 5 && atomicBoolean.get()) {
                    return;
                }
            }
            final LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.rs.getLayoutParams();
            this.hlh = (LinearLayout.LayoutParams) this.nb.getLayoutParams();
            final float f2 = layoutParams.weight;
            gm gmVarEbt = this.rjo.ebt();
            if (bob(i)) {
                if (gmVarEbt != null) {
                    iRhi = gmVarEbt.csi();
                    f = iRhi;
                } else {
                    f = 30.0f;
                }
            } else if (gmVarEbt != null) {
                iRhi = gmVarEbt.rhi();
                f = iRhi;
            } else {
                f = 70.0f;
            }
            final float f3 = f;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.qip.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            }
            final FrameLayout.LayoutParams layoutParams3 = layoutParams2;
            final int i2 = layoutParams3.height;
            final int i3 = layoutParams3.width;
            final int i4 = layoutParams3.leftMargin;
            final int i5 = layoutParams3.topMargin;
            final int iOq = bss.oq(this.zfx, (float) sufVar.rjo());
            final int iOq2 = bss.oq(this.zfx, (float) sufVar.syt());
            final int iOq3 = bss.oq(this.zfx, (float) sufVar.csi());
            final int iOq4 = bss.oq(this.zfx, (float) sufVar.rhi());
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.nn = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(500L);
            this.nn.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.fax.9
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    LinearLayout.LayoutParams layoutParams4 = layoutParams;
                    float f4 = f2;
                    layoutParams4.weight = f4 + ((f3 - f4) * fFloatValue);
                    fax.this.hlh.weight = 100.0f - layoutParams.weight;
                    if (fax.this.rs != null) {
                        fax.this.rs.setLayoutParams(layoutParams);
                    }
                    if (fax.this.nb != null) {
                        fax.this.nb.setLayoutParams(fax.this.hlh);
                    }
                    if (fax.this.hlh.weight < 30.0f) {
                        fax.this.fou(8);
                    } else {
                        fax.this.fou(0);
                    }
                    FrameLayout.LayoutParams layoutParams5 = layoutParams3;
                    int i6 = i3;
                    layoutParams5.width = i6 + ((int) ((iOq - i6) * fFloatValue));
                    int i7 = i2;
                    layoutParams5.height = i7 + ((int) ((iOq2 - i7) * fFloatValue));
                    int i8 = i4;
                    layoutParams5.leftMargin = i8 + ((int) ((iOq3 - i8) * fFloatValue));
                    int i9 = i5;
                    layoutParams5.topMargin = i9 + ((int) ((iOq4 - i9) * fFloatValue));
                    if (fax.this.qip != null) {
                        fax.this.qip.setLayoutParams(layoutParams3);
                    }
                    fax.this.kq(0.0f);
                    if (fFloatValue == 1.0f) {
                        if (fax.this.xp != null) {
                            bss.kq((View) fax.this.xp, 0);
                            if (fax.this.bob(i)) {
                                fax.this.xp.setImageDrawable(com.bytedance.sdk.component.utils.uml.bob(fax.this.zfx, "tt_ad_zoom_down"));
                                fax.this.xp.setTag(1);
                            } else {
                                fax.this.xp.setImageDrawable(com.bytedance.sdk.component.utils.uml.bob(fax.this.zfx, "tt_ad_zoom_up"));
                                fax.this.xp.setTag(2);
                            }
                        }
                        if (fax.this.xk == null) {
                            fax.this.xk = new AtomicBoolean();
                        }
                        fax.this.xk.set(fax.this.bob(i));
                    }
                }
            });
            com.bytedance.sdk.openadsdk.fou.bob.fou(this.rjo, this.ktb, i);
            this.nn.start();
            if (this.qdf.compareAndSet(false, true)) {
                this.wj = SystemClock.elapsedRealtime();
            }
            com.bytedance.sdk.openadsdk.fou.wki wkiVar = this.wol;
            if (wkiVar != null) {
                wkiVar.kq(true, SystemClock.elapsedRealtime());
            }
            bss.kq((View) this.xp, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean kq(Runnable runnable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.rhg < 100) {
            return false;
        }
        this.rhg = jCurrentTimeMillis;
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }
}
