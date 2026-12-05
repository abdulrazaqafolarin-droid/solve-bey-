package com.bytedance.sdk.openadsdk.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ha;
import com.bytedance.sdk.openadsdk.core.model.gm;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.rs;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.fou.wki;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.jhe;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.share.internal.ShareConstants;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTCeilingLandingPageActivity extends TTBaseLandingPageActivity {
    private wf bob;
    private String csi;
    private String fou;
    kq kq;
    private uml oq;
    private int rhi;
    private String rjo;
    private wki syt;
    private com.bytedance.sdk.openadsdk.common.csi ubx;
    private com.bytedance.sdk.component.dgq.rhi vvw;

    public interface kq {
        void kq();
    }

    private void bob() {
        wf wfVar = new wf(this);
        this.bob = wfVar;
        wfVar.oq(this.vvw).bob(this.fou).fou(this.csi).kq(this.oq).oq(this.rhi).kq(this.oq.oz()).csi(this.oq.ci()).kq(this.vvw).oq("landingpage_split_ceiling");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!suf.csi()) {
            finish();
            return;
        }
        Intent intent = getIntent();
        this.rhi = intent.getIntExtra(ShareConstants.FEED_SOURCE_PARAM, -1);
        uml umlVarKq = rs.kq().kq(rs.kq(intent));
        this.oq = umlVarKq;
        if (umlVarKq == null) {
            finish();
            return;
        }
        this.rjo = umlVarKq.ubx();
        this.fou = this.oq.dra();
        this.csi = this.oq.jnr();
        this.rhi = this.oq.clh().getDurationSlotType() != 7 ? 5 : 7;
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(this);
        kq(this, bobVar);
        setContentView(bobVar);
        bob();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.vvw;
        if (rhiVar != null) {
            ha.kq(rhiVar);
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        wki wkiVar = this.syt;
        if (wkiVar != null) {
            wkiVar.syt();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void kq(Context context, FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar;
        this.vvw = new com.bytedance.sdk.component.dgq.rhi(context, com.bytedance.sdk.component.dgq.rhi.bob.LANDING_PAGE);
        frameLayout.addView(this.vvw, new FrameLayout.LayoutParams(-1, -1));
        View viewOq = com.bytedance.sdk.openadsdk.core.widget.rhi.oq(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        layoutParams.topMargin = bss.oq(context, 18.0f);
        layoutParams.rightMargin = bss.oq(context, 18.0f);
        frameLayout.addView(viewOq, layoutParams);
        final int iRjo = this.oq.ebt().rjo();
        if (iRjo != 3) {
            fouVar = new com.bytedance.sdk.openadsdk.core.rhi.fou(context);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(bss.oq(context, 28.0f), bss.oq(context, 28.0f));
            layoutParams2.gravity = 8388659;
            layoutParams2.topMargin = bss.oq(context, 18.0f);
            layoutParams2.leftMargin = bss.oq(context, 18.0f);
            int iOq = bss.oq(context, 5.0f);
            fouVar.setPadding(iOq, iOq, iOq, iOq);
            fouVar.setScaleType(ImageView.ScaleType.FIT_XY);
            fouVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.fou.kq());
            fouVar.setImageDrawable(com.bytedance.sdk.component.utils.uml.bob(context, "tt_white_lefterbackicon_titlebar"));
            frameLayout.addView(fouVar, layoutParams2);
        } else {
            fouVar = null;
        }
        jhe.kq(this.vvw, this.rjo);
        final WebView webView = this.vvw.getWebView();
        viewOq.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTCeilingLandingPageActivity.this.finish();
            }
        });
        wki wkiVar = new wki(this.oq, webView, true);
        this.syt = wkiVar;
        wkiVar.kq("landingpage_split_ceiling");
        final com.bytedance.sdk.openadsdk.core.widget.kq.rhi.kq kqVar = this.syt.kq;
        if (fouVar != null) {
            fouVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int i = iRjo;
                    if (i == 1) {
                        TTCeilingLandingPageActivity.this.finish();
                    } else if (i != 2) {
                        return;
                    }
                    WebView webView2 = webView;
                    if (webView2 == null || !webView2.canGoBack()) {
                        TTCeilingLandingPageActivity.this.finish();
                        return;
                    }
                    webView.goBack();
                    com.bytedance.sdk.openadsdk.core.widget.kq.rhi.kq kqVar2 = kqVar;
                    if (kqVar2 != null) {
                        kqVar2.kq();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.common.csi csiVarKq = wol.kq(this.oq, this.vvw, this, "landingpage_split_ceiling");
        this.ubx = csiVarKq;
        if (csiVarKq != null) {
            csiVarKq.kq("landingpage_split_ceiling");
            this.ubx.kq();
        }
        wol.kq(this.oq, this.vvw, true);
        this.kq = new kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.3
            @Override // com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.kq
            public void kq() {
                if (TTCeilingLandingPageActivity.this.oq.ebt().syt() == gm.oq) {
                    TTCeilingLandingPageActivity.this.finish();
                }
            }
        };
        com.bytedance.sdk.openadsdk.core.widget.kq.csi csiVar = new com.bytedance.sdk.openadsdk.core.widget.kq.csi(this, this.bob, this.fou, this.ubx, this.syt, true, true, this.kq) { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                super.onPageFinished(webView2, str);
            }
        };
        csiVar.kq(this.oq);
        com.bytedance.sdk.openadsdk.core.widget.kq.fou fouVar2 = new com.bytedance.sdk.openadsdk.core.widget.kq.fou(this.bob, this.syt, this.ubx) { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.fou, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView2, int i) {
                super.onProgressChanged(webView2, i);
            }
        };
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.vvw;
        if (rhiVar != null) {
            rhiVar.setWebViewClient(csiVar);
            this.vvw.setWebChromeClient(fouVar2);
        }
        if (webView != null) {
            webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.6
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (TTCeilingLandingPageActivity.this.syt == null) {
                        return false;
                    }
                    TTCeilingLandingPageActivity.this.syt.kq(motionEvent);
                    return false;
                }
            });
            webView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.7
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    if (TTCeilingLandingPageActivity.this.syt != null) {
                        TTCeilingLandingPageActivity.this.syt.oq(i2);
                    }
                }
            });
        }
    }
}
