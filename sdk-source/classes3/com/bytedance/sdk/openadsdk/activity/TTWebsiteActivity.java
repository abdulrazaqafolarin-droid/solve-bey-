package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.ha;
import com.bytedance.sdk.component.utils.wcx;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.gm;
import com.bytedance.sdk.openadsdk.common.wki;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.rs;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.mxq;
import com.bytedance.sdk.openadsdk.utils.ubx;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTWebsiteActivity extends TTBaseActivity {
    private gm bob;
    private com.bytedance.sdk.component.dgq.rhi fou;
    public wki kq;
    private ImageView mxq;
    private ImageView nze;
    private HashMap<String, String> rhi;
    private com.bytedance.sdk.openadsdk.core.widget.kq.rhi.kq rjo;
    private ImageView sns;
    private float suf;
    private String syt;
    private int ubx;
    private int vvw;
    private ILoader wki;
    private String oq = null;
    private boolean csi = false;

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        String strRs;
        String strBob;
        String strFou;
        uml umlVar;
        String str;
        super.onCreate(bundle);
        sns.oq(getApplicationContext());
        if (!suf.csi()) {
            finish();
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            String stringExtra = getIntent().getStringExtra("_extra_meta");
            strRs = getIntent().getStringExtra("_extra_glo_d");
            strBob = getIntent().getStringExtra("_privacy_url");
            strFou = getIntent().getStringExtra("_privacy_title");
            str = stringExtra;
            umlVar = null;
        } else {
            uml umlVarKq = rs.kq().kq(rs.kq(getIntent()));
            if (umlVarKq == null) {
                finish();
                return;
            }
            strRs = umlVarKq.rs();
            strBob = umlVarKq.bvt().bob();
            strFou = umlVarKq.bvt().fou();
            umlVar = umlVarKq;
            str = null;
        }
        String str2 = strRs;
        String str3 = strBob;
        String str4 = strFou;
        if (TextUtils.isEmpty(str3)) {
            finish();
            return;
        }
        boolean zFgm = sns.fou().fgm();
        this.csi = zFgm;
        if (umlVar == null || !zFgm) {
            kq(umlVar, str, str2, str3, str4);
        } else {
            oq(umlVar, str, str2, str3, str4);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.fou;
        if (rhiVar != null) {
            ha.kq(rhiVar);
        }
        super.onDestroy();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void oq(final uml umlVar, final String str, String str2, String str3, String str4) {
        com.bytedance.sdk.component.dgq.rhi rhiVar;
        if (umlVar != null) {
            this.syt = umlVar.ugp();
        }
        if (!TextUtils.isEmpty(this.syt)) {
            this.wki = com.bytedance.sdk.openadsdk.rjo.oq.kq().oq();
            int iKq = com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(this.wki, this.syt);
            this.ubx = iKq;
            this.vvw = iKq > 0 ? 2 : 0;
        }
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(this);
        if (Build.VERSION.SDK_INT >= 35) {
            csiVar.setFitsSystemWindows(true);
        }
        csiVar.setBackgroundColor(-1);
        csiVar.setId(520093726);
        csiVar.setOrientation(1);
        csiVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        try {
            setContentView(csiVar);
            wki wkiVar = new wki(this, umlVar, "tag", true);
            this.kq = wkiVar;
            View viewFou = wkiVar.fou();
            this.kq.kq();
            viewFou.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            viewFou.setVisibility(0);
            csiVar.addView(viewFou);
            final TextView textView = (TextView) viewFou.findViewById(mxq.kq);
            viewFou.findViewById(mxq.oq);
            final com.bytedance.sdk.openadsdk.core.rhi.rhi rhiVar2 = (com.bytedance.sdk.openadsdk.core.rhi.rhi) findViewById(520093743);
            if (rhiVar2 != null) {
                rhiVar2.setProgress(0);
                rhiVar2.setMax(100);
            }
            ImageView imageView = (ImageView) findViewById(mxq.noa);
            this.nze = imageView;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.9
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (TTWebsiteActivity.this.fou != null) {
                            if (TTWebsiteActivity.this.rjo != null) {
                                TTWebsiteActivity.this.rjo.kq();
                            }
                            if (TTWebsiteActivity.this.fou.dgq()) {
                                TTWebsiteActivity.this.fou.nn();
                            } else {
                                TTWebsiteActivity.this.finish();
                            }
                        }
                    }
                });
            }
            ImageView imageView2 = (ImageView) findViewById(mxq.rao);
            this.mxq = imageView2;
            if (imageView2 != null) {
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.kq(view);
                    }
                });
            }
            ImageView imageView3 = (ImageView) viewFou.findViewById(520093740);
            this.sns = imageView3;
            if (imageView3 != null) {
                imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.kq(rhiVar2, str, umlVar, view);
                    }
                });
            }
            try {
                com.bytedance.sdk.component.dgq.rhi rhiVarBob = this.kq.bob();
                this.fou = rhiVarBob;
                this.rjo = new com.bytedance.sdk.openadsdk.core.widget.kq.rhi(rhiVarBob.getWebView(), umlVar, this, false).bob();
                this.kq.kq(true);
                if (this.fou.getParent() instanceof ViewGroup) {
                    ((ViewGroup) this.fou.getParent()).removeView(this.fou);
                }
                csiVar.addView(this.fou, new ViewGroup.LayoutParams(-1, -1));
                this.oq = str3;
                if (!TextUtils.isEmpty(str2)) {
                    String strEncode = URLEncoder.encode(str2);
                    if (this.oq.contains("?")) {
                        this.oq += "&gdid_encrypted=" + strEncode;
                    } else {
                        this.oq += "?gdid_encrypted=" + strEncode;
                    }
                }
                if (this.oq == null || (rhiVar = this.fou) == null) {
                    finish();
                    return;
                }
                WebView webView = rhiVar.getWebView();
                if (webView != null) {
                    WebSettings settings = webView.getSettings();
                    settings.setMixedContentMode(0);
                    try {
                        settings.setJavaScriptEnabled(true);
                        settings.setDomStorageEnabled(true);
                        settings.setSavePassword(false);
                        settings.setAllowFileAccess(false);
                    } catch (Throwable unused) {
                    }
                }
                HashMap<String, String> map = new HashMap<>();
                map.put("Referer", TTAdConstant.REQUEST_HEAD_REFERER);
                this.rhi = map;
                try {
                    this.fou.kq(this.oq, map);
                } catch (Throwable unused2) {
                    this.fou.a_(this.oq);
                }
                this.fou.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.11
                    @Override // android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView2, int i) {
                        super.onProgressChanged(webView2, i);
                        if (rhiVar2 == null || TTWebsiteActivity.this.isFinishing()) {
                            return;
                        }
                        if (i == 100) {
                            rhiVar2.setVisibility(8);
                            webView2.canGoBack();
                        } else {
                            rhiVar2.setVisibility(0);
                            rhiVar2.setProgress(i);
                        }
                    }

                    @Override // android.webkit.WebChromeClient
                    public void onReceivedTitle(WebView webView2, String str5) {
                        TextView textView2;
                        if (TextUtils.isEmpty(str5) || (textView2 = textView) == null) {
                            return;
                        }
                        textView2.setText(str5);
                        TTWebsiteActivity.this.kq.oq(webView2.getUrl());
                    }
                });
                this.fou.setWebViewClient(new com.bytedance.sdk.component.dgq.rhi.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.2
                    @Override // android.webkit.WebViewClient
                    public void onPageFinished(WebView webView2, String str5) {
                        TTWebsiteActivity tTWebsiteActivity;
                        wki wkiVar2;
                        super.onPageFinished(webView2, str5);
                        if (!TTWebsiteActivity.this.csi || (wkiVar2 = (tTWebsiteActivity = TTWebsiteActivity.this).kq) == null) {
                            return;
                        }
                        wkiVar2.kq(webView2, tTWebsiteActivity.rjo);
                    }

                    @Override // android.webkit.WebViewClient
                    @RequiresApi(api = 23)
                    public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                        super.onReceivedError(webView2, webResourceRequest, webResourceError);
                        webResourceError.getErrorCode();
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                        super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                        Objects.toString(webResourceResponse);
                    }

                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView2, String str5) {
                        try {
                            Uri uri = Uri.parse(str5);
                            if (!wcx.kq(str5)) {
                                try {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setData(uri);
                                    intent.addFlags(268435456);
                                    com.bytedance.sdk.component.utils.oq.kq(TTWebsiteActivity.this, intent, null);
                                    return true;
                                } catch (Throwable unused3) {
                                    return true;
                                }
                            }
                        } catch (Throwable unused4) {
                        }
                        return super.shouldOverrideUrlLoading(webView2, str5);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedError(WebView webView2, int i, String str5, String str6) {
                        super.onReceivedError(webView2, i, str5, str6);
                    }
                });
                this.fou.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.3
                    private final int oq = sns.oq();

                    @Override // android.view.View.OnTouchListener
                    @SuppressLint({"ClickableViewAccessibility"})
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        try {
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                TTWebsiteActivity.this.suf = motionEvent.getRawY();
                                return false;
                            }
                            if (actionMasked != 2) {
                                return false;
                            }
                            float rawY = motionEvent.getRawY();
                            if (!TTWebsiteActivity.this.csi) {
                                return false;
                            }
                            if (rawY - TTWebsiteActivity.this.suf > this.oq) {
                                TTWebsiteActivity.this.kq.kq();
                            }
                            if (rawY - TTWebsiteActivity.this.suf >= (-this.oq)) {
                                return false;
                            }
                            TTWebsiteActivity.this.kq.oq();
                            return false;
                        } catch (Throwable th) {
                            Log.e("TTAD.TTWebsiteActivity", "TouchRecordTool onTouch error", th);
                            return false;
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.core.widget.kq.bob.oq(this.fou.getWebView());
            } catch (Exception e) {
                fax.kq("TTAD.TTWebsiteActivity", "onCreate: ", e);
                finish();
            }
        } catch (Throwable unused3) {
            finish();
        }
    }

    public static void kq(Context context, uml umlVar, String str) {
        if (context == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), umlVar, str, "open_policy");
        if (TextUtils.isEmpty(umlVar.bvt().bob())) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) TTWebsiteActivity.class);
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            intent.putExtra("_extra_meta", umlVar.uv().toString());
            intent.putExtra("_extra_glo_d", umlVar.rs());
            intent.putExtra("_privacy_url", umlVar.bvt().bob());
            intent.putExtra("_privacy_title", umlVar.bvt().fou());
        } else {
            intent.putExtra("meta_index", rs.kq().kq(umlVar));
        }
        com.bytedance.sdk.component.utils.oq.kq(context, intent, null);
    }

    private void kq(final uml umlVar, final String str, String str2, String str3, String str4) {
        com.bytedance.sdk.component.dgq.rhi rhiVar;
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(this);
        if (Build.VERSION.SDK_INT >= 35) {
            csiVar.setFitsSystemWindows(true);
        }
        csiVar.setBackgroundColor(-1);
        csiVar.setId(520093726);
        csiVar.setOrientation(1);
        csiVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        try {
            setContentView(csiVar);
            int iOq = bss.oq(this, 5.0f);
            int iOq2 = bss.oq(this, 8.0f);
            int iOq3 = bss.oq(this, 10.0f);
            int iOq4 = bss.oq(this, 12.0f);
            int iOq5 = bss.oq(this, 14.0f);
            int iOq6 = bss.oq(this, 20.0f);
            int iOq7 = bss.oq(this, 24.0f);
            int iOq8 = bss.oq(this, 40.0f);
            int iOq9 = bss.oq(this, 44.0f);
            int iOq10 = bss.oq(this, 191.0f);
            com.bytedance.sdk.openadsdk.core.rhi.rjo rjoVar = new com.bytedance.sdk.openadsdk.core.rhi.rjo(this);
            rjoVar.setGravity(15);
            rjoVar.setLayoutParams(new LinearLayout.LayoutParams(-1, iOq9));
            com.bytedance.sdk.openadsdk.core.rhi.fou fouVar = new com.bytedance.sdk.openadsdk.core.rhi.fou(this);
            fouVar.setId(520093720);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iOq8, iOq9);
            layoutParams.setMarginStart(iOq2);
            fouVar.setLayoutParams(layoutParams);
            fouVar.setClickable(true);
            fouVar.setFocusable(true);
            fouVar.setPadding(iOq5, iOq4, iOq5, iOq4);
            fouVar.setImageDrawable(com.bytedance.sdk.component.utils.uml.bob(this, "tt_ad_arrow_backward"));
            final com.bytedance.sdk.openadsdk.core.rhi.fou fouVar2 = new com.bytedance.sdk.openadsdk.core.rhi.fou(this);
            fouVar2.setId(520093716);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iOq8, iOq9);
            layoutParams2.addRule(17, 520093720);
            fouVar2.setLayoutParams(layoutParams2);
            fouVar2.setClickable(true);
            fouVar2.setFocusable(true);
            fouVar2.setPadding(iOq4, iOq5, iOq4, iOq5);
            fouVar2.setImageDrawable(com.bytedance.sdk.component.utils.uml.bob(this, "tt_ad_xmark"));
            com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(this);
            sytVar.setId(mxq.rul);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iOq10, iOq7);
            layoutParams3.setMarginStart(iOq);
            layoutParams3.addRule(15);
            layoutParams3.addRule(16, 520093741);
            layoutParams3.addRule(17, 520093716);
            sytVar.setLayoutParams(layoutParams3);
            sytVar.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            sytVar.setGravity(17);
            sytVar.setSingleLine(true);
            sytVar.setTextColor(Color.parseColor("#222222"));
            sytVar.setTextSize(17.0f);
            com.bytedance.sdk.openadsdk.core.rhi.fou fouVar3 = new com.bytedance.sdk.openadsdk.core.rhi.fou(this);
            fouVar3.setId(520093741);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iOq8, iOq9);
            layoutParams4.addRule(16, 520093742);
            fouVar3.setLayoutParams(layoutParams4);
            fouVar3.setPadding(iOq3, iOq4, iOq3, iOq4);
            fouVar3.setImageDrawable(com.bytedance.sdk.component.utils.uml.bob(this, "tt_ad_link"));
            com.bytedance.sdk.openadsdk.core.rhi.fou fouVar4 = new com.bytedance.sdk.openadsdk.core.rhi.fou(this);
            fouVar4.setId(520093742);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iOq8, iOq9);
            layoutParams5.addRule(21);
            layoutParams5.setMarginEnd(iOq2);
            fouVar4.setLayoutParams(layoutParams5);
            fouVar4.setPadding(iOq4, iOq6, iOq4, iOq6);
            fouVar4.setImageDrawable(com.bytedance.sdk.component.utils.uml.bob(this, "tt_ad_threedots"));
            final com.bytedance.sdk.openadsdk.core.rhi.rhi rhiVar2 = new com.bytedance.sdk.openadsdk.core.rhi.rhi(this, null, R.style.Widget.ProgressBar.Horizontal);
            rhiVar2.setId(520093743);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, bss.oq(this, 2.0f));
            layoutParams6.addRule(12);
            rhiVar2.setLayoutParams(layoutParams6);
            rhiVar2.setProgress(1);
            rhiVar2.setProgressDrawable(ubx.kq(this, "tt_privacy_progress_style"));
            View view = new View(this);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, bss.oq(this, 1.0f));
            layoutParams7.addRule(12);
            view.setLayoutParams(layoutParams7);
            rjoVar.addView(fouVar);
            rjoVar.addView(fouVar2);
            rjoVar.addView(sytVar);
            rjoVar.addView(fouVar3);
            rjoVar.addView(fouVar4);
            rjoVar.addView(rhiVar2);
            rjoVar.addView(view);
            csiVar.addView(rjoVar);
            try {
                com.bytedance.sdk.component.dgq.rhi rhiVar3 = new com.bytedance.sdk.component.dgq.rhi(this, com.bytedance.sdk.component.dgq.rhi.bob.PRIVACY);
                this.fou = rhiVar3;
                rhiVar3.setBackgroundColor(-1);
                csiVar.addView(this.fou, new ViewGroup.LayoutParams(-1, -1));
                fouVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.fou.dgq()) {
                            TTWebsiteActivity.this.fou.nn();
                        } else {
                            TTWebsiteActivity.this.finish();
                        }
                    }
                });
                fouVar2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.this.finish();
                    }
                });
                fouVar2.setVisibility(4);
                fouVar2.setClickable(false);
                if (!TextUtils.isEmpty(str4)) {
                    sytVar.setText(str4);
                }
                fouVar3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        String url = TTWebsiteActivity.this.fou.getUrl();
                        if (TextUtils.isEmpty(url)) {
                            return;
                        }
                        intent.setData(Uri.parse(url));
                        com.bytedance.sdk.component.utils.oq.kq(TTWebsiteActivity.this, intent, null);
                    }
                });
                fouVar4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.bob == null) {
                            TTWebsiteActivity.this.bob = new gm(TTWebsiteActivity.this);
                            TTWebsiteActivity.this.bob.kq(str, umlVar);
                            TTWebsiteActivity.this.bob.setCanceledOnTouchOutside(false);
                        }
                        TTWebsiteActivity.this.bob.show();
                    }
                });
                this.oq = str3;
                if (!TextUtils.isEmpty(str2)) {
                    String strEncode = URLEncoder.encode(str2);
                    if (this.oq.contains("?")) {
                        this.oq += "&gdid_encrypted=" + strEncode;
                    } else {
                        this.oq += "?gdid_encrypted=" + strEncode;
                    }
                }
                if (this.oq != null && (rhiVar = this.fou) != null) {
                    WebView webView = rhiVar.getWebView();
                    if (webView != null) {
                        WebSettings settings = webView.getSettings();
                        settings.setMixedContentMode(0);
                        try {
                            settings.setJavaScriptEnabled(true);
                            settings.setDomStorageEnabled(true);
                            settings.setSavePassword(false);
                            settings.setAllowFileAccess(false);
                        } catch (Throwable unused) {
                        }
                    }
                    HashMap map = new HashMap();
                    map.put("Referer", TTAdConstant.REQUEST_HEAD_REFERER);
                    try {
                        this.fou.kq(this.oq, map);
                    } catch (Throwable unused2) {
                        this.fou.a_(this.oq);
                    }
                    this.fou.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.7
                        @Override // android.webkit.WebChromeClient
                        public void onProgressChanged(WebView webView2, int i) {
                            super.onProgressChanged(webView2, i);
                            if (rhiVar2 == null || TTWebsiteActivity.this.isFinishing()) {
                                return;
                            }
                            if (i != 100) {
                                rhiVar2.setVisibility(0);
                                rhiVar2.setProgress(i);
                                return;
                            }
                            rhiVar2.setVisibility(8);
                            if (webView2.canGoBack()) {
                                fouVar2.setVisibility(0);
                                fouVar2.setClickable(true);
                            } else {
                                fouVar2.setVisibility(4);
                                fouVar2.setClickable(false);
                            }
                        }
                    });
                    this.fou.setWebViewClient(new com.bytedance.sdk.component.dgq.rhi.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.8
                        @Override // android.webkit.WebViewClient
                        public void onPageFinished(WebView webView2, String str5) {
                            super.onPageFinished(webView2, str5);
                        }

                        @Override // android.webkit.WebViewClient
                        @RequiresApi(api = 23)
                        public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                            super.onReceivedError(webView2, webResourceRequest, webResourceError);
                            webResourceError.getErrorCode();
                        }

                        @Override // android.webkit.WebViewClient
                        public void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                            super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                            Objects.toString(webResourceResponse);
                        }

                        @Override // android.webkit.WebViewClient
                        public boolean shouldOverrideUrlLoading(WebView webView2, String str5) {
                            try {
                                Uri uri = Uri.parse(str5);
                                if (!wcx.kq(str5)) {
                                    try {
                                        Intent intent = new Intent("android.intent.action.VIEW");
                                        intent.setData(uri);
                                        intent.addFlags(268435456);
                                        com.bytedance.sdk.component.utils.oq.kq(TTWebsiteActivity.this, intent, null);
                                        return true;
                                    } catch (Throwable unused3) {
                                        return true;
                                    }
                                }
                            } catch (Throwable unused4) {
                            }
                            return super.shouldOverrideUrlLoading(webView2, str5);
                        }

                        @Override // android.webkit.WebViewClient
                        public void onReceivedError(WebView webView2, int i, String str5, String str6) {
                            super.onReceivedError(webView2, i, str5, str6);
                        }
                    });
                    com.bytedance.sdk.openadsdk.core.widget.kq.bob.oq(this.fou.getWebView());
                    return;
                }
                finish();
            } catch (Exception e) {
                fax.kq("TTAD.TTWebsiteActivity", "onCreate: ", e);
                finish();
            }
        } catch (Throwable unused3) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kq(View view) {
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.fou;
        if (rhiVar == null || !rhiVar.ubx()) {
            return;
        }
        this.fou.vvw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kq(final com.bytedance.sdk.openadsdk.core.rhi.rhi rhiVar, final String str, final uml umlVar, View view) {
        final com.bytedance.sdk.openadsdk.common.fax faxVar = new com.bytedance.sdk.openadsdk.common.fax(this, true);
        faxVar.setOnMenuItemClickListener(new com.bytedance.sdk.openadsdk.common.fax.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.10
            @Override // com.bytedance.sdk.openadsdk.common.fax.kq
            public void bob() {
                if (TTWebsiteActivity.this.fou != null) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    String url = TTWebsiteActivity.this.fou.getUrl();
                    if (!TextUtils.isEmpty(url)) {
                        intent.setData(Uri.parse(url));
                        com.bytedance.sdk.component.utils.oq.kq(TTWebsiteActivity.this, intent, null);
                    }
                    faxVar.kq();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.common.fax.kq
            public void fou() {
                if (TTWebsiteActivity.this.bob == null) {
                    TTWebsiteActivity.this.bob = new gm(TTWebsiteActivity.this);
                    TTWebsiteActivity.this.bob.kq(str, umlVar);
                    TTWebsiteActivity.this.bob.setCanceledOnTouchOutside(false);
                }
                TTWebsiteActivity.this.bob.show();
                faxVar.kq();
            }

            @Override // com.bytedance.sdk.openadsdk.common.fax.kq
            public void kq() {
                if (TTWebsiteActivity.this.fou == null || TTWebsiteActivity.this.oq == null || TTWebsiteActivity.this.rhi == null) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.rhi.rhi rhiVar2 = rhiVar;
                if (rhiVar2 != null) {
                    rhiVar2.setVisibility(0);
                    rhiVar.setProgress(0);
                }
                TTWebsiteActivity.this.fou.rjo();
                TTWebsiteActivity.this.fou.a_(TTWebsiteActivity.this.fou.getWebView().getUrl());
                faxVar.kq();
            }

            @Override // com.bytedance.sdk.openadsdk.common.fax.kq
            public void oq() {
                ClipboardManager clipboardManager;
                if (TTWebsiteActivity.this.fou != null) {
                    String url = TTWebsiteActivity.this.fou.getUrl();
                    if (!TextUtils.isEmpty(url) && (clipboardManager = (ClipboardManager) TTWebsiteActivity.this.getSystemService("clipboard")) != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("URL", url));
                    }
                }
                faxVar.kq();
            }
        });
        faxVar.kq(view);
    }
}
