package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.resource.drawable.a;
import com.bumptech.glide.load.resource.drawable.b;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.wol;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.bss;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class sns implements com.bytedance.sdk.openadsdk.wki.syt {
    private com.bytedance.sdk.component.dgq.rhi bob;
    private boolean csi;
    private final com.bytedance.sdk.openadsdk.component.reward.kq.kq dgq;
    private ImageView fou;
    private final Activity kq;
    private int nn;
    private final uml oq;
    private com.bytedance.sdk.openadsdk.core.bob.rjo rhi;
    private final AtomicBoolean rjo = new AtomicBoolean(false);
    private volatile boolean syt;

    public sns(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        this.dgq = kqVar;
        this.oq = kqVar.oq;
        this.kq = kqVar.yyl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bob() {
        kq(Integer.MAX_VALUE, (String) null);
    }

    private void fou() {
        this.bob.csi();
        kq(this.bob);
        this.bob.setDisplayZoomControls(false);
        this.bob.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.sns.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (i == 100) {
                    sns.this.bob();
                }
            }
        });
        this.bob.setWebViewClient(new com.bytedance.sdk.component.dgq.rhi.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.sns.4
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                sns.this.bob();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    sns.this.kq(webResourceResponse.getStatusCode(), webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : null);
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (sns.this.kq(str)) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        });
    }

    public void oq() {
        DeviceUtils.AudioInfoReceiver.oq(this);
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.bob;
        if (rhiVar != null) {
            wol.kq(rhiVar.getWebView());
        }
    }

    public void kq() {
        DeviceUtils.AudioInfoReceiver.kq(this);
        this.nn = DeviceUtils.rjo();
        if (this.oq.hw() != null) {
            this.rhi = new com.bytedance.sdk.openadsdk.core.bob.rjo("VAST_END_CARD", this.oq.hw()) { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.sns.1
            };
            com.bytedance.sdk.openadsdk.core.vvw.bob bobVarBob = this.oq.hw().bob();
            if (bobVarBob != null) {
                String strCsi = bobVarBob.csi();
                if (!TextUtils.isEmpty(strCsi)) {
                    this.csi = true;
                    this.fou = (ImageView) this.dgq.nz.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.nn);
                    kq(bobVarBob.oq(), bobVarBob.bob());
                    com.bytedance.sdk.openadsdk.nn.fou.kq(strCsi).kq(bobVarBob.oq()).oq(bobVarBob.bob()).csi(bss.csi(com.bytedance.sdk.openadsdk.core.sns.kq())).fou(bss.bob(com.bytedance.sdk.openadsdk.core.sns.kq())).bob(1).kq(new com.bytedance.sdk.openadsdk.nn.oq(this.oq, strCsi, new kq(this.fou, strCsi, this, this.rjo)));
                    return;
                }
                com.bytedance.sdk.component.dgq.rhi rhiVar = (com.bytedance.sdk.component.dgq.rhi) this.dgq.nz.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.ubx);
                this.bob = rhiVar;
                if (rhiVar == null) {
                    return;
                }
                fou();
                String strFou = bobVarBob.fou();
                if (strFou != null) {
                    this.csi = true;
                    if (strFou.startsWith("http")) {
                        this.bob.a_(strFou);
                        return;
                    }
                    String strKq = com.bytedance.sdk.openadsdk.core.vvw.csi.kq(strFou);
                    String str = TextUtils.isEmpty(strKq) ? strFou : strKq;
                    this.bob.setDefaultTextEncodingName("UTF -8");
                    this.bob.kq(null, str, "text/html", Key.STRING_CHARSET_NAME, null);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.wki.syt
    public void oq(int i) {
        int i2 = this.nn;
        if (i2 == 0 && i > 0) {
            this.oq.hw().kq().dgq(this.dgq.mq.vvw());
        } else if (i2 > 0 && i == 0) {
            this.oq.hw().kq().syt(this.dgq.mq.vvw());
        }
        this.nn = i;
    }

    public static class kq implements com.bytedance.sdk.component.csi.mxq {
        private final WeakReference<sns> bob;
        private final AtomicBoolean fou;
        private final WeakReference<ImageView> kq;
        private final String oq;

        public kq(ImageView imageView, String str, sns snsVar, AtomicBoolean atomicBoolean) {
            this.kq = new WeakReference<>(imageView);
            this.oq = str;
            this.bob = new WeakReference<>(snsVar);
            this.fou = atomicBoolean;
        }

        @Override // com.bytedance.sdk.component.csi.mxq
        public void kq(com.bytedance.sdk.component.csi.ubx ubxVar) {
            sns snsVar;
            ImageView imageView = this.kq.get();
            if (imageView == null || (snsVar = this.bob.get()) == null || ubxVar == null) {
                return;
            }
            Object objOq = ubxVar.oq();
            if (objOq == null) {
                snsVar.kq(-1, this.oq);
                return;
            }
            if (objOq instanceof Bitmap) {
                imageView.setImageBitmap((Bitmap) objOq);
            } else if (objOq instanceof Drawable) {
                if (Build.VERSION.SDK_INT >= 28 && a.a(objOq)) {
                    b.a(objOq).start();
                }
                imageView.setImageDrawable((Drawable) objOq);
            }
            this.fou.set(true);
            snsVar.bob();
        }

        @Override // com.bytedance.sdk.component.csi.mxq
        public void kq(int i, String str, @Nullable Throwable th) {
            sns snsVar;
            ImageView imageView = this.kq.get();
            if (imageView == null || (snsVar = this.bob.get()) == null) {
                return;
            }
            imageView.setVisibility(8);
            snsVar.kq(-2, this.oq);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(final int i, final String str) {
        if (this.syt) {
            return;
        }
        this.syt = true;
        if (i == Integer.MAX_VALUE) {
            uml umlVar = this.oq;
            com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, umlVar.csi(), "load_vast_endcard_success", (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.fou.bob.kq(new com.bytedance.sdk.component.syt.syt("load_vast_endcard_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.sns.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("reason_code", i);
                        jSONObject.put("error_code", i);
                        String str2 = str;
                        if (str2 != null) {
                            jSONObject.put("url", str2);
                        }
                        com.bytedance.sdk.openadsdk.fou.bob.oq(sns.this.oq, sns.this.oq.csi(), "load_vast_endcard_fail", jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    private void kq(com.bytedance.sdk.component.dgq.rhi rhiVar) {
        rhiVar.setVerticalScrollBarEnabled(false);
        rhiVar.setHorizontalScrollBarEnabled(false);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean kq(String str) {
        uml umlVar;
        if (str == null || (umlVar = this.oq) == null || umlVar.hw() == null || this.rhi == null) {
            return false;
        }
        this.oq.hw().rhi(str);
        this.rhi.onClick(this.bob);
        return true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void kq(int i, int i2) {
        if (i == 0 || i2 == 0 || this.fou == null) {
            return;
        }
        int iBob = bss.bob((Context) this.kq);
        int iCsi = bss.csi(this.kq);
        float f = i / i2;
        float f2 = iBob;
        if (f <= f2 / iCsi) {
            iBob = (int) Math.ceil(f2 * f);
        } else {
            iCsi = (int) Math.ceil(f2 / f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.fou.getLayoutParams();
        layoutParams.width = iBob;
        layoutParams.height = iCsi;
        layoutParams.gravity = 17;
        this.fou.setLayoutParams(layoutParams);
        this.fou.setOnClickListener(this.rhi);
        this.fou.setOnTouchListener(this.rhi);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean kq(nze nzeVar) {
        com.bytedance.sdk.openadsdk.core.vvw.bob bobVarBob;
        if (!this.csi) {
            return false;
        }
        if (this.fou != null && this.rjo.get()) {
            this.fou.setVisibility(0);
        } else {
            com.bytedance.sdk.component.dgq.rhi rhiVar = this.bob;
            if (rhiVar != null) {
                rhiVar.setVisibility(0);
                if (this.bob.getWebView() != null) {
                    this.bob.getWebView().setOnTouchListener(this.rhi);
                }
            }
        }
        uml umlVar = this.oq;
        if (umlVar == null || umlVar.hw() == null || (bobVarBob = this.oq.hw().bob()) == null) {
            return true;
        }
        bobVarBob.oq(nzeVar != null ? nzeVar.vvw() : -1L);
        return true;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.bob.csi csiVar) {
        com.bytedance.sdk.openadsdk.core.bob.rjo rjoVar = this.rhi;
        if (rjoVar != null) {
            rjoVar.kq(csiVar);
        }
    }
}
