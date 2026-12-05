package com.bytedance.sdk.openadsdk.fou;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq {
    private final boolean csi;
    private final uml kq;
    private long nn;
    private int rhi;
    private int rjo;
    private final WebView syt;
    private String dgq = "landingpage";
    private final Map<Integer, Long> oq = new HashMap();
    private final List<Integer> bob = new ArrayList();
    private final Map<Integer, String> fou = new HashMap();

    public dgq(uml umlVar, WebView webView, boolean z2) {
        this.kq = umlVar;
        this.syt = webView;
        this.csi = z2;
    }

    public void bob(String str) {
        this.dgq = str;
    }

    public void kq(String str, int i) {
        if (this.csi) {
            i++;
        }
        if (kq(true)) {
            bob.kq(this.kq, this.dgq, this.rhi, str, i);
            this.fou.put(Integer.valueOf(this.rhi), str);
            this.nn = SystemClock.elapsedRealtime();
        }
    }

    public void oq(String str) {
        String str2 = this.fou.get(Integer.valueOf(this.rhi));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        String str3 = str2;
        int i = this.rhi;
        if (i > 0) {
            bob.kq(this.kq, this.dgq, i, str3, str, 1);
        }
    }

    private void oq(boolean z2) {
        try {
            WebBackForwardList webBackForwardListCopyBackForwardList = this.syt.copyBackForwardList();
            if (webBackForwardListCopyBackForwardList != null) {
                if (z2) {
                    int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
                    this.rhi = currentIndex + 1;
                    if (this.csi) {
                        this.rhi = currentIndex + 2;
                        return;
                    }
                    return;
                }
                int currentIndex2 = webBackForwardListCopyBackForwardList.getCurrentIndex();
                this.rjo = currentIndex2 + 1;
                if (this.csi) {
                    this.rjo = currentIndex2 + 2;
                }
            }
        } catch (Throwable th) {
            fax.bob("ArbitrageLandingLog", th.toString());
        }
    }

    public void kq(String str) {
        if (kq(false)) {
            bob.kq(this.kq, this.dgq, this.rhi, str, SystemClock.elapsedRealtime() - this.nn);
        }
    }

    public void kq(WebView webView, String str) {
        uml umlVar = this.kq;
        if (umlVar == null || !com.bytedance.sdk.component.dgq.oq.kq(umlVar.ou().bob(), str)) {
            return;
        }
        String str2 = this.fou.get(Integer.valueOf(this.rhi));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        bob.kq(this.kq, this.dgq, this.rhi, str2, str, 2);
    }

    private boolean kq(boolean z2) {
        int i = z2 ? this.rhi : this.rjo;
        oq(z2);
        int i2 = z2 ? this.rhi : this.rjo;
        return i2 > 0 && i2 != i;
    }
}
