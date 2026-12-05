package com.bytedance.sdk.openadsdk.mq.kq;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.component.dgq.rhi;
import com.bytedance.sdk.component.kq.nze;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.core.widget.dgq;
import com.bytedance.sdk.openadsdk.core.widget.nn;
import com.bytedance.sdk.openadsdk.mq.csi;
import com.bytedance.sdk.openadsdk.mq.rjo;
import com.bytedance.sdk.openadsdk.mq.syt;
import com.bytedance.sdk.openadsdk.utils.gm;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private final uml bob;
    private final FrameLayout csi;
    private final String dgq;
    private InterfaceC0098kq ebt;
    private oq fax;
    private final int fou;
    private com.bytedance.sdk.openadsdk.core.bob.kq gm;
    private int jhe;
    protected rhi kq;
    private boolean mq;
    private AtomicBoolean mxq;
    private long nb;
    private syt nn;
    private int nze;
    private final Context oq;
    private StringBuilder ou;

    @Nullable
    private nn rhi;
    private wf rjo;
    private AtomicBoolean sns;
    private volatile boolean suf;
    private String syt;

    @Nullable
    private com.bytedance.sdk.openadsdk.wki.rhi ubx;
    private int uml;
    private boolean vvw;
    private dgq wcx;
    private volatile boolean wki;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mq.kq.kq$kq, reason: collision with other inner class name */
    public interface InterfaceC0098kq {
        void kq(int i);
    }

    public interface oq {
        void kq();
    }

    public kq(Context context, uml umlVar, int i, boolean z2, FrameLayout frameLayout) {
        this(context, umlVar, i, z2, frameLayout, false);
    }

    public kq(Context context, uml umlVar, int i, boolean z2, FrameLayout frameLayout, boolean z3) {
        this(context, umlVar, i, z2, frameLayout, z3, 0);
    }

    private void bob(boolean z2) {
        nze nzeVarOq;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", this.bob.dra());
            jSONObject.put("log_extra", this.bob.jnr());
        } catch (Throwable unused) {
        }
        if (com.bytedance.sdk.openadsdk.core.dgq.oq().sns()) {
            rjo.kq(new rjo.kq() { // from class: com.bytedance.sdk.openadsdk.mq.kq.kq.1
            });
        }
        syt sytVarKq = syt.kq(sns.kq(), this.kq.getWebView(), new com.bytedance.sdk.openadsdk.mq.bob() { // from class: com.bytedance.sdk.openadsdk.mq.kq.kq.2
            @Override // com.bytedance.sdk.openadsdk.mq.bob
            public void kq(String str, JSONObject jSONObject2) {
                if (kq.this.rjo != null) {
                    kq.this.rjo.kq(str, jSONObject2);
                }
            }
        }, new com.bytedance.sdk.openadsdk.mq.kq() { // from class: com.bytedance.sdk.openadsdk.mq.kq.kq.3
            @Override // com.bytedance.sdk.openadsdk.mq.kq
            public void bob() {
                if (kq.this.rjo.suf() != null) {
                    kq.this.rjo.suf().kq(true);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mq.kq
            public com.bytedance.sdk.openadsdk.mq.fou kq() {
                String strRhi = com.bytedance.sdk.openadsdk.common.bob.rhi();
                strRhi.hashCode();
                switch (strRhi) {
                    case "2g":
                        return com.bytedance.sdk.openadsdk.mq.fou.TYPE_2G;
                    case "3g":
                        return com.bytedance.sdk.openadsdk.mq.fou.TYPE_3G;
                    case "4g":
                        return com.bytedance.sdk.openadsdk.mq.fou.TYPE_4G;
                    case "5g":
                        return com.bytedance.sdk.openadsdk.mq.fou.TYPE_5G;
                    case "wifi":
                        return com.bytedance.sdk.openadsdk.mq.fou.TYPE_WIFI;
                    default:
                        return com.bytedance.sdk.openadsdk.mq.fou.TYPE_UNKNOWN;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mq.kq
            public void oq() {
                kq.this.rjo.oq(true);
                if (kq.this.ubx != null) {
                    kq.this.ubx.kq();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mq.kq
            public void kq(final JSONObject jSONObject2) {
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), kq.this.bob, kq.this.syt, "playable_track", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.mq.kq.kq.3.1
                    @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                    public JSONObject bob() {
                        return jSONObject2;
                    }

                    @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                    public JSONObject kq() {
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("is_new_playable", 1);
                            if (kq.this.bob.tq()) {
                                jSONObject3.put("is_pre_render", 1);
                            }
                            return jSONObject3;
                        } catch (JSONException e) {
                            fax.bob("PlayableManager", e.getMessage());
                            return null;
                        }
                    }
                });
            }

            @Override // com.bytedance.sdk.openadsdk.mq.kq
            public void kq(int i, String str) {
                kq.this.vvw = false;
                if (i == 2 || i == 3 || i == 4) {
                    kq.this.kq(2, i);
                } else if (i == 5) {
                    kq.this.kq(3, i);
                } else {
                    kq.this.kq(1, 0);
                }
            }
        });
        this.nn = sytVarKq;
        sytVarKq.rjo(this.dgq).csi(com.bytedance.sdk.openadsdk.common.bob.kq(sns.kq())).oq(com.bytedance.sdk.openadsdk.common.bob.csi()).kq(com.bytedance.sdk.openadsdk.common.bob.kq()).fou(com.bytedance.sdk.openadsdk.common.bob.fou()).bob(jSONObject).bob(ha.nn(this.bob)).fou(true).kq(z2).bob(false).kq(ha.sns(this.bob)).oq(ha.sns(this.bob)).kq("sdkEdition", com.bytedance.sdk.openadsdk.common.bob.bob()).csi(ha.rhi(this.bob)).rhi(this.syt);
        this.nn.kq(csi.oq(this.oq));
        Set<String> setUbx = this.nn.ubx();
        final WeakReference weakReference = new WeakReference(this.nn);
        for (String str : setUbx) {
            if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (nzeVarOq = this.rjo.oq()) != null) {
                nzeVarOq.kq(str, new com.bytedance.sdk.component.kq.fou<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.mq.kq.kq.4
                    @Override // com.bytedance.sdk.component.kq.fou
                    public JSONObject kq(String str2, @NonNull JSONObject jSONObject2, @NonNull com.bytedance.sdk.component.kq.csi csiVar) {
                        try {
                            syt sytVar = (syt) weakReference.get();
                            if (sytVar == null) {
                                return null;
                            }
                            return sytVar.fou(kq(), jSONObject2);
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }
                });
            }
        }
    }

    private void syt() {
        this.kq.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.kq.csi(sns.kq(), this.rjo, this.bob.dra(), null, true) { // from class: com.bytedance.sdk.openadsdk.mq.kq.kq.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (kq.this.nn != null) {
                    kq.this.nn.dgq(str);
                }
                if (kq.this.vvw) {
                    kq.this.kq(0, 0);
                    com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), kq.this.bob, kq.this.syt, "py_loading_success");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                kq.this.vvw = false;
                if (kq.this.nn != null) {
                    kq.this.nn.rhi(com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().kq(kq.this.bob));
                    kq.this.nn.kq(i, str, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    kq.this.vvw = false;
                    if (kq.this.nn != null) {
                        kq.this.nn.rhi(com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().kq(kq.this.bob));
                        kq.this.nn.kq(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                try {
                    if (kq.this.bob.job() != null && !TextUtils.isEmpty(kq.this.bob.job().wki())) {
                        if (kq.this.nn != null) {
                            kq.this.nn.nn(str);
                        }
                        String strVvw = ha.vvw(kq.this.bob);
                        WebResourceResponse webResourceResponseKq = com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().kq(kq.this.bob.job().wki(), strVvw, str);
                        if (webResourceResponseKq == null) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        if (kq.this.nn != null) {
                            kq.this.nn.ubx(str);
                        }
                        return webResourceResponseKq;
                    }
                    return super.shouldInterceptRequest(webView, str);
                } catch (Throwable unused) {
                    return super.shouldInterceptRequest(webView, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            @RequiresApi(api = 23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceRequest.isForMainFrame()) {
                    kq.this.vvw = false;
                    if (kq.this.nn == null || webResourceError == null) {
                        return;
                    }
                    kq.this.nn.rhi(com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().kq(kq.this.bob));
                    kq.this.nn.kq(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), String.valueOf(webResourceRequest.getUrl()));
                }
            }
        });
        this.kq.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.kq.fou(this.rjo) { // from class: com.bytedance.sdk.openadsdk.mq.kq.kq.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.fou, android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return super.onConsoleMessage(consoleMessage);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.fou, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (kq.this.rhi == null || kq.this.rhi.getVisibility() != 0) {
                    return;
                }
                kq.this.rhi.setProgress(i);
            }
        });
        com.bytedance.sdk.openadsdk.core.widget.kq.bob.kq(this.oq).kq(false).oq(false).kq(this.kq.getWebView());
        rhi rhiVar = this.kq;
        rhiVar.setUserAgentString(gm.kq(rhiVar.getWebView(), BuildConfig.VERSION_CODE));
        this.kq.setMixedContentMode(0);
    }

    public boolean csi() {
        return this.wki;
    }

    public void fou() {
        syt sytVar = this.nn;
        if (sytVar != null) {
            sytVar.nz();
        }
        rhi rhiVar = this.kq;
        if (rhiVar != null) {
            rhiVar.mxq();
        }
        wf wfVar = this.rjo;
        if (wfVar != null) {
            wfVar.vvw();
        }
        this.nb = System.currentTimeMillis();
        this.ou = new StringBuilder();
        try {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                StringBuilder sb = this.ou;
                sb.append(stackTraceElement);
                sb.append("\n");
            }
        } catch (Throwable th) {
            fax.kq("PlayableManager", "onDestroy() error", th);
        }
        this.kq = null;
    }

    public void oq() {
        syt sytVar;
        if (!this.mxq.get() || (sytVar = this.nn) == null) {
            return;
        }
        sytVar.bob(true);
    }

    public boolean rhi() {
        wf wfVar = this.rjo;
        if (wfVar != null) {
            return wfVar.rhi();
        }
        return false;
    }

    public wf rjo() {
        return this.rjo;
    }

    public kq(Context context, uml umlVar, int i, boolean z2, FrameLayout frameLayout, boolean z3, int i2) {
        this.vvw = true;
        this.mxq = new AtomicBoolean(false);
        this.sns = new AtomicBoolean(false);
        this.uml = 0;
        this.nb = 0L;
        this.oq = context;
        this.bob = umlVar;
        this.jhe = i2;
        if (umlVar != null && umlVar.fou() != null && umlVar.fou().fou() != null) {
            this.uml = umlVar.fou().fou().size();
        }
        this.fou = i;
        String strBob = wol.bob(umlVar.clh().getDurationSlotType());
        this.syt = strBob;
        int iKq = wol.kq(strBob);
        this.mq = z3;
        if (z3) {
            this.syt = wol.oq(iKq);
        }
        this.dgq = ha.vvw(umlVar);
        this.csi = frameLayout;
        kq(frameLayout);
        kq(iKq);
        bob(z2);
        syt();
    }

    public void kq(InterfaceC0098kq interfaceC0098kq) {
        this.ebt = interfaceC0098kq;
    }

    private void kq(FrameLayout frameLayout) {
        rhi rhiVar = new rhi(this.oq, true, rhi.bob.PLAYABLE);
        this.kq = rhiVar;
        rhiVar.csi();
        this.kq.setLayerType(2, null);
        this.kq.setVisibility(4);
        this.kq.setBackgroundColor(-16777216);
        this.kq.setEnabled(true);
        this.kq.setTag(this.syt);
        this.kq.setMaterialMeta(this.bob.sv());
        this.kq.setLandingPage(true);
        frameLayout.addView(this.kq, new FrameLayout.LayoutParams(-1, -1));
        dgq dgqVar = new dgq(this.oq);
        this.wcx = dgqVar;
        dgqVar.kq(this.bob, this.syt, this.gm, this.mq);
        frameLayout.addView(this.wcx, new FrameLayout.LayoutParams(-1, -1));
        if (this.bob.zsr()) {
            nn nnVar = new nn(this.oq);
            this.rhi = nnVar;
            nnVar.oq();
            frameLayout.addView(this.rhi, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void oq(boolean z2) {
        syt sytVar = this.nn;
        if (sytVar != null) {
            sytVar.csi(z2);
        }
    }

    private void kq(int i) {
        HashMap map = new HashMap();
        map.put("click_scence", 3);
        this.rjo = new wf(this.oq);
        String strCi = this.bob.ci();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isMultiAd", this.bob.ls());
            jSONObject.put("currentIndex", this.jhe);
            jSONObject.put("totalAdCount", this.uml);
        } catch (JSONException unused) {
        }
        this.rjo.oq(this.kq).kq(this.bob).kq(com.bytedance.sdk.openadsdk.core.dgq.kq.oq.kq(this.bob, true, jSONObject)).bob(this.bob.dra()).fou(this.bob.jnr()).oq(i).csi(strCi).kq(this.kq).oq(this.syt).kq(map).kq(new com.bytedance.sdk.openadsdk.fou.gm(3, this.syt, this.bob));
    }

    public void bob() {
        syt sytVar;
        if (!this.mxq.get() || (sytVar = this.nn) == null) {
            return;
        }
        sytVar.bob(false);
    }

    public void kq(boolean z2, com.bytedance.sdk.openadsdk.wki.rhi rhiVar) {
        this.ubx = rhiVar;
        this.nn.oq(z2);
        com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().oq(this.bob);
        this.kq.a_(this.dgq);
        syt sytVar = this.nn;
        if (sytVar != null) {
            sytVar.rhi(com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().kq(this.bob));
            this.nn.syt(this.dgq);
        }
    }

    public void kq() {
        nn nnVar;
        final boolean z2 = true;
        if (this.mxq.getAndSet(true)) {
            return;
        }
        FrameLayout frameLayout = this.csi;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        if (!this.suf && (nnVar = this.rhi) != null) {
            nnVar.oq(this.bob, this.fou);
            syt sytVar = this.nn;
            if (sytVar != null) {
                sytVar.fgm();
            }
        } else {
            this.nn.bob(true);
            wf wfVar = this.rjo;
            if (wfVar != null && wfVar.suf() != null) {
                this.rjo.suf().csi();
            }
            InterfaceC0098kq interfaceC0098kq = this.ebt;
            if (interfaceC0098kq != null) {
                interfaceC0098kq.kq(this.nze);
            }
            z2 = false;
        }
        if (this.nn != null) {
            com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), this.bob, this.syt, "playable_track", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.mq.kq.kq.7
                @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                public JSONObject bob() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("playable_event", "start_show_plb");
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }

                @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                public JSONObject kq() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("webview_state", kq.this.nn.bss());
                        jSONObject.put("has_loading", z2);
                        jSONObject.put("is_new_playable", 1);
                        return jSONObject;
                    } catch (Throwable unused) {
                        return null;
                    }
                }
            });
            this.nn.rhi(com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().kq(this.bob));
        }
        rhi rhiVar = this.kq;
        if (rhiVar != null) {
            rhiVar.setVisibility(0);
        } else {
            com.bytedance.sdk.openadsdk.mxq.bob.kq("plb_npe_crash", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.mq.kq.kq.8
                @Override // com.bytedance.sdk.openadsdk.mxq.oq
                public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("crash_ts", System.currentTimeMillis());
                    if (kq.this.ou != null) {
                        jSONObject.put("destroy_stack_trace", kq.this.ou.toString());
                    }
                    jSONObject.put("destroy_ts", kq.this.nb);
                    return com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq("plb_npe_crash").oq(jSONObject.toString());
                }
            });
        }
    }

    public void kq(final int i, final int i2) {
        InterfaceC0098kq interfaceC0098kq;
        syt sytVar;
        oq oqVar;
        if (this.suf) {
            return;
        }
        this.suf = true;
        this.nze = i;
        if (i == 2) {
            this.wki = true;
            this.nn.kq(3);
        } else if (i == 1) {
            this.wki = true;
            this.nn.kq(2);
        } else if (i == 3) {
            this.wki = true;
            this.nn.kq(4);
        } else if (i == 0) {
            this.nn.kq(1);
        }
        if (this.wki && (oqVar = this.fax) != null) {
            oqVar.kq();
        }
        if (this.mxq.get() && (sytVar = this.nn) != null) {
            sytVar.bob(true);
        }
        wf wfVar = this.rjo;
        if (wfVar != null && wfVar.suf() != null) {
            this.rjo.suf().csi();
        }
        if (!this.wki && (interfaceC0098kq = this.ebt) != null) {
            interfaceC0098kq.kq(i);
        }
        nn nnVar = this.rhi;
        if (nnVar != null) {
            nnVar.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mq.kq.kq.9
                @Override // java.lang.Runnable
                public void run() {
                    if (kq.this.wki) {
                        kq.this.wcx.setVisibility(0);
                        if (kq.this.ebt != null) {
                            kq.this.ebt.kq(i);
                        }
                        kq.this.kq(true);
                    }
                    kq.this.nn.rjo(kq.this.wki);
                    kq.this.rhi.bob();
                    if (kq.this.mxq.get()) {
                        com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), kq.this.bob, kq.this.syt, "playable_track", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.mq.kq.kq.9.1
                            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                            public JSONObject bob() {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("playable_event", "remove_loading_page");
                                } catch (Throwable unused) {
                                }
                                return jSONObject;
                            }

                            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                            public JSONObject kq() {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("remove_loading_page_type", i);
                                    jSONObject.put("remove_loading_page_reason", i2);
                                    jSONObject.put("playable_url", kq.this.dgq);
                                    jSONObject.put("duration", kq.this.rhi.getDisplayDuration());
                                    jSONObject.put("is_new_playable", 1);
                                    return jSONObject;
                                } catch (Throwable unused) {
                                    return null;
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    public void kq(boolean z2) {
        syt sytVar = this.nn;
        if (sytVar != null) {
            sytVar.kq(z2);
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.core.bob.kq kqVar) {
        this.gm = kqVar;
        nn nnVar = this.rhi;
        if (nnVar != null && nnVar.getDownloadButton() != null) {
            com.bytedance.sdk.openadsdk.core.rhi.syt downloadButton = this.rhi.getDownloadButton();
            downloadButton.setOnClickListener(kqVar);
            downloadButton.setOnTouchListener(kqVar);
        }
        dgq dgqVar = this.wcx;
        if (dgqVar != null) {
            dgqVar.setClickListener(kqVar);
        }
    }

    public void kq(oq oqVar) {
        this.fax = oqVar;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar) {
        wf wfVar = this.rjo;
        if (wfVar != null) {
            wfVar.kq(oqVar);
        }
    }
}
