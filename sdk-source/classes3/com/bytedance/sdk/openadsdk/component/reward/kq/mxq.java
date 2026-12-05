package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.fou.gm;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.jhe;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.share.internal.ShareConstants;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class mxq implements com.bytedance.sdk.openadsdk.wki.syt {
    protected String bob;
    private long bss;
    private boolean ea;
    private View fax;
    com.bytedance.sdk.openadsdk.fou.wki fou;
    private boolean gm;
    private final com.bytedance.sdk.openadsdk.component.reward.kq.kq ha;
    private float jhe;
    private com.bytedance.sdk.openadsdk.core.widget.kq.rhi.kq jq;
    wf kq;
    private ILoader ls;
    private View mq;
    private long nb;
    private final String nn;
    private boolean nz;
    private com.bytedance.sdk.component.dgq.rhi nze;
    private com.bytedance.sdk.openadsdk.common.csi pms;
    protected com.bytedance.sdk.openadsdk.fou.fou.csi rjo;
    private int suf;
    private String syw;
    private int tvh;
    private int ubx;
    private float uml;
    private final boolean vvw;
    private boolean wcx;
    private boolean wf;
    private int wki;
    private boolean xn;
    private boolean xp;
    private boolean ye;
    private boolean yyl;
    private com.bytedance.sdk.openadsdk.core.widget.kq.csi zfx;
    protected boolean oq = true;
    private boolean mxq = false;
    private final AtomicBoolean sns = new AtomicBoolean(true);
    int csi = 0;
    String rhi = "";
    boolean syt = false;
    private SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> ou = new SparseArray<>();
    private boolean ebt = true;
    private float ibd = -1.0f;
    private float rs = -1.0f;
    private boolean fgm = false;
    private long ktb = 0;
    private long wol = -1;
    private volatile int wee = 0;
    private int wbn = -1;
    private volatile int rz = 0;
    private volatile int pfu = 0;
    private long oxe = 0;
    public boolean dgq = false;
    private int qip = -1;

    public static class bob implements com.bytedance.sdk.openadsdk.wki.nn {
        private final com.bytedance.sdk.component.dgq.rhi kq;

        @Override // com.bytedance.sdk.openadsdk.wki.nn
        public void kq() {
            com.bytedance.sdk.component.dgq.rhi rhiVar = this.kq;
            if (rhiVar == null) {
                return;
            }
            rhiVar.nze();
        }

        @Override // com.bytedance.sdk.openadsdk.wki.nn
        public void oq() {
            com.bytedance.sdk.component.dgq.rhi rhiVar = this.kq;
            if (rhiVar == null) {
                return;
            }
            rhiVar.wcx();
        }

        private bob(com.bytedance.sdk.component.dgq.rhi rhiVar) {
            this.kq = rhiVar;
        }
    }

    public interface fou {
        void kq(WebView webView, String str);
    }

    public static class oq implements com.bytedance.sdk.openadsdk.wki.kq {
        private final View kq;

        public oq(View view) {
            this.kq = view;
        }

        @Override // com.bytedance.sdk.openadsdk.wki.kq
        public int kq() {
            View view = this.kq;
            int measuredHeight = view != null ? view.getMeasuredHeight() : -1;
            return measuredHeight <= 0 ? bss.csi(com.bytedance.sdk.openadsdk.core.sns.kq()) : measuredHeight;
        }

        @Override // com.bytedance.sdk.openadsdk.wki.kq
        public int oq() {
            View view = this.kq;
            int measuredWidth = view != null ? view.getMeasuredWidth() : -1;
            return measuredWidth <= 0 ? bss.bob(com.bytedance.sdk.openadsdk.core.sns.kq()) : measuredWidth;
        }
    }

    public mxq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        this.ha = kqVar;
        this.nn = kqVar.csi;
        this.vvw = kqVar.fou;
    }

    private com.bytedance.sdk.openadsdk.fou.fou.csi nz() {
        return new gm(2, this.vvw ? "rewarded_video" : "fullscreen_interstitial_ad", this.ha.oq);
    }

    public static /* synthetic */ int suf(mxq mxqVar) {
        int i = mxqVar.wee;
        mxqVar.wee = i + 1;
        return i;
    }

    public static /* synthetic */ int ubx(mxq mxqVar) {
        int i = mxqVar.rz;
        mxqVar.rz = i + 1;
        return i;
    }

    public static /* synthetic */ int wki(mxq mxqVar) {
        int i = mxqVar.pfu;
        mxqVar.pfu = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xn() {
        this.wf = true;
        this.ea = false;
        this.ha.wee.removeMessages(600);
        this.ha.wee.removeMessages(700);
        this.ha.wee.removeMessages(900);
        this.ha.ktb.fou(false);
        this.ha.mxq.set(true);
        this.ha.xk.wki();
        uml umlVar = this.ha.oq;
        umlVar.bz();
        if (umlVar.bz() || !wol.syt(ha.kq(umlVar))) {
            return;
        }
        View viewNn = this.ha.xn.nn();
        View.OnClickListener onClickListener = (View.OnClickListener) viewNn.getTag(viewNn.getId());
        if (onClickListener != null) {
            kq kqVar = new kq(this.ha, viewNn, onClickListener);
            viewNn.setOnClickListener(kqVar);
            viewNn.setOnTouchListener(kqVar);
        }
    }

    public boolean fgm() {
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.nze;
        return rhiVar == null || rhiVar.getWebView() == null;
    }

    public boolean ha() {
        return this.ea;
    }

    public boolean ktb() {
        return this.wf;
    }

    public boolean rs() {
        return this.wcx && this.sns.get();
    }

    public boolean wf() {
        return this.dgq;
    }

    public void zfx() {
        com.bytedance.sdk.openadsdk.fou.wki wkiVar = this.fou;
        if (wkiVar != null) {
            wkiVar.csi();
        }
    }

    public wf dgq() {
        return this.kq;
    }

    public void ebt() {
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.nn();
        }
    }

    public boolean fax() {
        if (uml.bob(this.ha.oq)) {
            return this.xn && !this.nz && this.ha.zfx.vvw();
        }
        return this.xn && !this.nz && this.sns.get() && this.wcx;
    }

    public String gm() {
        return this.rhi;
    }

    public boolean ibd() {
        wf wfVar = this.kq;
        if (wfVar == null) {
            return false;
        }
        return wfVar.dgq();
    }

    public void jhe() {
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.rjo();
        }
    }

    public void mq() {
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.syt();
        }
    }

    public void mxq() {
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.nze;
        if (rhiVar != null) {
            rhiVar.nze();
        }
        if (this.wol > 0) {
            this.bss += SystemClock.elapsedRealtime() - this.wol;
            this.wol = 0L;
        }
        wf wfVar = this.kq;
        if (wfVar != null) {
            wfVar.kq(false);
            oq(this.kq, false);
            kq(this.kq, true, false);
        }
    }

    public boolean nb() {
        return this.syt;
    }

    public void nn() {
        com.bytedance.sdk.openadsdk.activity.syt sytVar;
        uml umlVar = this.ha.oq;
        String strSyt = umlVar.syt();
        if (!TextUtils.isEmpty(strSyt) && (sytVar = this.ha.aq) != null && (sytVar.wol() || this.ha.aq.tvh().ou())) {
            this.bob = strSyt;
        } else if (ha.csi(umlVar)) {
            com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVarJob = umlVar.job();
            if (oqVarJob != null) {
                this.bob = oqVarJob.vvw();
            }
        } else {
            this.bob = ha.vvw(umlVar);
        }
        String strKq = kq(this.bob, umlVar, this.ubx, this.suf, this.wki);
        this.bob = strKq;
        if (TextUtils.isEmpty(strKq)) {
            return;
        }
        this.xn = this.bob.contains("use_second_endcard=1");
    }

    public void nze() {
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.dgq();
        }
        com.bytedance.sdk.openadsdk.fou.wki wkiVar = this.fou;
        if (wkiVar != null) {
            wkiVar.syt();
        }
    }

    public void ou() {
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.bob();
            this.rjo.fou();
        }
    }

    public void rjo() {
        this.kq.kq("showPlayableEndCardOverlay", (JSONObject) null);
        this.ha.wee.sendEmptyMessageDelayed(600, 1000L);
        this.ha.wee.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.mxq.10
            @Override // java.lang.Runnable
            public void run() {
                mxq.this.xn();
            }
        }, 1000L);
        com.bytedance.sdk.openadsdk.utils.suf sufVar = this.ha.uaj;
        if (sufVar != null) {
            sufVar.kq(0L);
        }
    }

    public void sns() {
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.nze;
        if (rhiVar != null) {
            rhiVar.wki();
        }
        if (this.wol == 0) {
            this.wol = SystemClock.elapsedRealtime();
        }
        uml umlVar = this.ha.oq;
        wf wfVar = this.kq;
        if (wfVar != null) {
            wfVar.ubx();
            com.bytedance.sdk.component.dgq.rhi rhiVar2 = this.nze;
            if (rhiVar2 != null) {
                if (rhiVar2.getVisibility() == 0) {
                    this.kq.kq(true);
                    oq(this.kq, true);
                    kq(this.kq, false, true);
                    if (ha.syt(umlVar) && !this.wf && this.ha.oq.bz()) {
                        rjo();
                    }
                } else {
                    this.kq.kq(false);
                    oq(this.kq, false);
                    kq(this.kq, true, false);
                }
            }
        }
        com.bytedance.sdk.openadsdk.fou.wki wkiVar = this.fou;
        if (wkiVar != null) {
            wkiVar.rjo();
        }
    }

    public boolean suf() {
        return this.wcx;
    }

    public com.bytedance.sdk.component.dgq.rhi syt() {
        return this.nze;
    }

    public void ubx() {
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.nze;
        if (rhiVar != null) {
            com.bytedance.sdk.component.utils.ha.kq(rhiVar);
        }
        uml umlVar = this.ha.oq;
        long j = this.bss;
        if (j > 0) {
            if (this.wol > 0) {
                this.bss = j + (SystemClock.elapsedRealtime() - this.wol);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("endcard_overlay_render_type", uml.bob(umlVar) ? 7 : 0);
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.fou.bob.kq(this.ha.oq, this.nn, "second_endcard_duration", jSONObject, this.bss);
        }
        this.nze = null;
        if (this.rjo != null && !fax.fou(umlVar) && !fax.rjo(umlVar) && !uml.bob(umlVar)) {
            this.rjo.kq(true);
            this.rjo.vvw();
        }
        wf wfVar = this.kq;
        if (wfVar != null) {
            wfVar.vvw();
        }
        com.bytedance.sdk.openadsdk.fou.wki wkiVar = this.fou;
        if (wkiVar != null) {
            wkiVar.fou(umlVar.iaf());
        }
        DeviceUtils.AudioInfoReceiver.oq(this);
    }

    public void uml() {
        com.bytedance.sdk.openadsdk.fou.wki wkiVar = this.fou;
        if (wkiVar != null) {
            wkiVar.kq(System.currentTimeMillis());
        }
    }

    public boolean vvw() {
        String str = this.bob;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    public int wcx() {
        return this.csi;
    }

    public boolean wki() {
        return this.sns.get();
    }

    public void csi() {
        if (ha.csi(this.ha.oq) && this.ha.rhg) {
            return;
        }
        rhi();
    }

    public void rhi() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.ha;
        uml umlVar = kqVar.oq;
        if (TextUtils.isEmpty(uml.kq(kqVar.bss, umlVar))) {
            if (umlVar != null && !umlVar.xn() && this.ls == null && vvw()) {
                this.syw = umlVar.ugp();
                this.ls = com.bytedance.sdk.openadsdk.rjo.oq.kq().oq();
                int iKq = com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(this.ls, this.syw);
                this.tvh = iKq;
                this.wbn = iKq > 0 ? 2 : 0;
                if (!TextUtils.isEmpty(this.syw)) {
                    com.bytedance.sdk.openadsdk.fou.wki wkiVar = this.fou;
                    if (wkiVar != null) {
                        wkiVar.kq(this.wbn);
                    }
                    com.bytedance.sdk.openadsdk.fou.bob.kq.kq(this.oxe, umlVar, "landingpage_endcard", this.ls, this.syw);
                }
            }
            if ((!TextUtils.isEmpty(this.bob) && this.bob.contains("play.google.com/store")) || ((umlVar != null && !umlVar.ls() && fax.syt(umlVar)) || fax.rjo(umlVar))) {
                this.syt = true;
                return;
            }
            Log.d("TTAD.RFWVM", "preLoadEndCardForce: return mShouldPreloadEndCard " + this.oq + ",webViewIsLoading " + this.xp);
            if (this.oq) {
                boolean z2 = this.ha.wj;
                if (this.nze != null && ((z2 || !TextUtils.isEmpty(this.bob)) && uml.oq(umlVar))) {
                    if (this.xp) {
                        return;
                    }
                    String str = this.bob + "&is_pre_render=1";
                    com.bytedance.sdk.openadsdk.fou.wki wkiVar2 = this.fou;
                    if (wkiVar2 != null) {
                        wkiVar2.fou();
                    }
                    jhe.kq(this.nze, str);
                    this.xp = true;
                    return;
                }
                if (uml.bob(umlVar)) {
                    this.ha.zfx.bob();
                }
            }
        }
    }

    public boolean bob() {
        return this.yyl;
    }

    public boolean fou() {
        return this.nz;
    }

    public void oq() {
        this.fax = this.ha.yyl.findViewById(R.id.content);
        com.bytedance.sdk.component.dgq.rhi rhiVar = (com.bytedance.sdk.component.dgq.rhi) this.ha.nz.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.mxq);
        this.nze = rhiVar;
        if (rhiVar != null && uml.oq(this.ha.oq)) {
            this.nze.csi();
        } else {
            bss.kq((View) this.nze, 8);
        }
        com.bytedance.sdk.component.dgq.rhi rhiVar2 = this.nze;
        if (rhiVar2 != null) {
            rhiVar2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.mxq.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (mxq.this.nze == null || mxq.this.nze.getViewTreeObserver() == null) {
                        return;
                    }
                    mxq.this.nze.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int measuredWidth = mxq.this.nze.getMeasuredWidth();
                    int measuredHeight = mxq.this.nze.getMeasuredHeight();
                    if (mxq.this.nze.getVisibility() == 0) {
                        mxq.this.kq(measuredWidth, measuredHeight);
                    }
                }
            });
        }
    }

    public void bob(boolean z2) {
        oq(this.kq, z2);
    }

    public void csi(boolean z2) {
        if (this.kq == null || this.ha.yyl.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z2);
            this.kq.kq("volumeChange", jSONObject);
        } catch (Exception unused) {
        }
    }

    public void fou(boolean z2) {
        if (ha.oq(this.ha.oq)) {
            return;
        }
        csi(z2);
    }

    public static class kq extends com.bytedance.sdk.openadsdk.core.bob.kq implements com.bytedance.sdk.openadsdk.core.bob.oq.kq {
        private final View.OnClickListener bob;
        private final com.bytedance.sdk.openadsdk.component.reward.kq.kq kq;
        private final View oq;

        public kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar, View view, View.OnClickListener onClickListener) {
            super(kqVar.yyl, kqVar.oq, kqVar.csi, kqVar.fou ? 7 : 5);
            this.kq = kqVar;
            this.oq = view;
            this.bob = onClickListener;
            HashMap map = new HashMap();
            map.put("close_auto_click", Boolean.TRUE);
            map.put("click_scence", 2);
            kq(map);
            kq(kqVar.jhe.bob());
            kq(this);
        }

        @Override // com.bytedance.sdk.openadsdk.core.bob.kq, com.bytedance.sdk.openadsdk.core.bob.oq, com.bytedance.sdk.openadsdk.core.bob.bob
        public void kq(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray, boolean z2) {
            if (!this.kq.oq.bz()) {
                super.kq(view, f, f2, f3, f4, sparseArray, z2);
                this.kq.wol.xn();
            } else {
                this.bob.onClick(view);
                this.oq.setOnTouchListener(null);
                this.oq.setOnClickListener(this.bob);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.bob.oq.kq
        public void kq(View view, int i) {
            this.oq.setOnTouchListener(null);
            this.oq.setOnClickListener(this.bob);
        }
    }

    public void rjo(boolean z2) {
        this.ea = z2;
    }

    public void kq() {
        if (this.gm) {
            return;
        }
        this.gm = true;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.ha;
        this.ubx = kqVar.oxe;
        this.wki = kqVar.jq;
        this.suf = kqVar.pms;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        oq();
        this.oxe = SystemClock.elapsedRealtime() - jElapsedRealtime;
    }

    public void oq(boolean z2) {
        kq(this.kq, z2);
    }

    public void oq(wf wfVar, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z2 ? 1 : 0);
            wfVar.kq("viewableChange", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.wki.syt
    public void oq(int i) {
        int i2 = this.qip;
        if (i2 <= 0 && i > 0) {
            fou(false);
        } else if (i2 > 0 && i == 0) {
            fou(true);
        }
        this.qip = i;
    }

    public void kq(String str, final com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar) {
        kq(str, new fou() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.mxq.5
            @Override // com.bytedance.sdk.openadsdk.component.reward.kq.mxq.fou
            public void kq(WebView webView, String str2) {
                if (mxq.this.ha.yyl.isFinishing()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.kq.kq unused = mxq.this.ha;
                mxq.this.wki();
            }
        });
        kq(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.mxq.6
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                mxq.this.ha.jhe.oq();
                com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.qip();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(int i, com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar) {
        this.ha.fax.get();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.ha;
        com.bytedance.sdk.openadsdk.activity.syt sytVar = kqVar.aq;
        if (sytVar == null || !sytVar.vvw || kqVar.fax.get()) {
            return;
        }
        this.ha.fax.set(true);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.ha;
        if (kqVar2.hlh && fax.wki(kqVar2.oq) && oqVar != null) {
            oqVar.csi();
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.wki.rhi rhiVar, String str, final com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar) {
        if (this.nze == null) {
            return;
        }
        HashMap map = new HashMap();
        final uml umlVar = this.ha.oq;
        map.put("click_scence", 2);
        this.rjo = nz();
        wf wfVar = new wf(this.ha.yyl);
        this.kq = wfVar;
        wfVar.kq(this.ha.wol);
        wf wfVarKq = this.kq.oq(this.nze).kq(umlVar).kq(com.bytedance.sdk.openadsdk.core.dgq.kq.oq.kq(umlVar)).bob(umlVar.dra()).fou(umlVar.jnr()).oq(umlVar.aa() ? 7 : 5).kq(new oq(this.nze)).csi(umlVar.ci()).kq(this.nze);
        if (vvw()) {
            str = "landingpage_endcard";
        }
        wfVarKq.oq(str).kq(map).kq(this.rjo).kq(new com.bytedance.sdk.openadsdk.core.widget.csi() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.mxq.8
            @Override // com.bytedance.sdk.openadsdk.core.widget.csi
            public void kq() {
                if (mxq.this.zfx != null) {
                    mxq.this.zfx.bob();
                }
                com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.qip();
                }
            }
        }).kq(new wf.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.mxq.7
            @Override // com.bytedance.sdk.openadsdk.core.wf.kq
            public void kq() {
                mxq.this.xn();
            }
        });
        this.kq.kq(new bob(this.nze));
        this.kq.kq(this.ha.xn.nn()).kq(this.ha.uml.bob()).kq(new com.bytedance.sdk.openadsdk.wki.bob() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.mxq.9
            @Override // com.bytedance.sdk.openadsdk.wki.bob
            public void kq(boolean z2, int i, String str2) {
                if (z2) {
                    mxq mxqVar = mxq.this;
                    mxqVar.dgq = true;
                    if (mxqVar.ye) {
                        mxq.this.ye = false;
                        mxq mxqVar2 = mxq.this;
                        mxqVar2.kq(mxqVar2.ha.syw, true);
                    }
                }
                if (uml.fou(umlVar)) {
                    mxq.this.kq(z2, i, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.wki.bob
            public void kq() {
                mxq.this.yyl = true;
                mxq.this.ha.xn.nn().performClick();
            }
        });
        this.kq.fou(this.xn);
    }

    public void rhi(boolean z2) {
        this.nz = true;
        JSONObject jSONObject = new JSONObject();
        uml umlVar = this.ha.oq;
        try {
            jSONObject.put("endcard_overlay_render_type", uml.bob(umlVar) ? 7 : 0);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, this.nn, "use_second_endcard", jSONObject);
        this.wol = SystemClock.elapsedRealtime();
        try {
            if (!uml.bob(umlVar)) {
                this.kq.kq("click_endcard_close", (JSONObject) null);
            } else if (z2) {
                this.ha.zfx.syt();
                com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, this.nn, "endcard_close_skip", jSONObject);
            }
        } catch (Exception unused2) {
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.ha;
        kqVar.uaj.kq(kqVar.rjo);
    }

    public void kq(int i, int i2) {
        if (this.kq == null || this.ha.yyl.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, i);
            jSONObject.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, i2);
            this.kq.kq("resize", jSONObject);
        } catch (Exception e) {
            Log.e("TTAD.RFWVM", "", e);
        }
    }

    public void kq(boolean z2) {
        this.oq = z2;
    }

    private static String kq(String str, uml umlVar, int i, int i2, int i3) {
        String str2;
        String str3;
        float fTqu = umlVar.tqu();
        if (!TextUtils.isEmpty(str)) {
            if (i == 1) {
                if (str.contains("?")) {
                    str3 = str + "&";
                } else {
                    str3 = str + "?";
                }
                str = str3 + "orientation=portrait";
            }
            if (str.contains("?")) {
                str2 = str + "&";
            } else {
                str2 = str + "?";
            }
            str = str2 + "height=" + i2 + "&width=" + i3 + "&aspect_ratio=" + fTqu;
        }
        return !ha.oq(umlVar) ? com.bytedance.sdk.openadsdk.utils.rhi.kq(str) : str;
    }

    public void kq(int i) {
        if (this.wcx || !this.sns.get()) {
            kq(0, this.ha.wol);
        }
        bss.kq((View) this.nze, i);
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.nze;
        if (rhiVar != null) {
            bss.kq((View) rhiVar.getWebView(), i);
        }
        uml umlVar = this.ha.oq;
        if (this.nze == null || !umlVar.iaf()) {
            return;
        }
        this.nze.setLandingPage(true);
        this.nze.setTag("landingpage_endcard");
        this.nze.setMaterialMeta(umlVar.sv());
    }

    public void kq(float f) {
        bss.kq(this.nze, f);
    }

    public void kq(wf wfVar, boolean z2) {
        if (this.kq == null || this.ha.yyl.isFinishing()) {
            return;
        }
        wfVar.kq(z2);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void kq(String str, final fou fouVar) {
        com.bytedance.sdk.component.dgq.rhi rhiVar;
        final uml umlVar = this.ha.oq;
        com.bytedance.sdk.component.dgq.rhi rhiVar2 = this.nze;
        if (rhiVar2 == null || rhiVar2.getWebView() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.fou.wki wkiVarOq = new com.bytedance.sdk.openadsdk.fou.wki(umlVar, this.nze.getWebView(), new com.bytedance.sdk.openadsdk.fou.vvw() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.mxq.11
            @Override // com.bytedance.sdk.openadsdk.fou.vvw
            public void kq(int i) {
                if (TextUtils.isEmpty(mxq.this.syw)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.fou.bob.kq.kq(mxq.this.tvh, mxq.this.wee, mxq.this.pfu, mxq.this.rz - mxq.this.pfu, umlVar, "landingpage_endcard", i);
            }
        }, this.wbn).oq(true);
        this.fou = wkiVarOq;
        this.jq = wkiVarOq.kq;
        wkiVarOq.kq(vvw() ? "landingpage_endcard" : str);
        this.fou.oq(this.nn);
        this.fou.bob(true);
        this.nze.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.mxq.12
            @Override // android.view.View.OnScrollChangeListener
            public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                com.bytedance.sdk.openadsdk.fou.wki wkiVar = mxq.this.fou;
                if (wkiVar != null) {
                    wkiVar.oq(i2);
                }
            }
        });
        syt sytVar = this.ha.uml;
        if (sytVar != null) {
            this.fou.kq(sytVar.kq());
        }
        com.bytedance.sdk.openadsdk.common.csi csiVarKq = wol.kq(umlVar, this.nze, this.ha.yyl, this.nn);
        this.pms = csiVarKq;
        if (csiVarKq != null) {
            if (vvw()) {
                str = "landingpage_endcard";
            }
            csiVarKq.kq(str);
        }
        if (vvw()) {
            wol.kq(umlVar, this.nze);
        }
        com.bytedance.sdk.openadsdk.core.widget.kq.csi csiVar = new com.bytedance.sdk.openadsdk.core.widget.kq.csi(com.bytedance.sdk.openadsdk.core.sns.kq(), this.kq, umlVar.dra(), this.pms, this.fou, umlVar.iaf()) { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.mxq.2
            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                mxq.this.xp = false;
                mxq.this.wcx = true;
                mxq mxqVar = mxq.this;
                mxqVar.kq(100, mxqVar.ha.wol);
                if (mxq.this.ha.fgm.fax()) {
                    View viewNn = mxq.this.ha.xn.nn();
                    if (viewNn instanceof com.bytedance.sdk.openadsdk.core.rhi.fou) {
                        ((com.bytedance.sdk.openadsdk.core.rhi.fou) viewNn).setImageResource(com.bytedance.sdk.component.utils.uml.fou(mxq.this.ha.bss, "tt_skip_btn"));
                    }
                }
                DeviceUtils.AudioInfoReceiver.kq(mxq.this);
                mxq.this.qip = DeviceUtils.rjo();
                com.bytedance.sdk.openadsdk.fou.fou.csi csiVar2 = mxq.this.rjo;
                if (csiVar2 != null) {
                    csiVar2.rhi();
                }
                com.bytedance.sdk.openadsdk.component.reward.kq.kq unused = mxq.this.ha;
                fou fouVar2 = fouVar;
                if (fouVar2 != null) {
                    fouVar2.kq(webView, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
                com.bytedance.sdk.openadsdk.fou.fou.csi csiVar2 = mxq.this.rjo;
                if (csiVar2 != null) {
                    csiVar2.csi();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            @TargetApi(21)
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                com.bytedance.sdk.openadsdk.component.reward.kq.kq unused = mxq.this.ha;
                webResourceRequest.isForMainFrame();
                webResourceRequest.getUrl();
                webResourceResponse.getStatusCode();
                if (webResourceRequest.getUrl() != null) {
                    Log.i("TTAD.RFWVM", "onReceivedHttpError:url =" + webResourceRequest.getUrl().toString());
                }
                if (webResourceRequest.isForMainFrame()) {
                    mxq.this.sns.set(false);
                    mxq.this.xp = false;
                    mxq.this.csi = webResourceResponse.getStatusCode();
                    mxq mxqVar = mxq.this;
                    mxqVar.rhi = "onReceivedHttpError";
                    mxqVar.kq(mxqVar.csi, mxqVar.ha.wol);
                }
                if (mxq.this.rjo != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", webResourceResponse.getStatusCode());
                        jSONObject.put(SDKConstants.PARAM_DEBUG_MESSAGE, webResourceResponse.getReasonPhrase());
                        mxq.this.rjo.kq(jSONObject);
                    } catch (JSONException unused2) {
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                try {
                    if (TextUtils.isEmpty(mxq.this.syw)) {
                        return super.shouldInterceptRequest(webView, str2);
                    }
                    mxq.ubx(mxq.this);
                    WebResourceResponseModel webResourceResponseModelKq = com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(mxq.this.ls, mxq.this.syw, str2);
                    if (webResourceResponseModelKq != null && webResourceResponseModelKq.getWebResourceResponse() != null) {
                        mxq.wki(mxq.this);
                        return webResourceResponseModelKq.getWebResourceResponse();
                    }
                    if (webResourceResponseModelKq != null && webResourceResponseModelKq.getMsg() == 2) {
                        mxq.suf(mxq.this);
                    }
                    return super.shouldInterceptRequest(webView, str2);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.fax.kq("TTAD.RFWVM", "shouldInterceptRequest url error", th);
                    return super.shouldInterceptRequest(webView, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceError != null && webResourceRequest != null && webResourceRequest.getUrl() != null) {
                    Log.i("TTAD.RFWVM", "onReceivedError WebResourceError : description=" + ((Object) webResourceError.getDescription()) + "  url =" + webResourceRequest.getUrl().toString());
                }
                if (webResourceRequest == null || webResourceRequest.getUrl() == null || !mxq.this.kq(webResourceRequest.getUrl().toString())) {
                    if (webResourceError != null && webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                        com.bytedance.sdk.openadsdk.component.reward.kq.kq unused = mxq.this.ha;
                        webResourceError.getErrorCode();
                        String.valueOf(webResourceError.getDescription());
                        String.valueOf(webResourceRequest.getUrl());
                    }
                    if (webResourceRequest == null || webResourceRequest.isForMainFrame()) {
                        mxq.this.sns.set(false);
                        mxq.this.xp = false;
                        mxq.this.kq(webResourceError != null ? webResourceError.getErrorCode() : -1, mxq.this.ha.wol);
                    }
                    if (mxq.this.rjo != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (webResourceError != null) {
                                jSONObject.put("code", webResourceError.getErrorCode());
                                jSONObject.put(SDKConstants.PARAM_DEBUG_MESSAGE, webResourceError.getDescription());
                            }
                            mxq.this.rjo.kq(jSONObject);
                        } catch (JSONException unused2) {
                        }
                    }
                    if (webResourceError != null) {
                        mxq.this.csi = webResourceError.getErrorCode();
                        mxq.this.rhi = String.valueOf(webResourceError.getDescription());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            @TargetApi(21)
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                try {
                    return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.fax.kq("TTAD.RFWVM", "shouldInterceptRequest error1", th);
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
            }
        };
        this.zfx = csiVar;
        this.nze.setWebViewClient(csiVar);
        this.zfx.kq(umlVar);
        this.zfx.kq(this.vvw ? "rewarded_video" : "fullscreen_interstitial_ad");
        if (umlVar.iaf() && (rhiVar = this.nze) != null && rhiVar.getWebView() != null) {
            this.nze.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.mxq.3
                private final int bob = com.bytedance.sdk.openadsdk.core.sns.oq();

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    int i;
                    com.bytedance.sdk.openadsdk.fou.wki wkiVar = mxq.this.fou;
                    if (wkiVar != null) {
                        wkiVar.kq(motionEvent);
                    }
                    if (mxq.this.pms != null) {
                        mxq.this.pms.kq(motionEvent);
                    }
                    try {
                        int actionMasked = motionEvent.getActionMasked();
                        if (actionMasked != 0) {
                            int i2 = 3;
                            if (actionMasked == 1) {
                                i = i2;
                            } else if (actionMasked != 2) {
                                i2 = actionMasked != 3 ? -1 : 4;
                                i = i2;
                            } else {
                                float rawX = motionEvent.getRawX();
                                float rawY = motionEvent.getRawY();
                                if (Math.abs(rawX - mxq.this.jhe) >= this.bob || Math.abs(rawY - mxq.this.uml) >= this.bob) {
                                    mxq.this.ebt = false;
                                }
                                mxq.this.ibd += Math.abs(motionEvent.getX() - mxq.this.jhe);
                                mxq.this.rs += Math.abs(motionEvent.getY() - mxq.this.uml);
                                i = (System.currentTimeMillis() - mxq.this.nb <= 200 || (mxq.this.ibd <= 8.0f && mxq.this.rs <= 8.0f)) ? 2 : 1;
                            }
                        } else {
                            mxq.this.ebt = true;
                            mxq.this.ou = new SparseArray();
                            mxq.this.jhe = motionEvent.getRawX();
                            mxq.this.uml = motionEvent.getRawY();
                            mxq.this.nb = System.currentTimeMillis();
                            try {
                                long landingPageClickBegin = mxq.this.nze.getLandingPageClickBegin();
                                if (landingPageClickBegin > 0 && landingPageClickBegin < mxq.this.nb) {
                                    mxq.this.nb = landingPageClickBegin;
                                    mxq.this.nze.setLandingPageClickBegin(-1L);
                                }
                            } catch (Exception unused) {
                            }
                            mxq.this.ibd = -1.0f;
                            mxq.this.rs = -1.0f;
                            i = 0;
                        }
                        mxq.this.ou.put(motionEvent.getActionMasked(), new com.bytedance.sdk.openadsdk.core.bob.bob.kq(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
                        if (motionEvent.getAction() == 1 && fax.rhi(mxq.this.ha.oq) && mxq.this.ha.wol != null) {
                            mxq.this.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.mxq.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    mxq.this.ha.wol.ea();
                                }
                            });
                        }
                        if (motionEvent.getAction() != 1 || view.getVisibility() != 0 || Float.valueOf(view.getAlpha()).intValue() != 1) {
                            return false;
                        }
                        if ((mxq.this.mxq && !fax.nn(umlVar)) || !mxq.this.ebt) {
                            return false;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("down_x", mxq.this.jhe);
                        jSONObject.put("down_y", mxq.this.uml);
                        jSONObject.put("down_time", mxq.this.nb);
                        jSONObject.put("up_x", motionEvent.getRawX());
                        jSONObject.put("up_y", motionEvent.getRawY());
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            long landingPageClickEnd = mxq.this.nze.getLandingPageClickEnd();
                            if (landingPageClickEnd > 0 && landingPageClickEnd < jCurrentTimeMillis) {
                                try {
                                    mxq.this.nze.setLandingPageClickEnd(-1L);
                                } catch (Exception unused2) {
                                }
                                jCurrentTimeMillis = landingPageClickEnd;
                            }
                        } catch (Exception unused3) {
                        }
                        jSONObject.put("up_time", jCurrentTimeMillis);
                        int[] iArr = new int[2];
                        mxq mxqVar = mxq.this;
                        mxqVar.mq = mxqVar.ha.nz.findViewById(520093713);
                        if (mxq.this.mq != null) {
                            mxq.this.mq.getLocationOnScreen(iArr);
                            jSONObject.put("button_x", iArr[0]);
                            jSONObject.put("button_y", iArr[1]);
                            jSONObject.put("button_width", mxq.this.mq.getWidth());
                            jSONObject.put("button_height", mxq.this.mq.getHeight());
                        }
                        if (mxq.this.fax != null) {
                            int[] iArr2 = new int[2];
                            mxq.this.fax.getLocationOnScreen(iArr2);
                            jSONObject.put("ad_x", iArr2[0]);
                            jSONObject.put("ad_y", iArr2[1]);
                            jSONObject.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, mxq.this.fax.getWidth());
                            jSONObject.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, mxq.this.fax.getHeight());
                        }
                        jSONObject.put("toolType", motionEvent.getToolType(0));
                        jSONObject.put("deviceId", motionEvent.getDeviceId());
                        jSONObject.put(ShareConstants.FEED_SOURCE_PARAM, motionEvent.getSource());
                        jSONObject.put("ft", com.bytedance.sdk.openadsdk.core.model.vvw.kq(mxq.this.ou, com.bytedance.sdk.openadsdk.core.dgq.oq().kq() ? 1 : 2));
                        jSONObject.put("user_behavior_type", mxq.this.ebt ? 1 : 2);
                        jSONObject.put("click_scence", 2);
                        if (mxq.this.zfx != null) {
                            mxq.this.zfx.kq(jSONObject);
                        }
                        if (mxq.this.mxq || fax.dgq(umlVar)) {
                            return false;
                        }
                        if (mxq.this.vvw) {
                            com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, "rewarded_video", "click", jSONObject);
                        } else {
                            com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, "fullscreen_interstitial_ad", "click", jSONObject);
                        }
                        mxq.this.mxq = true;
                        return false;
                    } catch (Throwable th) {
                        Log.e("TTAD.RFWVM", "TouchRecordTool onTouch error", th);
                        return false;
                    }
                }
            });
        }
        com.bytedance.sdk.component.dgq.rhi rhiVar3 = this.nze;
        if (rhiVar3 != null) {
            rhiVar3.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.kq.fou(this.kq, this.fou, this.pms) { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.mxq.4
                @Override // com.bytedance.sdk.openadsdk.core.widget.kq.fou, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    super.onProgressChanged(webView, i);
                }
            });
        }
        kq(this.nze);
        this.nze.setLayerType(1, null);
        this.nze.setBackgroundColor(-1);
        this.nze.setDisplayZoomControls(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean kq(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return this.ha.oq.iaf() && str.endsWith(".mp4");
    }

    public void kq(DownloadListener downloadListener) {
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.nze;
        if (rhiVar == null || downloadListener == null) {
            return;
        }
        rhiVar.setDownloadListener(downloadListener);
    }

    public void kq(com.bytedance.sdk.component.dgq.rhi rhiVar) {
        if (rhiVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.kq.bob.kq(this.ha.yyl).kq(false).oq(false).kq(rhiVar.getWebView());
        rhiVar.setUserAgentString(com.bytedance.sdk.openadsdk.utils.gm.kq(rhiVar.getWebView(), BuildConfig.VERSION_CODE));
        rhiVar.setMixedContentMode(0);
    }

    public void kq(boolean z2, boolean z3) {
        kq(this.kq, z2, z3);
    }

    public void kq(wf wfVar, boolean z2, boolean z3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z2);
            jSONObject.put("endcard_show", z3);
            com.bytedance.sdk.openadsdk.activity.syt sytVar = this.ha.aq;
            String str = "end";
            if (sytVar != null) {
                jSONObject.put("multi_ads_show", sytVar.tvh().nn());
                if (!sytVar.sns) {
                    str = "mid";
                }
                jSONObject.put("endcard_type", str);
            } else {
                jSONObject.put("endcard_type", "end");
            }
            wfVar.kq("endcard_control_event", jSONObject);
            if (z3) {
                if (this.wcx) {
                    return;
                }
                this.ye = true;
                return;
            }
            this.ye = false;
        } catch (Exception unused) {
        }
    }

    public void kq(boolean z2, int i, String str) {
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar = this.rjo;
        if (csiVar == null) {
            return;
        }
        if (z2) {
            csiVar.oq();
        } else {
            csiVar.kq(i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean kq(Runnable runnable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.ktb < 100) {
            return false;
        }
        this.ktb = jCurrentTimeMillis;
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }
}
