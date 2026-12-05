package com.bytedance.sdk.openadsdk.core.widget.kq;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.fou.wki;
import com.bytedance.sdk.openadsdk.utils.gm;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends WebChromeClient {
    private static final String kq = WebChromeClient.class.getSimpleName();
    private wki bob;
    private com.bytedance.sdk.openadsdk.common.csi fou;
    private final wf oq;

    public fou(wf wfVar) {
        this.oq = wfVar;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i, String str2) {
        if (!TextUtils.isEmpty(str)) {
            kq(str);
        }
        super.onConsoleMessage(str, i, str2);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        wki wkiVar = this.bob;
        if (wkiVar != null) {
            wkiVar.kq(webView, i);
        }
        com.bytedance.sdk.openadsdk.common.csi csiVar = this.fou;
        if (csiVar != null) {
            csiVar.kq(webView, i);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
    }

    private boolean kq(@NonNull final String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (str.regionMatches(true, 0, "bytedance:", 0, 10)) {
                suf.bob().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.kq.fou.1
                    @Override // java.lang.Runnable
                    public void run() {
                        gm.kq(Uri.parse(str), fou.this.oq);
                    }
                });
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public fou(wf wfVar, wki wkiVar, com.bytedance.sdk.openadsdk.common.csi csiVar) {
        this(wfVar, wkiVar);
        this.fou = csiVar;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage == null || TextUtils.isEmpty(consoleMessage.message()) || !kq(consoleMessage.message())) {
            return super.onConsoleMessage(consoleMessage);
        }
        return true;
    }

    public fou(wf wfVar, wki wkiVar) {
        this.oq = wfVar;
        this.bob = wkiVar;
    }
}
