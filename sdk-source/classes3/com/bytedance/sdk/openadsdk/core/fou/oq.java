package com.bytedance.sdk.openadsdk.core.fou;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.dgq.fax;
import com.bytedance.sdk.openadsdk.core.dgq.gm;
import com.bytedance.sdk.openadsdk.core.dgq.wcx;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.mxq;
import com.bytedance.sdk.openadsdk.core.widget.sns;
import com.bytedance.sdk.openadsdk.core.widget.vvw;
import com.bytedance.sdk.openadsdk.core.widget.wki;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.ubx;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends com.bytedance.sdk.openadsdk.core.dgq.kq {
    public static wcx[] kq = {new wcx(1, 6.4f, 320, 50), new wcx(4, 1.2f, 300, 250)};
    private PAGBannerAdWrapperListener nze;
    private String suf;
    private kq vvw;
    private fax wki;

    public oq(@NonNull Context context) {
        super(context);
        this.oq = context;
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.nze = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.suf = str;
    }

    private void bob() {
        bss.oq(this.oq, 50.0f);
        kq kqVarRjo = rjo();
        this.vvw = kqVarRjo;
        ImageView imageView = kqVarRjo.bob;
        TextView textView = kqVarRjo.oq;
        mxq mxqVar = kqVarRjo.fou;
        TextView textView2 = kqVarRjo.rjo;
        View view = kqVarRjo.rhi;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.fou.oq.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TTWebsiteActivity.kq(((com.bytedance.sdk.openadsdk.core.dgq.kq) oq.this).oq, ((com.bytedance.sdk.openadsdk.core.dgq.kq) oq.this).bob, ((com.bytedance.sdk.openadsdk.core.dgq.kq) oq.this).rhi);
                }
            });
        }
        if (this.bob.qvq() != null && !TextUtils.isEmpty(this.bob.qvq().kq())) {
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.bob.qvq().kq(), this.bob.qvq().oq(), this.bob.qvq().bob(), imageView, this.bob);
        }
        textView.setText(this.bob.gg());
        if (TextUtils.isEmpty(this.bob.jqv())) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(this.bob.jqv());
        }
        bss.kq((TextView) null, mxqVar, this.bob);
        kq((View) imageView, true);
        imageView.setTag(520093762, Boolean.TRUE);
        kq((View) this, true);
        kq((View) textView2, true);
    }

    private void csi() {
        uml umlVar = this.bob;
        if (umlVar != null) {
            int iPcj = umlVar.pcj();
            if (this.bob.job() == null) {
                kq kqVarSyt = syt();
                this.vvw = kqVarSyt;
                wki wkiVar = kqVarSyt.kq;
                ImageView imageView = kqVarSyt.bob;
                TextView textView = kqVarSyt.oq;
                TextView textView2 = kqVarSyt.rjo;
                View view = kqVarSyt.rhi;
                if (view != null) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.fou.oq.3
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            TTWebsiteActivity.kq(((com.bytedance.sdk.openadsdk.core.dgq.kq) oq.this).oq, ((com.bytedance.sdk.openadsdk.core.dgq.kq) oq.this).bob, ((com.bytedance.sdk.openadsdk.core.dgq.kq) oq.this).rhi);
                        }
                    });
                }
                ViewGroup.LayoutParams layoutParams = wkiVar.getLayoutParams();
                if (this.rjo - (bss.oq(this.oq, 8.0f) * 2) >= ((this.syt - bss.oq(this.oq, 8.0f)) - (bss.oq(this.oq, 21.0f) * 2)) - bss.oq(this.oq, 52.0f)) {
                    layoutParams.width = -2;
                    layoutParams.height = -1;
                } else {
                    layoutParams.width = -1;
                    layoutParams.height = -2;
                }
                wkiVar.setLayoutParams(layoutParams);
                if (iPcj == 33) {
                    wkiVar.setRatio(1.0f);
                } else {
                    wkiVar.setRatio(1.91f);
                }
                List<com.bytedance.sdk.openadsdk.core.model.wcx> listKiq = this.bob.kiq();
                if (listKiq != null && !listKiq.isEmpty()) {
                    com.bytedance.sdk.openadsdk.gm.oq.oq().kq(listKiq.get(0), wkiVar, this.bob);
                    com.bytedance.sdk.openadsdk.gm.oq.oq().kq(listKiq.get(0).kq(), this.vvw.csi);
                }
                if (this.bob.qvq() != null && !TextUtils.isEmpty(this.bob.qvq().kq())) {
                    com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.bob.qvq().kq(), this.bob.qvq().oq(), this.bob.qvq().bob(), imageView, this.bob);
                }
                textView.setText(this.bob.gg());
                if (TextUtils.isEmpty(this.bob.jqv())) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setText(this.bob.jqv());
                }
                bss.kq((TextView) null, this.vvw.fou, this.bob);
                kq((View) wkiVar, true);
                wkiVar.setTag(520093762, Boolean.TRUE);
                kq((View) this, true);
                kq((View) textView2, true);
                return;
            }
            kq kqVarDgq = dgq();
            this.vvw = kqVarDgq;
            TextView textView3 = kqVarDgq.oq;
            TextView textView4 = kqVarDgq.rjo;
            vvw vvwVar = kqVarDgq.syt;
            com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.bob.job().nn(), this.vvw.csi);
            View view2 = this.vvw.rhi;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.fou.oq.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        TTWebsiteActivity.kq(((com.bytedance.sdk.openadsdk.core.dgq.kq) oq.this).oq, ((com.bytedance.sdk.openadsdk.core.dgq.kq) oq.this).bob, ((com.bytedance.sdk.openadsdk.core.dgq.kq) oq.this).rhi);
                    }
                });
            }
            ViewGroup.LayoutParams layoutParams2 = vvwVar.getLayoutParams();
            if (iPcj == 15) {
                layoutParams2.width = -2;
                layoutParams2.height = -1;
                vvwVar.setLayoutParams(layoutParams2);
                vvwVar.setRatio(0.5625f);
            } else if (iPcj == 5) {
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                vvwVar.setLayoutParams(layoutParams2);
                vvwVar.setRatio(1.7777778f);
            } else {
                if (this.rjo - (bss.oq(this.oq, 8.0f) * 2) >= ((this.syt - bss.oq(this.oq, 8.0f)) - (bss.oq(this.oq, 21.0f) * 2)) - bss.oq(this.oq, 52.0f)) {
                    layoutParams2.width = -2;
                    layoutParams2.height = -1;
                } else {
                    layoutParams2.width = -1;
                    layoutParams2.height = -2;
                }
                vvwVar.setLayoutParams(layoutParams2);
                vvwVar.setRatio(1.0f);
            }
            vvwVar.removeAllViews();
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            com.bytedance.sdk.openadsdk.core.wki.oq.rhi videoView = getVideoView();
            if (videoView != null) {
                fax faxVar = this.wki;
                if (faxVar instanceof gm) {
                    videoView.setNeedSelfManagerVideo(!((gm) faxVar).wki());
                    ((gm) this.wki).setBackupVideoView(videoView);
                    videoView.setVideoAdInteractionListener((gm) this.wki);
                }
                vvwVar.addView(videoView, layoutParams3);
                videoView.setAdCreativeClickListener(new com.bytedance.sdk.openadsdk.core.wki.oq.rhi.kq() { // from class: com.bytedance.sdk.openadsdk.core.fou.oq.5
                    @Override // com.bytedance.sdk.openadsdk.core.wki.oq.rhi.kq
                    public void kq(View view3, int i) {
                        if (oq.this.nze != null) {
                            oq.this.nze.onAdClicked();
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.core.dgq.syt clickCreativeListener = this.wki.getClickCreativeListener();
                if (clickCreativeListener != null) {
                    clickCreativeListener.kq(videoView.getNativeVideoController());
                }
            }
            if (this.bob.qvq() != null && !TextUtils.isEmpty(this.bob.qvq().kq())) {
                com.bytedance.sdk.openadsdk.gm.oq.oq().kq(this.bob.qvq().kq(), this.bob.qvq().oq(), this.bob.qvq().bob(), this.vvw.bob, this.bob);
            }
            textView3.setText(this.bob.gg());
            bss.kq((TextView) null, this.vvw.fou, this.bob);
            if (TextUtils.isEmpty(this.bob.jqv())) {
                textView4.setVisibility(8);
            } else {
                textView4.setText(this.bob.jqv());
            }
            kq((View) videoView, true);
            if (videoView != null) {
                videoView.setTag(520093762, Boolean.TRUE);
            }
            kq((View) this, true);
            kq((View) textView4, true);
            kq(vvwVar);
        }
    }

    private kq dgq() {
        int iOq = bss.oq(this.oq, 8.0f);
        int iOq2 = bss.oq(this.oq, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.oq);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(iOq, iOq, iOq, iOq2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.oq);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        sns snsVar = new sns(this.oq);
        snsVar.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(bss.oq(this.oq, 52.0f), bss.oq(this.oq, 52.0f));
        snsVar.setScaleType(ImageView.ScaleType.FIT_XY);
        snsVar.setLayoutParams(layoutParams3);
        linearLayout.addView(snsVar);
        LinearLayout linearLayout2 = new LinearLayout(this.oq);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = iOq;
        layoutParams4.rightMargin = iOq;
        layoutParams4.setMarginStart(iOq);
        layoutParams4.setMarginEnd(iOq);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.oq);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(16.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        mxq mxqVar = new mxq(this.oq);
        mxqVar.setId(520093735);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = bss.oq(this.oq, 4.0f);
        linearLayout2.addView(mxqVar, layoutParams6);
        TextView textView2 = new TextView(this.oq);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(bss.oq(this.oq, 76.0f), bss.oq(this.oq, 36.0f));
        textView2.setBackground(ubx.kq(this.oq, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(com.bytedance.sdk.component.utils.uml.kq(this.oq, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams7);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.oq);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams8.addRule(2, linearLayout.getId());
        layoutParams8.bottomMargin = iOq2;
        frameLayout.setLayoutParams(layoutParams8);
        relativeLayout.addView(frameLayout);
        vvw vvwVar = new vvw(this.oq);
        vvwVar.setId(520093736);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams9.gravity = 17;
        vvwVar.setLayoutParams(layoutParams9);
        frameLayout.addView(vvwVar);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.oq, this.bob);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(10);
        layoutParams10.addRule(9);
        layoutParams10.setMargins(iOq, iOq, 0, 0);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams10);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        return new kq(snsVar, viewCreatePAGLogoViewByMaterial, textView2, textView, vvwVar, mxqVar, frameLayout);
    }

    private void fou() {
        kq kqVarRhi = rhi();
        this.vvw = kqVarRhi;
        View view = kqVarRhi.rhi;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.fou.oq.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    TTWebsiteActivity.kq(((com.bytedance.sdk.openadsdk.core.dgq.kq) oq.this).oq, ((com.bytedance.sdk.openadsdk.core.dgq.kq) oq.this).bob, ((com.bytedance.sdk.openadsdk.core.dgq.kq) oq.this).rhi);
                }
            });
        }
        wki wkiVar = this.vvw.kq;
        if (wkiVar != null) {
            List<com.bytedance.sdk.openadsdk.core.model.wcx> listKiq = this.bob.kiq();
            if (listKiq != null && !listKiq.isEmpty()) {
                com.bytedance.sdk.openadsdk.gm.oq.oq().kq(listKiq.get(0), wkiVar, this.bob);
            }
            kq((View) wkiVar, true);
            wkiVar.setTag(520093762, Boolean.TRUE);
        }
    }

    private void oq() {
        wcx wcxVarKq = kq(this.wki.getExpectExpressWidth(), this.wki.getExpectExpressHeight());
        if (this.wki.getExpectExpressWidth() <= 0 || this.wki.getExpectExpressHeight() <= 0) {
            int iBob = bss.bob(this.oq);
            this.rjo = iBob;
            this.syt = Float.valueOf(iBob / wcxVarKq.oq).intValue();
        } else {
            this.rjo = bss.oq(this.oq, this.wki.getExpectExpressWidth());
            this.syt = bss.oq(this.oq, this.wki.getExpectExpressHeight());
        }
        int i = this.rjo;
        if (i > 0 && i > bss.bob(this.oq)) {
            float fBob = bss.bob(this.oq) / this.rjo;
            this.rjo = bss.bob(this.oq);
            this.syt = Float.valueOf(this.syt * fBob).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.rjo, this.syt);
        }
        layoutParams.width = this.rjo;
        layoutParams.height = this.syt;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        uml umlVar = this.bob;
        if (umlVar != null) {
            int iPcj = umlVar.pcj();
            if (iPcj == 1010 || iPcj == 1011 || iPcj == 1012) {
                fou();
            } else {
                kq(wcxVarKq);
            }
        }
    }

    private kq rhi() {
        int iOq = bss.oq(this.oq, 8.0f);
        wki wkiVar = new wki(this.oq);
        wkiVar.setId(520093736);
        wkiVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(wkiVar, layoutParams);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.oq, this.bob);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(iOq, iOq, 0, 0);
        layoutParams2.gravity = 8388659;
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams2);
        addView(viewCreatePAGLogoViewByMaterial);
        return new kq(viewCreatePAGLogoViewByMaterial, wkiVar);
    }

    private kq rjo() {
        int iOq = bss.oq(this.oq, 38.0f);
        int iOq2 = (int) (((double) bss.oq(this.oq, 25.0f)) / 5.0d);
        int iOq3 = bss.oq(this.oq, 10.0f);
        int iOq4 = bss.oq(this.oq, 2.0f);
        int iOq5 = bss.oq(this.oq, 6.0f);
        int iOq6 = bss.oq(this.oq, 8.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.oq);
        addView(relativeLayout, -1, -1);
        sns snsVar = new sns(this.oq);
        snsVar.setId(520093738);
        TextView textView = new TextView(this.oq);
        textView.setId(520093730);
        mxq mxqVar = new mxq(this.oq);
        mxqVar.setId(520093735);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.oq, this.bob);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        TextView textView2 = new TextView(this.oq);
        textView2.setId(520093703);
        kq kqVar = new kq(snsVar, textView, mxqVar, viewCreatePAGLogoViewByMaterial, textView2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iOq, iOq);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        layoutParams.addRule(20);
        layoutParams.setMarginStart(iOq5);
        layoutParams.setMargins(iOq5, 0, 0, 0);
        snsVar.setLayoutParams(layoutParams);
        snsVar.setBackgroundColor(-1);
        snsVar.setScaleType(ImageView.ScaleType.FIT_XY);
        relativeLayout.addView(snsVar);
        LinearLayout linearLayout = new LinearLayout(this.oq);
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(16, textView2.getId());
        layoutParams2.addRule(17, snsVar.getId());
        layoutParams2.setMarginStart(iOq6);
        layoutParams2.setMarginEnd(iOq6);
        layoutParams2.addRule(0, textView2.getId());
        layoutParams2.addRule(1, snsVar.getId());
        layoutParams2.setMargins(iOq6, 0, iOq6, 0);
        relativeLayout.addView(linearLayout, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        textView.setTextDirection(5);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(80);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF333333"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams3);
        linearLayout.addView(textView);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = iOq4;
        mxqVar.setLayoutParams(layoutParams4);
        linearLayout.addView(mxqVar);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(20);
        layoutParams5.addRule(9);
        layoutParams5.addRule(12);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams5);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(11);
        layoutParams6.addRule(15);
        layoutParams6.setMarginEnd(iOq5);
        layoutParams6.addRule(21);
        layoutParams6.rightMargin = iOq5;
        textView2.setBackground(ubx.kq(this.oq, 12));
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setMaxLines(1);
        textView2.setPadding(iOq3, iOq2, iOq3, iOq2);
        textView2.setText(com.bytedance.sdk.component.utils.uml.kq(this.oq, "tt_video_download_apk"));
        textView2.setTextColor(Color.parseColor("#f0f0f0"));
        textView2.setTextSize(10.0f);
        textView2.setLayoutParams(layoutParams6);
        relativeLayout.addView(textView2);
        return kqVar;
    }

    private kq syt() {
        int iOq = bss.oq(this.oq, 8.0f);
        int iOq2 = bss.oq(this.oq, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.oq);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(iOq, iOq, iOq, iOq2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.oq);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        sns snsVar = new sns(this.oq);
        snsVar.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(bss.oq(this.oq, 52.0f), bss.oq(this.oq, 52.0f));
        snsVar.setScaleType(ImageView.ScaleType.FIT_XY);
        snsVar.setLayoutParams(layoutParams3);
        linearLayout.addView(snsVar);
        LinearLayout linearLayout2 = new LinearLayout(this.oq);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = iOq;
        layoutParams4.rightMargin = iOq;
        layoutParams4.setMarginStart(iOq);
        layoutParams4.setMarginEnd(iOq);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.oq);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(16.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        mxq mxqVar = new mxq(this.oq);
        mxqVar.setId(520093735);
        linearLayout2.addView(mxqVar, new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = new TextView(this.oq);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(bss.oq(this.oq, 76.0f), bss.oq(this.oq, 36.0f));
        textView2.setBackground(ubx.kq(this.oq, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(com.bytedance.sdk.component.utils.uml.kq(this.oq, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams6);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.oq);
        frameLayout.setLayoutDirection(3);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams7.addRule(2, linearLayout.getId());
        layoutParams7.bottomMargin = iOq2;
        frameLayout.setLayoutParams(layoutParams7);
        relativeLayout.addView(frameLayout);
        wki wkiVar = new wki(this.oq);
        wkiVar.setId(520093736);
        wkiVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams8.gravity = 17;
        frameLayout.addView(wkiVar, layoutParams8);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.oq, this.bob);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams9.addRule(10);
        layoutParams9.addRule(9);
        layoutParams9.setMargins(iOq, iOq, 0, 0);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams9);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        return new kq(snsVar, viewCreatePAGLogoViewByMaterial, textView2, textView, wkiVar, mxqVar, frameLayout);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.kq
    public void kq(View view, int i, com.bytedance.sdk.openadsdk.core.model.mxq mxqVar) {
        fax faxVar = this.wki;
        if (faxVar != null) {
            faxVar.kq(view, i, mxqVar);
        }
    }

    public void kq(uml umlVar, fax faxVar, com.bytedance.sdk.openadsdk.fax.kq.kq.bob bobVar) {
        setBackgroundColor(-1);
        this.bob = umlVar;
        this.wki = faxVar;
        this.rhi = "banner_ad";
        faxVar.addView(this, new ViewGroup.LayoutParams(-2, -2));
        oq();
    }

    public static class kq {
        ImageView bob;
        FrameLayout csi;
        mxq fou;
        public wki kq;
        public TextView oq;
        View rhi;
        TextView rjo;
        private vvw syt;

        public kq(ImageView imageView, TextView textView, mxq mxqVar, View view, TextView textView2) {
            this.bob = imageView;
            this.oq = textView;
            this.fou = mxqVar;
            this.rhi = view;
            this.rjo = textView2;
        }

        public kq(ImageView imageView, View view, TextView textView, TextView textView2, wki wkiVar, mxq mxqVar, FrameLayout frameLayout) {
            this.bob = imageView;
            this.rhi = view;
            this.rjo = textView;
            this.oq = textView2;
            this.kq = wkiVar;
            this.fou = mxqVar;
            this.csi = frameLayout;
        }

        public kq(ImageView imageView, View view, TextView textView, TextView textView2, vvw vvwVar, mxq mxqVar, FrameLayout frameLayout) {
            this.bob = imageView;
            this.rhi = view;
            this.rjo = textView;
            this.oq = textView2;
            this.syt = vvwVar;
            this.fou = mxqVar;
            this.csi = frameLayout;
        }

        public kq(View view, wki wkiVar) {
            this.rhi = view;
            this.kq = wkiVar;
        }
    }

    private void kq(wcx wcxVar) {
        if (wcxVar.kq == 1) {
            bob();
        } else {
            csi();
        }
    }

    public static wcx kq(int i, int i2) {
        try {
            return ((double) i2) >= Math.floor((((double) i) * 450.0d) / 600.0d) ? kq[1] : kq[0];
        } catch (Throwable unused) {
            return kq[0];
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.kq
    public void kq() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.csi;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.bob.bob bobVar = this.fou;
        if (bobVar != null) {
            bobVar.kq();
        } else {
            TTDelegateActivity.kq(this.bob, this.suf);
        }
    }
}
