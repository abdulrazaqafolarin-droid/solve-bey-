package com.bytedance.sdk.openadsdk.core.widget.kq;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.component.utils.wcx;
import com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.model.vvw;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.fou.wki;
import com.bytedance.sdk.openadsdk.utils.gm;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.GraphResponse;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi extends com.bytedance.sdk.component.dgq.rhi.kq {
    private static final HashSet<String> mq;
    protected final wf bob;
    protected final String csi;
    protected boolean dgq;
    private uml fax;
    protected final Context fou;
    private JSONObject gm;
    private final boolean kq;
    private boolean mxq;
    private vvw nn;
    private final Stack<String> nze;
    private String oq;
    protected wki rhi;
    protected boolean rjo;
    private TTCeilingLandingPageActivity.kq sns;
    private String suf;
    protected boolean syt;
    private Map<String, Object> ubx;
    private boolean vvw;
    private com.bytedance.sdk.openadsdk.core.wki.fou.oq wcx;
    private com.bytedance.sdk.openadsdk.common.csi wki;

    static {
        HashSet<String> hashSet = new HashSet<>();
        mq = hashSet;
        hashSet.add("png");
        hashSet.add("ico");
        hashSet.add("jpg");
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    public csi(Context context, wf wfVar, String str, com.bytedance.sdk.openadsdk.common.csi csiVar, wki wkiVar, boolean z2, boolean z3, TTCeilingLandingPageActivity.kq kqVar) {
        this(context, wfVar, str, csiVar, wkiVar, z2);
        this.mxq = z3;
        this.sns = kqVar;
    }

    private boolean csi(String str) {
        if (fax.nn(this.fax)) {
            return TextUtils.equals(this.fax.vg(), str);
        }
        return false;
    }

    public static String fou(String str) {
        int iLastIndexOf;
        String strSubstring;
        if (str == null || (iLastIndexOf = str.lastIndexOf(46)) < 0 || iLastIndexOf == str.length() - 1 || (strSubstring = str.substring(iLastIndexOf)) == null || !mq.contains(strSubstring.toLowerCase(Locale.getDefault()))) {
            return null;
        }
        return "image/".concat(strSubstring);
    }

    public void bob() {
        if (TextUtils.isEmpty(this.oq) || !fax.dgq(this.fax) || this.vvw) {
            return;
        }
        vvw vvwVar = this.nn;
        if (vvwVar != null) {
            com.bytedance.sdk.openadsdk.fou.bob.kq("click", this.fax, vvwVar, this.oq, true, this.ubx, 1);
            this.vvw = true;
            return;
        }
        JSONObject jSONObject = this.gm;
        if (jSONObject != null) {
            com.bytedance.sdk.openadsdk.fou.bob.kq(this.fax, this.oq, "click", jSONObject);
            this.vvw = true;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        wki wkiVar = this.rhi;
        if (wkiVar != null) {
            wkiVar.kq(webView, str, this.kq);
        }
        com.bytedance.sdk.openadsdk.common.csi csiVar = this.wki;
        if (csiVar != null) {
            csiVar.oq(webView, str, this.kq);
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        uml umlVar;
        super.onPageStarted(webView, str, bitmap);
        uml umlVar2 = this.fax;
        int iKq = (umlVar2 != null && umlVar2.ayo() && com.bytedance.sdk.openadsdk.jhe.kq.kq("opt_web_index", false)) ? wol.kq(webView) : -1;
        wki wkiVar = this.rhi;
        if (wkiVar != null) {
            wkiVar.kq(webView, str, bitmap, this.kq, iKq);
        }
        com.bytedance.sdk.openadsdk.common.csi csiVar = this.wki;
        if (csiVar != null) {
            csiVar.bob(webView, str, this.kq);
        }
        if (this.kq && (umlVar = this.fax) != null && umlVar.ayo() && this.fax.ou().oq() >= 2) {
            if (!TextUtils.isEmpty(str) && !str.equals(this.suf)) {
                if (this.nze.contains(str)) {
                    while (!str.equals(this.nze.peek())) {
                        this.nze.pop();
                    }
                } else {
                    this.nze.push(str);
                }
            }
            this.suf = str;
        }
        if (!this.syt || this.dgq) {
            return;
        }
        this.dgq = true;
        bob.kq(this.fou).kq(true).oq(webView.getSettings().getBuiltInZoomControls()).kq(webView);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.rhi == null || webResourceResponse == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        String str = requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "";
        this.rhi.kq(webView, webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), string, str, webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable unused) {
            }
        }
        if (this.rhi != null) {
            int primaryError = 0;
            String strConcat = "SslError: unknown";
            String url = null;
            if (sslError != null) {
                try {
                    primaryError = sslError.getPrimaryError();
                    strConcat = "SslError: ".concat(String.valueOf(sslError));
                    url = sslError.getUrl();
                } catch (Throwable unused2) {
                }
            }
            String str = url;
            this.rhi.kq(webView, primaryError, strConcat, str, fou(str), true);
        }
    }

    @Override // com.bytedance.sdk.component.dgq.rhi.kq, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            com.bytedance.sdk.component.adexpress.csi.csi.kq().oq();
        } catch (Exception unused) {
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public wki oq() {
        return this.rhi;
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, final String str) {
        Intent uri;
        wki wkiVar = this.rhi;
        if (wkiVar != null) {
            wkiVar.kq(str, this.kq);
        }
        com.bytedance.sdk.openadsdk.common.csi csiVar = this.wki;
        if (csiVar != null) {
            csiVar.kq(webView, str, this.kq);
        }
        if (kq(webView, str)) {
            return true;
        }
        uml umlVar = this.fax;
        if (umlVar != null && umlVar.wcx() == 1 && ((com.bytedance.sdk.openadsdk.fax.kq.kq.oq.kq(str, this.fax) || com.bytedance.sdk.openadsdk.fax.kq.kq.oq.kq(this.fax, str)) && com.bytedance.sdk.openadsdk.fax.kq.kq.oq.oq(this.fax, this.fou, true))) {
            return true;
        }
        try {
            Uri uri2 = Uri.parse(str);
            final String lowerCase = uri2.getScheme().toLowerCase();
            if ("bytedance".equals(lowerCase)) {
                gm.kq(uri2, this.bob);
                return true;
            }
            if (bob(str)) {
                return true;
            }
            if (!wcx.kq(str)) {
                if (fax.nn(this.fax)) {
                    kq(lowerCase, str);
                    return true;
                }
                try {
                    if (str.startsWith("intent:")) {
                        uri = Intent.parseUri(str, 1);
                    } else if (str.startsWith("android-app:")) {
                        uri = Intent.parseUri(str, 2);
                    } else {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(uri2);
                        uri = intent;
                    }
                    uri.addFlags(268435456);
                    com.bytedance.sdk.component.utils.oq.kq(this.fou, uri, new com.bytedance.sdk.component.utils.oq.InterfaceC0049oq() { // from class: com.bytedance.sdk.openadsdk.core.widget.kq.csi.1
                        @Override // com.bytedance.sdk.component.utils.oq.InterfaceC0049oq
                        public void kq() {
                            csi.this.kq(lowerCase, true, 0, "", str);
                        }

                        @Override // com.bytedance.sdk.component.utils.oq.InterfaceC0049oq
                        public void kq(Throwable th) {
                            csi.this.kq(lowerCase, false, 2, th.getMessage(), str);
                        }
                    });
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.fax.kq("WebChromeClient", "parseUri", th);
                    kq(lowerCase, false, 1, th.getMessage(), str);
                }
                com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar = this.wcx;
                if (oqVar != null) {
                    oqVar.ui();
                }
                return true;
            }
        } catch (Throwable unused) {
            wf wfVar = this.bob;
            if (wfVar != null && wfVar.csi()) {
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    public void kq(vvw vvwVar) {
        this.nn = vvwVar;
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (this.rhi == null || webResourceError == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        String str = requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "";
        this.rhi.kq(webView, webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), string, str, webResourceRequest.isForMainFrame());
    }

    public boolean oq(String str) {
        String strBob;
        String strKq;
        if (this.fou == null) {
            return false;
        }
        uml umlVar = this.fax;
        if (umlVar == null || umlVar.xo() == null) {
            strBob = "";
            strKq = "";
        } else {
            strBob = this.fax.xo().bob();
            strKq = this.fax.xo().kq();
        }
        Context context = this.fou;
        uml umlVar2 = this.fax;
        return com.bytedance.sdk.openadsdk.fax.kq.kq.kq.kq(context, str, umlVar2, wol.oq(umlVar2), null, true) || com.bytedance.sdk.openadsdk.fax.kq.kq.oq.kq(this.fax, strBob, this.fou, this.oq, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.fax.kq.kq.oq.kq(this.fou, strKq, strBob, this.oq, this.fax);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        wki wkiVar = this.rhi;
        if (wkiVar != null) {
            wkiVar.oq(webView, str, this.kq);
        }
        com.bytedance.sdk.openadsdk.common.csi csiVar = this.wki;
        if (csiVar != null) {
            csiVar.kq(webView, str);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    public void kq(Map<String, Object> map) {
        this.ubx = map;
    }

    public csi(Context context, wf wfVar, String str, com.bytedance.sdk.openadsdk.common.csi csiVar, wki wkiVar, boolean z2) {
        this(context, wfVar, str, wkiVar, z2);
        this.wki = csiVar;
    }

    public void kq(JSONObject jSONObject) {
        this.gm = jSONObject;
    }

    public void kq(String str) {
        this.oq = str;
    }

    public csi(Context context, wf wfVar, String str, wki wkiVar, boolean z2) {
        this.rjo = true;
        this.syt = true;
        this.dgq = false;
        this.fou = context;
        this.bob = wfVar;
        this.csi = str;
        this.rhi = wkiVar;
        this.kq = z2;
        this.nze = new Stack<>();
    }

    public void kq(uml umlVar) {
        this.fax = umlVar;
    }

    private void kq(String str, String str2) {
        if ((csi(str) || "market".equals(str)) && ((this.nn != null || this.gm != null) && oq(str2))) {
            bob();
        }
        this.nn = null;
        this.gm = null;
    }

    public boolean bob(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if ("play.google.com".equals(uri.getHost())) {
                if (fax.nn(this.fax) && this.gm == null && this.nn == null) {
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (!(this.fou instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.setData(uri);
                intent.setPackage("com.android.vending");
                this.fou.startActivity(intent);
                bob();
                this.gm = null;
                this.nn = null;
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private boolean kq(WebView webView, String str) {
        if (!wol.fou(this.fax) || this.fax.ou() == null || webView == null) {
            return false;
        }
        int iOq = this.fax.ou().oq();
        int size = this.nze.size();
        if (this.mxq) {
            size++;
        }
        if (size + 1 != iOq) {
            return false;
        }
        com.bytedance.sdk.openadsdk.utils.uml.kq(this.fou, str, this.fax, com.bytedance.sdk.openadsdk.fou.oq.kq.fou, true);
        TTCeilingLandingPageActivity.kq kqVar = this.sns;
        if (kqVar != null) {
            kqVar.kq();
        }
        return true;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar) {
        this.wcx = oqVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(final String str, final boolean z2, final int i, final String str2, final String str3) {
        com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), this.fax, this.oq, "lp_not_http_open", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.core.widget.kq.csi.2
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("schema", str);
                    jSONObject.put("jump_url", str3);
                    jSONObject.put(GraphResponse.SUCCESS_KEY, z2);
                    jSONObject.put("error_type", i);
                    jSONObject.put("error_reason", str2);
                    return jSONObject;
                } catch (Throwable unused) {
                    return null;
                }
            }
        });
    }
}
