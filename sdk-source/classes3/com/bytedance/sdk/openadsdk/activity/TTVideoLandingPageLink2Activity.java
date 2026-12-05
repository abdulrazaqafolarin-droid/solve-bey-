package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.sns;
import com.bytedance.sdk.openadsdk.common.vvw;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.nze;
import com.bytedance.sdk.openadsdk.fou.wki;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.mxq;
import com.bytedance.sdk.openadsdk.utils.ubx;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTVideoLandingPageLink2Activity extends TTVideoLandingPageActivity implements com.bytedance.sdk.openadsdk.ubx.fou {
    private View ea;
    private com.bytedance.sdk.openadsdk.common.csi hlh;
    TTAdDislikeToast oxe;
    sns pfu;
    private vvw pms;
    private PAGLogoView qdf;
    private boolean qip;
    private long ui;
    private com.bytedance.sdk.openadsdk.core.widget.kq.csi wj;
    private TextView xk;
    private View xp;
    private TextView ysx;
    private boolean uaj = false;
    final AtomicBoolean ye = new AtomicBoolean(false);
    final AtomicBoolean jq = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public void gm() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.oxe) == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mxq() {
        vvw vvwVar = this.pms;
        if (vvwVar != null) {
            vvwVar.oq();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nze() {
        com.bytedance.sdk.openadsdk.fou.bob.kq(this.mxq, "landingpage_split_screen", "click_video", (JSONObject) null);
    }

    private void sns() {
        TTAdDislikeToast tTAdDislikeToast = this.oxe;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    private void wcx() {
        try {
            if (this.pfu == null) {
                sns snsVar = new sns(this.csi, this.mxq);
                this.pfu = snsVar;
                snsVar.setDislikeSource("landing_page");
                this.pfu.setCallback(new sns.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.4
                    @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                    public void kq(View view) {
                        TTVideoLandingPageLink2Activity.this.ye.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                    public void oq(View view) {
                        TTVideoLandingPageLink2Activity.this.ye.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                    public void kq(FilterWord filterWord) {
                        if (TTVideoLandingPageLink2Activity.this.jq.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTVideoLandingPageLink2Activity.this.jq.set(true);
                        TTVideoLandingPageLink2Activity.this.gm();
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.pfu);
            if (this.oxe == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.csi);
                this.oxe = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "TTVideoLandingPageLink2Activity", th);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        vvw vvwVar = this.pms;
        if (vvwVar != null) {
            vvwVar.kq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        uml umlVar;
        com.bytedance.sdk.component.dgq.rhi rhiVar;
        super.onCreate(bundle);
        if (!suf.csi() || (umlVar = this.mxq) == null || (rhiVar = ((TTVideoLandingPageActivity) this).kq) == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.common.csi csiVarKq = wol.kq(umlVar, rhiVar, this.csi, this.zfx);
        this.hlh = csiVarKq;
        if (csiVarKq != null) {
            csiVarKq.kq("landingpage_split_screen");
        }
        if (((TTVideoLandingPageActivity) this).kq.getWebView() != null) {
            ((TTVideoLandingPageActivity) this).kq.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.1
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    wki wkiVar = TTVideoLandingPageLink2Activity.this.bss;
                    if (wkiVar != null) {
                        wkiVar.oq(i2);
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.widget.kq.csi csiVar = new com.bytedance.sdk.openadsdk.core.widget.kq.csi(this.csi, this.syt, this.rhi, this.hlh, this.bss, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                try {
                    if (TTVideoLandingPageLink2Activity.this.xp != null && !TTVideoLandingPageLink2Activity.this.qip) {
                        TTVideoLandingPageLink2Activity.this.xp.setVisibility(8);
                    }
                    TTVideoLandingPageLink2Activity.this.uaj = true;
                    TTVideoLandingPageLink2Activity.this.mxq();
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    com.bytedance.sdk.openadsdk.fou.bob.kq(tTVideoLandingPageLink2Activity.mxq, tTVideoLandingPageLink2Activity.zfx, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.ui, true);
                } catch (Throwable unused) {
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.csi, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                TTVideoLandingPageLink2Activity.this.ui = System.currentTimeMillis();
            }
        };
        this.wj = csiVar;
        csiVar.kq(this.mxq);
        ((TTVideoLandingPageActivity) this).kq.setWebViewClient(this.wj);
        ((TTVideoLandingPageActivity) this).kq.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.kq.fou(this.syt, this.bss, this.hlh) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.kq.fou, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (TTVideoLandingPageLink2Activity.this.pms != null) {
                    TTVideoLandingPageLink2Activity.this.pms.kq(i);
                }
            }
        });
        TextView textView = (TextView) findViewById(mxq.nvp);
        if (textView != null && this.mxq.nb() != null) {
            textView.setText(this.mxq.nb().csi());
        }
        uml umlVar2 = this.mxq;
        suf.bob().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTVideoLandingPageLink2Activity.this.qip = true;
                    if (TTVideoLandingPageLink2Activity.this.pms != null) {
                        TTVideoLandingPageLink2Activity.this.pms.oq();
                    }
                    TTVideoLandingPageLink2Activity.this.ea.setVisibility(0);
                    if (TTVideoLandingPageLink2Activity.this.qdf != null) {
                        TTVideoLandingPageLink2Activity.this.qdf.setVisibility(0);
                    }
                    if (TTVideoLandingPageLink2Activity.this.uaj) {
                        return;
                    }
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    com.bytedance.sdk.openadsdk.fou.bob.kq(tTVideoLandingPageLink2Activity.mxq, tTVideoLandingPageLink2Activity.zfx, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.ui, false);
                } catch (Exception unused) {
                }
            }
        }, (umlVar2 == null || umlVar2.nb() == null) ? 10000L : this.mxq.nb().kq() * 1000);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        mxq();
        if (!this.qip && this.bss != null && ((TTVideoLandingPageActivity) this).kq != null && this.pms.getVisibility() == 8) {
            this.bss.kq(((TTVideoLandingPageActivity) this).kq);
        }
        super.onDestroy();
    }

    public void suf() {
        if (isFinishing()) {
            return;
        }
        if (this.jq.get()) {
            sns();
            return;
        }
        if (this.pfu == null) {
            wcx();
        }
        sns snsVar = this.pfu;
        if (snsVar != null) {
            snsVar.kq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public View bob() {
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(this);
        if (Build.VERSION.SDK_INT >= 35) {
            csiVar.setFitsSystemWindows(true);
        }
        csiVar.setOrientation(1);
        csiVar.setBackgroundColor(-1);
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(this);
        csiVar.addView(bobVar, new LinearLayout.LayoutParams(-1, bss.oq(this, 220.0f)));
        View bobVar2 = new com.bytedance.sdk.openadsdk.core.rhi.bob(this);
        bobVar2.setId(mxq.wol);
        bobVar.addView(bobVar2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar2 = new com.bytedance.sdk.openadsdk.core.rhi.csi(this);
        csiVar2.setOrientation(0);
        csiVar2.setPadding(0, bss.oq(this, 20.0f), 0, 0);
        bobVar.addView(csiVar2, new FrameLayout.LayoutParams(-1, -2));
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        csiVar2.addView(view, layoutParams);
        nze nzeVar = new nze(this);
        nzeVar.setId(520093713);
        nzeVar.setGravity(17);
        nzeVar.setText(com.bytedance.sdk.component.utils.uml.kq(this, "tt_reward_feedback"));
        nzeVar.setTextColor(-1);
        nzeVar.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, bss.oq(this, 28.0f));
        int iOq = bss.oq(this, 16.0f);
        layoutParams2.rightMargin = iOq;
        layoutParams2.leftMargin = iOq;
        csiVar2.addView(nzeVar, layoutParams2);
        com.bytedance.sdk.openadsdk.core.widget.suf sufVar = new com.bytedance.sdk.openadsdk.core.widget.suf(this);
        sufVar.setId(mxq.bss);
        sufVar.setPadding(bss.oq(this, 7.0f), bss.oq(this, 7.0f), bss.oq(this, 7.0f), bss.oq(this, 7.0f));
        sufVar.setImageResource(com.bytedance.sdk.component.utils.uml.fou(this, "tt_video_close_drawable"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(bss.oq(this, 28.0f), bss.oq(this, 28.0f));
        layoutParams3.rightMargin = bss.oq(this, 12.0f);
        csiVar2.addView(sufVar, layoutParams3);
        com.bytedance.sdk.openadsdk.core.rhi.rjo rjoVar = new com.bytedance.sdk.openadsdk.core.rhi.rjo(this);
        rjoVar.setVisibility(8);
        rjoVar.setId(mxq.wee);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = bss.oq(this, 10.0f);
        csiVar.addView(rjoVar, layoutParams4);
        com.bytedance.sdk.openadsdk.core.widget.kq kqVar = new com.bytedance.sdk.openadsdk.core.widget.kq(this);
        kqVar.setId(mxq.tvh);
        kqVar.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        kqVar.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(bss.oq(this, 44.0f), bss.oq(this, 44.0f));
        layoutParams5.addRule(9);
        layoutParams5.leftMargin = bss.oq(this, 5.0f);
        rjoVar.addView(kqVar, layoutParams5);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(this);
        int i = mxq.wbn;
        sytVar.setId(i);
        sytVar.setBackground(ubx.kq(this, "tt_circle_solid_mian"));
        sytVar.setGravity(17);
        sytVar.setTextColor(-1);
        sytVar.setTextSize(2, 19.0f);
        sytVar.setTypeface(Typeface.DEFAULT_BOLD);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(bss.oq(this, 44.0f), bss.oq(this, 44.0f));
        layoutParams6.addRule(9);
        layoutParams6.leftMargin = bss.oq(this, 5.0f);
        rjoVar.addView(sytVar, layoutParams6);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar2 = new com.bytedance.sdk.openadsdk.core.rhi.syt(this);
        sytVar2.setId(mxq.syw);
        sytVar2.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        sytVar2.setEllipsize(truncateAt);
        sytVar2.setTextColor(Color.parseColor("#e5000000"));
        sytVar2.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(15);
        layoutParams7.leftMargin = bss.oq(this, 5.0f);
        layoutParams7.rightMargin = bss.oq(this, 80.0f);
        layoutParams7.addRule(1, i);
        rjoVar.addView(sytVar2, layoutParams7);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar3 = new com.bytedance.sdk.openadsdk.core.rhi.syt(this);
        sytVar3.setId(mxq.ls);
        sytVar3.setClickable(true);
        sytVar3.setMaxLines(1);
        sytVar3.setEllipsize(truncateAt);
        sytVar3.setFocusable(true);
        sytVar3.setGravity(17);
        sytVar3.setText(com.bytedance.sdk.component.utils.uml.kq(this, "tt_video_mobile_go_detail"));
        sytVar3.setTextColor(-1);
        sytVar3.setTextSize(2, 14.0f);
        sytVar3.setPadding(bss.oq(this, 2.0f), bss.oq(this, 2.0f), bss.oq(this, 2.0f), bss.oq(this, 2.0f));
        sytVar3.setBackground(ubx.kq(this, "tt_ad_cover_btn_begin_bg"));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(bss.oq(this, 90.0f), bss.oq(this, 36.0f));
        layoutParams8.addRule(11);
        layoutParams8.addRule(15);
        layoutParams8.rightMargin = bss.oq(this, 5.0f);
        rjoVar.addView(sytVar3, layoutParams8);
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar3 = new com.bytedance.sdk.openadsdk.core.rhi.bob(this);
        csiVar.addView(bobVar3, new LinearLayout.LayoutParams(-1, -1));
        View rhiVar = new com.bytedance.sdk.component.dgq.rhi(this, com.bytedance.sdk.component.dgq.rhi.bob.LANDING_PAGE);
        rhiVar.setId(mxq.rz);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams9.topMargin = bss.oq(this, 2.0f);
        bobVar3.addView(rhiVar, layoutParams9);
        com.bytedance.sdk.openadsdk.core.rhi.rjo rjoVar2 = new com.bytedance.sdk.openadsdk.core.rhi.rjo(this);
        rjoVar2.setId(mxq.pfu);
        rjoVar2.setBackgroundColor(Color.parseColor("#F8F8F8"));
        bobVar3.addView(rjoVar2, new FrameLayout.LayoutParams(-1, -1));
        View vvwVar = new vvw(this);
        vvwVar.setId(mxq.oxe);
        rjoVar2.addView(vvwVar, new RelativeLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar3 = new com.bytedance.sdk.openadsdk.core.rhi.csi(this);
        csiVar3.setId(mxq.yyl);
        csiVar3.setOrientation(1);
        csiVar3.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams10.addRule(13);
        rjoVar2.addView(csiVar3, layoutParams10);
        com.bytedance.sdk.openadsdk.core.widget.sns snsVar = new com.bytedance.sdk.openadsdk.core.widget.sns(this);
        snsVar.setId(mxq.ye);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(bss.oq(this, 80.0f), bss.oq(this, 80.0f));
        layoutParams11.gravity = 17;
        csiVar3.addView(snsVar, layoutParams11);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar4 = new com.bytedance.sdk.openadsdk.core.rhi.syt(this);
        sytVar4.setId(mxq.jq);
        sytVar4.setTextColor(Color.parseColor("#161823"));
        sytVar4.setTextSize(0, bss.oq(this, 24.0f));
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams12.gravity = 17;
        layoutParams12.topMargin = bss.oq(this, 12.0f);
        csiVar3.addView(sytVar4, layoutParams12);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar5 = new com.bytedance.sdk.openadsdk.core.rhi.syt(this);
        sytVar5.setId(mxq.pms);
        sytVar5.setTextColor(Color.parseColor("#80161823"));
        sytVar5.setTextSize(0, bss.oq(this, 16.0f));
        sytVar5.setTextAlignment(4);
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams13.gravity = 17;
        int iOq2 = bss.oq(this, 60.0f);
        layoutParams13.rightMargin = iOq2;
        layoutParams13.leftMargin = iOq2;
        layoutParams13.topMargin = bss.oq(this, 8.0f);
        csiVar3.addView(sytVar5, layoutParams13);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar6 = new com.bytedance.sdk.openadsdk.core.rhi.syt(this);
        sytVar6.setId(mxq.xp);
        sytVar6.setGravity(17);
        sytVar6.setTextColor(-1);
        sytVar6.setText(com.bytedance.sdk.component.utils.uml.kq(this, "tt_video_mobile_go_detail"));
        sytVar6.setBackground(ubx.kq(this, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(bss.oq(this, 255.0f), bss.oq(this, 44.0f));
        layoutParams14.gravity = 17;
        layoutParams14.topMargin = bss.oq(this, 32.0f);
        csiVar3.addView(sytVar6, layoutParams14);
        PAGLogoView pAGLogoView = new PAGLogoView(this);
        this.qdf = pAGLogoView;
        pAGLogoView.setId(mxq.ea);
        this.qdf.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, bss.oq(this, 14.0f));
        layoutParams15.addRule(12);
        layoutParams15.leftMargin = bss.oq(this, 18.0f);
        layoutParams15.bottomMargin = bss.oq(this, 61.0f);
        rjoVar2.addView(this.qdf, layoutParams15);
        View nzeVar2 = new com.bytedance.sdk.openadsdk.common.nze(this, new com.bytedance.sdk.openadsdk.common.nze.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.8
            @Override // com.bytedance.sdk.openadsdk.common.nze.kq
            public View kq(Context context) {
                return new com.bytedance.sdk.openadsdk.common.syt(context);
            }
        });
        nzeVar2.setId(mxq.qip);
        FrameLayout.LayoutParams layoutParams16 = new FrameLayout.LayoutParams(-1, bss.oq(this, 48.0f));
        layoutParams16.gravity = 81;
        bobVar3.addView(nzeVar2, layoutParams16);
        return csiVar;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void csi() {
        super.csi();
        TextView textView = (TextView) findViewById(520093713);
        if (textView != null) {
            textView.setText(com.bytedance.sdk.component.utils.uml.kq(com.bytedance.sdk.openadsdk.core.sns.kq(), "tt_reward_feedback"));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTVideoLandingPageLink2Activity.this.suf();
                }
            });
        }
        this.ysx = (TextView) findViewById(520093714);
        this.pms = (vvw) findViewById(mxq.oxe);
        this.xp = findViewById(mxq.pfu);
        this.ea = findViewById(mxq.yyl);
        TextView textView2 = (TextView) findViewById(mxq.jq);
        TextView textView3 = (TextView) findViewById(mxq.pms);
        com.bytedance.sdk.openadsdk.core.widget.sns snsVar = (com.bytedance.sdk.openadsdk.core.widget.sns) findViewById(mxq.ye);
        this.xk = (TextView) findViewById(mxq.xp);
        if (this.mxq.qvq() != null && !TextUtils.isEmpty(this.mxq.qvq().kq())) {
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.mxq.qvq(), snsVar, this.mxq);
        }
        textView2.setText(this.mxq.fsp());
        textView3.setText(this.mxq.be());
        View viewFindViewById = findViewById(mxq.ea);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                TTWebsiteActivity.kq(tTVideoLandingPageLink2Activity.csi, tTVideoLandingPageLink2Activity.mxq, tTVideoLandingPageLink2Activity.zfx);
            }
        });
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(this.mxq);
        }
        com.bytedance.sdk.component.dgq.rhi rhiVar = ((TTVideoLandingPageActivity) this).kq;
        if (rhiVar != null && rhiVar.getWebView() != null) {
            wol.kq(this.mxq, ((TTVideoLandingPageActivity) this).kq);
        }
        if (((TTVideoLandingPageActivity) this).kq.getWebView() != null) {
            ((TTVideoLandingPageActivity) this).kq.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.11
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    wki wkiVar = TTVideoLandingPageLink2Activity.this.bss;
                    if (wkiVar != null) {
                        wkiVar.kq(motionEvent);
                    }
                    if (TTVideoLandingPageLink2Activity.this.hlh == null) {
                        return false;
                    }
                    TTVideoLandingPageLink2Activity.this.hlh.kq(motionEvent);
                    return false;
                }
            });
        }
        vvw vvwVar = this.pms;
        if (vvwVar != null) {
            vvwVar.kq(this.mxq);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void rhi() {
        if (!rjo()) {
            try {
                ImageView imageView = new ImageView(this);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.mxq.kiq().get(0), imageView, this.mxq);
                this.vvw.setVisibility(0);
                this.vvw.removeAllViews();
                this.vvw.addView(imageView);
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        com.bytedance.sdk.openadsdk.fou.bob.oq(TTVideoLandingPageLink2Activity.this.mxq, "landingpage_split_screen");
                    }
                });
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.rhi();
        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar = this.suf;
        if (rhiVar != null) {
            if (rhiVar.getNativeVideoController() != null) {
                this.suf.getNativeVideoController().kq(false);
                this.suf.getNativeVideoController().rhi(false);
                this.vvw.setClickable(true);
                this.vvw.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.12
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() != 0) {
                            return false;
                        }
                        TTVideoLandingPageLink2Activity.this.nze();
                        return false;
                    }
                });
            }
            this.suf.getNativeVideoController().kq(new com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.2
                @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
                public void kq() {
                }

                @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
                public void kq(long j, int i) {
                }

                @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
                public void kq(long j, long j2) {
                    if (TTVideoLandingPageLink2Activity.this.ysx != null) {
                        int iMax = (int) Math.max(0L, (j2 - j) / 1000);
                        TTVideoLandingPageLink2Activity.this.ysx.setText(String.valueOf(iMax));
                        if (iMax <= 0) {
                            TTVideoLandingPageLink2Activity.this.ysx.setVisibility(8);
                        }
                    }
                }

                @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
                public void oq(long j, int i) {
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public boolean rjo() {
        int i = this.wki;
        return i == 5 || i == 15 || i == 50;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void ubx() {
        super.ubx();
        uml umlVar = this.mxq;
        if (umlVar != null) {
            umlVar.vvw(true);
        }
        TextView textView = this.xk;
        if (textView != null) {
            textView.setText(fou());
            this.xk.setClickable(true);
            this.xk.setOnClickListener(this.rz);
            this.xk.setOnTouchListener(this.rz);
        }
    }
}
