package com.bytedance.sdk.openadsdk.component.reward.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.mxq;
import com.bytedance.sdk.openadsdk.core.widget.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class RFEndCardBackUpLayout extends com.bytedance.sdk.openadsdk.core.rhi.bob {
    private static final String TAG = "TTAD.RFEndCardBackUpL";
    private com.bytedance.sdk.openadsdk.component.reward.kq.kq adContext;
    private PAGLogoView adLogo;
    private sns ivIcon;
    private boolean mInit;
    private mxq rbScore;
    private int shownAdCount;
    private com.bytedance.sdk.openadsdk.core.rhi.syt tvDesc;
    private com.bytedance.sdk.openadsdk.core.rhi.syt tvDownload;
    private TextView tvTitle;

    public RFEndCardBackUpLayout(Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.mxq.vho);
    }

    private void bindDescData(com.bytedance.sdk.openadsdk.core.rhi.syt sytVar, uml umlVar) {
        if (sytVar == null) {
            return;
        }
        String strBe = umlVar.be();
        if (TextUtils.isEmpty(strBe)) {
            return;
        }
        sytVar.setText(strBe);
    }

    private void bindIconData(com.bytedance.sdk.openadsdk.core.rhi.fou fouVar, uml umlVar) {
        if (fouVar == null || umlVar.qvq() == null || TextUtils.isEmpty(umlVar.qvq().kq())) {
            return;
        }
        com.bytedance.sdk.openadsdk.gm.oq.oq().kq(umlVar.qvq(), fouVar, umlVar);
    }

    private void bindTitleData(TextView textView, uml umlVar, String str) {
        if (textView != null) {
            if (umlVar.xo() == null || TextUtils.isEmpty(umlVar.xo().oq())) {
                textView.setText(str);
            } else {
                textView.setText(umlVar.xo().oq());
            }
        }
    }

    private void initData(uml umlVar, com.bytedance.sdk.openadsdk.core.rhi.syt sytVar) {
        setDownloadButtonData(sytVar, umlVar, -1);
        bindIconData(this.ivIcon, umlVar);
        mxq mxqVar = this.rbScore;
        if (mxqVar != null) {
            bss.kq((TextView) null, mxqVar, umlVar);
            if (umlVar.xo() != null) {
                this.rbScore.setVisibility(0);
            }
        }
        if (this.tvTitle != null) {
            if (umlVar.xo() != null && !TextUtils.isEmpty(umlVar.xo().oq())) {
                this.tvTitle.setText(umlVar.xo().oq());
            } else if (TextUtils.isEmpty(umlVar.fsp())) {
                this.tvTitle.setVisibility(8);
            } else {
                this.tvTitle.setText(umlVar.fsp());
            }
        }
        if (this.tvDesc != null) {
            String strGg = umlVar.gg();
            if (TextUtils.isEmpty(strGg)) {
                this.tvDesc.setVisibility(8);
            } else {
                this.tvDesc.setText(strGg);
            }
        }
        this.adLogo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.kq(RFEndCardBackUpLayout.this.adContext.yyl, RFEndCardBackUpLayout.this.adContext.oq, RFEndCardBackUpLayout.this.adContext.csi);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void initOneSlotMultipleAdsLayout() {
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#C2FFFFFF"));
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(bss.oq(context, 16.0f), 0, bss.oq(context, 16.0f), 0);
        layoutParams.gravity = 17;
        addView(csiVar, layoutParams);
        if (this.adContext.oxe == 2) {
            com.bytedance.sdk.openadsdk.core.rhi.csi csiVar2 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
            csiVar2.setOrientation(0);
            csiVar.addView(csiVar2, new FrameLayout.LayoutParams(-1, -2));
            initOneSlotMultipleAdsLayoutLandscape(csiVar2, this.shownAdCount);
        } else if (this.shownAdCount == 2) {
            initOneSlotMultipleAdsLayoutForTwoAdVertical(csiVar);
        } else {
            initOneSlotMultipleAdsLayoutForThreeAdVertical(csiVar);
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.adContext;
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(kqVar.yyl, kqVar.oq);
        viewCreatePAGLogoViewByMaterial.setId(520093757);
        csiVar.addView(viewCreatePAGLogoViewByMaterial);
        viewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTWebsiteActivity.kq(RFEndCardBackUpLayout.this.adContext.yyl, RFEndCardBackUpLayout.this.adContext.oq, RFEndCardBackUpLayout.this.adContext.csi);
            }
        });
    }

    private void initOneSlotMultipleAdsLayoutForThreeAdVertical(com.bytedance.sdk.openadsdk.core.rhi.csi csiVar) {
        uml umlVar = this.adContext.oq;
        if (umlVar != null) {
            List<uml> listFou = umlVar.fou().fou();
            for (int i = 0; i < listFou.size() && i < 3; i++) {
                initSingleCardInThreeCardStyle(csiVar, listFou.get(i), i);
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutForTwoAdVertical(com.bytedance.sdk.openadsdk.core.rhi.csi csiVar) {
        uml umlVar = this.adContext.oq;
        if (umlVar != null) {
            List<uml> listFou = umlVar.fou().fou();
            for (int i = 0; i < listFou.size() && i < 2; i++) {
                initSingleCardInTwoCardStyle(csiVar, listFou.get(i), i);
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutLandscape(com.bytedance.sdk.openadsdk.core.rhi.csi csiVar, int i) {
        uml umlVar = this.adContext.oq;
        if (umlVar != null) {
            List<uml> listFou = umlVar.fou().fou();
            for (int i2 = 0; i2 < listFou.size() && i2 < i && i2 < 3; i2++) {
                initSingleCardInTwoCardStyleLandscape(csiVar, listFou.get(i2), i2, i);
            }
        }
    }

    private void initSingleCardInThreeCardStyle(com.bytedance.sdk.openadsdk.core.rhi.csi csiVar, uml umlVar, int i) {
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar2 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar2.setOrientation(1);
        csiVar2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, i > 0 ? bss.oq(context, 12.0f) : 0, 0, 0);
        csiVar2.setBackground(new kq(context));
        csiVar.addView(csiVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar3 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar3.setOrientation(0);
        csiVar3.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = bss.oq(context, 20.0f);
        layoutParams2.leftMargin = bss.oq(context, 17.0f);
        layoutParams2.rightMargin = bss.oq(context, 30.0f);
        csiVar2.addView(csiVar3, layoutParams2);
        sns snsVar = new sns(context);
        csiVar3.addView(snsVar, new FrameLayout.LayoutParams(bss.oq(context, 70.0f), bss.oq(context, 63.0f)));
        bindIconData(snsVar, umlVar);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar4 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = bss.oq(context, 7.0f);
        csiVar3.addView(csiVar4, layoutParams3);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        sytVar.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        sytVar.setEllipsize(truncateAt);
        sytVar.setTextSize(18.0f);
        sytVar.setTextColor(Color.parseColor("#161823"));
        sytVar.setGravity(8388611);
        sytVar.setTypeface(null, 1);
        csiVar4.addView(sytVar, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(sytVar, umlVar, umlVar.fsp());
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar2 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        sytVar2.setSingleLine(true);
        sytVar2.setEllipsize(truncateAt);
        sytVar2.setTextSize(16.0f);
        sytVar2.setTextColor(Color.parseColor("#80161823"));
        csiVar4.addView(sytVar2, new FrameLayout.LayoutParams(-1, -2));
        bindDescData(sytVar2, umlVar);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar5 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar5.setOrientation(0);
        csiVar5.setGravity(16);
        csiVar4.addView(csiVar5, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar3 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        sytVar3.setTextSize(16.0f);
        sytVar3.setTextColor(Color.parseColor("#80161823"));
        csiVar5.addView(sytVar3, new ViewGroup.LayoutParams(-2, -2));
        mxq mxqVar = new mxq(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = bss.oq(context, 8.0f);
        csiVar5.addView(mxqVar, layoutParams4);
        bss.kq(sytVar3, mxqVar, umlVar, 18);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar4 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        sytVar4.setGravity(17);
        sytVar4.setId(520093707);
        sytVar4.setText(com.bytedance.sdk.component.utils.uml.kq(context, "tt_video_download_apk"));
        sytVar4.setTextColor(-1);
        sytVar4.setTextSize(2, 16.0f);
        sytVar4.setBackground(com.bytedance.sdk.openadsdk.utils.ubx.kq(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, bss.oq(context, 36.0f));
        layoutParams5.setMargins(bss.oq(context, 20.0f), bss.oq(context, 22.0f), bss.oq(context, 20.0f), bss.oq(context, 20.0f));
        csiVar2.addView(sytVar4, layoutParams5);
        setDownloadButtonData(sytVar4, umlVar, i);
    }

    private void initSingleCardInTwoCardStyle(com.bytedance.sdk.openadsdk.core.rhi.csi csiVar, uml umlVar, int i) {
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar2 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar2.setOrientation(1);
        csiVar2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, i > 0 ? bss.oq(context, 12.0f) : 0, 0, 0);
        csiVar2.setBackground(new kq(context));
        csiVar.addView(csiVar2, layoutParams);
        sns snsVar = new sns(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(bss.oq(context, 70.0f), bss.oq(context, 63.0f));
        layoutParams2.setMargins(0, bss.oq(context, 24.0f), 0, bss.oq(context, 12.0f));
        csiVar2.addView(snsVar, layoutParams2);
        bindIconData(snsVar, umlVar);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        sytVar.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        sytVar.setEllipsize(truncateAt);
        sytVar.setTextSize(18.0f);
        sytVar.setTextColor(Color.parseColor("#161823"));
        sytVar.setGravity(17);
        sytVar.setTypeface(null, 1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(bss.oq(context, 56.0f), 0, bss.oq(context, 56.0f), 0);
        csiVar2.addView(sytVar, layoutParams3);
        bindTitleData(sytVar, umlVar, umlVar.fsp());
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar2 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        sytVar2.setSingleLine(true);
        sytVar2.setEllipsize(truncateAt);
        sytVar2.setTextSize(16.0f);
        sytVar2.setTextColor(Color.parseColor("#80161823"));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(bss.oq(context, 56.0f), bss.oq(context, 4.0f), bss.oq(context, 56.0f), 0);
        csiVar2.addView(sytVar2, layoutParams4);
        bindDescData(sytVar2, umlVar);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar3 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar3.setOrientation(0);
        csiVar3.setGravity(16);
        csiVar2.addView(csiVar3, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar3 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        sytVar3.setTextSize(16.0f);
        sytVar3.setTextColor(Color.parseColor("#80161823"));
        csiVar3.addView(sytVar3, new ViewGroup.LayoutParams(-2, -2));
        mxq mxqVar = new mxq(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = bss.oq(context, 8.0f);
        csiVar3.addView(mxqVar, layoutParams5);
        bss.kq(sytVar3, mxqVar, umlVar, 18);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar4 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        sytVar4.setGravity(17);
        sytVar4.setId(520093707);
        sytVar4.setText(com.bytedance.sdk.component.utils.uml.kq(context, "tt_video_download_apk"));
        sytVar4.setTextColor(-1);
        sytVar4.setTextSize(2, 16.0f);
        sytVar4.setBackground(com.bytedance.sdk.openadsdk.utils.ubx.kq(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, bss.oq(context, 36.0f));
        layoutParams6.setMargins(bss.oq(context, 20.0f), bss.oq(context, 36.0f), bss.oq(context, 20.0f), bss.oq(context, 20.0f));
        csiVar2.addView(sytVar4, layoutParams6);
        setDownloadButtonData(sytVar4, umlVar, i);
    }

    private void initSingleCardInTwoCardStyleLandscape(com.bytedance.sdk.openadsdk.core.rhi.csi csiVar, uml umlVar, int i, int i2) {
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar2 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar2.setOrientation(1);
        csiVar2.setGravity(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        if (i > 0) {
            layoutParams.setMargins(bss.oq(context, 12.0f), 0, 0, 0);
        }
        csiVar2.setBackground(new kq(context));
        csiVar.addView(csiVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar3 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar3.setOrientation(0);
        csiVar3.setGravity(48);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = bss.oq(context, 20.0f);
        layoutParams2.leftMargin = bss.oq(context, 17.0f);
        layoutParams2.rightMargin = bss.oq(context, 30.0f);
        csiVar2.addView(csiVar3, layoutParams2);
        sns snsVar = new sns(context);
        csiVar3.addView(snsVar, new FrameLayout.LayoutParams(bss.oq(context, 44.0f), bss.oq(context, 44.0f)));
        bindIconData(snsVar, umlVar);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar4 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = bss.oq(context, 7.0f);
        csiVar3.addView(csiVar4, layoutParams3);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        sytVar.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        sytVar.setEllipsize(truncateAt);
        sytVar.setTextSize(18.0f);
        sytVar.setTextColor(Color.parseColor("#161823"));
        sytVar.setGravity(8388611);
        sytVar.setTypeface(null, 1);
        csiVar4.addView(sytVar, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(sytVar, umlVar, umlVar.fsp());
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar5 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar5.setOrientation(0);
        csiVar5.setGravity(16);
        csiVar4.addView(csiVar5, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar2 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        sytVar2.setTextSize(16.0f);
        sytVar2.setTextColor(Color.parseColor("#80161823"));
        csiVar5.addView(sytVar2, new ViewGroup.LayoutParams(-2, -2));
        mxq mxqVar = new mxq(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = bss.oq(context, 8.0f);
        csiVar5.addView(mxqVar, layoutParams4);
        bss.kq(sytVar2, mxqVar, umlVar, 18);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar3 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        if (i2 == 2) {
            sytVar3.setSingleLine(true);
        } else {
            sytVar3.setLines(2);
        }
        sytVar3.setEllipsize(truncateAt);
        sytVar3.setTextSize(16.0f);
        sytVar3.setTextColor(Color.parseColor("#80161823"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        int i3 = layoutParams2.leftMargin;
        layoutParams5.rightMargin = i3;
        layoutParams5.leftMargin = i3;
        layoutParams5.topMargin = bss.oq(context, 12.0f);
        csiVar2.addView(sytVar3, layoutParams5);
        bindDescData(sytVar3, umlVar);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar4 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        sytVar4.setGravity(17);
        sytVar4.setId(520093707);
        sytVar4.setText(com.bytedance.sdk.component.utils.uml.kq(context, "tt_video_download_apk"));
        sytVar4.setTextColor(-1);
        sytVar4.setTextSize(2, 16.0f);
        sytVar4.setBackground(com.bytedance.sdk.openadsdk.utils.ubx.kq(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, bss.oq(context, 36.0f));
        layoutParams6.setMargins(bss.oq(context, 20.0f), bss.oq(context, 22.0f), bss.oq(context, 20.0f), bss.oq(context, 20.0f));
        csiVar2.addView(sytVar4, layoutParams6);
        setDownloadButtonData(sytVar4, umlVar, i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void initViews() {
        com.bytedance.sdk.openadsdk.activity.syt sytVar;
        if (this.mInit) {
            return;
        }
        this.mInit = true;
        if (this.adContext.oq.ls() && (sytVar = this.adContext.aq) != null && sytVar.wol() && this.shownAdCount > 1) {
            initOneSlotMultipleAdsLayout();
            return;
        }
        uml umlVar = this.adContext.oq;
        if (umlVar.bns()) {
            initViewsForVast();
        } else {
            initViewsDefault();
            initData(umlVar, this.tvDownload);
        }
    }

    private void initViewsDefault() {
        Context context = getContext();
        boolean z2 = this.adContext.oq.nvp() == 1;
        setBackgroundColor(-16777216);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar.setGravity(1);
        csiVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = z2 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(bss.oq(context, 327.0f), -2);
        layoutParams.gravity = 17;
        int iOq = bss.oq(context, 24.0f);
        layoutParams.rightMargin = iOq;
        layoutParams.leftMargin = iOq;
        addView(csiVar, layoutParams);
        sns snsVar = new sns(context);
        this.ivIcon = snsVar;
        snsVar.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(bss.oq(context, 80.0f), bss.oq(context, 80.0f));
        layoutParams2.bottomMargin = bss.oq(context, 12.0f);
        csiVar.addView(this.ivIcon, layoutParams2);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.tvTitle = sytVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        sytVar.setEllipsize(truncateAt);
        this.tvTitle.setGravity(17);
        this.tvTitle.setMaxLines(2);
        this.tvTitle.setMaxWidth(bss.oq(context, 180.0f));
        this.tvTitle.setTextColor(-1);
        this.tvTitle.setTextSize(2, 24.0f);
        csiVar.addView(this.tvTitle, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar2 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.tvDesc = sytVar2;
        sytVar2.setEllipsize(truncateAt);
        this.tvDesc.setGravity(17);
        this.tvDesc.setMaxLines(2);
        this.tvDesc.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.tvDesc.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = bss.oq(context, 8.0f);
        csiVar.addView(this.tvDesc, layoutParams3);
        this.rbScore = new mxq(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, bss.oq(context, 16.0f));
        layoutParams4.topMargin = bss.oq(context, 12.0f);
        this.rbScore.setVisibility(8);
        csiVar.addView(this.rbScore, layoutParams4);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar3 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.tvDownload = sytVar3;
        sytVar3.setId(520093707);
        this.tvDownload.setGravity(17);
        this.tvDownload.setText(com.bytedance.sdk.component.utils.uml.kq(context, "tt_video_download_apk"));
        this.tvDownload.setTextColor(-1);
        this.tvDownload.setTextSize(2, 16.0f);
        this.tvDownload.setBackground(com.bytedance.sdk.openadsdk.utils.ubx.kq(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, bss.oq(context, 44.0f));
        layoutParams5.topMargin = bss.oq(context, 54.0f);
        csiVar.addView(this.tvDownload, layoutParams5);
        this.adLogo = PAGLogoView.createPAGLogoViewByMaterial(context, this.adContext.oq);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, bss.oq(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = bss.oq(context, 18.0f);
        if (z2) {
            layoutParams6.bottomMargin = bss.oq(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = bss.oq(context, 24.0f);
        }
        addView(this.adLogo, layoutParams6);
    }

    private void initViewsForVast() {
        Context context = getContext();
        setBackgroundColor(-16777216);
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar = new com.bytedance.sdk.openadsdk.core.rhi.fou(context);
        fouVar.setId(com.bytedance.sdk.openadsdk.utils.mxq.nn);
        fouVar.setVisibility(8);
        addView(fouVar, new FrameLayout.LayoutParams(-1, -1));
        View rhiVar = new com.bytedance.sdk.component.dgq.rhi(context, true, com.bytedance.sdk.component.dgq.rhi.bob.VAST_ENDCARD);
        rhiVar.setVisibility(8);
        rhiVar.setId(com.bytedance.sdk.openadsdk.utils.mxq.ubx);
        addView(rhiVar, new FrameLayout.LayoutParams(-1, -1));
    }

    private void setDownloadButtonData(com.bytedance.sdk.openadsdk.core.rhi.syt sytVar, uml umlVar, int i) {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.adContext;
        com.bytedance.sdk.openadsdk.core.bob.csi csiVarKq = kqVar.ebt.kq(kqVar, umlVar);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.adContext;
        csiVarKq.kq(com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(kqVar2.yyl, kqVar2.csi));
        if (i != -1) {
            HashMap map = new HashMap();
            int i2 = i + 1;
            map.put("ad_show_order", Integer.valueOf(i2));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i2);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
            csiVarKq.kq(map);
        }
        sytVar.setOnClickListener(csiVarKq);
        sytVar.setOnTouchListener(csiVarKq);
        CharSequence charSequenceJqv = umlVar.jqv();
        if (TextUtils.isEmpty(charSequenceJqv)) {
            return;
        }
        sytVar.setText(charSequenceJqv);
    }

    public void init(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        this.adContext = kqVar;
        if (kqVar.oq.bns()) {
            initViews();
        }
    }

    public void setShownAdCount(int i) {
        this.shownAdCount = i;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            initViews();
        }
    }

    public static final class kq extends Drawable {
        private final int bob;
        Path kq = new Path();
        private final Drawable oq;

        public kq(Context context) {
            this.oq = com.bytedance.sdk.component.utils.uml.bob(context, "tt_ad_bg_header_gradient");
            this.bob = bss.oq(context, 8.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            canvas.clipPath(this.kq);
            canvas.drawColor(-1);
            this.oq.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setBounds(int i, int i2, int i3, int i4) {
            super.setBounds(i, i2, i3, i4);
            float f = i3;
            this.oq.setBounds(i, i2, i3, (int) (((1.0f * f) / this.oq.getIntrinsicWidth()) * this.oq.getIntrinsicHeight()));
            this.kq.reset();
            Path path = this.kq;
            RectF rectF = new RectF(0.0f, 0.0f, f, i4);
            int i5 = this.bob;
            path.addRoundRect(rectF, i5, i5, Path.Direction.CCW);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }
}
