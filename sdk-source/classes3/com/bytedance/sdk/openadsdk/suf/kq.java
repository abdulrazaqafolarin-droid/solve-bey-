package com.bytedance.sdk.openadsdk.suf;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.blankj.utilcode.constant.TimeConstants;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.dgq.rhi;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.gm;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.nze;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.core.widget.kq.bob;
import com.bytedance.sdk.openadsdk.core.widget.kq.csi;
import com.bytedance.sdk.openadsdk.core.widget.kq.fou;
import com.bytedance.sdk.openadsdk.fou.wki;
import com.bytedance.sdk.openadsdk.rjo.oq;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.jhe;
import com.bytedance.sdk.openadsdk.utils.nz;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private static int bob = 2;
    private static long fou = 3600000;
    private static volatile kq kq;
    private LinkedHashMap<Integer, SoftReference<rhi>> csi;
    private final Handler oq;

    public kq() {
        bob = com.bytedance.sdk.openadsdk.jhe.kq.kq("pre_render_count", 2);
        long jKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("pre_render_duration", TimeConstants.HOUR);
        fou = jKq;
        if (bob <= 0) {
            bob = 2;
        }
        if (jKq <= 0) {
            fou = 3600000L;
        }
        this.csi = new LinkedHashMap<>();
        this.oq = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.suf.kq.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(@NonNull Message message) {
                SoftReference softReference;
                int i = message.what;
                if (kq.this.csi == null || (softReference = (SoftReference) kq.this.csi.get(Integer.valueOf(i))) == null) {
                    return false;
                }
                rhi rhiVar = (rhi) softReference.get();
                kq.this.kq(i, 2, new uml(), rhiVar == null ? "" : rhiVar.getTag());
                return false;
            }
        });
    }

    public static boolean bob(uml umlVar) {
        return fax.syt(umlVar) || fax.oq(umlVar) || fax.bob(umlVar);
    }

    public rhi oq(uml umlVar) {
        if (umlVar == null || TextUtils.isEmpty(umlVar.ze())) {
            return null;
        }
        String strZe = umlVar.ze();
        if (TextUtils.isEmpty(strZe)) {
            return null;
        }
        int iHashCode = strZe.hashCode();
        SoftReference<rhi> softReference = this.csi.get(Integer.valueOf(iHashCode));
        if (softReference == null || softReference.get() == null) {
            return null;
        }
        rhi rhiVar = softReference.get();
        kq(umlVar, rhiVar.getTag(), Double.valueOf((System.currentTimeMillis() / 1000) - umlVar.lku()).floatValue(), "web_use_pre_render");
        kq(iHashCode, 3, umlVar, rhiVar.getTag());
        return rhiVar;
    }

    public static kq kq() {
        if (kq == null) {
            synchronized (kq.class) {
                try {
                    if (kq == null) {
                        kq = new kq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kq;
    }

    public void kq(final uml umlVar) {
        final String str;
        if (umlVar == null || !bob(umlVar)) {
            return;
        }
        gm gmVarEbt = umlVar.ebt();
        if (gmVarEbt == null) {
            gmVarEbt = new gm();
        }
        umlVar.vsm();
        if (umlVar.vsm()) {
            String strZe = umlVar.ze();
            if (TextUtils.isEmpty(strZe)) {
                return;
            }
            final int iHashCode = strZe.hashCode();
            if (fax.oq(umlVar)) {
                str = "landingpage_split_screen";
            } else if (fax.fou(umlVar)) {
                str = "landingpage_direct";
            } else if (fax.bob(umlVar)) {
                str = "landingpage_split_ceiling";
            } else {
                str = "";
            }
            LinkedHashMap<Integer, SoftReference<rhi>> linkedHashMap = this.csi;
            if (linkedHashMap == null || !linkedHashMap.containsKey(Integer.valueOf(iHashCode))) {
                HashMap map = new HashMap();
                map.put(umlVar.ugp(), umlVar);
                if (gmVarEbt.oq() == 2) {
                    oq.kq().kq((Map<String, uml>) map, new oq.kq() { // from class: com.bytedance.sdk.openadsdk.suf.kq.2
                        @Override // com.bytedance.sdk.openadsdk.rjo.oq.kq
                        public void kq() {
                            kq.this.kq(iHashCode, umlVar, str, true);
                        }
                    }, true);
                    return;
                }
                if (gmVarEbt.oq() == 1) {
                    oq.kq().kq((Map<String, uml>) map, (oq.kq) null, true);
                    kq(iHashCode, umlVar, str, true);
                } else if (gmVarEbt.oq() == 0) {
                    kq(iHashCode, umlVar, str, false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(final int i, final uml umlVar, final String str, final boolean z2) {
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.suf.kq.3
            private csi kq(@NonNull final rhi rhiVar, wki wkiVar) {
                csi csiVar = new csi(sns.kq(), null, umlVar.dra(), wkiVar, true) { // from class: com.bytedance.sdk.openadsdk.suf.kq.3.3
                    @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                    public void onPageFinished(WebView webView, String str2) {
                        rhi rhiVar2 = rhiVar;
                        if (rhiVar2 != null) {
                            rhiVar2.setPreFinish(true);
                        }
                        super.onPageFinished(webView, str2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                    public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                        rhi rhiVar2 = rhiVar;
                        if (rhiVar2 != null) {
                            rhiVar2.setPreStart(true);
                        }
                        super.onPageStarted(webView, str2, bitmap);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                    public void onReceivedError(WebView webView, int i2, String str2, String str3) {
                        String strFou = csi.fou(str3);
                        boolean z3 = false;
                        boolean z4 = strFou != null && strFou.startsWith("image");
                        if (strFou != null && strFou.startsWith("mp4")) {
                            z3 = true;
                        }
                        if (!z4 && !z3 && !rhiVar.bob()) {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            kq.this.kq(i, 4, umlVar, str);
                        }
                        super.onReceivedError(webView, i2, str2, str3);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                        if (sslErrorHandler != null) {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            kq.this.kq(i, 4, umlVar, str);
                        }
                        super.onReceivedSslError(webView, sslErrorHandler, sslError);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                        try {
                            if (!z2) {
                                return super.shouldInterceptRequest(webView, str2);
                            }
                            rhi rhiVar2 = rhiVar;
                            if (rhiVar2 != null) {
                                rhiVar2.kq++;
                            }
                            WebResourceResponseModel webResourceResponseModelKq = oq.kq().kq(oq.kq().oq(), umlVar.ugp(), str2);
                            if (webResourceResponseModelKq != null && webResourceResponseModelKq.getWebResourceResponse() != null) {
                                rhi rhiVar3 = rhiVar;
                                if (rhiVar3 != null) {
                                    rhiVar3.oq++;
                                }
                                return webResourceResponseModelKq.getWebResourceResponse();
                            }
                            if (rhiVar != null && webResourceResponseModelKq != null && webResourceResponseModelKq.getMsg() == 2) {
                                rhiVar.bob++;
                            }
                            return super.shouldInterceptRequest(webView, str2);
                        } catch (Throwable unused) {
                            return super.shouldInterceptRequest(webView, str2);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView, String str2) {
                        return super.shouldOverrideUrlLoading(webView, str2);
                    }
                };
                csiVar.kq(umlVar);
                csiVar.kq(str);
                return csiVar;
            }

            /* JADX WARN: Code duplicated, block: B:31:0x00d3  */
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.utils.kq kqVarCsi;
                Activity activityOq;
                if (kq.this.csi != null && kq.this.csi.size() >= kq.bob) {
                    Map.Entry entry = (Map.Entry) kq.this.csi.entrySet().iterator().next();
                    SoftReference softReference = (SoftReference) entry.getValue();
                    if (softReference != null) {
                        rhi rhiVar = (rhi) softReference.get();
                        kq.this.kq(((Integer) entry.getKey()).intValue(), 1, umlVar, rhiVar == null ? "" : rhiVar.getTag());
                    }
                }
                if (kq.this.oq != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i;
                    kq.this.oq.sendMessageDelayed(messageObtain, kq.fou);
                }
                SoftReference softReference2 = new SoftReference(new rhi(sns.kq(), false, rhi.bob.LANDING_PAGE_PRE_RENDER));
                final rhi rhiVar2 = (rhi) softReference2.get();
                if (rhiVar2 == null) {
                    return;
                }
                wf wfVar = null;
                rhiVar2.setLayerType(2, null);
                bss.kq((View) rhiVar2, 4);
                rhiVar2.setTag(str);
                rhiVar2.setLandingPage(true);
                gm gmVarEbt = umlVar.ebt();
                int iKq = gmVarEbt != null ? gmVarEbt.kq() : 3;
                if (iKq == 2) {
                    int iBob = bss.bob(sns.kq());
                    int iCsi = bss.csi(sns.kq());
                    int iNvp = umlVar.nvp();
                    if (iNvp == 1) {
                        if (iBob >= iCsi) {
                            rhiVar2.layout(0, 0, iCsi, iBob);
                        } else {
                            rhiVar2.layout(0, 0, iBob, iCsi);
                        }
                    } else if (iNvp == 2) {
                        if (iBob < iCsi) {
                            rhiVar2.layout(0, 0, iCsi, iBob);
                        } else {
                            rhiVar2.layout(0, 0, iBob, iCsi);
                        }
                    }
                } else if (iKq == 1 && (kqVarCsi = nze.kq().csi()) != null && (activityOq = kqVarCsi.oq()) != null) {
                    final int iHashCode = activityOq.hashCode();
                    kqVarCsi.kq(new com.bytedance.sdk.component.adexpress.kq() { // from class: com.bytedance.sdk.openadsdk.suf.kq.3.1
                        @Override // com.bytedance.sdk.component.adexpress.kq
                        public void kq(Activity activity) {
                            int i2 = iHashCode;
                            if (i2 == 0 || activity == null || i2 != activity.hashCode() || rhiVar2.bob()) {
                                return;
                            }
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            kq.this.kq(i, 5, umlVar, str);
                        }
                    });
                    FrameLayout frameLayout = (FrameLayout) activityOq.findViewById(R.id.content);
                    if (frameLayout != null) {
                        frameLayout.addView(rhiVar2);
                    }
                }
                int iKq2 = oq.kq().kq(oq.kq().oq(), umlVar.ugp());
                wki wkiVar = new wki(umlVar, rhiVar2.getWebView());
                wkiVar.kq(iKq2 > 0 ? 2 : 0);
                wkiVar.kq(true);
                wkiVar.oq(true);
                rhiVar2.setWebViewClient(kq(rhiVar2, wkiVar));
                rhiVar2.setWebChromeClient(new fou(wfVar, wkiVar) { // from class: com.bytedance.sdk.openadsdk.suf.kq.3.2
                    @Override // com.bytedance.sdk.openadsdk.core.widget.kq.fou, android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i2) {
                        super.onProgressChanged(webView, i2);
                        if (i2 == 100) {
                            rhiVar2.setPreProgressHundred(true);
                        }
                    }
                });
                kq.this.kq(rhiVar2, umlVar.ze());
                kq.kq(umlVar, str, Double.valueOf((System.currentTimeMillis() / 1000) - umlVar.lku()).floatValue(), "web_start_pre_render");
                if (kq.this.csi != null) {
                    kq.this.csi.put(Integer.valueOf(i), softReference2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(int i, int i2, uml umlVar, String str) {
        LinkedHashMap<Integer, SoftReference<rhi>> linkedHashMap = this.csi;
        if (linkedHashMap != null && linkedHashMap.containsKey(Integer.valueOf(i))) {
            this.csi.remove(Integer.valueOf(i));
        }
        Handler handler = this.oq;
        if (handler != null) {
            handler.removeMessages(i);
        }
        kq(umlVar, str, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(rhi rhiVar, String str) {
        if (rhiVar == null) {
            return;
        }
        bob.kq(sns.kq()).kq(false).oq(false).kq(rhiVar.getWebView());
        rhiVar.setMixedContentMode(0);
        jhe.kq(rhiVar, str);
    }

    public static void kq(uml umlVar, String str, final float f, String str2) {
        com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), umlVar, str, str2, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.suf.kq.4
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", f);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void kq(uml umlVar, final String str, final int i) {
        com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), umlVar, str, "web_delete_pre_render", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.suf.kq.5
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("reason", i);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }
}
