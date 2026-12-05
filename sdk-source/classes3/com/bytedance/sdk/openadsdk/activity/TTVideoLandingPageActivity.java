package com.bytedance.sdk.openadsdk.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.csi.ubx;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.ibd;
import com.bytedance.sdk.component.utils.wcx;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.nze;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.rs;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.core.wol;
import com.bytedance.sdk.openadsdk.fou.vvw;
import com.bytedance.sdk.openadsdk.fou.wki;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.gm;
import com.bytedance.sdk.openadsdk.utils.jhe;
import com.bytedance.sdk.openadsdk.utils.mxq;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.facebook.share.internal.ShareConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class TTVideoLandingPageActivity extends TTBaseLandingPageActivity implements com.bytedance.sdk.openadsdk.ubx.fou {
    protected ImageView bob;
    protected wki bss;
    protected Context csi;
    protected TextView ebt;
    protected TextView fou;
    protected com.bytedance.sdk.openadsdk.fax.kq.kq.bob ha;
    protected nze ibd;
    protected RelativeLayout jhe;
    protected com.bytedance.sdk.component.dgq.rhi kq;
    protected uml mxq;
    protected com.bytedance.sdk.openadsdk.core.widget.kq nb;
    protected long nze;
    protected ImageView oq;
    protected TextView ou;
    private ILoader pfu;
    private int pms;
    protected String rhi;
    protected String rjo;
    protected Button rs;
    protected com.bytedance.sdk.openadsdk.core.wki.oq.rhi suf;
    protected wf syt;
    protected com.bytedance.sdk.openadsdk.core.widget.kq.rhi.kq syw;
    protected int ubx;
    protected TextView uml;
    protected FrameLayout vvw;
    protected String wbn;
    protected com.bytedance.sdk.openadsdk.multipro.oq.kq wol;
    private int xp;
    protected int yyl;
    protected String zfx;
    protected int wki = -1;
    protected int sns = 0;
    protected int wcx = 0;
    protected int gm = 0;
    protected int fax = 0;
    protected String mq = "ダウンロード";
    protected boolean fgm = false;
    protected boolean ktb = false;
    protected boolean wf = true;
    protected boolean xn = false;
    protected String nz = null;
    protected AtomicBoolean wee = new AtomicBoolean(true);
    protected JSONArray tvh = null;
    private final AtomicInteger oxe = new AtomicInteger(0);
    private final AtomicInteger ye = new AtomicInteger(0);
    private final AtomicInteger jq = new AtomicInteger(0);
    int ls = -1;
    protected com.bytedance.sdk.openadsdk.core.bob.kq rz = null;
    private final com.bykv.vk.openvk.kq.kq.kq.fou.bob.oq ea = new com.bykv.vk.openvk.kq.kq.kq.fou.bob.oq() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.11
        @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.oq
        public void kq(boolean z2) {
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity.fgm = z2;
            if (tTVideoLandingPageActivity.isFinishing()) {
                return;
            }
            if (!z2) {
                bss.kq((View) TTVideoLandingPageActivity.this.kq, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.vvw.getLayoutParams();
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                marginLayoutParams.width = tTVideoLandingPageActivity2.gm;
                marginLayoutParams.height = tTVideoLandingPageActivity2.fax;
                marginLayoutParams.leftMargin = tTVideoLandingPageActivity2.wcx;
                marginLayoutParams.topMargin = tTVideoLandingPageActivity2.sns;
                tTVideoLandingPageActivity2.vvw.setLayoutParams(marginLayoutParams);
                return;
            }
            bss.kq((View) TTVideoLandingPageActivity.this.kq, 8);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.vvw.getLayoutParams();
            TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity3.wcx = marginLayoutParams2.leftMargin;
            tTVideoLandingPageActivity3.sns = marginLayoutParams2.topMargin;
            tTVideoLandingPageActivity3.gm = marginLayoutParams2.width;
            tTVideoLandingPageActivity3.fax = marginLayoutParams2.height;
            marginLayoutParams2.width = -1;
            marginLayoutParams2.height = -1;
            marginLayoutParams2.topMargin = 0;
            marginLayoutParams2.leftMargin = 0;
            tTVideoLandingPageActivity3.vvw.setLayoutParams(marginLayoutParams2);
        }
    };
    private final ibd.kq qip = new ibd.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2
        @Override // com.bytedance.sdk.component.utils.ibd.kq
        public void kq(Context context, Intent intent, boolean z2, final int i) {
            nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2.1
                @Override // java.lang.Runnable
                public void run() {
                    kq(i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void kq(int i) {
            com.bytedance.sdk.component.dgq.rhi rhiVar;
            String str;
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            if (tTVideoLandingPageActivity.yyl == 0 && i != 0 && (rhiVar = tTVideoLandingPageActivity.kq) != null && (str = tTVideoLandingPageActivity.nz) != null) {
                rhiVar.a_(str);
            }
            com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar2 = TTVideoLandingPageActivity.this.suf;
            if (rhiVar2 != null && rhiVar2.getNativeVideoController() != null) {
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                if (!tTVideoLandingPageActivity2.ktb && tTVideoLandingPageActivity2.yyl != i) {
                    tTVideoLandingPageActivity2.suf.getNativeVideoController().bob(i);
                }
            }
            TTVideoLandingPageActivity.this.yyl = i;
        }
    };

    @SuppressLint({"StaticFieldLeak"})
    public static class kq extends AsyncTask<Void, Void, Drawable> {
        private final Bitmap kq;
        private final WeakReference<com.bykv.vk.openvk.kq.kq.kq.fou.oq> oq;

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public Drawable doInBackground(Void... voidArr) {
            try {
                Bitmap bitmapKq = com.bytedance.sdk.component.adexpress.fou.kq.kq(sns.kq(), this.kq, 25);
                if (bitmapKq == null) {
                    return null;
                }
                return new BitmapDrawable(sns.kq().getResources(), bitmapKq);
            } catch (Throwable th) {
                fax.bob("TTVideoLandingPage", th.getMessage());
                return null;
            }
        }

        private kq(Bitmap bitmap, com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar) {
            this.kq = bitmap;
            this.oq = new WeakReference<>(oqVar);
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Drawable drawable) {
            WeakReference<com.bykv.vk.openvk.kq.kq.kq.fou.oq> weakReference;
            if (drawable == null || (weakReference = this.oq) == null || weakReference.get() == null) {
                return;
            }
            this.oq.get().kq(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fax() {
        return !TextUtils.isEmpty(this.nz) && this.nz.contains("__luban_sdk");
    }

    private boolean gm() {
        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar = this.suf;
        if (rhiVar == null || rhiVar.getNativeVideoController() == null) {
            return true;
        }
        return this.suf.getNativeVideoController().wki();
    }

    private void mq() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.syt.kq("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    private void mxq() {
        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar;
        if (this.fgm && (rhiVar = this.suf) != null && rhiVar.getNativeVideoController() != null) {
            this.suf.getNativeVideoController().csi(null, null);
            this.fgm = false;
        } else if (!fax() || this.wee.getAndSet(true)) {
            super.onBackPressed();
        } else {
            mq();
            kq(0);
        }
    }

    private void nze() {
        wf wfVar = new wf(this);
        this.syt = wfVar;
        wfVar.oq(this.kq).bob(this.rhi).fou(this.rjo).oq(this.ubx).kq(this.mxq).kq(this.mxq.oz()).kq(this.kq).oq("landingpage_split_screen").csi(this.mxq.ci());
    }

    private void sns() {
        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar = this.suf;
        if (rhiVar == null || rhiVar.getNativeVideoController() == null || gm()) {
            return;
        }
        this.suf.suf();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void suf() {
        uml umlVar = this.mxq;
        if (umlVar == null || umlVar.wqw() != 4) {
            return;
        }
        this.ibd.setVisibility(0);
        Button button = (Button) findViewById(mxq.mz);
        this.rs = button;
        if (button != null) {
            kq(fou());
            this.rs.setOnClickListener(this.rz);
            this.rs.setOnTouchListener(this.rz);
        }
    }

    private void wcx() {
        if (this.suf == null || gm()) {
            return;
        }
        this.suf.suf();
    }

    public abstract View bob();

    public int dgq() {
        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar = this.suf;
        if (rhiVar == null || rhiVar.getNativeVideoController() == null) {
            return 0;
        }
        return this.suf.getNativeVideoController().nn();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean kq() {
        return true;
    }

    public void nn() {
        String strFsp;
        uml umlVar = this.mxq;
        if (umlVar == null || umlVar.wqw() != 4) {
            return;
        }
        bss.kq((View) this.jhe, 0);
        if (!TextUtils.isEmpty(this.mxq.gg())) {
            strFsp = this.mxq.gg();
        } else if (TextUtils.isEmpty(this.mxq.be())) {
            strFsp = !TextUtils.isEmpty(this.mxq.fsp()) ? this.mxq.fsp() : "";
        } else {
            strFsp = this.mxq.be();
        }
        if (this.mxq.qvq() != null && this.mxq.qvq().kq() != null) {
            bss.kq((View) this.nb, 0);
            bss.kq((View) this.uml, 4);
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.mxq.qvq(), this.nb, this.mxq);
        } else if (!TextUtils.isEmpty(strFsp)) {
            bss.kq((View) this.nb, 4);
            bss.kq((View) this.uml, 0);
            this.uml.setText(strFsp.substring(0, 1));
        }
        if (!TextUtils.isEmpty(this.mxq.jqv())) {
            this.ebt.setText(this.mxq.jqv());
        }
        if (!TextUtils.isEmpty(strFsp)) {
            this.ou.setText(strFsp);
        }
        bss.kq((View) this.ou, 0);
        bss.kq((View) this.ebt, 0);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        mxq();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        suf();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        String strGg;
        super.onCreate(bundle);
        if (!suf.csi()) {
            finish();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
        try {
            sns.oq(this);
        } catch (Throwable unused2) {
        }
        this.yyl = wcx.bob(getApplicationContext());
        try {
            setContentView(bob());
            this.csi = this;
            Intent intent = getIntent();
            this.xn = intent.getBooleanExtra("video_is_auto_play", true);
            if (bundle != null && bundle.getLong("video_play_position") > 0) {
                this.nze = bundle.getLong("video_play_position", 0L);
            }
            String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_DATA);
            if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
                String stringExtra2 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra2 != null) {
                    try {
                        this.mxq = com.bytedance.sdk.openadsdk.core.oq.kq(new JSONObject(stringExtra2));
                    } catch (Exception unused3) {
                    }
                }
                uml umlVar = this.mxq;
                if (umlVar != null) {
                    this.wki = umlVar.pcj();
                }
                this.rhi = intent.getStringExtra("adid");
                this.rjo = intent.getStringExtra("log_extra");
                strGg = intent.getStringExtra("web_title");
                this.wbn = intent.getStringExtra("gecko_id");
                this.zfx = intent.getStringExtra("event_tag");
                this.ubx = intent.getIntExtra(ShareConstants.FEED_SOURCE_PARAM, -1);
                this.nz = intent.getStringExtra("url");
            } else {
                uml umlVarKq = rs.kq().kq(rs.kq(intent));
                this.mxq = umlVarKq;
                if (umlVarKq != null) {
                    this.wki = umlVarKq.pcj();
                    this.rhi = this.mxq.dra();
                    this.rjo = this.mxq.jnr();
                    strGg = this.mxq.gg();
                    this.wbn = this.mxq.ugp();
                    this.nz = this.mxq.ubx();
                    this.ubx = this.mxq.wki();
                    this.zfx = this.mxq.vvw();
                } else {
                    strGg = null;
                }
            }
            if (this.mxq == null) {
                finish();
                return;
            }
            if (!TextUtils.isEmpty(this.wbn)) {
                this.pfu = com.bytedance.sdk.openadsdk.rjo.oq.kq().oq();
                int iKq = com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(this.pfu, this.wbn);
                this.pms = iKq;
                this.xp = iKq > 0 ? 2 : 0;
            }
            if (stringExtra != null) {
                try {
                    this.wol = com.bytedance.sdk.openadsdk.multipro.oq.kq.kq(new JSONObject(stringExtra));
                } catch (Exception unused4) {
                }
                com.bytedance.sdk.openadsdk.multipro.oq.kq kqVar = this.wol;
                if (kqVar != null) {
                    this.nze = kqVar.rjo;
                }
            }
            if (bundle != null) {
                this.mxq = rs.kq().kq(bundle.getInt("meta_index", -1));
                long j = bundle.getLong("video_play_position");
                if (j > 0) {
                    this.nze = j;
                }
            }
            csi();
            ubx();
            nze();
            kq(4);
            if (this.kq != null) {
                com.bytedance.sdk.openadsdk.core.widget.kq.bob.kq(this.csi).kq(true).oq(false).kq(this.kq.getWebView());
                wki wkiVarOq = new wki(this.mxq, this.kq.getWebView(), new vvw() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.1
                    @Override // com.bytedance.sdk.openadsdk.fou.vvw
                    public void kq(int i) {
                        com.bytedance.sdk.openadsdk.fou.bob.kq.kq(TTVideoLandingPageActivity.this.pms, TTVideoLandingPageActivity.this.jq.get(), TTVideoLandingPageActivity.this.ye.get(), TTVideoLandingPageActivity.this.oxe.get() - TTVideoLandingPageActivity.this.ye.get(), TTVideoLandingPageActivity.this.mxq, "landingpage_split_screen", i);
                    }
                }, this.xp).oq(true);
                this.bss = wkiVarOq;
                this.syw = wkiVarOq.kq;
                wkiVarOq.kq("landingpage_split_screen");
            }
            com.bytedance.sdk.component.dgq.rhi rhiVar = this.kq;
            if (rhiVar != null) {
                rhiVar.setLandingPage(true);
                this.kq.setTag("landingpage_split_screen");
                this.kq.setMaterialMeta(this.mxq.sv());
                this.kq.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.kq.csi(this.csi, this.syt, this.rhi, this.bss, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.4
                    @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                        try {
                            if (TextUtils.isEmpty(TTVideoLandingPageActivity.this.wbn)) {
                                return super.shouldInterceptRequest(webView, str);
                            }
                            TTVideoLandingPageActivity.this.oxe.incrementAndGet();
                            WebResourceResponseModel webResourceResponseModelKq = com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(TTVideoLandingPageActivity.this.pfu, TTVideoLandingPageActivity.this.wbn, str);
                            if (webResourceResponseModelKq != null && webResourceResponseModelKq.getWebResourceResponse() != null) {
                                TTVideoLandingPageActivity.this.ye.incrementAndGet();
                                return webResourceResponseModelKq.getWebResourceResponse();
                            }
                            if (webResourceResponseModelKq != null && webResourceResponseModelKq.getMsg() == 2) {
                                TTVideoLandingPageActivity.this.jq.incrementAndGet();
                            }
                            return super.shouldInterceptRequest(webView, str);
                        } catch (Throwable th) {
                            fax.kq("TTVideoLandingPage", "shouldInterceptRequest url error", th);
                            return super.shouldInterceptRequest(webView, str);
                        }
                    }
                });
                com.bytedance.sdk.component.dgq.rhi rhiVar2 = this.kq;
                rhiVar2.setUserAgentString(gm.kq(rhiVar2.getWebView(), BuildConfig.VERSION_CODE));
            }
            com.bytedance.sdk.component.dgq.rhi rhiVar3 = this.kq;
            if (rhiVar3 != null) {
                rhiVar3.setMixedContentMode(0);
            }
            com.bytedance.sdk.openadsdk.fou.bob.kq(this.mxq, "landingpage_split_screen", this.xp);
            jhe.kq(this.kq, this.nz);
            this.kq.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.kq.fou(this.syt, this.bss) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.kq.fou, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    super.onProgressChanged(webView, i);
                }
            });
            this.kq.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.6
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    com.bytedance.sdk.openadsdk.fax.kq.kq.bob bobVar = tTVideoLandingPageActivity.ha;
                    if (bobVar != null) {
                        bobVar.kq(tTVideoLandingPageActivity.mxq);
                    }
                }
            });
            TextView textView = this.fou;
            if (textView != null) {
                if (TextUtils.isEmpty(strGg)) {
                    strGg = com.bytedance.sdk.component.utils.uml.kq(this, "tt_web_title_default");
                }
                textView.setText(strGg);
            }
            vvw();
            rhi();
            suf();
            com.bytedance.sdk.openadsdk.fou.bob.kq.kq(SystemClock.elapsedRealtime() - jElapsedRealtime, this.mxq, "landingpage_split_screen", this.pfu, this.wbn);
        } catch (Throwable unused5) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        wki();
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
            this.mxq.vvw(false);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.kq;
        if (rhiVar != null) {
            wol.kq(rhiVar.getWebView());
        }
        this.kq = null;
        wf wfVar = this.syt;
        if (wfVar != null) {
            wfVar.vvw();
        }
        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar2 = this.suf;
        if (rhiVar2 != null && rhiVar2.getNativeVideoController() != null) {
            this.suf.getNativeVideoController().csi();
        }
        this.suf = null;
        this.mxq = null;
        wki wkiVar = this.bss;
        if (wkiVar != null) {
            wkiVar.fou(true);
        }
        if (!TextUtils.isEmpty(this.wbn)) {
            com.bytedance.sdk.openadsdk.fou.bob.kq.kq(this.ye.get(), this.oxe.get(), this.mxq);
        }
        com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(this.pfu);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        wcx();
        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar = this.suf;
        if (rhiVar == null || rhiVar.getNativeVideoController() == null) {
            return;
        }
        kq(this.suf.getNativeVideoController());
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.wf) {
            sns();
        }
        this.wf = false;
        wf wfVar = this.syt;
        if (wfVar != null) {
            wfVar.ubx();
        }
        wki wkiVar = this.bss;
        if (wkiVar != null) {
            wkiVar.rjo();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        int iKq = this.mxq != null ? rs.kq().kq(this.mxq) : -1;
        this.ls = iKq;
        bundle.putInt("meta_index", iKq);
        bundle.putLong("video_play_position", this.nze);
        bundle.putBoolean("is_complete", this.ktb);
        long jRhi = this.nze;
        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar = this.suf;
        if (rhiVar != null && rhiVar.getNativeVideoController() != null) {
            jRhi = this.suf.getNativeVideoController().rhi();
        }
        bundle.putLong("video_play_position", jRhi);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.ls >= 0) {
            rs.kq().bob(this.ls);
            this.ls = -1;
        }
        com.bytedance.sdk.openadsdk.utils.fou.kq(this, this.mxq);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        wki wkiVar = this.bss;
        if (wkiVar != null) {
            wkiVar.syt();
        }
    }

    public abstract boolean rjo();

    public long syt() {
        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar = this.suf;
        if (rhiVar == null || rhiVar.getNativeVideoController() == null) {
            return 0L;
        }
        return this.suf.getNativeVideoController().dgq();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void ubx() {
        if (this.mxq == null) {
            return;
        }
        this.ha = com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(this, this.zfx);
        com.bytedance.sdk.openadsdk.core.bob.kq kqVar = new com.bytedance.sdk.openadsdk.core.bob.kq(this, this.mxq, this.zfx, this.ubx);
        this.rz = kqVar;
        kqVar.kq(false);
        this.rz.bob(true);
        this.ebt.setOnClickListener(this.rz);
        this.ebt.setOnTouchListener(this.rz);
        this.rz.kq(this.ha);
    }

    public void vvw() {
        ibd.kq(this.qip, this.csi);
    }

    public void wki() {
        try {
            ibd.kq(this.qip);
        } catch (Exception unused) {
        }
    }

    public void csi() {
        this.ibd = (nze) findViewById(mxq.qip);
        this.kq = (com.bytedance.sdk.component.dgq.rhi) findViewById(mxq.rz);
        ImageView imageView = (ImageView) findViewById(520093720);
        this.oq = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JSONObject jSONObjectKq;
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    if (tTVideoLandingPageActivity.kq != null) {
                        com.bytedance.sdk.openadsdk.core.widget.kq.rhi.kq kqVar = tTVideoLandingPageActivity.syw;
                        if (kqVar != null) {
                            kqVar.kq();
                        }
                        if (TTVideoLandingPageActivity.this.kq.dgq()) {
                            TTVideoLandingPageActivity.this.kq.nn();
                            return;
                        }
                        if (TTVideoLandingPageActivity.this.fax()) {
                            TTVideoLandingPageActivity.this.onBackPressed();
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar = TTVideoLandingPageActivity.this.suf;
                        if (rhiVar == null || rhiVar.getNativeVideoController() == null) {
                            jSONObjectKq = null;
                        } else {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                            jSONObjectKq = com.bytedance.sdk.openadsdk.utils.wol.kq(tTVideoLandingPageActivity2.mxq, tTVideoLandingPageActivity2.suf.getNativeVideoController().rjo(), TTVideoLandingPageActivity.this.suf.getNativeVideoController().ubx());
                        }
                        JSONObject jSONObject = jSONObjectKq;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.fou.bob.kq(tTVideoLandingPageActivity3.mxq, "embeded_ad", "detail_back", tTVideoLandingPageActivity3.syt(), TTVideoLandingPageActivity.this.dgq(), jSONObject, (com.bytedance.sdk.openadsdk.fou.rjo) null);
                        TTVideoLandingPageActivity.this.finish();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar = this.suf;
        if (rhiVar != null) {
            rhiVar.setIsAutoPlay(this.xn);
        }
        ImageView imageView2 = (ImageView) findViewById(mxq.bss);
        this.bob = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JSONObject jSONObjectKq;
                    com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar2 = TTVideoLandingPageActivity.this.suf;
                    if (rhiVar2 != null) {
                        if (rhiVar2.getNativeVideoController() != null) {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                            jSONObjectKq = com.bytedance.sdk.openadsdk.utils.wol.kq(tTVideoLandingPageActivity.mxq, tTVideoLandingPageActivity.suf.getNativeVideoController().rjo(), TTVideoLandingPageActivity.this.suf.getNativeVideoController().ubx());
                        } else {
                            jSONObjectKq = null;
                        }
                        JSONObject jSONObject = jSONObjectKq;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.fou.bob.kq(tTVideoLandingPageActivity2.mxq, "embeded_ad", "detail_skip", tTVideoLandingPageActivity2.syt(), TTVideoLandingPageActivity.this.dgq(), jSONObject, (com.bytedance.sdk.openadsdk.fou.rjo) null);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.fou = (TextView) findViewById(mxq.rul);
        this.vvw = (FrameLayout) findViewById(mxq.wol);
        this.jhe = (RelativeLayout) findViewById(mxq.wee);
        this.uml = (TextView) findViewById(mxq.wbn);
        this.ou = (TextView) findViewById(mxq.syw);
        this.ebt = (TextView) findViewById(mxq.ls);
        this.nb = (com.bytedance.sdk.openadsdk.core.widget.kq) findViewById(mxq.tvh);
        nn();
    }

    public String fou() {
        uml umlVar = this.mxq;
        if (umlVar != null && !TextUtils.isEmpty(umlVar.jqv())) {
            this.mq = this.mxq.jqv();
        }
        return this.mq;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void oq() {
        mxq();
    }

    public void rhi() {
        if (rjo()) {
            try {
                com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar = new com.bytedance.sdk.openadsdk.core.wki.oq.rhi(this.csi, this.mxq, true, null);
                this.suf = rhiVar;
                if (rhiVar.getNativeVideoController() != null) {
                    this.suf.getNativeVideoController().kq(false);
                }
                if (this.ktb) {
                    this.vvw.setVisibility(0);
                    this.vvw.removeAllViews();
                    this.vvw.addView(this.suf);
                    this.suf.oq(true);
                } else {
                    if (!this.xn) {
                        this.nze = 0L;
                    }
                    if (this.wol != null && this.suf.getNativeVideoController() != null) {
                        this.suf.getNativeVideoController().bob(this.wol.rjo);
                        this.suf.getNativeVideoController().fou(this.wol.csi);
                        this.suf.kq(sns.fou().bob(String.valueOf(this.mxq.tt())), "landingPageInit");
                    }
                    if (this.suf.kq(this.nze, this.wf, this.ktb)) {
                        this.vvw.setVisibility(0);
                        this.vvw.removeAllViews();
                        this.vvw.addView(this.suf);
                    }
                    if (this.suf.getNativeVideoController() != null) {
                        this.suf.getNativeVideoController().kq(false);
                        this.suf.getNativeVideoController().kq(this.ea);
                    }
                }
                String strKq = this.mxq.kiq().get(0).kq();
                com.bytedance.sdk.openadsdk.nn.fou.kq().kq(strKq).kq(this.mxq.kiq().get(0).oq()).oq(this.mxq.kiq().get(0).bob()).csi(bss.csi(sns.kq())).fou(bss.bob(sns.kq())).bob(2).kq(new com.bytedance.sdk.openadsdk.nn.oq(this.mxq, strKq, new com.bytedance.sdk.component.csi.mxq() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.10
                    @Override // com.bytedance.sdk.component.csi.mxq
                    public void kq(int i, String str, @Nullable Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.csi.mxq
                    public void kq(ubx ubxVar) {
                        try {
                            Object objOq = ubxVar.oq();
                            if (objOq instanceof Bitmap) {
                                new kq((Bitmap) objOq, TTVideoLandingPageActivity.this.suf.getNativeVideoController().vvw()).execute(new Void[0]);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }), 4);
                this.suf.findViewById(520093726).setOnTouchListener(null);
                this.suf.findViewById(520093726).setOnClickListener(null);
            } catch (Exception e) {
                fax.bob("TTVideoLandingPage", e.getMessage());
                if (this.suf == null) {
                    ApmHelper.reportCustomError("mNativeVideoTsView is null", "FUNCTION EXCEPTION", e);
                }
            }
            if (this.yyl == 0) {
                try {
                    Toast.makeText(this, com.bytedance.sdk.component.utils.uml.kq(this, "tt_no_network"), 0).show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    private void kq(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.rs) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.7
            @Override // java.lang.Runnable
            public void run() {
                TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                if (tTVideoLandingPageActivity.rs == null || tTVideoLandingPageActivity.isFinishing()) {
                    return;
                }
                TTVideoLandingPageActivity.this.rs.setText(str);
            }
        });
    }

    private void kq(com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar) {
        this.ktb = this.ktb || bobVar.wki();
        Boolean bool = Boolean.TRUE;
        com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_video_is_update_flag", bool);
        com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(this.ktb));
        com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(bobVar.rhi()));
        com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(bobVar.dgq() + bobVar.rjo()));
        com.bytedance.sdk.openadsdk.multipro.fou.kq.kq("sp_multi_native_video_data", "key_video_duration", Long.valueOf(bobVar.dgq()));
    }

    private void kq(final int i) {
        if (this.bob == null || !fax()) {
            return;
        }
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                bss.kq((View) TTVideoLandingPageActivity.this.bob, i);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.ubx.fou
    public void kq(boolean z2, JSONArray jSONArray) {
        if (!z2 || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.tvh = jSONArray;
    }
}
