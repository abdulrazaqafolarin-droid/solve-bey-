package com.bytedance.sdk.openadsdk.core.dgq;

import android.R;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.bytedance.sdk.openadsdk.utils.xn;
import com.facebook.internal.AnalyticsEvents;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nb extends com.bytedance.sdk.component.adexpress.csi.kq {
    private String dgq;
    private nn fax;
    private volatile int gm;
    private final Runnable jhe;
    private final com.bytedance.sdk.component.syt.syt mq;
    private wf mxq;
    private com.bytedance.sdk.openadsdk.core.model.uml nn;
    private final Map<String, com.bytedance.sdk.openadsdk.fax.kq.kq.bob> nze;
    com.bytedance.sdk.openadsdk.utils.kq rjo;
    private com.bytedance.sdk.component.adexpress.oq.rjo sns;
    private com.bytedance.sdk.openadsdk.fou.wki suf;
    private Context syt;
    private JSONObject ubx;
    private com.bytedance.sdk.openadsdk.fou.fou.csi vvw;
    private com.bytedance.sdk.openadsdk.core.model.uml.kq wcx;
    private String wki;

    public nb(Context context, com.bytedance.sdk.component.adexpress.oq.wki wkiVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.openadsdk.fou.fou.csi csiVar, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        super(context, wkiVar, themeStatusBroadcastReceiver);
        this.nze = Collections.synchronizedMap(new HashMap());
        this.gm = 0;
        this.mq = new com.bytedance.sdk.component.syt.syt("webviewrender_template") { // from class: com.bytedance.sdk.openadsdk.core.dgq.nb.1
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.component.adexpress.csi.kq) nb.this).rhi.get()) {
                    return;
                }
                nb nbVar = nb.this;
                nbVar.ubx = nbVar.ubx().bob();
                nb nbVar2 = nb.this;
                nbVar2.kq(nbVar2.ubx);
                if (nb.this.gm == 0) {
                    nb.this.sns();
                }
                com.bytedance.sdk.openadsdk.core.suf.bob().post(nb.this.jhe);
            }
        };
        this.jhe = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.nb.2
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.component.adexpress.csi.kq) nb.this).rhi.get() || nb.this.sns == null) {
                    return;
                }
                nb.this.vvw();
                nb nbVar = nb.this;
                nb.super.kq(nbVar.sns);
            }
        };
        if (this.fou == null) {
            return;
        }
        this.syt = context;
        this.dgq = wkiVar.fou();
        this.nn = umlVar;
        this.vvw = csiVar;
        themeStatusBroadcastReceiver.kq(this);
        sns();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sns() {
        if (this.fou.getWebView() == null || !nz.rhi()) {
            this.gm = 1;
            nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.nb.3
                @Override // java.lang.Runnable
                public void run() {
                    nb.this.wcx();
                }
            });
        } else {
            wcx();
        }
        if (!suf.oq(this.nn) || this.oq) {
            return;
        }
        suf.kq(this.nn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wcx() {
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.fou;
        if (rhiVar == null || rhiVar.getWebView() == null || this.gm == 2) {
            return;
        }
        this.wki = kq(this.nn);
        this.fou.setDisplayZoomControls(false);
        kq(xn.kq(this.wki));
        wki();
        wf wfVar = new wf(this.syt);
        this.mxq = wfVar;
        wfVar.bob(true);
        suf();
        this.gm = 2;
    }

    public wf mxq() {
        return this.mxq;
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.kq
    public void nn() {
        super.nn();
        com.bytedance.sdk.openadsdk.utils.kq kqVar = this.rjo;
        if (kqVar != null) {
            kqVar.oq(this);
        }
    }

    public nn nze() {
        return this.fax;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.kq
    public void onThemeChanged(int i) {
        if (this.mxq == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_STATUS, i);
        } catch (JSONException unused) {
        }
        this.mxq.kq("themeChange", jSONObject);
    }

    public void suf() {
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.fou;
        if (rhiVar == null || rhiVar.getWebView() == null) {
            return;
        }
        this.fou.setBackgroundColor(0);
        this.fou.setBackgroundResource(R.color.transparent);
        kq(this.fou);
        if (kq() != null) {
            this.suf = new com.bytedance.sdk.openadsdk.fou.wki(this.nn, kq().getWebView()).oq(false);
        }
        this.suf.kq(this.vvw);
        nn nnVar = new nn(this.syt, this.mxq, this.nn, this.suf, ubx());
        this.fax = nnVar;
        this.fou.setWebViewClient(nnVar);
        this.fou.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.kq.fou(this.mxq, this.suf));
        com.bytedance.sdk.component.adexpress.csi.csi.kq().kq(this.fou, this.mxq);
    }

    public void vvw() {
        wf wfVar;
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.fou;
        if (rhiVar == null || rhiVar.getWebView() == null || (wfVar = this.mxq) == null) {
            return;
        }
        wfVar.oq(this.fou).kq(this.nn).bob(this.nn.dra()).fou(this.nn.jnr()).oq(wol.kq(this.dgq)).csi(this.nn.ci()).kq(this).kq(this.ubx).kq(this.fou).kq(this.vvw);
    }

    public void wki() {
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.nn;
        if (umlVar == null || umlVar.zp() == null) {
            return;
        }
        this.wcx = this.nn.zp();
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.kq, com.bytedance.sdk.component.adexpress.oq.fou
    public int bob() {
        return this.nn.mz();
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.kq
    public void dgq() {
        super.dgq();
        com.bytedance.sdk.openadsdk.utils.kq kqVarCsi = com.bytedance.sdk.openadsdk.core.nze.kq().csi();
        this.rjo = kqVarCsi;
        kqVarCsi.kq(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.kq
    public void fou() {
        if (this.rhi.get()) {
            return;
        }
        super.fou();
        wf wfVar = this.mxq;
        if (wfVar != null) {
            wfVar.bob();
            this.mxq.vvw();
            this.mxq = null;
        }
        com.bytedance.sdk.openadsdk.fou.wki wkiVar = this.suf;
        if (wkiVar != null) {
            wkiVar.fou(false);
        }
        com.bytedance.sdk.openadsdk.core.suf.bob().removeCallbacks(this.jhe);
        this.nze.clear();
    }

    public void oq(int i) {
        if (this.mxq == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("zoom_type", i);
            this.mxq.kq("expressAdViewWillZoom", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.fax.bob("TTAD.WebViewRender", e.getMessage());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.kq
    public void rhi() {
        if (kq() == null) {
            return;
        }
        try {
            kq().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.kq
    public void rjo() {
        wf wfVar = this.mxq;
        if (wfVar == null) {
            return;
        }
        wfVar.kq("expressWebviewRecycle", (JSONObject) null);
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.kq
    public void syt() {
        super.syt();
        if (this.mxq == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.mxq.kq("expressShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    public static String kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        return com.bytedance.sdk.component.adexpress.kq.oq.oq.fou((umlVar == null || !umlVar.ymy()) ? null : "v3");
    }

    private void oq(boolean z2) {
        if (this.mxq == null || this.fou == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adVisible", z2);
            this.mxq.kq("expressAdShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.kq, com.bytedance.sdk.component.adexpress.oq.fou
    public void kq(com.bytedance.sdk.component.adexpress.oq.rjo rjoVar) {
        this.sns = rjoVar;
        nz.oq(this.mq);
    }

    private void kq(com.bytedance.sdk.component.dgq.rhi rhiVar) {
        if (rhiVar == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.kq.bob.kq(this.syt).kq(false).kq(rhiVar.getWebView());
            rhiVar.setVerticalScrollBarEnabled(false);
            rhiVar.setHorizontalScrollBarEnabled(false);
            com.bytedance.sdk.openadsdk.core.widget.kq.bob.kq(rhiVar);
            rhiVar.suf();
            rhiVar.setUserAgentString(com.bytedance.sdk.openadsdk.utils.gm.kq(rhiVar.getWebView(), BuildConfig.VERSION_CODE));
            rhiVar.setMixedContentMode(0);
            rhiVar.setJavaScriptEnabled(true);
            rhiVar.setJavaScriptCanOpenWindowsAutomatically(true);
            rhiVar.setDomStorageEnabled(true);
            rhiVar.setDatabaseEnabled(true);
            rhiVar.setAllowFileAccess(false);
            rhiVar.setSupportZoom(true);
            rhiVar.setBuiltInZoomControls(true);
            rhiVar.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            rhiVar.setUseWideViewPort(true);
            rhiVar.setCacheMode(-1);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.fax.bob("TTAD.WebViewRender", e.toString());
        }
    }

    public static boolean oq(String str) {
        return "banner_call".equals(str) || "banner_ad".equals(str) || "slide_banner_ad".equals(str) || "banner_ad_landingpage".equals(str);
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.kq
    public com.bytedance.sdk.component.dgq.rhi kq() {
        return this.fou;
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.kq
    public void kq(int i) {
        if (i == this.csi) {
            return;
        }
        this.csi = i;
        oq(i == 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.kq, com.bytedance.sdk.component.adexpress.oq.ubx
    public void kq(com.bytedance.sdk.component.adexpress.oq.suf sufVar) {
        super.kq(sufVar);
        if (this.bob) {
            com.bytedance.sdk.component.utils.dgq.oq().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.nb.4
                @Override // java.lang.Runnable
                public void run() {
                    WebView webView = ((com.bytedance.sdk.component.adexpress.csi.kq) nb.this).fou.getWebView();
                    if (webView != null) {
                        webView.resumeTimers();
                    }
                }
            }, 2000L);
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar) {
        wf wfVar = this.mxq;
        if (wfVar != null) {
            wfVar.kq(oqVar);
        }
    }
}
