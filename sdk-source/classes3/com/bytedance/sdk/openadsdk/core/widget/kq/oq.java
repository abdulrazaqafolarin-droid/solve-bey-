package com.bytedance.sdk.openadsdk.core.widget.kq;

import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.utils.gm;
import com.facebook.appevents.AppEventsConstants;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq implements kq {
    private final AtomicInteger bob;
    private final boolean csi;
    private final MessageQueue fou;
    wf kq;
    private com.bytedance.sdk.component.dgq.rhi oq;

    public oq(int i, boolean z2, MessageQueue messageQueue) {
        this.bob = new AtomicInteger(i);
        this.csi = z2;
        this.fou = messageQueue;
    }

    private void kq(com.bytedance.sdk.component.dgq.rhi rhiVar) {
        if (rhiVar == null || rhiVar.getWebView() == null) {
            return;
        }
        try {
            bob.kq(sns.kq()).kq(false).kq(rhiVar.getWebView());
            rhiVar.setVerticalScrollBarEnabled(false);
            rhiVar.setHorizontalScrollBarEnabled(false);
            bob.kq(rhiVar);
            rhiVar.suf();
            rhiVar.setUserAgentString(gm.kq(rhiVar.getWebView(), BuildConfig.VERSION_CODE));
            rhiVar.setMixedContentMode(0);
            rhiVar.setJavaScriptEnabled(true);
            rhiVar.setJavaScriptCanOpenWindowsAutomatically(true);
            rhiVar.setDomStorageEnabled(true);
            rhiVar.setDatabaseEnabled(true);
            rhiVar.setCacheMode(-1);
            rhiVar.setAllowFileAccess(false);
            rhiVar.setSupportZoom(true);
            rhiVar.setBuiltInZoomControls(true);
            rhiVar.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            rhiVar.setUseWideViewPort(true);
        } catch (Throwable th) {
            fax.bob("WebViewPool", th.toString());
        }
    }

    public void oq() {
        if (this.bob.get() <= 0) {
            return;
        }
        Objects.toString(this.bob);
        String strFou = com.bytedance.sdk.component.adexpress.kq.oq.oq.fou(null);
        if (this.csi) {
            String strFou2 = com.bytedance.sdk.component.adexpress.kq.oq.oq.fou("v3");
            if (strFou != null && strFou.equals(strFou2)) {
                return;
            } else {
                strFou = strFou2;
            }
        }
        if (TextUtils.isEmpty(strFou)) {
            return;
        }
        try {
            com.bytedance.sdk.component.dgq.rhi rhiVar = new com.bytedance.sdk.component.dgq.rhi(new MutableContextWrapper(sns.kq()), this.csi ? com.bytedance.sdk.component.dgq.rhi.bob.ADS_V3 : com.bytedance.sdk.component.dgq.rhi.bob.ADS);
            this.oq = rhiVar;
            if (rhiVar.getWebView() == null) {
                return;
            }
            this.oq.setWebViewClient(new WebViewClient() { // from class: com.bytedance.sdk.openadsdk.core.widget.kq.oq.1
                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    return true;
                }
            });
            kq(this.oq);
            Uri uriBuild = Uri.parse(strFou).buildUpon().appendQueryParameter("isPreLoad", AppEventsConstants.EVENT_PARAM_VALUE_YES).build();
            wf wfVar = new wf(this.oq.getContext());
            this.kq = wfVar;
            wfVar.oq(this.oq).kq(this).kq(this.oq);
            com.bytedance.sdk.component.adexpress.csi.csi.kq().kq(this.oq, this.kq);
            this.oq.a_(uriBuild.toString());
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.kq.kq
    public void kq() {
        MessageQueue messageQueue;
        if (this.csi) {
            com.bytedance.sdk.component.adexpress.csi.csi.kq().oq(this.oq);
        } else {
            com.bytedance.sdk.component.adexpress.csi.csi.kq().bob(this.oq);
        }
        try {
            this.bob.get();
            this.bob.decrementAndGet();
            if (this.bob.get() <= 0 || (messageQueue = this.fou) == null) {
                return;
            }
            messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.widget.kq.oq.2
                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    new oq(oq.this.bob.get(), oq.this.csi, oq.this.fou).oq();
                    return false;
                }
            });
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
