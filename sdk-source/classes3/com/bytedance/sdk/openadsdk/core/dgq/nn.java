package com.bytedance.sdk.openadsdk.core.dgq;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bumptech.glide.load.Key;
import com.bytedance.sdk.openadsdk.core.model.ktb;
import com.bytedance.sdk.openadsdk.core.wf;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nn extends com.bytedance.sdk.openadsdk.core.widget.kq.csi {
    private static final byte[] vvw = {-119, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82, 0, 0, 0, 1, 0, 0, 0, 1, 8, 6, 0, 0, 0, 31, 21, -60, -119, 0, 0, 0, 10, 73, 68, 65, 84, 120, -100, 99, 96, 96, 96, 96, 0, 0, 0, 3, 0, 1, -2, 60, -79, 0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
    public ArrayList<Integer> kq;
    private com.bytedance.sdk.component.adexpress.oq.wki nn;
    private final com.bytedance.sdk.openadsdk.core.model.uml oq;
    private boolean ubx;

    public nn(Context context, wf wfVar, com.bytedance.sdk.openadsdk.core.model.uml umlVar, com.bytedance.sdk.openadsdk.fou.wki wkiVar, com.bytedance.sdk.component.adexpress.oq.wki wkiVar2) {
        super(context, wfVar, umlVar.dra(), wkiVar, false);
        this.ubx = false;
        this.kq = new ArrayList<>();
        this.oq = umlVar;
        this.nn = wkiVar2;
        this.ubx = com.bytedance.sdk.openadsdk.jhe.kq.kq("inject_data_normal_open", 0) == 1;
    }

    private com.bytedance.sdk.component.adexpress.kq.oq.kq bob(String str, com.bytedance.sdk.component.adexpress.fou.dgq.kq kqVar) {
        ktb.kq kqVarRhi;
        JSONArray jSONArrayBob;
        ktb ktbVarYo = this.oq.yo();
        if (ktbVarYo == null || (kqVarRhi = ktbVarYo.rhi()) == null || (jSONArrayBob = kqVarRhi.bob()) == null || jSONArrayBob.length() <= 0) {
            return null;
        }
        return kq(jSONArrayBob, str, kqVar);
    }

    private WebResourceResponse csi() {
        InputStream inputStreamOpenRawResource;
        int iDgq = com.bytedance.sdk.openadsdk.core.dgq.oq().dgq();
        if (iDgq == 0) {
            return null;
        }
        Resources resources = com.bytedance.sdk.openadsdk.core.sns.kq().getResources();
        if (resources != null) {
            try {
                TypedValue typedValue = new TypedValue();
                resources.getValueForDensity(iDgq, 0, typedValue, true);
                CharSequence charSequence = typedValue.string;
                inputStreamOpenRawResource = (charSequence == null || !charSequence.toString().endsWith(".xml")) ? resources.openRawResource(iDgq) : new ByteArrayInputStream(vvw);
            } catch (Resources.NotFoundException e) {
                com.bytedance.sdk.component.utils.fax.bob("ExpressClient", e.toString());
                inputStreamOpenRawResource = null;
            }
        } else {
            inputStreamOpenRawResource = null;
        }
        if (inputStreamOpenRawResource != null) {
            return new WebResourceResponse(com.bytedance.sdk.component.adexpress.fou.dgq.kq.IMAGE.kq(), Key.STRING_CHARSET_NAME, inputStreamOpenRawResource);
        }
        return null;
    }

    private WebResourceResponse fou(String str, com.bytedance.sdk.component.adexpress.fou.dgq.kq kqVar) {
        InputStream inputStreamOq;
        if (TextUtils.isEmpty(str) || (inputStreamOq = suf.oq(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse(kqVar.kq(), Key.STRING_CHARSET_NAME, inputStreamOq);
        kq(webResourceResponse);
        return webResourceResponse;
    }

    private com.bytedance.sdk.component.adexpress.kq.oq.kq oq(String str, com.bytedance.sdk.component.adexpress.fou.dgq.kq kqVar) {
        ktb.kq kqVarRhi;
        JSONArray jSONArrayOq;
        ktb ktbVarYo = this.oq.yo();
        if (ktbVarYo == null || (kqVarRhi = ktbVarYo.rhi()) == null || (jSONArrayOq = kqVarRhi.oq()) == null || jSONArrayOq.length() <= 0) {
            return null;
        }
        return kq(jSONArrayOq, str, kqVar);
    }

    public int kq() {
        for (Integer num : this.kq) {
            if (num.intValue() == 3 || num.intValue() == 2 || num.intValue() == -1) {
                return num.intValue();
            }
        }
        return TextUtils.isEmpty(fou()) ? -1 : 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.rjo = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.syt = false;
        super.onPageStarted(webView, str, bitmap);
        com.bytedance.sdk.component.adexpress.oq.wki wkiVar = this.nn;
        if (wkiVar != null && wkiVar.uml() && this.ubx) {
            this.nn.bob();
            com.bytedance.sdk.component.utils.suf.kq(webView, "javascript:window.SDK_INJECT_DATA=" + this.nn.bob());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.kq("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.adexpress.kq.oq.kq kqVarKq = kq(webView, str);
            kq(jCurrentTimeMillis, System.currentTimeMillis(), str, (kqVarKq == null || kqVarKq.kq() == null) ? 2 : 1);
            if (kqVarKq != null && kqVarKq.oq() != 5) {
                kqVarKq.oq();
                this.kq.add(Integer.valueOf(kqVarKq.oq()));
            }
            if (kqVarKq != null && kqVarKq.kq() != null) {
                return kqVarKq.kq();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.kq("ExpressClient", "shouldInterceptRequest error2", th);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    private String fou() {
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.oq;
        if (umlVar == null) {
            return null;
        }
        if (umlVar.zp() != null) {
            return this.oq.zp().ubx();
        }
        if (this.oq.yo() != null) {
            return "v3";
        }
        return null;
    }

    private com.bytedance.sdk.component.adexpress.kq.oq.kq kq(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.core.model.wcx wcxVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.equals("local://pag_open_icon_id") && !str.equals(com.bytedance.sdk.openadsdk.core.dgq.kq.oq.kq)) {
            com.bytedance.sdk.openadsdk.core.model.uml.kq kqVarZp = this.oq.zp();
            if (kqVarZp != null && !TextUtils.isEmpty(str) && str.equals(kqVarZp.oq())) {
                com.bytedance.sdk.component.adexpress.kq.oq.kq kqVar = new com.bytedance.sdk.component.adexpress.kq.oq.kq();
                kqVar.kq(5);
                WebResourceResponse webResourceResponseCsi = csi(str);
                kqVar.kq(webResourceResponseCsi);
                com.bytedance.sdk.openadsdk.core.csi.kq.kq().kq(webResourceResponseCsi != null);
                return kqVar;
            }
            com.bytedance.sdk.component.adexpress.fou.dgq.kq kqVarKq = com.bytedance.sdk.component.adexpress.fou.dgq.kq(str);
            if (suf.oq(this.oq)) {
                com.bytedance.sdk.component.adexpress.kq.oq.kq kqVarKq2 = kq(str, kqVarKq);
                if (kqVarKq2 != null) {
                    return kqVarKq2;
                }
                com.bytedance.sdk.component.adexpress.kq.oq.kq kqVarOq = oq(str, kqVarKq);
                if (kqVarOq != null) {
                    Log.d("ExpressClient", "interceptTemplate: Hit fetch file cache url=".concat(str));
                    return kqVarOq;
                }
                com.bytedance.sdk.component.adexpress.kq.oq.kq kqVarBob = bob(str, kqVarKq);
                if (kqVarBob != null) {
                    return kqVarBob;
                }
            }
            if (kqVarKq != com.bytedance.sdk.component.adexpress.fou.dgq.kq.IMAGE) {
                for (com.bytedance.sdk.openadsdk.core.model.wcx wcxVar2 : this.oq.kiq()) {
                    if (!TextUtils.isEmpty(wcxVar2.kq()) && !TextUtils.isEmpty(str)) {
                        String strKq = wcxVar2.kq();
                        if (strKq.startsWith(TournamentShareDialogURIBuilder.scheme)) {
                            strKq = strKq.replaceFirst(TournamentShareDialogURIBuilder.scheme, "http");
                        }
                        if ((str.startsWith(TournamentShareDialogURIBuilder.scheme) ? str.replaceFirst(TournamentShareDialogURIBuilder.scheme, "http") : str).equals(strKq)) {
                            wcxVar = wcxVar2;
                            break;
                        }
                    }
                }
            }
            if (kqVarKq != com.bytedance.sdk.component.adexpress.fou.dgq.kq.IMAGE && wcxVar == null) {
                return com.bytedance.sdk.component.adexpress.kq.oq.oq.kq(str, kqVarKq, "", fou());
            }
            com.bytedance.sdk.component.adexpress.kq.oq.kq kqVar2 = new com.bytedance.sdk.component.adexpress.kq.oq.kq();
            kqVar2.kq(5);
            kqVar2.kq(kq(str, com.bytedance.sdk.openadsdk.core.dgq.kq.oq.kq(this.oq, str)));
            return kqVar2;
        }
        com.bytedance.sdk.component.adexpress.kq.oq.kq kqVar3 = new com.bytedance.sdk.component.adexpress.kq.oq.kq();
        kqVar3.kq(5);
        kqVar3.kq(csi());
        return kqVar3;
    }

    private WebResourceResponse csi(String str) {
        InputStream inputStreamKq;
        if (TextUtils.isEmpty(str) || (inputStreamKq = com.bytedance.sdk.openadsdk.core.csi.kq.kq().kq(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse("audio/*", Key.STRING_CHARSET_NAME, inputStreamKq);
        kq(webResourceResponse);
        return webResourceResponse;
    }

    private com.bytedance.sdk.component.adexpress.kq.oq.kq kq(String str, com.bytedance.sdk.component.adexpress.fou.dgq.kq kqVar) {
        ktb.kq kqVarRhi;
        JSONArray jSONArrayKq;
        ktb ktbVarYo = this.oq.yo();
        if (ktbVarYo != null && (kqVarRhi = ktbVarYo.rhi()) != null && (jSONArrayKq = kqVarRhi.kq()) != null && jSONArrayKq.length() > 0) {
            for (int i = 0; i < jSONArrayKq.length(); i++) {
                if (TextUtils.equals(com.bytedance.sdk.openadsdk.core.ubx.fou.kq(jSONArrayKq.optString(i), com.bytedance.sdk.openadsdk.core.settings.ubx.bob().mq()), str) && kqVar == com.bytedance.sdk.component.adexpress.fou.dgq.kq.IMAGE) {
                    com.bytedance.sdk.component.adexpress.kq.oq.kq kqVar2 = new com.bytedance.sdk.component.adexpress.kq.oq.kq();
                    kqVar2.kq(5);
                    kqVar2.kq(kq(str, com.bytedance.sdk.component.utils.csi.kq(str)));
                    return kqVar2;
                }
            }
        }
        return null;
    }

    private com.bytedance.sdk.component.adexpress.kq.oq.kq kq(JSONArray jSONArray, String str, com.bytedance.sdk.component.adexpress.fou.dgq.kq kqVar) {
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                if (TextUtils.equals(com.bytedance.sdk.openadsdk.core.ubx.fou.kq(jSONArray.optString(i), com.bytedance.sdk.openadsdk.core.settings.ubx.bob().mq()), str)) {
                    com.bytedance.sdk.component.adexpress.kq.oq.kq kqVar2 = new com.bytedance.sdk.component.adexpress.kq.oq.kq();
                    kqVar2.kq(5);
                    kqVar2.kq(fou(str, kqVar));
                    return kqVar2;
                }
            }
        }
        return null;
    }

    private WebResourceResponse kq(String str, String str2) {
        WebResourceResponse webResourceResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream inputStreamKq = com.bytedance.sdk.openadsdk.nn.fou.kq(str, str2);
            if (inputStreamKq == null) {
                return null;
            }
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(com.bytedance.sdk.component.adexpress.fou.dgq.kq.IMAGE.kq(), "utf-8", inputStreamKq);
            try {
                kq(webResourceResponse2);
                return webResourceResponse2;
            } catch (Throwable th) {
                th = th;
                webResourceResponse = webResourceResponse2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        com.bytedance.sdk.component.utils.fax.kq("ExpressClient", "get image WebResourceResponse error", th);
        return webResourceResponse;
    }

    private void kq(long j, long j2, String str, int i) {
        com.bytedance.sdk.openadsdk.fou.wki wkiVar = this.rhi;
        if (wkiVar == null || wkiVar.oq() == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.fou.dgq.kq kqVarKq = com.bytedance.sdk.component.adexpress.fou.dgq.kq(str);
        if (kqVarKq == com.bytedance.sdk.component.adexpress.fou.dgq.kq.HTML) {
            this.rhi.oq().kq(str, j, j2, i);
        } else if (kqVarKq == com.bytedance.sdk.component.adexpress.fou.dgq.kq.JS) {
            this.rhi.oq().oq(str, j, j2, i);
        }
    }

    private void kq(WebResourceResponse webResourceResponse) {
        if (webResourceResponse == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("Access-Control-Allow-Origin", "*");
        webResourceResponse.setResponseHeaders(map);
    }
}
