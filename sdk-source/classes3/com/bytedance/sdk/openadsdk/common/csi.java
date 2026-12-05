package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.nz;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi implements rs.kq {
    private WebView bob;
    private fou csi;
    private int dgq;
    private String fax;
    private final com.bytedance.sdk.component.dgq.rhi fou;
    private int gm;
    private final uml kq;
    private boolean mxq;
    private long nn;
    private long nze;
    private final boolean oq;
    private boolean suf;
    private float syt;
    private int wki;
    private String rhi = "landingpage";
    private final Handler rjo = new rs(com.bytedance.sdk.openadsdk.core.suf.oq().getLooper(), this);
    private final AtomicBoolean ubx = new AtomicBoolean(false);
    private Pattern vvw = null;
    private long wcx = -1;
    private final List<Integer> sns = new ArrayList();

    public csi(uml umlVar, com.bytedance.sdk.component.dgq.rhi rhiVar, String str, boolean z2) {
        this.kq = umlVar;
        this.fou = rhiVar;
        this.oq = z2;
        oq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void csi() {
        this.suf = false;
        if (this.ubx.getAndSet(true)) {
            return;
        }
        this.nn = SystemClock.elapsedRealtime();
        this.nze = System.currentTimeMillis();
        syt();
        if (this.csi == null) {
            return;
        }
        WebView webView = this.bob;
        if (webView != null) {
            this.fax = webView.getUrl();
        }
        this.csi.setVisibility(0);
        this.csi.kq(this.kq);
        this.csi.kq();
        this.csi.setAlpha(this.syt);
        this.csi.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.common.csi.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        fou();
        bob();
    }

    private void fou() {
        Handler handler = this.rjo;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    private void oq() {
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.fou;
        if (rhiVar != null) {
            this.bob = rhiVar.getWebView();
            View arbitrageLoadingView = this.fou.getArbitrageLoadingView();
            if (arbitrageLoadingView instanceof fou) {
                this.csi = (fou) arbitrageLoadingView;
            }
        }
        this.dgq = com.bytedance.sdk.openadsdk.core.settings.ubx.bob().ebt();
        this.syt = com.bytedance.sdk.openadsdk.core.settings.ubx.bob().ibd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean rhi() {
        return rjo() > 0 && !this.ubx.get();
    }

    private int rjo() {
        try {
            return this.bob.copyBackForwardList().getCurrentIndex() + 1;
        } catch (Throwable unused) {
            return 0;
        }
    }

    private void syt() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loading_show_interval", SystemClock.elapsedRealtime() - this.wcx);
            jSONObject.put("loading_show_timestamp", this.nze);
            WebView webView = this.bob;
            jSONObject.put("arbi_current_url", webView != null ? webView.getUrl() : "");
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.fou.bob.kq(this.kq, this.rhi, jSONObject);
    }

    public void bob(WebView webView, String str, boolean z2) {
        this.sns.clear();
        this.mxq = z2;
        if (z2) {
            this.suf = true;
        }
        this.gm = rjo();
    }

    public void kq(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.rhi = str;
    }

    public void kq(WebView webView, String str, boolean z2) {
        if (z2 && rhi()) {
            kq();
        }
    }

    private void bob() {
        Handler handler = this.rjo;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(1, this.dgq);
        }
    }

    public void kq(WebView webView, String str) {
        uml umlVar = this.kq;
        if (umlVar == null || !com.bytedance.sdk.component.dgq.oq.kq(umlVar.ou().bob(), str)) {
            return;
        }
        this.wki++;
        com.bytedance.sdk.component.utils.dgq.oq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.csi.1
            @Override // java.lang.Runnable
            public void run() {
                if (csi.this.rhi()) {
                    csi.this.kq();
                }
            }
        });
    }

    public void oq(WebView webView, String str, boolean z2) {
        if (!z2 || this.csi == null) {
            return;
        }
        kq(1);
    }

    public void kq(WebView webView, int i) {
        fou fouVar = this.csi;
        if (fouVar != null) {
            fouVar.kq(i);
        }
        if (this.mxq) {
            if (kq(i, 30)) {
                kq(30, webView);
            }
            if (kq(i, 50)) {
                kq(50, webView);
            }
            if (kq(i, 70)) {
                kq(70, webView);
            }
        }
        if (this.csi == null || i != 100) {
            return;
        }
        kq(1);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void kq() {
        if (nz.rhi()) {
            csi();
        } else {
            com.bytedance.sdk.component.utils.dgq.oq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.csi.2
                @Override // java.lang.Runnable
                public void run() {
                    csi.this.csi();
                }
            });
        }
    }

    private void kq(final int i) {
        WebView webView = this.bob;
        if (webView != null && i == 1) {
            String url = webView.getUrl();
            if (TextUtils.isEmpty(url) || url.equals(this.fax)) {
                return;
            }
        }
        com.bytedance.sdk.component.utils.dgq.oq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.csi.4
            @Override // java.lang.Runnable
            public void run() {
                if (csi.this.csi != null) {
                    csi.this.ubx.set(false);
                    csi.this.csi.kq(csi.this.kq, csi.this.rhi, i, csi.this.fax, csi.this.nn, csi.this.suf, csi.this.wki, csi.this.nze);
                    csi.this.wki = 0;
                }
            }
        });
        fou();
    }

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
        if (message.what == 1) {
            kq(0);
        }
    }

    public void kq(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.wcx = SystemClock.elapsedRealtime();
        }
    }

    private boolean kq(int i, int i2) {
        if (i < i2 || this.sns.contains(Integer.valueOf(i2)) || this.gm < 2) {
            return false;
        }
        this.sns.add(Integer.valueOf(i2));
        return true;
    }

    private void kq(int i, WebView webView) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_progress", i);
            jSONObject.put("progress_timestamp", System.currentTimeMillis());
            jSONObject.put("arbi_current_url", webView.getUrl());
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.fou.bob.oq(this.kq, this.rhi, jSONObject);
    }
}
