package com.bytedance.sdk.openadsdk.core.ubx.bob;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.oq.suf;
import com.bytedance.sdk.component.adexpress.oq.ubx;
import com.bytedance.sdk.component.dgq.rhi;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.dgq.nze;
import com.bytedance.sdk.openadsdk.core.model.sns;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.core.widget.kq.csi;
import com.bytedance.sdk.openadsdk.utils.gm;
import com.bytedance.sdk.openadsdk.utils.wee;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou implements ubx, bob<rhi> {
    private rhi bob;
    private String csi;
    private boolean dgq = false;
    private wf fou;
    private Context kq;
    private kq nn;
    private uml oq;
    private com.bytedance.sdk.openadsdk.core.ubx.bob.kq rhi;
    private int rjo;
    private final boolean syt;

    public interface kq {
        void rjo();
    }

    public fou(Context context, uml umlVar, boolean z2) {
        this.rjo = 1;
        this.kq = context;
        this.oq = umlVar;
        this.rjo = umlVar.nvp();
        this.syt = z2;
        if (z2) {
            this.csi = sns.oq(this.oq).kq(this.rjo == 1);
        } else {
            this.csi = sns.bob(this.oq).kq(this.rjo == 1);
        }
    }

    private void rjo() {
        this.bob.setBackgroundColor(0);
        this.bob.setBackgroundResource(R.color.transparent);
        this.bob.setVisibility(8);
        kq(this.bob);
        if (this.oq != null) {
            this.bob.setWebViewClient(new csi(this.kq, this.fou, this.oq.dra(), null, false) { // from class: com.bytedance.sdk.openadsdk.core.ubx.bob.fou.2
                @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    if (fou.this.nn != null) {
                        fou.this.nn.rjo();
                    }
                }
            });
        }
        com.bytedance.sdk.component.adexpress.csi.csi.kq().kq(this.bob, this.fou);
        this.bob.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.kq.fou(this.fou));
    }

    private void syt() {
        wf wfVar = new wf(this.kq);
        this.fou = wfVar;
        wfVar.oq(this.bob).kq(this.oq).bob(this.oq.dra()).fou(this.oq.jnr()).csi(this.oq.ci()).kq(com.bytedance.sdk.openadsdk.core.dgq.kq.oq.kq(0.0f, 0.0f, false, this.oq, null, null)).kq(this).kq(this.bob);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.bob.bob
    public void bob() {
        wf wfVar = this.fou;
        if (wfVar != null) {
            wfVar.bob();
        }
        this.fou = null;
        try {
            rhi rhiVar = this.bob;
            if (rhiVar != null) {
                ViewGroup viewGroup = (ViewGroup) rhiVar.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.bob);
                }
                this.bob.mxq();
            }
        } catch (Throwable unused) {
        }
        if (this.nn != null) {
            this.nn = null;
        }
    }

    public wf csi() {
        return this.fou;
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.ubx
    public void kq(suf sufVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.bob.bob
    public void oq() {
        if (TextUtils.isEmpty(this.csi)) {
            this.bob.setVisibility(8);
        } else {
            this.bob.a_(this.csi);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.bob.bob
    /* JADX INFO: renamed from: rhi, reason: merged with bridge method [inline-methods] */
    public rhi fou() {
        return this.bob;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.bob.bob
    public void kq() {
        this.bob = new rhi(this.kq, rhi.bob.EASY_PLAYABLE);
        rjo();
        syt();
        if (this.syt) {
            return;
        }
        wee.kq(this.bob, false, this.oq.uc(), false, new wee.oq() { // from class: com.bytedance.sdk.openadsdk.core.ubx.bob.fou.1
            @Override // com.bytedance.sdk.openadsdk.utils.wee.oq
            public void kq(View view, boolean z2) {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.wee.oq
            public void oq() {
                fou.this.kq(false);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.wee.oq
            public void kq(boolean z2) {
                fou.this.kq(z2);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.wee.oq
            public void kq() {
                fou.this.kq(true);
            }
        }, null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.bob.bob
    public void kq(com.bytedance.sdk.openadsdk.core.ubx.bob.kq kqVar) {
        this.rhi = kqVar;
    }

    private void kq(rhi rhiVar) {
        if (rhiVar == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.kq.bob.kq(this.kq).kq(false).kq(rhiVar.getWebView());
            rhiVar.setVerticalScrollBarEnabled(false);
            rhiVar.setHorizontalScrollBarEnabled(false);
            com.bytedance.sdk.openadsdk.core.widget.kq.bob.kq(rhiVar);
            rhiVar.suf();
            rhiVar.setUserAgentString(gm.kq(rhiVar.getWebView(), BuildConfig.VERSION_CODE));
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
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.bob.bob
    public void kq(nze nzeVar) {
        wf wfVar = this.fou;
        if (wfVar != null) {
            wfVar.kq(nzeVar);
        }
    }

    public void kq(boolean z2) {
        if (z2 == this.dgq) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("visibleState", !z2 ? 1 : 0);
        } catch (Exception e) {
            e.getMessage();
        }
        this.fou.kq("visibleStateChange", jSONObject);
        this.dgq = z2;
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.ubx
    public void kq(View view, int i, com.bytedance.sdk.component.adexpress.bob bobVar) {
        com.bytedance.sdk.openadsdk.core.ubx.bob.kq kqVar = this.rhi;
        if (kqVar != null) {
            kqVar.kq(view, i, bobVar);
        }
    }

    public void kq(kq kqVar) {
        this.nn = kqVar;
    }
}
