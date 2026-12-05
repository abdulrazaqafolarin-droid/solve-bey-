package com.bytedance.sdk.openadsdk.fou;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.appevents.AppEventsConstants;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wki {
    private static final int[] bob = {10, 30, 50, 75, 100};
    private boolean bss;
    private long csi;
    private final AtomicBoolean dgq;
    private long ea;
    private String ebt;
    private boolean fax;
    private long fgm;
    private int fou;
    private dgq gm;
    private long ha;
    private long ibd;
    private long jhe;
    private volatile long jq;
    public com.bytedance.sdk.openadsdk.core.widget.kq.rhi.kq kq;
    private boolean ktb;
    private final AtomicBoolean ls;
    private int mq;
    private com.bytedance.sdk.openadsdk.core.widget.kq.rhi mxq;
    private int nb;
    private final AtomicBoolean nn;
    private WeakReference<WebView> nz;
    private final Context nze;
    AtomicBoolean oq;
    private final uml ou;
    private volatile long oxe;
    private int pfu;
    private final AtomicBoolean pms;
    private final AtomicBoolean qip;
    private int rhi;
    private final AtomicBoolean rjo;
    private long rs;
    private volatile int rz;
    private boolean sns;
    private String suf;
    private final AtomicBoolean syt;
    private final AtomicInteger syw;
    private volatile long tvh;
    private int ubx;
    private long uml;
    private boolean vvw;
    private final AtomicInteger wbn;
    private com.bytedance.sdk.openadsdk.mq.syt wcx;
    private vvw wee;
    private final boolean wf;
    private String wki;
    private com.bytedance.sdk.openadsdk.fou.fou.csi wol;
    private boolean xk;
    private final int[] xn;
    private String xp;
    private volatile long ye;
    private String ysx;
    private boolean yyl;
    private long zfx;

    public static class kq {
        private final int[] kq;

        public kq(int[] iArr) {
            this.kq = iArr;
        }

        @JavascriptInterface
        public String getUrl() {
            return "";
        }

        @JavascriptInterface
        public void readPercent(String str) {
            int iIntValue;
            try {
                iIntValue = Float.valueOf(str).intValue();
                if (iIntValue > 100) {
                    iIntValue = 100;
                } else if (iIntValue < 0) {
                    iIntValue = 0;
                }
            } catch (Throwable unused) {
            }
            int[] iArr = this.kq;
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            iArr[0] = iIntValue;
        }
    }

    public wki(uml umlVar, WebView webView, vvw vvwVar, int i) {
        this(umlVar, webView);
        this.wee = vvwVar;
        this.pfu = i;
    }

    private boolean dgq() {
        uml umlVar;
        return this.bss && (umlVar = this.ou) != null && umlVar.xn();
    }

    private int nn() {
        WeakReference<WebView> weakReference = this.nz;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
                if (webBackForwardListCopyBackForwardList != null && webBackForwardListCopyBackForwardList.getCurrentIndex() == 0) {
                    return 1;
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    public void rhi() {
        if (dgq() && this.ye > 0 && this.jq > 0 && !this.pms.getAndSet(true)) {
            bob.oq(this.jq - this.ye, this.ou, this.xp, (String) null);
        }
    }

    public void rjo() {
        if (this.zfx == 0) {
            this.zfx = System.currentTimeMillis();
        }
        this.ibd = System.currentTimeMillis();
        if ("landingpage".equals(this.ebt) || "landingpage_endcard".equals(this.ebt) || "landingpage_split_screen".equals(this.ebt) || "landingpage_direct".equals(this.ebt) || "aggregate_page".equals(this.ebt)) {
            if (this.qip.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.rhi.oq.kq().kq("landingStart", this.ou, this.ysx);
            } else {
                com.bytedance.sdk.openadsdk.rhi.oq.kq().kq("landingContinue", this.ou, this.ysx);
            }
        }
        if (fax.syt(this.ou) || fax.oq(this.ou)) {
            kq(true, SystemClock.elapsedRealtime());
        }
    }

    public void syt() {
        if (("landingpage".equals(this.ebt) || "landingpage_endcard".equals(this.ebt) || "landingpage_split_screen".equals(this.ebt) || "landingpage_direct".equals(this.ebt) || "aggregate_page".equals(this.ebt) || "landingpage_split_ceiling".equals(this.ebt)) && this.rhi == 2) {
            if (this.rs > 0 || !bob()) {
                long jCurrentTimeMillis = System.currentTimeMillis() - Math.max(this.ibd, this.rs);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("load_status", this.rhi);
                    jSONObject.put("max_scroll_percent", this.xn[0]);
                    jSONObject.put("jump_times", this.wbn.getAndSet(0));
                    jSONObject.put("click_times", this.syw.getAndSet(0));
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                } catch (JSONException unused) {
                }
                this.nn.set(true);
                kq("stay_page", jSONObject, Math.min(jCurrentTimeMillis, 600000L));
                com.bytedance.sdk.openadsdk.rhi.oq.kq().kq("landingPause", this.ou, this.ysx);
            }
        }
    }

    public boolean bob() {
        return this.bss;
    }

    public void csi() {
        if (dgq()) {
            this.ye = SystemClock.elapsedRealtime();
            rhi();
        }
    }

    public void fou() {
        if (dgq()) {
            this.oxe = SystemClock.elapsedRealtime();
            bob.kq(this.ou, this.xp);
        }
    }

    public com.bytedance.sdk.openadsdk.fou.fou.csi oq() {
        return this.wol;
    }

    public void bob(boolean z2) {
        this.bss = z2;
    }

    public wki oq(boolean z2) {
        this.yyl = z2;
        return this;
    }

    public wki(uml umlVar, WebView webView) {
        this(umlVar, webView, false);
    }

    public void bob(String str) {
        if (!this.yyl || this.ou == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("render_type", "h5");
            jSONObject.putOpt("render_type_2", 0);
            int i = this.pfu;
            if (i >= 0) {
                jSONObject.putOpt("preload_status", Integer.valueOf(i));
            }
            if (TextUtils.isEmpty(str)) {
                str = this.ou.ze();
            }
            jSONObject.put("url", str);
        } catch (Exception unused) {
        }
        kq("load_start", jSONObject);
    }

    public uml kq() {
        return this.ou;
    }

    public void oq(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.xp = str;
    }

    public wki(uml umlVar, WebView webView, boolean z2) {
        this.fou = 0;
        this.csi = -1L;
        this.rhi = 1;
        this.rjo = new AtomicBoolean(false);
        this.syt = new AtomicBoolean(false);
        this.dgq = new AtomicBoolean(false);
        this.nn = new AtomicBoolean(false);
        this.ubx = -1;
        this.fax = false;
        this.mq = 0;
        this.oq = new AtomicBoolean(false);
        this.ebt = "landingpage";
        this.ibd = 0L;
        this.rs = 0L;
        this.ha = 0L;
        this.fgm = 0L;
        this.zfx = 0L;
        this.ktb = false;
        this.wf = false;
        int[] iArr = {0};
        this.xn = iArr;
        this.yyl = false;
        this.bss = false;
        this.tvh = 0L;
        this.wbn = new AtomicInteger(0);
        this.syw = new AtomicInteger(0);
        this.ls = new AtomicBoolean(false);
        this.rz = 0;
        this.pfu = -1;
        this.pms = new AtomicBoolean(false);
        this.qip = new AtomicBoolean(false);
        this.xk = false;
        Context contextKq = com.bytedance.sdk.openadsdk.core.sns.kq();
        this.nze = contextKq;
        this.ou = umlVar;
        if (webView == null) {
            return;
        }
        this.fax = z2;
        WeakReference<WebView> weakReference = new WeakReference<>(webView);
        this.nz = weakReference;
        WebView webView2 = weakReference.get();
        if (webView2 == null) {
            return;
        }
        if (umlVar != null && umlVar.vi()) {
            com.bytedance.sdk.openadsdk.core.widget.kq.rhi rhiVar = new com.bytedance.sdk.openadsdk.core.widget.kq.rhi(webView2, umlVar, contextKq, this.fax);
            this.mxq = rhiVar;
            this.kq = rhiVar.bob();
        }
        if (umlVar != null && umlVar.ayo() && com.bytedance.sdk.openadsdk.core.settings.ubx.bob().ou()) {
            this.gm = new dgq(umlVar, webView, this.fax);
        }
        if (webView instanceof com.bytedance.sdk.component.dgq.csi) {
            this.ea = ((com.bytedance.sdk.component.dgq.csi) webView2).kq;
        } else {
            this.ea = System.currentTimeMillis();
        }
        try {
            webView2.addJavascriptInterface(new kq(iArr), "JS_LANDING_PAGE_LOG_OBJ");
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.fax.kq("LandingPageLog", "addJavascriptInterface exception", e);
        }
        if (umlVar != null && umlVar.zj() != null) {
            this.csi = umlVar.zj().optLong("page_id", -1L);
        }
        this.ysx = String.valueOf(SystemClock.elapsedRealtime());
    }

    private String csi(String str) {
        return "javascript:".concat(String.valueOf(str));
    }

    public void fou(boolean z2) {
        WeakReference<WebView> weakReference = this.nz;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.fax.kq("LandingPageLog", "removeJavascriptInterface exception", e);
            }
        }
        if (this.syt.compareAndSet(false, true)) {
            kq(z2, AppEventsConstants.EVENT_PARAM_VALUE_YES);
            if (this.yyl) {
                bob.kq(this.ou, this.ebt, System.currentTimeMillis() - this.zfx, this.pfu, nn());
            }
        } else if (this.rhi == 2 && !this.nn.get()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("load_status", this.rhi);
                jSONObject.put("max_scroll_percent", this.xn[0]);
                jSONObject.put("jump_times", this.wbn.getAndSet(0));
                jSONObject.put("click_times", this.syw.getAndSet(0));
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
            } catch (JSONException unused) {
            }
            kq("stay_page", jSONObject, 0L);
        }
        if ("landingpage".equals(this.ebt) || "landingpage_endcard".equals(this.ebt) || "landingpage_split_screen".equals(this.ebt) || "landingpage_direct".equals(this.ebt) || "aggregate_page".equals(this.ebt) || "landingpage_split_ceiling".equals(this.ebt)) {
            com.bytedance.sdk.openadsdk.rhi.oq.kq().kq("landingFinish", this.ou, this.ysx);
        }
    }

    public void kq(boolean z2) {
        if (z2) {
            this.mq = 1;
        }
    }

    public void csi(boolean z2) {
        this.xk = z2;
    }

    public void kq(vvw vvwVar) {
        this.wee = vvwVar;
    }

    public void oq(WebView webView, String str, boolean z2) {
        dgq dgqVar = this.gm;
        if (dgqVar == null || !z2) {
            return;
        }
        dgqVar.kq(webView, str);
    }

    public void kq(long j) {
        this.rs = j;
    }

    public void kq(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.kq.rhi rhiVar = this.mxq;
        if (rhiVar != null) {
            rhiVar.kq(str);
        }
        dgq dgqVar = this.gm;
        if (dgqVar != null) {
            dgqVar.bob(str);
        }
        this.ebt = str;
    }

    public void oq(int i) {
        com.bytedance.sdk.openadsdk.core.widget.kq.rhi rhiVar = this.mxq;
        if (rhiVar == null || !this.sns) {
            return;
        }
        rhiVar.kq(i);
    }

    public void kq(int i) {
        this.pfu = i;
    }

    public void kq(com.bytedance.sdk.openadsdk.fou.fou.csi csiVar) {
        this.wol = csiVar;
    }

    public void kq(com.bytedance.sdk.openadsdk.mq.syt sytVar) {
        this.wcx = sytVar;
    }

    public void kq(WebView webView, int i) {
        if (webView == null) {
            return;
        }
        if (this.tvh == 0) {
            this.tvh = SystemClock.elapsedRealtime();
        }
        if (this.ha == 0 && i > 0) {
            this.ha = System.currentTimeMillis();
        } else if (this.fgm == 0 && i == 100) {
            this.fgm = System.currentTimeMillis();
        }
        if (this.fou != bob.length && ("landingpage".equals(this.ebt) || "landingpage_endcard".equals(this.ebt) || "landingpage_split_screen".equals(this.ebt) || "landingpage_direct".equals(this.ebt) || "aggregate_page".equals(this.ebt))) {
            int i2 = this.fou;
            while (true) {
                int[] iArr = bob;
                if (i2 >= iArr.length || i < iArr[this.fou]) {
                    break;
                }
                int i3 = i2 + 1;
                this.fou = i3;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", webView.getUrl());
                    long j = this.csi;
                    if (j != -1) {
                        jSONObject.put("page_id", j);
                    }
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("pct", iArr[i2]);
                } catch (Exception unused) {
                }
                kq("progress_load_finish", jSONObject);
                i2 = i3;
            }
        }
        if (i == 100) {
            kq(false, SystemClock.elapsedRealtime());
            kq(webView.getUrl(), "progress", Math.min(this.fgm - this.ha, 600000L));
        }
    }

    public void fou(String str) {
        if (!this.yyl || this.ou == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("render_type", "h5");
            jSONObject.putOpt("render_type_2", 0);
            int i = this.pfu;
            if (i >= 0) {
                jSONObject.putOpt("preload_status", Integer.valueOf(i));
            }
            if (TextUtils.isEmpty(str)) {
                str = this.ou.ze();
            }
            jSONObject.put("url", str);
        } catch (Exception unused) {
        }
        kq("progress_load_finish", jSONObject);
    }

    private void kq(String str, String str2, long j) {
        if (this.dgq.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (str.length() > 200) {
                    int iIndexOf = str.indexOf(38, 200);
                    int i = 300;
                    if (iIndexOf == -1 || iIndexOf > 300) {
                        iIndexOf = str.indexOf(63);
                    }
                    if (iIndexOf != -1 && iIndexOf <= 300) {
                        i = iIndexOf;
                    }
                    str = str.substring(0, i);
                }
                jSONObject.put("url", str);
                jSONObject.put("type", str2);
            } catch (Throwable unused) {
            }
            kq("load_finish_progress", jSONObject, j);
        }
    }

    public void kq(WebView webView, String str, Bitmap bitmap, boolean z2, int i) {
        this.sns = z2;
        this.nb++;
        com.bytedance.sdk.openadsdk.core.widget.kq.rhi rhiVar = this.mxq;
        if (rhiVar != null && z2) {
            rhiVar.oq(str);
            this.mxq.oq();
        }
        dgq dgqVar = this.gm;
        if (dgqVar != null && z2) {
            dgqVar.kq(str, i);
        }
        WeakReference<WebView> weakReference = this.nz;
        WebView webView2 = weakReference != null ? weakReference.get() : null;
        if (webView2 != null) {
            try {
                WebBackForwardList webBackForwardListCopyBackForwardList = webView2.copyBackForwardList();
                if (webBackForwardListCopyBackForwardList != null && webBackForwardListCopyBackForwardList.getCurrentIndex() > this.rz) {
                    this.wbn.incrementAndGet();
                }
                this.rz = webBackForwardListCopyBackForwardList.getCurrentIndex();
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.fax.kq("LandingPageLog", "copyBackForwardList exception", e);
            }
        }
        if (this.tvh == 0) {
            this.tvh = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar = this.wol;
        if (csiVar != null) {
            csiVar.csi();
        }
        if (this.rjo.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                int i2 = this.pfu;
                if (i2 >= 0) {
                    jSONObject.putOpt("preload_status", Integer.valueOf(i2));
                }
            } catch (Exception unused) {
            }
            kq("load_start", jSONObject);
        }
    }

    public void kq(WebView webView, String str, boolean z2) {
        kq(false, SystemClock.elapsedRealtime());
        com.bytedance.sdk.openadsdk.core.widget.kq.rhi rhiVar = this.mxq;
        if (rhiVar != null && z2) {
            rhiVar.kq();
        }
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar = this.wol;
        if (csiVar != null) {
            csiVar.rhi();
        }
        dgq dgqVar = this.gm;
        if (dgqVar != null && z2) {
            dgqVar.kq(str);
        }
        if (webView != null && !this.ktb && this.yyl) {
            this.ktb = true;
            com.bytedance.sdk.component.utils.suf.kq(webView, "javascript:\nfunction sendScroll(){\n   var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n   var clientH = window.innerHeight || document.documentElement.clientHeight;\n   var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n   var validH = scrollH + clientH;\n   var result = (validH/totalH*100).toFixed(2);\n   console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n   window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n}\nsendScroll();\nwindow.addEventListener('scroll', function(e){\n    sendScroll();\n});");
        }
        if (this.syt.compareAndSet(false, true)) {
            if (this.rhi != 3) {
                this.rhi = 2;
            }
            this.ibd = System.currentTimeMillis();
            boolean z3 = this.rhi == 2;
            int iNn = nn();
            if (z3) {
                long j = this.fgm - this.ha;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", this.ubx);
                    jSONObject.put("error_msg", this.wki);
                    jSONObject.put("error_url", this.suf);
                    int i = this.pfu;
                    if (i >= 0) {
                        jSONObject.put("preload_status", i);
                    }
                    jSONObject.put("first_page", iNn);
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("url", this.ou.ze());
                    jSONObject.put("preload_h5_type", this.ou.wol());
                } catch (Exception unused) {
                }
                kq(z2, AppEventsConstants.EVENT_PARAM_VALUE_NO);
                long jMin = Math.min(j, 600000L);
                kq("load_finish", jSONObject, jMin);
                if (dgq()) {
                    this.jq = SystemClock.elapsedRealtime();
                    rhi();
                    bob.kq(this.ou, this.xp, this.jq - this.oxe);
                }
                kq(str, "load_finish", jMin);
                vvw vvwVar = this.wee;
                if (vvwVar != null) {
                    vvwVar.kq(iNn);
                    return;
                }
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("error_code", this.ubx);
                jSONObject2.put("error_msg", this.wki);
                jSONObject2.put("error_url", this.suf);
                jSONObject2.put("first_page", iNn);
                int i2 = this.pfu;
                if (i2 >= 0) {
                    jSONObject2.put("preload_status", i2);
                }
                jSONObject2.putOpt("render_type", "h5");
                jSONObject2.putOpt("render_type_2", 0);
                jSONObject2.put("url", this.ou.ze());
                jSONObject2.put("preload_h5_type", this.ou.wol());
            } catch (Exception unused2) {
            }
            kq(z2, "2");
            kq("load_fail", jSONObject2);
            if (dgq()) {
                bob.kq(this.ou, this.xp, SystemClock.elapsedRealtime() - this.oxe, this.ubx, this.wki, this.suf);
            }
            if (this.vvw) {
                jSONObject2.remove("render_type");
                jSONObject2.remove("render_type_2");
                kq("load_fail_main", jSONObject2);
            }
        }
    }

    public void kq(WebView webView, int i, String str, String str2, String str3, boolean z2) {
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar = this.wol;
        if (csiVar != null) {
            csiVar.kq((JSONObject) null);
        }
        if ((str3 == null || !str3.startsWith("image")) && this.rhi != 2) {
            this.rhi = 3;
        }
        this.ubx = i;
        this.wki = str;
        this.suf = str2;
        this.vvw = z2;
    }

    public void kq(com.bytedance.sdk.component.dgq.rhi rhiVar) {
        int iHn;
        Bitmap bitmapKq;
        uml umlVar;
        if ((!"landingpage".equals(this.ebt) && !"landingpage_endcard".equals(this.ebt) && !"landingpage_split_screen".equals(this.ebt) && !"landingpage_direct".equals(this.ebt) && !"aggregate_page".equals(this.ebt)) || (iHn = com.bytedance.sdk.openadsdk.core.sns.fou().hn()) == 0 || new Random().nextInt(100) + 1 > iHn || rhiVar == null || rhiVar.getWebView() == null || rhiVar.getVisibility() != 0 || (bitmapKq = bss.kq(rhiVar)) == null || (umlVar = this.ou) == null) {
            return;
        }
        bss.kq(umlVar, this.ebt, "landing_page_blank", bitmapKq, rhiVar.getUrl(), this.csi);
    }

    private void kq(String str, JSONObject jSONObject) {
        kq(str, jSONObject, -1L);
    }

    private void kq(final String str, final JSONObject jSONObject, final long j) {
        if (!this.yyl || this.ou == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.mq.syt sytVar = this.wcx;
        final int iYyl = sytVar != null ? sytVar.yyl() : -1;
        bob.kq(System.currentTimeMillis(), this.ou, this.ebt, str, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.wki.1
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                if (jSONObject != null) {
                    try {
                        boolean zOq = ha.oq(wki.this.ou);
                        int i = 0;
                        jSONObject.put("is_playable", zOq ? 1 : 0);
                        jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().kq(wki.this.ou) ? 1 : 0);
                        if (zOq && ("load_finish".equals(str) || "load_fail".equals(str))) {
                            jSONObject.put("playable_has_show", iYyl);
                        }
                        if ("stay_page".equals(str)) {
                            JSONObject jSONObject2 = jSONObject;
                            if (wki.this.nb <= 1) {
                                i = 1;
                            }
                            jSONObject2.put("first_page", i);
                        }
                    } catch (JSONException unused) {
                    }
                }
                String unused2 = wki.this.ebt;
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if ("load_start".equals(str) || "load_finish".equals(str) || "progress_load_finish".equals(str)) {
                        jSONObject2.put("is_reused", wki.this.xk ? 1 : 0);
                    }
                    if (com.bytedance.sdk.openadsdk.suf.kq.bob(wki.this.ou)) {
                        jSONObject2.put("is_lp_pre_render", wki.this.mq);
                    }
                    return jSONObject2;
                } catch (Throwable unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    long j2 = j;
                    if (j2 > 0) {
                        jSONObject2.put("duration", j2);
                    }
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public void kq(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.widget.kq.rhi rhiVar = this.mxq;
        if (rhiVar != null && this.sns) {
            rhiVar.kq(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.tvh != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.syw.incrementAndGet();
                this.syw.get();
                if (this.ls.getAndSet(true)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", this.ou.ze());
                } catch (JSONException unused) {
                }
                kq("click_time", jSONObject, Math.max(SystemClock.elapsedRealtime() - this.tvh, 0L));
            }
        }
    }

    public void kq(String str, boolean z2) {
        com.bytedance.sdk.openadsdk.core.widget.kq.rhi rhiVar = this.mxq;
        if (rhiVar != null && z2) {
            rhiVar.bob(str);
        }
        dgq dgqVar = this.gm;
        if (dgqVar == null || !z2) {
            return;
        }
        dgqVar.oq(str);
    }

    private void kq(boolean z2, final String str) {
        if (z2) {
            final int iNn = nn();
            bob.kq(new com.bytedance.sdk.component.syt.syt("sendPrefLog") { // from class: com.bytedance.sdk.openadsdk.fou.wki.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.bytedance.sdk.openadsdk.core.settings.rhi rhiVarWf = com.bytedance.sdk.openadsdk.core.sns.fou().wf();
                        boolean zKq = wki.this.kq(rhiVarWf, str);
                        if (zKq) {
                            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.rhi.oq)) {
                                wki.this.kq(iNn, str);
                                return;
                            }
                            if (TextUtils.isEmpty(rhiVarWf.bob) || !zKq) {
                                return;
                            }
                            String str2 = rhiVarWf.bob;
                            com.bytedance.sdk.component.rjo.oq.oq oqVarBob = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().bob();
                            oqVarBob.oq(str2);
                            HashMap map = new HashMap();
                            map.put("content-type", "application/json; charset=utf-8");
                            oqVarBob.fou(map);
                            oqVarBob.kq(9);
                            oqVarBob.kq("sendPrefLog");
                            oqVarBob.kq(new com.bytedance.sdk.component.rjo.kq.kq() { // from class: com.bytedance.sdk.openadsdk.fou.wki.2.1
                                @Override // com.bytedance.sdk.component.rjo.kq.kq
                                public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, IOException iOException) {
                                }

                                @Override // com.bytedance.sdk.component.rjo.kq.kq
                                public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, com.bytedance.sdk.component.rjo.oq oqVar) {
                                    try {
                                        com.bytedance.sdk.openadsdk.core.settings.rhi.oq = oqVar.fou();
                                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                        wki.this.kq(iNn, str);
                                    } catch (Exception e) {
                                        com.bytedance.sdk.component.utils.fax.kq("LandingPageLog", "TTWebViewClient : onPageFinished", e);
                                    }
                                }
                            });
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.fax.bob(th.getMessage(), new Object[0]);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(int i, String str) {
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.rhi.oq)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder(com.bytedance.sdk.openadsdk.core.settings.rhi.oq);
            jSONObject.putOpt("cid", kq().dra());
            jSONObject.putOpt("ad_id", kq().dra());
            jSONObject.put("log_extra", kq().jnr());
            wol.kq(sb, "\"/** adInfo **/\"", jSONObject.toString());
            wol.kq(sb, "\"/** first_page **/\"", String.valueOf(i));
            long j = this.csi;
            String str2 = AppEventsConstants.EVENT_PARAM_VALUE_NO;
            wol.kq(sb, "\"/** ix_to_externalurl **/\"", j != -1 ? AppEventsConstants.EVENT_PARAM_VALUE_YES : AppEventsConstants.EVENT_PARAM_VALUE_NO);
            if (this.pfu == 2) {
                str2 = "2";
            }
            wol.kq(sb, "\"/** preload_status **/\"", str2);
            wol.kq(sb, "\"/** scene_state **/\"", str);
            wol.kq(sb, "\"/** web_init_time **/\"", String.valueOf(this.ea));
            wol.kq(sb, "\"/** channel_name **/\"", "\"" + kq().ugp() + "\"");
            wol.kq(sb, "\"/** session_id **/\"", "\"" + UUID.randomUUID().toString() + "\"");
            wol.kq(sb, "\"/** web_url **/\"", "\"" + kq().ze() + "\"");
            String string = sb.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            final String strCsi = csi(string);
            WeakReference<WebView> weakReference = this.nz;
            final WebView webView = weakReference != null ? weakReference.get() : null;
            if (TextUtils.isEmpty(strCsi) || webView == null) {
                return;
            }
            nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.fou.wki.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.component.utils.suf.kq(webView, strCsi);
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.bob(th.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean kq(com.bytedance.sdk.openadsdk.core.settings.rhi rhiVar, String str) {
        str.hashCode();
        switch (str) {
            case "0":
                return rhiVar.fou;
            case "1":
                return rhiVar.csi;
            case "2":
                return rhiVar.rhi;
            default:
                return false;
        }
    }

    public void kq(boolean z2, long j) {
        if (z2) {
            this.jhe = j;
        } else {
            this.uml = j;
        }
        if (this.jhe <= 0 || this.uml <= 0 || !this.sns || !this.oq.compareAndSet(false, true)) {
            return;
        }
        kq(this.ou, this.ebt, this.uml - this.jhe, this.mq, this.xk);
    }

    public static void kq(final uml umlVar, final String str, final long j, final int i, final boolean z2) {
        bob.kq(System.currentTimeMillis(), umlVar, str, "lp_feeling_duration", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.wki.4
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_lp_pre_render", i);
                    jSONObject.put("meta_pre_render", umlVar.vsm() ? 1 : 0);
                    com.bytedance.sdk.openadsdk.core.model.gm gmVarEbt = umlVar.ebt();
                    if (gmVarEbt == null) {
                        gmVarEbt = new com.bytedance.sdk.openadsdk.core.model.gm();
                    }
                    jSONObject.put("pre_render_status", gmVarEbt.bob());
                    jSONObject.put("pre_render_use_gecko", gmVarEbt.oq());
                    jSONObject.put("pre_render_add_type", gmVarEbt.kq());
                    jSONObject.put("is_reused", z2 ? 1 : 0);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public void kq(String str, long j) {
        if (!this.yyl || this.ou == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", this.ubx);
            jSONObject.put("error_msg", this.wki);
            jSONObject.put("error_url", this.suf);
            int i = this.pfu;
            if (i >= 0) {
                jSONObject.put("preload_status", i);
            }
            jSONObject.put("first_page", nn());
            jSONObject.putOpt("render_type", "h5");
            jSONObject.putOpt("render_type_2", 0);
            if (TextUtils.isEmpty(str)) {
                str = this.ou.ze();
            }
            jSONObject.put("url", str);
            jSONObject.put("preload_h5_type", this.ou.wol());
        } catch (Exception unused) {
        }
        kq("load_finish", jSONObject, Math.min(j, 600000L));
    }
}
