package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.ha;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.nn;
import com.bytedance.sdk.openadsdk.common.nze;
import com.bytedance.sdk.openadsdk.common.sns;
import com.bytedance.sdk.openadsdk.common.vvw;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.rs;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.fou.wki;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.fax;
import com.bytedance.sdk.openadsdk.utils.gm;
import com.bytedance.sdk.openadsdk.utils.jhe;
import com.bytedance.sdk.openadsdk.utils.mxq;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.suf;
import com.bytedance.sdk.openadsdk.utils.ubx;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.share.internal.ShareConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTLandingPageActivity extends TTBaseLandingPageActivity {
    TTAdDislikeToast bob;
    private ImageView bss;
    private uml fax;
    private String gm;
    private int ha;
    private String jhe;
    wki kq;
    private suf ktb;
    private com.bytedance.sdk.openadsdk.fax.kq.kq.bob mq;
    private String mxq;
    private String nb;
    private com.bytedance.sdk.openadsdk.core.widget.kq.csi nz;
    private String nze;
    sns oq;
    private ILoader ou;
    private com.bytedance.sdk.component.dgq.rhi rhi;
    private ImageView rjo;
    private int rs;
    private wf sns;
    private com.bytedance.sdk.openadsdk.core.rhi.rhi suf;
    private TextView syt;
    private boolean syw;
    private ImageView tvh;
    private Context ubx;
    private nze vvw;
    private com.bytedance.sdk.openadsdk.common.wki wbn;
    private int wcx;
    private ImageView wee;
    private com.bytedance.sdk.openadsdk.core.widget.kq.rhi.kq wf;
    private Button wki;
    private com.bytedance.sdk.openadsdk.common.csi xn;
    private boolean yyl;
    private vvw zfx;
    private final AtomicBoolean uml = new AtomicBoolean(true);
    private final AtomicInteger ebt = new AtomicInteger(0);
    private final AtomicInteger ibd = new AtomicInteger(0);
    private final AtomicInteger fgm = new AtomicInteger(0);
    final AtomicBoolean fou = new AtomicBoolean(false);
    final AtomicBoolean csi = new AtomicBoolean(false);
    private boolean wol = false;
    private long ls = 0;
    private String rz = "ダウンロード";

    public static class bob implements View.OnTouchListener {
        private final WeakReference<wki> kq;
        private final WeakReference<com.bytedance.sdk.openadsdk.common.csi> oq;

        public bob(wki wkiVar, com.bytedance.sdk.openadsdk.common.csi csiVar) {
            this.kq = new WeakReference<>(wkiVar);
            this.oq = new WeakReference<>(csiVar);
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            wki wkiVar = this.kq.get();
            if (wkiVar != null) {
                wkiVar.kq(motionEvent);
            }
            com.bytedance.sdk.openadsdk.common.csi csiVar = this.oq.get();
            if (csiVar == null) {
                return false;
            }
            csiVar.kq(motionEvent);
            return false;
        }
    }

    public static class kq implements com.bytedance.sdk.openadsdk.fou.vvw {
        private final String bob;
        private final WeakReference<TTLandingPageActivity> fou;
        private final int kq;
        private final uml oq;

        public kq(int i, uml umlVar, String str, TTLandingPageActivity tTLandingPageActivity) {
            this.kq = i;
            this.oq = umlVar;
            this.bob = str;
            this.fou = new WeakReference<>(tTLandingPageActivity);
        }

        @Override // com.bytedance.sdk.openadsdk.fou.vvw
        public void kq(int i) {
            TTLandingPageActivity tTLandingPageActivity = this.fou.get();
            if (tTLandingPageActivity != null) {
                com.bytedance.sdk.openadsdk.fou.bob.kq.kq(this.kq, tTLandingPageActivity.ibd.get(), tTLandingPageActivity.fgm.get(), tTLandingPageActivity.ebt.get() - tTLandingPageActivity.fgm.get(), this.oq, this.bob, i);
            }
        }
    }

    public static class oq implements View.OnScrollChangeListener {
        private final WeakReference<wki> kq;

        public oq(wki wkiVar) {
            this.kq = new WeakReference<>(wkiVar);
        }

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i, int i2, int i3, int i4) {
            wki wkiVar = this.kq.get();
            if (wkiVar != null) {
                wkiVar.oq(i2);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean kq() {
        return true;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        dgq();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        try {
            super.onConfigurationChanged(configuration);
        } catch (Throwable unused) {
        }
        csi();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    @SuppressLint({"ClickableViewAccessibility"})
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.suf.csi()) {
            finish();
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.sns.oq(this);
        } catch (Throwable unused) {
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intent intent = getIntent();
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            this.yyl = intent.getBooleanExtra("only_loading", false);
        } else {
            uml umlVarKq = rs.kq().kq(rs.kq(intent));
            this.fax = umlVarKq;
            if (umlVarKq != null) {
                this.yyl = umlVarKq.suf();
                this.fax.xk(0);
                if (com.bytedance.sdk.openadsdk.jhe.kq.kq("lp_cache_enable", false)) {
                    fax.kq(this.fax);
                }
            }
        }
        this.jhe = "";
        kq(4);
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
            if (stringExtra != null) {
                try {
                    this.fax = com.bytedance.sdk.openadsdk.core.oq.kq(new JSONObject(stringExtra));
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.fax.kq("TTAD.LandingPageAct", "TTLandingPageActivity - onCreate MultiGlobalInfo : ", e);
                }
            }
            this.jhe = intent.getStringExtra("url");
            this.gm = intent.getStringExtra("event_tag");
            this.wcx = intent.getIntExtra(ShareConstants.FEED_SOURCE_PARAM, -1);
            this.nze = intent.getStringExtra("adid");
            this.mxq = intent.getStringExtra("log_extra");
            this.nb = intent.getStringExtra("gecko_id");
        } else {
            uml umlVar = this.fax;
            if (umlVar != null) {
                this.nze = umlVar.dra();
                this.mxq = this.fax.jnr();
                this.nb = this.fax.ugp();
                this.jhe = this.fax.ubx();
                this.wcx = this.fax.wki();
                this.gm = this.fax.vvw();
            }
        }
        try {
            setContentView(kq(this.jhe));
            if (this.fax == null) {
                finish();
                return;
            }
            if (com.bytedance.sdk.openadsdk.jhe.kq.kq("lp_cache_enable", false)) {
                fou();
            }
            rjo();
            if (!TextUtils.isEmpty(this.nb)) {
                this.ou = com.bytedance.sdk.openadsdk.rjo.oq.kq().oq();
                int iKq = com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(this.ou, this.nb);
                this.rs = iKq;
                this.ha = iKq > 0 ? 2 : 0;
            }
            this.ubx = this;
            if (this.rhi != null) {
                com.bytedance.sdk.openadsdk.core.widget.kq.bob.kq(this).kq(false).oq(false).kq(this.rhi.getWebView());
            }
            if (this.syw) {
                this.wbn.kq(true);
            }
            com.bytedance.sdk.component.dgq.rhi rhiVar = this.rhi;
            if (rhiVar != null && rhiVar.getWebView() != null) {
                wki wkiVarOq = new wki(this.fax, this.rhi.getWebView(), new kq(this.rs, this.fax, "landingpage", this), this.ha).oq(true);
                this.kq = wkiVarOq;
                this.wf = wkiVarOq.kq;
                this.xn = wol.kq(this.fax, this.rhi, this.ubx, this.gm);
                this.kq.csi(this.wol);
                this.fax.sns(this.wol);
            }
            syt();
            com.bytedance.sdk.component.dgq.rhi rhiVar2 = this.rhi;
            if (rhiVar2 != null) {
                rhiVar2.setLandingPage(true);
                this.rhi.setTag("landingpage");
                this.rhi.setMaterialMeta(this.fax.sv());
            }
            com.bytedance.sdk.openadsdk.core.widget.kq.csi csiVar = new com.bytedance.sdk.openadsdk.core.widget.kq.csi(this.ubx, this.sns, this.nze, this.xn, this.kq, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    try {
                        if (TTLandingPageActivity.this.suf != null && !TTLandingPageActivity.this.isFinishing()) {
                            TTLandingPageActivity.this.suf.setVisibility(8);
                        }
                    } catch (Throwable unused2) {
                    }
                    if (TTLandingPageActivity.this.zfx != null) {
                        TTLandingPageActivity.this.zfx.oq();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(TTLandingPageActivity.this.nb)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        TTLandingPageActivity.this.ebt.incrementAndGet();
                        WebResourceResponseModel webResourceResponseModelKq = com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(TTLandingPageActivity.this.ou, TTLandingPageActivity.this.nb, str);
                        if (webResourceResponseModelKq != null && webResourceResponseModelKq.getWebResourceResponse() != null) {
                            TTLandingPageActivity.this.fgm.incrementAndGet();
                            return webResourceResponseModelKq.getWebResourceResponse();
                        }
                        if (webResourceResponseModelKq != null && webResourceResponseModelKq.getMsg() == 2) {
                            TTLandingPageActivity.this.ibd.incrementAndGet();
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.fax.kq("TTAD.LandingPageAct", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }
            };
            this.nz = csiVar;
            csiVar.kq(this.fax);
            this.nz.kq("landingpage");
            com.bytedance.sdk.component.dgq.rhi rhiVar3 = this.rhi;
            if (rhiVar3 != null) {
                rhiVar3.setWebViewClient(this.nz);
                com.bytedance.sdk.component.dgq.rhi rhiVar4 = this.rhi;
                if (rhiVar4 != null) {
                    rhiVar4.setUserAgentString(gm.kq(rhiVar4.getWebView(), BuildConfig.VERSION_CODE));
                }
                com.bytedance.sdk.component.dgq.rhi rhiVar5 = this.rhi;
                if (rhiVar5 != null) {
                    rhiVar5.setMixedContentMode(0);
                }
            }
            com.bytedance.sdk.openadsdk.fou.bob.kq(this.fax, "landingpage", this.ha);
            if (this.rhi != null) {
                if (com.bytedance.sdk.openadsdk.jhe.kq.kq("lp_cache_enable", false) && this.wol) {
                    wki wkiVar = this.kq;
                    if (wkiVar != null) {
                        wkiVar.bob(this.jhe);
                        this.kq.fou(this.jhe);
                        this.kq.kq(this.jhe, 0L);
                    }
                    vvw vvwVar = this.zfx;
                    if (vvwVar != null) {
                        vvwVar.oq();
                    }
                } else {
                    jhe.kq(this.rhi, this.jhe);
                }
                this.rhi.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.kq.fou(this.sns, this.kq, this.xn) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.11
                    @Override // com.bytedance.sdk.openadsdk.core.widget.kq.fou, android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i) {
                        super.onProgressChanged(webView, i);
                        if (TTLandingPageActivity.this.zfx != null) {
                            TTLandingPageActivity.this.zfx.kq(i);
                        }
                        if (TTLandingPageActivity.this.suf != null && !TTLandingPageActivity.this.isFinishing()) {
                            if (i == 100 && TTLandingPageActivity.this.suf.isShown()) {
                                TTLandingPageActivity.this.suf.setVisibility(8);
                            } else {
                                TTLandingPageActivity.this.suf.setProgress(i);
                            }
                        }
                        if (!TTLandingPageActivity.this.syw || TTLandingPageActivity.this.wbn == null) {
                            return;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - TTLandingPageActivity.this.ls >= 200 || i == 100) {
                            TTLandingPageActivity.this.wbn.kq(webView, TTLandingPageActivity.this.wf);
                            TTLandingPageActivity.this.ls = jCurrentTimeMillis;
                        }
                    }

                    @Override // android.webkit.WebChromeClient
                    public void onReceivedTitle(WebView webView, String str) {
                        super.onReceivedTitle(webView, str);
                        if (TTLandingPageActivity.this.syw) {
                            TTLandingPageActivity.this.wbn.kq(str);
                            TTLandingPageActivity.this.wbn.oq(webView.getUrl());
                        } else if (TTLandingPageActivity.this.syt != null) {
                            TextView textView = TTLandingPageActivity.this.syt;
                            if (TextUtils.isEmpty(str)) {
                                str = com.bytedance.sdk.component.utils.uml.kq(TTLandingPageActivity.this, "tt_web_title_default");
                            }
                            textView.setText(str);
                        }
                    }
                });
                if (this.rhi.getWebView() != null) {
                    this.rhi.getWebView().setOnScrollChangeListener(new oq(this.kq));
                    this.rhi.getWebView().setOnTouchListener(new bob(this.kq, this.xn) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.12
                        private float bob;
                        private long csi;
                        private float fou;
                        private final int oq = com.bytedance.sdk.openadsdk.core.sns.oq();
                        private float rhi = 0.0f;
                        private float rjo = 0.0f;

                        @Override // com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.bob, android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (!TTLandingPageActivity.this.syw) {
                                return super.onTouch(view, motionEvent);
                            }
                            try {
                                int actionMasked = motionEvent.getActionMasked();
                                if (actionMasked == 0) {
                                    this.bob = motionEvent.getRawX();
                                    this.fou = motionEvent.getRawY();
                                    this.csi = System.currentTimeMillis();
                                } else if (actionMasked == 2) {
                                    float rawX = motionEvent.getRawX();
                                    float rawY = motionEvent.getRawY();
                                    if (Math.abs(rawX - this.bob) < this.oq) {
                                        Math.abs(rawY - this.fou);
                                    }
                                    this.rhi += Math.abs(motionEvent.getX() - this.bob);
                                    this.rjo += Math.abs(motionEvent.getY() - this.fou);
                                    System.currentTimeMillis();
                                    if (rawY - this.fou > this.oq) {
                                        TTLandingPageActivity.this.wbn.kq();
                                    }
                                    if (rawY - this.fou < (-this.oq)) {
                                        TTLandingPageActivity.this.wbn.oq();
                                    }
                                }
                            } catch (Throwable th) {
                                Log.e("TTAD.LandingPageAct", "TouchRecordTool onTouch error", th);
                            }
                            return super.onTouch(view, motionEvent);
                        }
                    });
                }
                this.rhi.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.13
                    @Override // android.webkit.DownloadListener
                    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                        if (TTLandingPageActivity.this.mq != null) {
                            TTLandingPageActivity.this.mq.kq(TTLandingPageActivity.this.fax);
                        }
                    }
                });
            }
            csi();
            suf sufVarKq = com.bytedance.sdk.openadsdk.utils.dgq.kq(this, new com.bytedance.sdk.openadsdk.utils.dgq.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.14
                @Override // com.bytedance.sdk.openadsdk.utils.dgq.kq
                public View kq() {
                    return TTLandingPageActivity.this.rjo;
                }

                @Override // com.bytedance.sdk.openadsdk.utils.dgq.kq
                public void oq() {
                }
            });
            this.ktb = sufVarKq;
            sufVarKq.kq(0L);
            com.bytedance.sdk.openadsdk.fou.bob.kq.kq(SystemClock.elapsedRealtime() - jElapsedRealtime, this.fax, "landingpage", this.ou, this.nb);
        } catch (Throwable unused2) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        com.bytedance.sdk.component.dgq.rhi rhiVar;
        com.bytedance.sdk.component.dgq.rhi rhiVar2;
        super.onDestroy();
        if (com.bytedance.sdk.openadsdk.jhe.kq.kq("lp_cache_enable", false)) {
            uml umlVar = this.fax;
            if (umlVar != null) {
                umlVar.xk(0);
            }
            wki wkiVar = this.kq;
            if (wkiVar != null && (rhiVar2 = this.rhi) != null) {
                wkiVar.kq(rhiVar2);
            }
            if (this.rhi == null || TextUtils.isEmpty(this.jhe)) {
                com.bytedance.sdk.component.dgq.rhi rhiVar3 = this.rhi;
                if (rhiVar3 != null) {
                    ha.kq(rhiVar3);
                }
            } else {
                Bundle bundle = new Bundle();
                if (this.rhi.getWebView() != null) {
                    this.rhi.getWebView().saveState(bundle);
                }
                fax.kq(System.identityHashCode(this.fax) + "_" + this.jhe, this.rhi, bundle);
            }
            this.rhi = null;
        } else {
            wki wkiVar2 = this.kq;
            if (wkiVar2 != null && (rhiVar = this.rhi) != null) {
                wkiVar2.kq(rhiVar);
            }
        }
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        if (!com.bytedance.sdk.openadsdk.jhe.kq.kq("lp_cache_enable", false)) {
            com.bytedance.sdk.component.dgq.rhi rhiVar4 = this.rhi;
            if (rhiVar4 != null) {
                ha.kq(rhiVar4);
            }
            this.rhi = null;
        }
        wf wfVar = this.sns;
        if (wfVar != null) {
            wfVar.vvw();
        }
        wki wkiVar3 = this.kq;
        if (wkiVar3 != null) {
            wkiVar3.fou(true);
        }
        if (!TextUtils.isEmpty(this.nb)) {
            com.bytedance.sdk.openadsdk.fou.bob.kq.kq(this.fgm.get(), this.ebt.get(), this.fax);
        }
        com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(this.ou);
        suf sufVar = this.ktb;
        if (sufVar != null) {
            sufVar.bob();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        suf sufVar = this.ktb;
        if (sufVar != null) {
            sufVar.oq();
        }
        uml umlVar = this.fax;
        if (umlVar != null) {
            umlVar.rjo(SystemClock.elapsedRealtime());
            this.fax.xk(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        uml umlVar = this.fax;
        if (umlVar != null) {
            umlVar.xk(1);
        }
        wf wfVar = this.sns;
        if (wfVar != null) {
            wfVar.ubx();
        }
        wki wkiVar = this.kq;
        if (wkiVar != null) {
            wkiVar.rjo();
        }
        suf sufVar = this.ktb;
        if (sufVar != null) {
            sufVar.kq();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.fou.kq(this, this.fax);
        uml umlVar = this.fax;
        if (umlVar != null) {
            umlVar.xk(1);
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        uml umlVar = this.fax;
        if (umlVar != null) {
            umlVar.xk(0);
        }
        wki wkiVar = this.kq;
        if (wkiVar != null) {
            wkiVar.syt();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void csi() {
        uml umlVar = this.fax;
        if (umlVar == null || umlVar.wqw() != 4) {
            return;
        }
        nze nzeVar = this.vvw;
        if (nzeVar != null) {
            nzeVar.setVisibility(0);
        }
        Button button = (Button) findViewById(mxq.mz);
        this.wki = button;
        if (button != null) {
            oq(rhi());
            if (this.mq == null) {
                this.mq = com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(this, TextUtils.isEmpty(this.gm) ? wol.oq(this.wcx) : this.gm);
            }
            com.bytedance.sdk.openadsdk.core.bob.kq kqVar = new com.bytedance.sdk.openadsdk.core.bob.kq(this, this.fax, this.gm, this.wcx);
            kqVar.kq(false);
            this.wki.setOnClickListener(kqVar);
            this.wki.setOnTouchListener(kqVar);
            kqVar.bob(true);
            kqVar.kq(this.mq);
        }
    }

    private void dgq() {
        if (nn() && !this.uml.getAndSet(true)) {
            ubx();
            kq(0);
        } else {
            try {
                super.onBackPressed();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.fax.bob("TTAD.LandingPageAct", "onBackPressed: ", th.getMessage());
            }
        }
    }

    private void fou() {
        if (TextUtils.isEmpty(this.jhe)) {
            return;
        }
        com.bytedance.sdk.openadsdk.wcx.bob.kq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.15
            @Override // com.bytedance.sdk.openadsdk.wcx.fou
            public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                kqVar.oq("lp_reuse");
                kqVar.fou(TTLandingPageActivity.this.gm);
                kqVar.kq(BuildConfig.VERSION_NAME);
                return kqVar;
            }
        });
        if (!this.wol) {
            this.wol = false;
            com.bytedance.sdk.openadsdk.mxq.bob.kq(false);
            com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.17
                @Override // com.bytedance.sdk.openadsdk.wcx.fou
                public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                    com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                    kqVar.oq("lp_reuse");
                    kqVar.fou(TTLandingPageActivity.this.gm);
                    kqVar.kq(BuildConfig.VERSION_NAME);
                    return kqVar;
                }
            });
        } else {
            wki wkiVar = this.kq;
            if (wkiVar != null) {
                wkiVar.csi(true);
                this.fax.sns(true);
            }
            com.bytedance.sdk.openadsdk.wcx.bob.oq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.16
                @Override // com.bytedance.sdk.openadsdk.wcx.fou
                public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                    com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                    kqVar.oq("lp_reuse");
                    kqVar.fou(TTLandingPageActivity.this.gm);
                    kqVar.kq(BuildConfig.VERSION_NAME);
                    return kqVar;
                }
            });
            com.bytedance.sdk.openadsdk.mxq.bob.kq(true);
        }
    }

    private boolean nn() {
        return !TextUtils.isEmpty(this.jhe) && this.jhe.contains("__luban_sdk");
    }

    private void oq(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.wki) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                if (TTLandingPageActivity.this.wki == null || TTLandingPageActivity.this.isFinishing()) {
                    return;
                }
                TTLandingPageActivity.this.wki.setText(str);
            }
        });
    }

    private String rhi() {
        uml umlVar = this.fax;
        if (umlVar != null && !TextUtils.isEmpty(umlVar.jqv())) {
            this.rz = this.fax.jqv();
        }
        return this.rz;
    }

    private void rjo() {
        com.bytedance.sdk.component.dgq.rhi rhiVar = (com.bytedance.sdk.component.dgq.rhi) findViewById(mxq.rz);
        this.rhi = rhiVar;
        wol.kq(this.fax, rhiVar);
        this.vvw = (nze) findViewById(mxq.qip);
        nze nzeVar = (nze) findViewById(mxq.xk);
        vvw vvwVar = (vvw) findViewById(520093721);
        this.zfx = vvwVar;
        if (vvwVar != null) {
            vvwVar.kq(this.fax);
            this.zfx.kq();
        }
        if (nzeVar != null) {
            nzeVar.setVisibility(0);
        }
        if (this.syw) {
            this.bss = (ImageView) findViewById(mxq.noa);
        } else {
            this.bss = (ImageView) findViewById(520093720);
        }
        ImageView imageView = this.bss;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTLandingPageActivity.this.rhi != null) {
                        if (TTLandingPageActivity.this.wf != null) {
                            TTLandingPageActivity.this.wf.kq();
                        }
                        if (!TTLandingPageActivity.this.rhi.dgq()) {
                            if (TTLandingPageActivity.this.syw) {
                                return;
                            }
                            TTLandingPageActivity.this.finish();
                        } else {
                            TTLandingPageActivity.this.rhi.nn();
                            if (!TTLandingPageActivity.this.syw || TTLandingPageActivity.this.wbn == null) {
                                return;
                            }
                            TTLandingPageActivity.this.wbn.kq(TTLandingPageActivity.this.rhi.getWebView(), TTLandingPageActivity.this.wf);
                        }
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(mxq.rao);
        this.wee = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTLandingPageActivity.this.rhi == null || !TTLandingPageActivity.this.rhi.ubx()) {
                        return;
                    }
                    TTLandingPageActivity.this.rhi.vvw();
                    if (!TTLandingPageActivity.this.syw || TTLandingPageActivity.this.wbn == null) {
                        return;
                    }
                    TTLandingPageActivity.this.wbn.kq(TTLandingPageActivity.this.rhi.getWebView(), TTLandingPageActivity.this.wf);
                }
            });
        }
        ImageView imageView3 = (ImageView) findViewById(520093716);
        this.rjo = imageView3;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.finish();
                }
            });
        }
        this.syt = (TextView) findViewById(mxq.rul);
        com.bytedance.sdk.openadsdk.core.rhi.rhi rhiVar2 = (com.bytedance.sdk.openadsdk.core.rhi.rhi) findViewById(mxq.hlh);
        this.suf = rhiVar2;
        if (rhiVar2 != null) {
            rhiVar2.setVisibility(0);
        }
        this.tvh = (ImageView) findViewById(520093740);
        if (this.syw) {
            final com.bytedance.sdk.openadsdk.common.fax faxVar = new com.bytedance.sdk.openadsdk.common.fax(this, false);
            ImageView imageView4 = this.tvh;
            if (imageView4 != null) {
                imageView4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.7
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        faxVar.setOnMenuItemClickListener(new com.bytedance.sdk.openadsdk.common.fax.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.7.1
                            @Override // com.bytedance.sdk.openadsdk.common.fax.kq
                            public void bob() {
                                if (TTLandingPageActivity.this.rhi != null) {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    String url = TTLandingPageActivity.this.rhi.getUrl();
                                    if (!TextUtils.isEmpty(url)) {
                                        intent.setData(Uri.parse(url));
                                        com.bytedance.sdk.component.utils.oq.kq(TTLandingPageActivity.this, intent, null);
                                    }
                                    faxVar.kq();
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.common.fax.kq
                            public void fou() {
                                TTLandingPageActivity.this.bob();
                                faxVar.kq();
                            }

                            @Override // com.bytedance.sdk.openadsdk.common.fax.kq
                            public void kq() {
                                if (TTLandingPageActivity.this.rhi == null || TTLandingPageActivity.this.rhi.getWebView().getUrl() == null) {
                                    return;
                                }
                                if (TTLandingPageActivity.this.suf != null) {
                                    TTLandingPageActivity.this.suf.setVisibility(0);
                                    TTLandingPageActivity.this.suf.setProgress(0);
                                }
                                TTLandingPageActivity.this.rhi.rjo();
                                TTLandingPageActivity.this.rhi.a_(TTLandingPageActivity.this.rhi.getWebView().getUrl());
                                faxVar.kq();
                            }

                            @Override // com.bytedance.sdk.openadsdk.common.fax.kq
                            public void oq() {
                                ClipboardManager clipboardManager;
                                if (TTLandingPageActivity.this.rhi != null) {
                                    String url = TTLandingPageActivity.this.rhi.getUrl();
                                    if (!TextUtils.isEmpty(url) && (clipboardManager = (ClipboardManager) TTLandingPageActivity.this.getSystemService("clipboard")) != null) {
                                        clipboardManager.setPrimaryClip(ClipData.newPlainText("URL", url));
                                    }
                                }
                                faxVar.kq();
                            }
                        });
                        faxVar.kq(view);
                    }
                });
            }
        }
        View viewFindViewById = findViewById(mxq.jhy);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.bob();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void suf() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.bob) == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
    }

    private void syt() {
        wf wfVar = new wf(this);
        this.sns = wfVar;
        wfVar.oq(this.rhi).bob(this.nze).fou(this.mxq).kq(this.fax).oq(this.wcx).kq(this.fax.oz()).csi(this.fax.ci()).kq(this.rhi).oq("landingpage");
    }

    private void ubx() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.sns.kq("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    private void vvw() {
        try {
            if (this.oq == null) {
                sns snsVar = new sns(this.ubx, this.fax);
                this.oq = snsVar;
                snsVar.setDislikeSource("landing_page");
                this.oq.setCallback(new sns.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.10
                    @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                    public void kq(View view) {
                        TTLandingPageActivity.this.fou.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                    public void oq(View view) {
                        TTLandingPageActivity.this.fou.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                    public void kq(FilterWord filterWord) {
                        if (TTLandingPageActivity.this.csi.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTLandingPageActivity.this.csi.set(true);
                        TTLandingPageActivity.this.suf();
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.oq);
            if (this.bob == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.ubx);
                this.bob = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "LandingPageActivity", th);
        }
    }

    private void wki() {
        TTAdDislikeToast tTAdDislikeToast = this.bob;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    public void bob() {
        if (isFinishing()) {
            return;
        }
        if (this.csi.get()) {
            wki();
            return;
        }
        if (this.oq == null) {
            vvw();
        }
        sns snsVar = this.oq;
        if (snsVar != null) {
            snsVar.kq();
        }
    }

    private View kq(String str) {
        Bundle bundleKq;
        com.bytedance.sdk.component.dgq.rhi rhiVar;
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(this);
        if (Build.VERSION.SDK_INT >= 35) {
            bobVar.setFitsSystemWindows(true);
        }
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(this);
        csiVar.setOrientation(1);
        bobVar.addView(csiVar, new FrameLayout.LayoutParams(-1, -1));
        boolean zFgm = com.bytedance.sdk.openadsdk.core.sns.fou().fgm();
        this.syw = zFgm;
        uml umlVar = this.fax;
        if (umlVar != null && zFgm) {
            this.wbn = new com.bytedance.sdk.openadsdk.common.wki(this, umlVar, this.gm, false);
        }
        View nzeVar = new nze(this, new nze.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.18
            @Override // com.bytedance.sdk.openadsdk.common.nze.kq
            public View kq(Context context) {
                return (TTLandingPageActivity.this.fax == null || !TTLandingPageActivity.this.syw) ? new nn(context) : TTLandingPageActivity.this.wbn.fou();
            }
        });
        nzeVar.setId(mxq.xk);
        csiVar.addView(nzeVar, new LinearLayout.LayoutParams(-1, this.syw ? -2 : bss.oq(this, 44.0f)));
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar2 = new com.bytedance.sdk.openadsdk.core.rhi.bob(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        csiVar.addView(bobVar2, layoutParams);
        if (!com.bytedance.sdk.openadsdk.jhe.kq.kq("lp_cache_enable", false) || TextUtils.isEmpty(str)) {
            bundleKq = null;
            rhiVar = null;
        } else {
            String str2 = System.identityHashCode(this.fax) + "_" + str;
            rhiVar = fax.kq(this, str2);
            bundleKq = fax.kq(str2);
        }
        if (rhiVar == null) {
            rhiVar = new com.bytedance.sdk.component.dgq.rhi(this, com.bytedance.sdk.component.dgq.rhi.bob.LANDING_PAGE);
        } else {
            if (bundleKq != null && rhiVar.getWebView() != null) {
                rhiVar.getWebView().restoreState(bundleKq);
            }
            this.wol = true;
        }
        rhiVar.setId(mxq.rz);
        bobVar2.addView(rhiVar, new FrameLayout.LayoutParams(-1, -1));
        nze nzeVar2 = new nze(this, new nze.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.2
            @Override // com.bytedance.sdk.openadsdk.common.nze.kq
            public View kq(Context context) {
                return new com.bytedance.sdk.openadsdk.common.syt(context);
            }
        });
        nzeVar2.setId(mxq.qip);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 81;
        bobVar2.addView(nzeVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.rhi.rhi rhiVar2 = new com.bytedance.sdk.openadsdk.core.rhi.rhi(this, null, R.style.Widget.ProgressBar.Horizontal);
        rhiVar2.setId(mxq.hlh);
        rhiVar2.setProgress(1);
        rhiVar2.setVisibility(8);
        rhiVar2.setProgressDrawable(ubx.kq(this, "tt_browser_progress_style"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, bss.oq(this, 3.0f));
        layoutParams3.gravity = 49;
        bobVar2.addView(rhiVar2, layoutParams3);
        vvw vvwVar = new vvw(this);
        vvwVar.setOnlyLoading(this.yyl);
        vvwVar.setId(520093721);
        bobVar.addView(vvwVar, new FrameLayout.LayoutParams(-1, -1));
        return bobVar;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void oq() {
        dgq();
    }

    private void kq(final int i) {
        if (this.rjo == null || !nn()) {
            return;
        }
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.9
            @Override // java.lang.Runnable
            public void run() {
                bss.kq((View) TTLandingPageActivity.this.rjo, i);
            }
        });
    }
}
