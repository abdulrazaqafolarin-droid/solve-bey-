package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class gm {
    public static void kq(Uri uri, com.bytedance.sdk.openadsdk.core.wf wfVar) {
        if (wfVar == null || !wfVar.kq(uri)) {
            return;
        }
        try {
            wfVar.oq(uri);
        } catch (Exception e) {
            e.toString();
        }
    }

    public static String kq(WebView webView, int i) {
        if (webView == null) {
            return "";
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(userAgentString)) {
            return "";
        }
        return userAgentString + " open_news open_news_u_s/" + i;
    }
}
