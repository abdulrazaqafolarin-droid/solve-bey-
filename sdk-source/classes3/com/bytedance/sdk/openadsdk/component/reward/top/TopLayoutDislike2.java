package com.bytedance.sdk.openadsdk.component.reward.top;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.uml;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.ou;
import com.bytedance.sdk.openadsdk.core.rhi.csi;
import com.bytedance.sdk.openadsdk.core.rhi.fou;
import com.bytedance.sdk.openadsdk.core.rhi.syt;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.widget.rhi;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.mxq;
import com.bytedance.sdk.openadsdk.utils.ubx;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TopLayoutDislike2 extends csi implements kq<TopLayoutDislike2> {
    csi container;
    private boolean hasCutDown;
    private boolean hasShowClose;
    private boolean isVast;
    private fou mCloseBtn;
    private View mImgDislike;
    private ImageView mImgSound;
    private boolean mIsSoundMute;
    private TextView mNextAdTextTv;
    private csi mPlayableNextAd;
    private com.bytedance.sdk.openadsdk.core.ubx.oq.fou.kq mProgressBar;
    private int mProgressBgColor;
    private int mProgressColor;
    private int mProgressRadiusSize;
    private com.bytedance.sdk.openadsdk.core.ubx.oq.fou.kq mProgressRing;
    private int mProgressSize;
    private CharSequence mProgressStr;
    private int mProgressType;
    private ImageView mSkipIV;
    private TextView mTextViewCountDown;
    private oq mTopListener;
    private boolean shouldShowSkipTime;
    private int skipTime;
    private int videoDuration;

    public TopLayoutDislike2(@NonNull Context context) {
        this(context, null);
    }

    private ImageView getCommonRingBGImageView() {
        fou fouVar = new fou(getContext());
        int iOq = bss.oq(getContext(), 5.0f);
        fouVar.setPadding(iOq, iOq, iOq, iOq);
        fouVar.setScaleType(ImageView.ScaleType.CENTER);
        fouVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.fou.kq());
        return fouVar;
    }

    private void initListener() {
        View view = this.mImgDislike;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.oq(view2);
                    }
                }
            });
        }
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Drawable drawableKq;
                    TopLayoutDislike2 topLayoutDislike2 = TopLayoutDislike2.this;
                    topLayoutDislike2.mIsSoundMute = !topLayoutDislike2.mIsSoundMute;
                    if (TopLayoutDislike2.this.mSkipIV != null) {
                        drawableKq = TopLayoutDislike2.this.mIsSoundMute ? uml.bob(TopLayoutDislike2.this.getContext(), "tt_reward_full_mute") : uml.bob(TopLayoutDislike2.this.getContext(), "tt_reward_full_unmute");
                    } else {
                        drawableKq = TopLayoutDislike2.this.mIsSoundMute ? ubx.kq(TopLayoutDislike2.this.getContext(), "tt_mute_wrapper") : ubx.kq(TopLayoutDislike2.this.getContext(), "tt_unmute_wrapper");
                    }
                    TopLayoutDislike2.this.mImgSound.setImageDrawable(drawableKq);
                    if (TopLayoutDislike2.this.mImgSound.getDrawable() != null) {
                        TopLayoutDislike2.this.mImgSound.getDrawable().setAutoMirrored(true);
                    }
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        Object tag = TopLayoutDislike2.this.mImgSound.getTag(TopLayoutDislike2.this.mImgSound.getId());
                        TopLayoutDislike2.this.mTopListener.kq(view2, tag instanceof String ? tag.toString() : "nativeClick");
                    }
                    TopLayoutDislike2.this.mImgSound.setTag(TopLayoutDislike2.this.mImgSound.getId(), null);
                }
            });
        }
        ImageView imageView2 = this.mSkipIV;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.kq(view2);
                    }
                }
            });
        } else {
            TextView textView = this.mTextViewCountDown;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TopLayoutDislike2.this.mTopListener != null) {
                            TopLayoutDislike2.this.mTopListener.kq(view2);
                        }
                    }
                });
            }
        }
        fou fouVar = this.mCloseBtn;
        if (fouVar != null) {
            fouVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.bob(view2);
                    }
                }
            });
        }
        csi csiVar = this.mPlayableNextAd;
        if (csiVar != null) {
            csiVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.fou(view2);
                    }
                }
            });
        }
    }

    private void initProgressBar(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        ou ouVarVvw;
        ou.oq oqVarSns;
        if (umlVar == null || umlVar.fou() == null || umlVar.fou().vvw() == null || (ouVarVvw = umlVar.fou().vvw()) == null || ouVarVvw.sns() == null || (oqVarSns = ouVarVvw.sns()) == null) {
            return;
        }
        if (!TextUtils.isEmpty(oqVarSns.oq())) {
            this.mProgressColor = com.bytedance.adsdk.ugeno.rjo.kq.kq(oqVarSns.oq());
        }
        if (!TextUtils.isEmpty(oqVarSns.bob())) {
            this.mProgressBgColor = com.bytedance.adsdk.ugeno.rjo.kq.kq(oqVarSns.bob());
        }
        if (oqVarSns.fou() <= 0.0f) {
            this.mProgressSize = bss.oq(getContext(), 1.0f);
        } else {
            this.mProgressSize = bss.oq(getContext(), oqVarSns.fou());
        }
        if (oqVarSns.csi() > 0.0f) {
            this.mProgressRadiusSize = bss.oq(getContext(), oqVarSns.csi());
        }
        this.mProgressType = oqVarSns.kq();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void initView(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        csi csiVar = new csi(getContext());
        this.container = csiVar;
        csiVar.setOrientation(0);
        int iOq = bss.oq(getContext(), 16.0f);
        int iOq2 = bss.oq(getContext(), 12.0f);
        int iOq3 = bss.oq(getContext(), 24.0f);
        int iOq4 = bss.oq(getContext(), 28.0f);
        ImageView commonRingBGImageView = getCommonRingBGImageView();
        this.mImgDislike = commonRingBGImageView;
        commonRingBGImageView.setId(520093713);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iOq4, iOq4);
        layoutParams.topMargin = iOq3;
        layoutParams.leftMargin = iOq;
        this.mImgDislike.setLayoutParams(layoutParams);
        this.mImgSound = getCommonRingBGImageView();
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iOq4, iOq4);
        layoutParams2.leftMargin = iOq2;
        layoutParams2.topMargin = iOq3;
        this.mImgSound.setId(mxq.bns);
        this.mImgSound.setLayoutParams(layoutParams2);
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        view.setLayoutParams(layoutParams3);
        syt sytVar = new syt(getContext());
        this.mTextViewCountDown = sytVar;
        sytVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.fou.oq());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, bss.oq(getContext(), 28.0f));
        layoutParams4.topMargin = iOq3;
        layoutParams4.rightMargin = iOq;
        this.mTextViewCountDown.setPadding(iOq2, 0, iOq2, 0);
        this.mTextViewCountDown.setLayoutParams(layoutParams4);
        this.mTextViewCountDown.setGravity(17);
        this.mTextViewCountDown.setTextColor(-1);
        this.mTextViewCountDown.setTextSize(14.0f);
        this.mTextViewCountDown.setVisibility(8);
        csi csiVar2 = new csi(getContext());
        this.mPlayableNextAd = csiVar2;
        csiVar2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, iOq4);
        layoutParams5.topMargin = iOq3;
        if (umlVar == null || !umlVar.vfe()) {
            layoutParams5.rightMargin = iOq;
        } else {
            layoutParams5.rightMargin = bss.oq(getContext(), 8.0f);
        }
        this.mPlayableNextAd.setLayoutParams(layoutParams5);
        this.mPlayableNextAd.setBackground(com.bytedance.sdk.openadsdk.core.widget.fou.oq());
        this.mPlayableNextAd.setVisibility(8);
        this.mNextAdTextTv = new syt(getContext());
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, bss.oq(getContext(), 28.0f));
        layoutParams6.gravity = 16;
        this.mNextAdTextTv.setLayoutParams(layoutParams6);
        this.mNextAdTextTv.setPadding(iOq2, 0, 0, 0);
        String strJhe = ha.jhe(umlVar);
        if (TextUtils.isEmpty(strJhe)) {
            this.mNextAdTextTv.setText(uml.oq(getContext(), "tt_multiple_playable_next_ad_tips"));
        } else {
            this.mNextAdTextTv.setText(strJhe);
        }
        this.mNextAdTextTv.setGravity(17);
        this.mNextAdTextTv.setTextColor(-1);
        this.mNextAdTextTv.setTextSize(14.0f);
        fou fouVar = new fou(getContext());
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(iOq2, iOq2);
        layoutParams7.rightMargin = iOq2;
        fouVar.setScaleType(ImageView.ScaleType.CENTER);
        layoutParams7.gravity = 16;
        fouVar.setLayoutParams(layoutParams7);
        fouVar.setImageResource(uml.fou(sns.kq(), "tt_ad_arrow_right"));
        this.mPlayableNextAd.addView(this.mNextAdTextTv);
        this.mPlayableNextAd.addView(fouVar);
        ImageView commonRingBGImageView2 = getCommonRingBGImageView();
        this.mSkipIV = commonRingBGImageView2;
        commonRingBGImageView2.setId(520093714);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(iOq4, iOq4);
        layoutParams8.topMargin = iOq3;
        layoutParams8.rightMargin = iOq;
        this.mSkipIV.setLayoutParams(layoutParams8);
        this.mSkipIV.setScaleType(ImageView.ScaleType.CENTER_CROP);
        fou fouVarOq = rhi.oq(getContext());
        this.mCloseBtn = fouVarOq;
        fouVarOq.setId(520093708);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams9.gravity = 8388661;
        layoutParams9.topMargin = iOq3;
        layoutParams9.rightMargin = iOq3;
        this.mCloseBtn.setLayoutParams(layoutParams9);
        this.mCloseBtn.setContentDescription(uml.kq(getContext(), "tt_ad_close_text"));
        this.mCloseBtn.setVisibility(8);
        if (this.mProgressType == 1) {
            this.mProgressRing = new com.bytedance.sdk.openadsdk.core.ubx.oq.fou.kq(getContext());
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor("#66666666"));
            gradientDrawable.setCornerRadius(bss.oq(getContext(), 14.0f));
            gradientDrawable.setShape(0);
            this.mProgressRing.setBackground(gradientDrawable);
            LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(iOq4, iOq4);
            layoutParams10.topMargin = iOq3;
            layoutParams10.rightMargin = iOq;
            this.mProgressRing.setLayoutParams(layoutParams10);
            this.mProgressRing.kq("ring").kq(this.mProgressSize).kq(this.mProgressColor).oq(this.mProgressBgColor).oq(this.mProgressRadiusSize);
            this.mProgressRing.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(getContext());
        bobVar.addView(this.mSkipIV);
        com.bytedance.sdk.openadsdk.core.ubx.oq.fou.kq kqVar = this.mProgressRing;
        if (kqVar != null) {
            bobVar.addView(kqVar);
        }
        if (this.mProgressType == 2) {
            this.mProgressBar = new com.bytedance.sdk.openadsdk.core.ubx.oq.fou.kq(getContext());
            this.mProgressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            this.mProgressBar.kq("line").kq(this.mProgressSize).kq(this.mProgressColor).oq(this.mProgressBgColor).oq(this.mProgressRadiusSize);
            this.mProgressBar.setVisibility(8);
        }
        this.container.addView(this.mImgDislike);
        this.container.addView(this.mImgSound);
        this.container.addView(view);
        if (this.mProgressRing == null) {
            this.container.addView(this.mPlayableNextAd);
        } else {
            bobVar.addView(this.mPlayableNextAd);
        }
        this.container.addView(this.mTextViewCountDown);
        this.container.addView(bobVar);
        this.container.addView(this.mCloseBtn);
        com.bytedance.sdk.openadsdk.core.ubx.oq.fou.kq kqVar2 = this.mProgressBar;
        if (kqVar2 != null) {
            addView(kqVar2);
        }
        addView(this.container);
    }

    private void updateTime(boolean z2) {
        if (this.hasShowClose) {
            return;
        }
        if (this.shouldShowSkipTime) {
            this.mSkipIV.setVisibility(8);
            this.mTextViewCountDown.setVisibility(0);
        } else if (z2) {
            this.mTextViewCountDown.setVisibility(0);
            this.mSkipIV.setVisibility(8);
        } else {
            this.mTextViewCountDown.setVisibility(8);
            this.mSkipIV.setVisibility(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void clickSkip() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.performClick();
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void clickSound(String str) {
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setTag(imageView.getId(), str);
            this.mImgSound.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public View getCloseButton() {
        return this.mCloseBtn;
    }

    public void hideCountDownText() {
        this.mTextViewCountDown.setVisibility(8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setCountDownFor1InN(CharSequence charSequence, int i) {
        int i2 = this.mProgressType;
        if (i2 == 1) {
            this.mTextViewCountDown.setVisibility(8);
            if (i < 0) {
                this.mProgressRing.setVisibility(8);
                this.mSkipIV.setVisibility(8);
                return;
            }
            this.mProgressRing.setVisibility(0);
            this.mProgressRing.setAnimationDuration(1000);
            this.mProgressRing.setProgress(i);
            this.mProgressRing.setClickable(false);
            this.mProgressRing.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            });
            ImageView imageView = this.mSkipIV;
            if (imageView != null) {
                imageView.setVisibility(0);
                return;
            }
            return;
        }
        if (i2 == 2) {
            this.mTextViewCountDown.setVisibility(8);
            if (i < 0) {
                this.mProgressBar.setVisibility(8);
                this.mSkipIV.setVisibility(8);
                return;
            } else {
                this.mProgressBar.setVisibility(0);
                this.mProgressBar.setAnimationDuration(1000);
                this.mProgressBar.setProgress(i);
                return;
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.mTextViewCountDown.setVisibility(8);
            return;
        }
        this.mTextViewCountDown.setText(charSequence);
        if (this.mTextViewCountDown.getVisibility() != 0) {
            this.mTextViewCountDown.setVisibility(0);
        }
        ImageView imageView2 = this.mSkipIV;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setListener(oq oqVar) {
        this.mTopListener = oqVar;
    }

    public void setShouldShowSkipTime(boolean z2) {
        this.shouldShowSkipTime = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setShowDislike(boolean z2) {
        View view = this.mImgDislike;
        if (view == null || this.isVast) {
            return;
        }
        view.setVisibility(z2 ? 0 : 8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setShowEndCardNextAd(boolean z2, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        csi csiVar = this.mPlayableNextAd;
        if (csiVar != null) {
            csiVar.setVisibility(z2 ? 0 : 8);
            if (this.mNextAdTextTv == null || !z2 || umlVar == null || umlVar.oqf() == null) {
                return;
            }
            String strBob = umlVar.oqf().bob();
            if (TextUtils.isEmpty(strBob)) {
                return;
            }
            this.mNextAdTextTv.setText(strBob);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setShowPlayableNextAd(boolean z2, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        csi csiVar = this.mPlayableNextAd;
        if (csiVar != null) {
            csiVar.setVisibility(z2 ? 0 : 8);
            if (this.mNextAdTextTv == null || !z2) {
                return;
            }
            String strJhe = ha.jhe(umlVar);
            if (TextUtils.isEmpty(strJhe)) {
                this.mNextAdTextTv.setText(uml.oq(getContext(), "tt_multiple_playable_next_ad_tips"));
            } else {
                this.mNextAdTextTv.setText(strJhe);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setShowSkip(boolean z2) {
        TextView textView = this.mTextViewCountDown;
        if (textView == null) {
            return;
        }
        if (!z2) {
            textView.setText("");
        }
        if (this.mSkipIV.getVisibility() == 4) {
            return;
        }
        this.hasShowClose = !z2;
        this.mSkipIV.setVisibility((z2 && this.hasCutDown) ? 0 : 8);
        this.mTextViewCountDown.setVisibility(z2 & (TextUtils.isEmpty(this.mTextViewCountDown.getText()) ^ true) ? 0 : 8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setShowSound(boolean z2) {
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setSkipEnable(boolean z2) {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setEnabled(z2);
            this.mSkipIV.setClickable(z2);
            return;
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.setEnabled(z2);
            this.mTextViewCountDown.setClickable(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setSkipInvisiable() {
        this.mTextViewCountDown.setWidth(20);
        this.mTextViewCountDown.setVisibility(4);
        this.mSkipIV.setVisibility(4);
        this.hasShowClose = true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setSkipText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.mTextViewCountDown.setVisibility(8);
            return;
        }
        this.mTextViewCountDown.setText(charSequence);
        if (this.mTextViewCountDown.getVisibility() != 0) {
            this.mTextViewCountDown.setVisibility(0);
        }
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setSoundMute(boolean z2) {
        Drawable drawableKq;
        this.mIsSoundMute = z2;
        if (this.mSkipIV != null) {
            drawableKq = z2 ? uml.bob(getContext(), "tt_reward_full_mute") : uml.bob(getContext(), "tt_reward_full_unmute");
        } else {
            drawableKq = z2 ? ubx.kq(getContext(), "tt_mute_wrapper") : ubx.kq(getContext(), "tt_unmute_wrapper");
        }
        this.mImgSound.setImageDrawable(drawableKq);
        if (this.mImgSound.getDrawable() != null) {
            this.mImgSound.getDrawable().setAutoMirrored(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    @SuppressLint({"SetTextI18n"})
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        if (!TextUtils.isEmpty(charSequence)) {
            this.mProgressStr = charSequence;
        }
        if (this.mSkipIV == null) {
            return;
        }
        this.hasCutDown = true;
        if (this.shouldShowSkipTime) {
            this.mTextViewCountDown.setText(((Object) this.mProgressStr) + "s");
            updateTime(false);
            return;
        }
        String str = (String) this.mProgressStr;
        try {
            int i = this.skipTime;
            int i2 = i == 0 ? Integer.parseInt(str) : i - (this.videoDuration - Integer.parseInt(str));
            if (i2 <= 0) {
                this.mTextViewCountDown.setText(((Object) this.mProgressStr) + "s");
                updateTime(false);
                return;
            }
            if (this.skipTime == 0) {
                updateTime(false);
                return;
            }
            this.mTextViewCountDown.setText(i2 + "s");
            updateTime(true);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void showCloseButton() {
        setSkipInvisiable();
        this.mSkipIV.setVisibility(8);
        this.mCloseBtn.setVisibility(0);
        com.bytedance.sdk.openadsdk.core.ubx.oq.fou.kq kqVar = this.mProgressRing;
        if (kqVar != null) {
            kqVar.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.core.ubx.oq.fou.kq kqVar2 = this.mProgressBar;
        if (kqVar2 != null) {
            kqVar2.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void showCountDownText() {
        this.mTextViewCountDown.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void showSkipButton() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        this.mTextViewCountDown.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.ubx.oq.fou.kq kqVar = this.mProgressRing;
        if (kqVar != null) {
            kqVar.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.core.ubx.oq.fou.kq kqVar2 = this.mProgressBar;
        if (kqVar2 != null) {
            kqVar2.setVisibility(8);
        }
    }

    public TopLayoutDislike2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    public TopLayoutDislike2 load(@NonNull com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        boolean z2;
        initProgressBar(umlVar);
        initView(umlVar);
        this.mImgDislike.setVisibility(0);
        ((ImageView) this.mImgDislike).setImageResource(uml.fou(sns.kq(), "tt_reward_full_feedback"));
        if (!com.bytedance.sdk.openadsdk.core.settings.ubx.bob().suf(String.valueOf(umlVar.tt())) || umlVar.ui() == 5 || umlVar.ui() == 6) {
            this.mSkipIV.setImageResource(uml.fou(sns.kq(), "tt_close_btn"));
        } else {
            this.mSkipIV.setImageResource(uml.fou(sns.kq(), "tt_skip_btn"));
        }
        if (this.mSkipIV.getDrawable() != null) {
            this.mSkipIV.getDrawable().setAutoMirrored(true);
        }
        this.mSkipIV.setVisibility(8);
        this.videoDuration = umlVar.job() == null ? 0 : ((int) umlVar.job().rhi()) * umlVar.job().jhe();
        if (fax.fou(umlVar) && umlVar.nb() != null) {
            this.videoDuration = (int) umlVar.nb().oq();
        } else if (fax.rjo(umlVar) && umlVar.nb() != null) {
            this.videoDuration = (int) umlVar.nb().fou();
        }
        if (this.videoDuration <= 0) {
            this.videoDuration = 10;
        }
        if (umlVar.ain() != 8 || umlVar.clh() == null) {
            this.skipTime = umlVar.hxh();
        } else {
            this.skipTime = umlVar.fxn();
        }
        if (!ha.bob(umlVar)) {
            int i = this.skipTime;
            if (i != -1 && i < this.videoDuration) {
                z2 = false;
            }
            this.shouldShowSkipTime = z2;
            if (umlVar.bns()) {
                this.mImgDislike.setVisibility(8);
                this.isVast = true;
            }
            this.mTextViewCountDown.setVisibility(4);
            this.mTextViewCountDown.setText("");
            this.mTextViewCountDown.setEnabled(false);
            this.mTextViewCountDown.setClickable(false);
            initListener();
            return this;
        }
        this.skipTime = umlVar.jc();
        this.videoDuration = umlVar.vu();
        z2 = true;
        this.shouldShowSkipTime = z2;
        if (umlVar.bns()) {
            this.mImgDislike.setVisibility(8);
            this.isVast = true;
        }
        this.mTextViewCountDown.setVisibility(4);
        this.mTextViewCountDown.setText("");
        this.mTextViewCountDown.setEnabled(false);
        this.mTextViewCountDown.setClickable(false);
        initListener();
        return this;
    }

    public TopLayoutDislike2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mProgressStr = "";
        this.mProgressColor = com.bytedance.adsdk.ugeno.rjo.kq.kq("#FFD813");
        this.mProgressBgColor = com.bytedance.adsdk.ugeno.rjo.kq.kq("rgba(0, 0, 0, 0.5)");
        setOrientation(1);
    }

    public void clickDislike() {
    }
}
